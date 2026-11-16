package com.minecraft.core.bukkit.menu.server.collectible.head;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.api.collectible.Collectible;
import com.minecraft.core.api.collectible.CollectibleCategory;
import com.minecraft.core.api.collectible.operator.CollectibleOperator;
import com.minecraft.core.api.collectible.type.hat.HatCollectible;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.bukkit.api.menu.Menu;
import com.minecraft.core.bukkit.api.menu.sound.MenuSound;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/**
 * Lista de chapéus de uma categoria, com a mesma lógica de equipar/desequipar
 * de {@code CollectibleSelectorMenu}.
 */
public class HeadSelectorMenu extends Menu {

    private final Account account;
    private final HeadCategory category;

    private final List<HatCollectible> list;

    public HeadSelectorMenu(Player player, HeadCategory category, Menu last) {
        super(player, category.getName(), last, 6, 21);

        this.account = Core.getAccountController().of(player.getUniqueId());

        this.category = category;
        this.list = HeadGrouping.of(category);
    }

    @Override
    public void handle() {
        clear();

        if (list.isEmpty())
            addItem(22, Item.of(Material.WEB, "§cNão há cabeças em " + category.getName() + "..."));
        else {
            list.sort(Comparator.comparingInt(hat -> hat.getRarity().ordinal()));

            buildPageItems(list, 10, (hat, slot) -> {
                boolean using = account.isUsingCollectible(hat), available = hat.hasAccess(account.getRank().getType());

                List<String> lore = new ArrayList<>(Arrays.asList(
                        "§8" + CollectibleCategory.HAT.getName(),
                        ""
                ));

                if (!hat.getLore().isEmpty()) {
                    lore.addAll(hat.getLore());
                    lore.add("");
                }

                lore.addAll(Arrays.asList(
                        "§7Raridade: " + hat.getRarity().getColoredName(),
                        "",
                        using ? "§cJá selecionada." : available ? "§eClique para selecionar!" : "§cIndisponível."
                ));

                Item icon = available ? hat.getIcon() : Item.of(Material.INK_SACK, 8);

                Item item = icon.name((using ? "§e" : !available ? "§c" : "§a") + hat.getName())
                        .lore(lore);

                if (item.getType().equals(Material.SKULL_ITEM))
                    item.skullByBase64(hat.getValue());

                addItem(slot, item.click(event -> {

                    if (!available) {
                        sound(MenuSound.ERROR);
                        account.send("§cVocê não possui " + hat.getName() + ".");
                        return;
                    }

                    if (using) {
                        sound(MenuSound.ERROR);
                        account.send("§cO " + hat.getName() + " já foi selecionado.");
                        return;
                    }

                    close();
                    sound(MenuSound.SUCCESS);

                    CollectibleOperator.unloadConflicts(getPlayer(), CollectibleCategory.HAT);

                    CollectibleOperator operator = CollectibleOperator.of(getPlayer(), CollectibleCategory.HAT);

                    if (operator != null) {
                        operator.cancel();
                        operator.handle(hat);
                    } else
                        CollectibleOperator.start(getPlayer(), hat);

                    account.send("§eO §6" + hat.getName() + "§e foi selecionado.");
                }));
            });

            // Se tiver operador de chapéu, criar item de remoção
            // -5 se tiver mais de uma página, e -6 se tiver apenas uma página
            CollectibleOperator operator = CollectibleOperator.of(getPlayer(), CollectibleCategory.HAT);

            if (operator != null) {
                Collectible selected = operator.getCollectible();

                addItem(getTotalSlots() - (getTotalPages() > 1 ? 5 : 6), Item.of(Material.BARRIER, "§cRemover")
                        .click(event -> {
                            close();
                            sound(MenuSound.PAGINATED);

                            account.send("§eO §6" + (selected != null ? selected.getName() : "chapéu") + "§e foi removido.");

                            CollectibleOperator.unload(getPlayer(), CollectibleCategory.HAT);
                        }));
            }
        }

        if (isReturnable())
            addBackButton();

        display();
    }
}
