package com.minecraft.arcade.bedwars.listener;

import com.minecraft.arcade.bedwars.BedWars;
import com.minecraft.arcade.bedwars.user.User;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.cosmetic.BedCosmetic;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.effect.BedFx;
import com.minecraft.core.arcade.route.state.ArcadeState;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.Listener;

/** Aura visual, atualizada em intervalos curtos apenas para jogadores ativos do BedWars. */
public final class BedAuraListener implements Listener {

    private int frame;

    public BedAuraListener() {
        new BukkitRunnable() {
            @Override
            public void run() {
                frame++;
                for (Player player : Bukkit.getOnlinePlayers()) {
                    User user = (User) User.of(player.getUniqueId());
                    if (user == null || !user.isPlayer() || !user.inState(ArcadeState.ALIVE) || user.getArena() == null || user.getMember() == null)
                        continue;

                    BedCosmetic aura = user.getMember().getCosmetic(BedCosmetic.Category.AURA);
                    if (aura == null) continue;

                    Location center = player.getLocation().add(0, 1, 0);
                    float hue = ((frame % 100) / 100F + Math.abs(aura.getKey().hashCode() % 100) / 100F) % 1F;
                    BedFx.ring(center, aura == BedCosmetic.REF_AURA_LIGA_MESTRE ? 0.7 : 0.45, 8, hue);
                    if (aura == BedCosmetic.REF_AURA_LIGA_MESTRE && frame % 2 == 0)
                        BedFx.particle(com.minecraft.core.api.collectible.util.particle.ParticleEffect.ENCHANTMENT_TABLE, center, 0.35F, 0.02F, 3);
                }
            }
        }.runTaskTimer(BedWars.getInstance(), 20L, 10L);
    }
}
