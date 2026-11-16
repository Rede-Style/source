package com.minecraft.core.bukkit.menu.server.arcade.mode.duels;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.account.context.objects.rank.type.RankType;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.arcade.category.ArcadeCategory;
import com.minecraft.core.arcade.room.type.Type;
import com.minecraft.core.bukkit.api.menu.Menu;
import com.minecraft.core.bukkit.api.menu.sound.MenuSound;
import com.minecraft.core.bukkit.menu.server.arcade.ArcadeQueue;
import com.minecraft.core.bukkit.menu.server.arcade.map.ArcadeMapMenu;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

/**
 * Submenu de um modo do Practice: entrar aleatório ou escolher o mapa,
 * no mesmo formato do menu do Bed Wars.
 */
public class DuelsPlayMenu extends Menu {

    private final DuelsMenu.Mode mode;

    public DuelsPlayMenu(Player player, DuelsMenu.Mode mode, Menu last) {
        super(player, "Duels " + mode.getName(), last, 3);

        this.mode = mode;
    }

    @Override
    public void handle() {
        clear();

        ArcadeCategory arcade = mode.getArcade();

        addItem(11, Item.of(Material.PAPER, "§aJogar aleatório",
                        "§7Entre em uma sala",
                        "§7com um mapa aleatório.",
                        "",
                        "§eClique para jogar!")
                .flags(ItemFlag.values())
                .click(event -> {
                    if (arcade == null) {
                        sound(MenuSound.ERROR);
                        getPlayer().sendMessage("§cEste modo está indisponível no momento.");
                        return;
                    }

                    close();
                    sound(MenuSound.DONE);
                    ArcadeQueue.join(getPlayer(), arcade);
                }));

        addItem(15, Item.of(Material.MAP, "§aSelecionar mapa",
                        "§7Decida o mapa que você",
                        "§7deseja jogar.",
                        "",
                        "§7Exclusivo para " + RankType.VIP.getColor() + "VIPs",
                        "",
                        "§eClique para ver!")
                .flags(ItemFlag.values())
                .click(event -> {
                    Account account = Core.getAccountController().of(getPlayer().getUniqueId());

                    if (account == null || !account.isVIP()) {
                        sound(MenuSound.ERROR);
                        getPlayer().sendMessage("§cSelecionar mapa é exclusivo para " + RankType.VIP.getColor() + "VIPs§c.");
                        return;
                    }

                    if (arcade == null) {
                        sound(MenuSound.ERROR);
                        getPlayer().sendMessage("§cEste modo está indisponível no momento.");
                        return;
                    }

                    sound(MenuSound.PAGINATED);
                    new ArcadeMapMenu(getPlayer(), arcade, Type.CASUAL, this).handle();
                }));

        addCloseButton();

        if (isReturnable())
            addBackButton();

        display();
    }
}
