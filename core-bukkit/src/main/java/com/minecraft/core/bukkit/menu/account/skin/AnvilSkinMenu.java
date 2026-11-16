package com.minecraft.core.bukkit.menu.account.skin;

import com.minecraft.core.Core;
import com.minecraft.core.bukkit.command.structure.BukkitCommandContext;
import com.minecraft.core.command.annotation.Command;
import com.minecraft.core.util.Util;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.CraftInventoryAnvil;

public class AnvilSkinMenu {

    @Command(name = "skin", rank = com.minecraft.core.account.context.objects.rank.type.RankType.DEFAULT)
    public void skin(BukkitCommandContext context) {
        Player player = context.getPlayer();
    }

    public void onAnvilClose(Player player) {
        if (player.getOpenInventory().getTopInventory() instanceof CraftInventoryAnvil) {
            CraftInventoryAnvil anvil = (CraftInventoryAnvil) player.getOpenInventory().getTopInventory();
            anvil.setItem(2, null);
        }

        player.setItemOnCursor(null);

        Util.clearPaperDisplayNames(player);
        Core.getPlatform().runSync(() -> Util.clearPaperDisplayNames(player), 1L);
        Core.getPlatform().runSync(() -> Util.clearPaperDisplayNames(player), 5L);

        HandlerList.unregisterAll(this);
    }
}