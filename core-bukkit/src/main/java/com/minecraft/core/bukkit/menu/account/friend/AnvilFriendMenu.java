package com.minecraft.core.bukkit.menu.account.friend;

import com.minecraft.core.Core;
import com.minecraft.core.bukkit.command.structure.BukkitCommandContext;
import com.minecraft.core.command.annotation.Command;
import com.minecraft.core.util.Util;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;

public class AnvilFriendMenu {

    @Command(name = "friend", rank = com.minecraft.core.account.context.objects.rank.type.RankType.DEFAULT)
    public void friend(BukkitCommandContext context) {
        Player player = context.getPlayer();
    }

    public void onAnvilClose(Player player) {
        player.setItemOnCursor(null);

        Util.clearPaperDisplayNames(player);
        Core.getPlatform().runSync(() -> Util.clearPaperDisplayNames(player), 1L);
        Core.getPlatform().runSync(() -> Util.clearPaperDisplayNames(player), 5L);

        HandlerList.unregisterAll(this);
    }
}