package com.minecraft.arcade.bedwars;

import com.minecraft.arcade.bedwars.packet.SoundPacket;
import com.minecraft.core.Constant;
import com.minecraft.core.Core;
import com.minecraft.core.bukkit.BukkitCore;
import com.minecraft.core.bukkit.api.option.ServerOptions;
import com.minecraft.core.bukkit.command.structure.BukkitCommandHandler;
import com.minecraft.core.bukkit.listener.handler.ListenerHandler;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.BedCollectibleController;
import com.minecraft.core.server.type.ServerType;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Arrays;
import java.util.Locale;

public class BedWars extends BukkitCore {

    @Override
    public void onLoad() {
        super.onLoad();

        getLogger().info("Iniciando BedWars...");

        saveDefaultConfig();

        /* Configurações de Servidor */
        ServerOptions.BLOCK_PLACE = true;
        ServerOptions.BLOCK_BREAK = true;

        ServerOptions.DEFAULT_CHAT = false;
        ServerOptions.DAMAGE_ENABLED = true;

        ServerOptions.DROP_ITEM_ENABLED = true;
        ServerOptions.AUTO_CLEAR_DROPS = false;

        ServerOptions.CHANGE_SKIN_AND_TAG_IN_FAKE = false;

        ServerOptions.BLOCK_INTERACTION_ENABLED = true;
        ServerOptions.NON_INTERACTIVE_BLOCKS = Arrays.asList(Material.BED, Material.BED_BLOCK);

        ServerOptions.SPAWN_CREATURES = false;

        Core.setServerType(ServerType.BEDWARS);
    }

    @Override
    public void onEnable() {
        super.onEnable();

        /* Iniciando jogos */
        getManager().getArcade().handle(this, Constant.SOURCE_DIR + ".arcade.bedwars.arcade.list");

        BedCollectibleController.handle(this);
        BedCollectibleController.registerReferenceCatalog();

        /* Diagnóstico: confirma no console que o envio de partículas por pacote
         * (usado pelos efeitos de cama e de abate final) funciona neste fork. */
        try {
            com.minecraft.core.api.collectible.util.particle.ParticleEffect particle = com.minecraft.core.api.collectible.util.particle.ParticleEffect.REDSTONE;

            getLogger().info("[BedFx] Partículas por pacote: " + (particle.isSupported() ? "ok" : "indisponível"));
        } catch (Throwable throwable) {
            getLogger().severe("[BedFx] Falha ao inicializar as partículas: " + throwable);
        }

        /* Iniciando comandos & eventos */
        new BukkitCommandHandler(this).handle(Constant.SOURCE_DIR + ".arcade.bedwars.command");
        new ListenerHandler(this).handle(Constant.SOURCE_DIR + ".arcade.bedwars.listener");

        // Packets
        getManager().getProtocol().addPacketListener(new SoundPacket(this));

        getLogger().info("BedWars iniciado com sucesso.");
    }

    @Override
    public void onDisable() {
        super.onDisable();

        getLogger().info("BedWars desligado com sucesso.");
    }

    /**
     * Som tocado quando um jogador morre no BedWars.
     * <p>
     * Configurável em config.yml:
     * <pre>
     * death-sound:
     *   enabled: true
     *   sound: VILLAGER_DEATH
     *   volume: 1.0
     *   pitch: 0.7
     * </pre>
     */
    public static void playDeathSound(Player player) {
        if (player == null)
            return;

        Sound fallback = Sound.VILLAGER_DEATH;

        try {
            if (!getInstance().getConfig().getBoolean("death-sound.enabled", true))
                return;

            String name = getInstance().getConfig().getString("death-sound.sound", fallback.name());

            Sound sound;

            try {
                sound = Sound.valueOf(name.toUpperCase(Locale.ROOT));
            } catch (Exception invalidSound) {
                sound = fallback;
            }

            float volume = (float) getInstance().getConfig().getDouble("death-sound.volume", 1.0D);
            float pitch = (float) getInstance().getConfig().getDouble("death-sound.pitch", 0.7D);

            player.playSound(player.getLocation(), sound, volume, pitch);
        } catch (Exception exception) {
            player.playSound(player.getLocation(), fallback, 1.0F, 0.7F);
        }
    }
}

