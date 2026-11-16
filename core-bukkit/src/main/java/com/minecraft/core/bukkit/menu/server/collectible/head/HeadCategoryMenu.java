package com.minecraft.core.bukkit.menu.server.collectible.head;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.bukkit.api.menu.Menu;
import com.minecraft.core.bukkit.api.menu.sound.MenuSound;
import com.minecraft.core.util.Util;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

/**
 * Menu de categorias de cabeças: Cabeças, Animais, Comidas e Blocos.
 */
public class HeadCategoryMenu extends Menu {

    private final Account account;

    public HeadCategoryMenu(Player player, Menu last) {
        super(player, "Cabeças", last, 5);

        this.account = Core.getAccountController().of(player.getUniqueId());
    }

    @Override
    public void handle() {
        clear();

        HeadCategory[] categories = HeadCategory.values();
        int[] slots = centeredSlots(5, categories.length);

        for (int index = 0; index < categories.length && index < slots.length; index++)
            addItem(slots[index], createCategoryItem(categories[index]));

        if (isReturnable())
            addBackButton();

        display();
    }

    private Item createCategoryItem(HeadCategory category) {
        int unlocked = HeadGrouping.countUnlocked(account, category);
        int total = HeadGrouping.total(category);

        return Item.of(Material.SKULL_ITEM, 3, "§a" + category.getName(),
                        "§8" + category.getName(),
                        "§7" + category.getDescription(),
                        "",
                        "§7Desbloqueados: §a" + unlocked + "/" + total + " §8(" + Util.percentage(unlocked, Math.max(1, total)) + "%)",
                        "",
                        "§eClique para ver mais!")
                .skullByBase64(HeadGrouping.icon(category))
                .flags(ItemFlag.values())
                .click(event -> {
                    sound(MenuSound.PAGINATED);

                    new HeadSelectorMenu(getPlayer(), category, this).handle();
                });
    }
}
