package com.minecraft.lobby.architect.list.skywars;

import com.minecraft.core.Constant;
import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.arcade.category.ArcadeCategory;
import com.minecraft.core.bukkit.BukkitCore;
import com.minecraft.core.account.context.objects.medal.Medal;
import com.minecraft.core.bukkit.api.hologram.type.client.HologramClient;
import com.minecraft.core.bukkit.api.hologram.type.server.HologramServer;
import com.minecraft.core.bukkit.api.npc.NpcSkins;
import com.minecraft.core.bukkit.api.npc.type.server.NpcServer;
import com.minecraft.core.bukkit.api.sidebar.Sidebar;
import com.minecraft.core.bukkit.event.type.update.type.UpdateType;
import com.minecraft.core.bukkit.event.type.update.type.list.AsyncUpdateEvent;
import com.minecraft.core.bukkit.manager.list.TagManager;
import com.minecraft.core.bukkit.manager.list.HologramManager;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.profile.ProfileType;
import com.minecraft.core.member.list.skywars.SkyMember;
import com.minecraft.core.server.type.ServerType;
import com.minecraft.core.util.Util;
import com.minecraft.core.util.list.DateUtil;
import com.minecraft.lobby.architect.Architect;
import com.minecraft.lobby.architect.list.skywars.leaderboard.SkyKillsLeaderboard;
import com.minecraft.lobby.architect.list.skywars.leaderboard.SkyWinsLeaderboard;
import com.minecraft.lobby.user.User;
import net.md_5.bungee.api.ChatColor;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.util.Vector;

import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

public class SkyWarsArchitect extends Architect {

    public SkyWarsArchitect() {
        super(ServerType.HUB_SKYWARS);
    }

    @Override
    public void load() {
        super.load();
    }

    @Override
    public void join(Player player) {
        UUID id = player.getUniqueId();

        SkyMember member = Core.getSkyWarsData().of(id, true);

        if (member == null) {
            member = Core.getSkyWarsData().save(new SkyMember(id, player.getName()));
        }

        Core.getMemberController().save(member);
        Core.getSkyWarsData().cancelExpiration(id);

        User user = (User) User.of(player.getUniqueId());
        super.join(player);

        CompletableFuture.runAsync(() -> handleLeaderboards(user));
    }

    @Override
    public void quit(Player player) {
        super.quit(player);
        Core.getSkyWarsData().startExpiration(player.getUniqueId());
    }

    @Override
    public void handleSidebar(User user) {
        SkyMember member = user.getMember(SkyMember.class);

        Sidebar sidebar = user.getSidebar();

        sidebar.clear();
        sidebar.setTitle("§b§lSKY WARS");

        sidebar.addRow("date", "§7" + DateUtil.getCurrentDate() + " §8" + getId());
        sidebar.blankRow();

        int xp = member.getLevelXp();
        int minXp = member.getMinLevelXp();

        sidebar.addRow("rank", "Seu nível: " + member.getLevelId());

        sidebar.addRow("progress", " §8[" + Util.createProgressBar(
                ChatColor.GREEN, ChatColor.GRAY, Constant.SQUARE_SYMBOL, xp, minXp, 10, false) + "§8]"
                + " §7(" + Util.formatNumberWithLetter(xp) + "/" + Util.formatNumberWithLetter(minXp) + ")");

        sidebar.blankRow();

        sidebar.addRow("solo", "§bSolo:");
        sidebar.addRow("solo_wins", " Vitórias: §a" + Util.formatNumber(member.getTotalWins(ArcadeCategory.SKYWARS_SOLO)));
        sidebar.addRow("solo_kills", " Kills: §a" + Util.formatNumber(member.getTotalKills()));

        sidebar.addRow("duo", "§bDuplas:");
        sidebar.addRow("duo_wins", " §fVitórias: §a" + Util.formatNumber(member.getTotalWins(ArcadeCategory.SKYWARS_DUO)));

        sidebar.blankRow();
        sidebar.addRow("players", "Jogadores: §a" + Util.formatNumber(Core.getServerData().getOnlinePlayers()));

        sidebar.blankRow();
        sidebar.addWebsiteRow();

        sidebar.display();
        TagManager.updateTag(user.getAccount());
    }

    @Override
    public void handleEntities() {
        super.handleEntities();

        Core.getLogger().info("[SkyWarsArchitect] Carregando NPCs no mundo '" + getWorld().getName() + "' com " + getLocations().size() + " locations configuradas.");

        Location statsLoc = getLocation("npc_stats");
        Location soloLoc = getLocation("npc_solo");
        Location duoLoc = getLocation("npc_duo");
        Location trioLoc = getLocation("npc_trio");
        Location quartetLoc = getLocation("npc_quartet");
        Location versusLoc = getLocation("npc_versus");

        Core.getLogger().info("[SkyWarsArchitect] Locations encontradas: stats=" + (statsLoc != null)
                + ", solo=" + (soloLoc != null) + ", duo=" + (duoLoc != null)
                + ", trio=" + (trioLoc != null) + ", quartet=" + (quartetLoc != null)
                + ", versus=" + (versusLoc != null));

        if (statsLoc != null) {
            handleStatsNpc(statsLoc);
        }

        if (soloLoc != null) {
            handleArcadeNpc(ArcadeCategory.SKYWARS_SOLO, soloLoc,
                    "ewogICJ0aW1lc3RhbXAiIDogMTczNzQ4MDY4NTgzMiwKICAicHJvZmlsZUlkIiA6ICJjNDIzYjQwMWZiOGU0ODc3YjMzMmVmMjhiZDdlZGZmZCIsCiAgInByb2ZpbGVOYW1lIiA6ICJSZWFjdGlvbkJyaW5lWVQiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNjczYjY0ODNkNjRmYjA2N2U2NzY1YjQ1MmM5N2MxMmM1YTQ5MjU3M2U1ZDhkOGExYjdjNzU4MTNkMzQ5MGJhOSIsCiAgICAgICJtZXRhZGF0YSIgOiB7CiAgICAgICAgIm1vZGVsIiA6ICJzbGltIgogICAgICB9CiAgICB9CiAgfQp9",
                    "eDqCVD+Sb3e4tkPvRk65udCjFvgOSxXu8T++CocYQUuAMqRy0cz8mj7KdyoJJAsefmagUpiIRjwdbNrdBL74mb3dQff0M5FdmeqR2DXP6KIP2XLUQl2rXg5ugdzyIEx75eAV22nzehgiDmrYnCWTAtNFuvrIkNs9p8/WhPLzP1wmWbQvDB0zwCXD9BITO+bVRmKFqkXY0BrBDC/CsTmI1R5MF4ij+xB0HMe+EuEWgmZjnnvxRoOX91B7YzciOfG66gh/tLWU9Rz7sbn3zt8JjYzEBXGVj/X9aWXNguzFWgpWAJkX6YCtjG1hsLXK0Pc0maqS7xxTuk/tKfuAh4Fj45gQcdRz6JY/L4MZ3aTSsqODNVp2nWNxyW4MK6P/mHPfC1AZRh6E3u1Wr49LAOBWzIo+yvouj0CXb5s3tOpyu0xrR8rCr+V3io22Zy3BLlVA3YL8soqTox05GfTRi5tvUpfyia9PUC0K0bAvd43ReDAoKaV8CU1tvQjSL4q3vPFgb8emT34KtbuiOFj+XeBTCJkF9PkFd591Vtjq96SYN1MZ9nPQbV1SLj0lhm4Ahr8nViOWCvz28DTaLX+lQXOA1ya3VLJFMG0Es2p1GTASUlEQW7gBpV5k4I7yU1OLZpHmMtpQ5NKIg0T5J0jPOTK3ufULHhLHi75fI+RCCCJrwNo=");
        }

    }

    @Override
    public void handleArcadeNpc(ArcadeCategory arcade, Location location, String value, String signature) {
        NpcServer npc = BukkitCore.getManager().getNpc().spawnServer(location, NpcSkins.forMode(arcade.getId()));

        npc.setContact(true);
        npc.display();

        HologramServer hologram = BukkitCore.getManager().getHologram().spawnServer(arcade.getId(), location);

        hologram.setText(Arrays.asList(
                "§b§l" + arcade.getName().toUpperCase(),
                "§e" + Util.formatNumber(arcade.getPlayingNow()) + " jogando."
        ));
    }

    protected void handleLeaderboards(User user) {
        Player player = user.getAccount().player();
        if (player == null || !player.isOnline()) {
            return;
        }

        HologramManager manager = BukkitCore.getManager().getHologram();

        SkyMember member = user.getMember(SkyMember.class);

        Location winsLoc = getLocation("leaderboard_wins");
        if (winsLoc != null && manager.notExistsClient(player, "leaderboard_wins")) {
            new SkyWinsLeaderboard(player, winsLoc).handle();
        }

        Location killsLoc = getLocation("leaderboard_kills");
        if (killsLoc != null && manager.notExistsClient(player, "leaderboard_kills")) {
            new SkyKillsLeaderboard(player, killsLoc).handle();
        }

        Location statsLocation = getLocation("npc_stats");

        if (statsLocation != null && manager.notExistsClient(player, "stats-details")) {
            HologramClient details = BukkitCore.getManager().getHologram().spawnClient(player, "stats-details",
                    statsLocation.clone().add(0, 2.3, 0));

            int xp = member.getLevelXp();
            int minXp = member.getMinLevelXp();

            details.setText(Arrays.asList(
                    "Seu nível: " + member.getLevelId(),
                    "§f[" + Util.createProgressBar(ChatColor.GREEN, ChatColor.DARK_GRAY, Constant.SQUARE_SYMBOL, xp, minXp, 10) + "§f] "
                            + "§7(" + Util.formatNumberWithLetter(xp) + "/" + Util.formatNumberWithLetter(minXp) + ")",
                    "",
                    "Vitórias: §a" + Util.formatNumber(member.getTotalWins()),
                    "Kills: §a" + Util.formatNumber(member.getTotalKills()),
                    "",
                    "Winstreak: §a" + Util.formatNumber(member.getTotalWinstreak())
            ));

            details.spawnTo(player);
        }
    }

    @Override
    public void chat(Player player, String message) {
        User user = (User) User.of(player.getUniqueId());

        Account account = user.getAccount();

        SkyMember member = user.getMember(SkyMember.class);

        if (member == null) {
            player.sendMessage("§cNão foi possível recolher os seus dados. Contate um administrador!");
            return;
        }

        player.getWorld().getPlayers().forEach(worldPlayer -> {
            Account target = Core.getAccountController().of(worldPlayer.getUniqueId());
            if (target == null || (!target.equals(account) && !target.getToggle().isAllowChat())) {
                return;
            }

            StringBuilder builder = new StringBuilder();

            builder.append(member.getLevelId());

            if (account.getMedal() != null && !account.getMedal().equals(Medal.NONE)) {
                builder.append(account.getMedal().getColoredSymbol()).append(" ");
            }

            builder.append(account.formatTag(target.getTagPrefix()))
                    .append(account.getNickname())
                    .append(" §7» ")
                    .append(account.isAllowColoredChat() ? "§f" + Util.color(message) : "§7" + message);

            target.send(TextComponent.fromLegacyText(builder.toString()));
        });
    }

    @Override
    public Vector getSlimeJump(Vector direction) {
        return direction.multiply(1.8).setY(0.6);
    }

    @EventHandler
    public void onHologramUpdate(AsyncUpdateEvent event) {
        if (event.isType(UpdateType.SECOND)) {
            HologramServer hologram = BukkitCore.getManager().getHologram().getServer("VERSUS");

            if (hologram != null && hologram.getRows().size() >= 2) {
                int onlinePlayers = 0;

                for (ArcadeCategory arcade : ArcadeCategory.list()) {
                    if (arcade.getServer().equals(ServerType.SKYWARS) && arcade.name().contains("VERSUS")) {
                        onlinePlayers += Core.getArcadeData().getOnlinePlayers(arcade);
                    }
                }

                hologram.setText(hologram.getRows().size() - 1, "§e" + onlinePlayers + " jogando.");
            }
        }
    }
}