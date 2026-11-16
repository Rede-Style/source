package com.minecraft.arcade.bedwars.command;

import com.minecraft.arcade.bedwars.arcade.arena.Arena;
import com.minecraft.arcade.bedwars.menu.custom.CustomRoomMenu;
import com.minecraft.arcade.bedwars.menu.game.TeamTrackerMenu;
import com.minecraft.arcade.bedwars.structure.team.Team;
import com.minecraft.arcade.bedwars.user.User;
import com.minecraft.arcade.bedwars.user.context.objects.tracker.UserTracker;
import com.minecraft.core.arcade.room.custom.RoomCustom;
import com.minecraft.core.arcade.room.phase.RoomPhase;
import com.minecraft.core.arcade.route.state.ArcadeState;
import com.minecraft.core.bukkit.command.structure.BukkitCommandContext;
import com.minecraft.core.command.CommandInheritor;
import com.minecraft.core.command.annotation.Command;
import com.minecraft.core.member.list.bedwars.BedMember;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.BedCollectible;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.BedCollectibleController;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.list.kill.FinalKillCollectible;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.type.BedCollectibleType;
import org.bukkit.entity.Player;

public class GameCommands implements CommandInheritor {

    @Command(name = "bussola", aliases = {"compass"})
    public void compass(BukkitCommandContext context) {
        Player player = context.getPlayer();

        User user = (User) User.of(player.getUniqueId());

        if (user == null || !user.isPlayer() || !user.inState(ArcadeState.ALIVE) || !user.getArena().isPhase(RoomPhase.PLAYING)) {
            player.sendMessage("§cEste comando está indisponível no momento.");
            return;
        }

        UserTracker tracker = user.getContext().getTracker();

        if (tracker.isValid()) {
            Team team = tracker.getTeam();

            player.sendMessage("§cVocê está rastreando o " + team.getColor() + "Time " + team.getName() + "§c.");
            return;
        }

        new TeamTrackerMenu(player, user.getArena()).handle();
    }

    /**
     * Preview de efeito de abate final: sem argumento toca o que está
     * selecionado, com argumento toca o efeito pedido e "lista" mostra todos.
     */
    @Command(name = "efeito", aliases = {"efeitos", "testarefeito"}, description = "Toca um efeito de abate final no seu local")
    public void efeito(BukkitCommandContext context) {
        Player player = context.getPlayer();

        User user = (User) User.of(player.getUniqueId());

        if (user == null) {
            player.sendMessage("§cConta indisponível.");
            return;
        }

        BedMember member = user.getMember();

        String[] args = context.getArgs();

        if (args.length == 0) {
            BedCollectible current = member.getActiveCollectible(BedCollectibleType.FINAL_KILL);

            play(player, member, current);
            return;
        }

        String search = args[0];

        if (search.equalsIgnoreCase("lista") || search.equalsIgnoreCase("list")) {
            StringBuilder builder = new StringBuilder("§eEfeitos de abate final: §7");

            BedCollectibleController.list(BedCollectibleType.FINAL_KILL)
                    .forEach(collectible -> builder.append(collectible.getName()).append(", "));

            player.sendMessage(builder.toString());
            return;
        }

        BedCollectible effect = BedCollectibleController.list(BedCollectibleType.FINAL_KILL).stream()
                .filter(collectible -> collectible.getName().equalsIgnoreCase(search)
                        || collectible.getName().toLowerCase().startsWith(search.toLowerCase()))
                .findFirst().orElse(null);

        if (effect == null) {
            player.sendMessage("§cEfeito \"" + search + "\" não encontrado. Use §e/efeito lista§c.");
            return;
        }

        play(player, member, effect);
    }

    private void play(Player player, BedMember member, BedCollectible collectible) {
        if (collectible instanceof com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.list.kill.Random)
            collectible = member.getRandomCollectible(BedCollectibleType.FINAL_KILL);

        if (!(collectible instanceof FinalKillCollectible effect)) {
            player.sendMessage("§cNenhum efeito selecionado. Use §e/efeito lista§c e escolha um.");
            return;
        }

        player.sendMessage("§eTocando §6" + collectible.getName() + "§e...");

        effect.execute(player.getLocation(), player.getName());
    }

    @Command(name = "menu")
    public void menu(BukkitCommandContext context) {
        Player player = context.getPlayer();

        User user = (User) User.of(player.getUniqueId());

        Arena arena = user.getArena();

        if (!arena.isCustom()) {
            player.sendMessage("§cVocê não está em uma sala customizada.");
            return;
        }

        RoomCustom custom = arena.getCustom();

        if (!custom.isAuthor(player.getUniqueId())) {
            player.sendMessage("§cVocê não é o autor da sala customizada.");
            return;
        }

        new CustomRoomMenu(player, arena).handle();
    }
}
