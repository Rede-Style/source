package com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects;

import com.minecraft.core.account.context.objects.rank.type.RankType;
import com.minecraft.core.api.collectible.rarity.CollectibleRarity;
import com.minecraft.core.api.collectible.util.particle.ParticleEffect;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.BedCollectible;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.effect.BedFx;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.list.bed.BedDestroyCollectible;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.list.kill.FinalKillCollectible;
import com.minecraft.core.member.list.bedwars.objects.metadata.objects.collectible.objects.type.BedCollectibleType;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.ArmorStand;
import org.bukkit.util.Vector;

import java.util.ArrayList;
import java.util.List;

/** Catálogos da referência adaptados aos efeitos de partículas do Bukkit 1.8. */
public final class BedReferenceCatalog {
    private static final String[][] BED = {
        {"ajudante-do-papai-noel", "Ajudante de Papai Noel"}, {"avalanche", "Avalanche"}, {"coelhos", "Coelhos"},
        {"passarinhos", "Passarinhos"}, {"friaca", "Friaca"}, {"fogos-de-artificio", "Fogos de Artifício"},
        {"raio", "Raio"}, {"colheita-de-aboboras", "Colheita de Abóboras"}, {"apavorante", "Apavorante"},
        {"deserto", "Deserto"}, {"tinta", "Tinta"}, {"bola-de-canhao", "Bola de Canhão"}, {"enderman", "Enderman"},
        {"sal-na-ferida", "Sal na Ferida"}, {"tornado", "Tornado"}, {"tesouro-encontrado", "Tesouro Encontrado"},
        {"encantado", "Encantado"}, {"garota-magica", "Garota Mágica"}, {"anoitecer", "Anoitecer"},
        {"six-seven", "Six Seven"}, {"tubarao", "Tubarão"}, {"vulcanica", "Vulcânica"},
        {"espiral-de-coelhos", "Espiral de Coelhos"}, {"explosao-da-vitoria", "Explosão da Vitória"},
        {"assombrado", "Assombrado"}, {"chuva-de-bolos", "Chuva de bolos"}, {"carro", "Carro"},
        {"ghor", "Ghor"}, {"quarto-abandonado", "Quarto Abandonado"}, {"baloes", "Balões"}, {"kraken", "Kraken"}
    };

    private static final String[][] FINAL_KILL = {
        {"presenteado", "Presenteado"}, {"presentes", "Presentes"}, {"passarinhos", "Passarinhos"},
        {"brain-freeze", "Brain Freeze"}, {"fogos-de-artificio", "Fogos de Artifício"}, {"raio", "Raio"},
        {"colheita-de-aboboras", "Colheita de Abóboras"}, {"apavorante", "Apavorante"}, {"deserto", "Deserto"},
        {"tinta", "Tinta"}, {"garota-magica", "Garota Mágica"}, {"anoitecer", "Anoitecer"}, {"encantado", "Encantado"},
        {"incendiar", "Incendiar"}, {"afogar", "Afogar"}, {"six-seven", "Six Seven"}, {"toque-de-midas", "Toque de Midas"},
        {"fantasmas", "Fantasmas"}, {"colmeia", "Colmeia"}, {"moedas", "Moedas"}, {"biscoitos-e-leite", "Biscoitos e Leite"},
        {"esqueleto-amaldicoado", "Esqueleto Amaldiçoado"}, {"festa-disco", "Festa Disco"}, {"dragoes-chineses", "Dragões Chineses"},
        {"portal-do-fim", "Portal do Fim"}, {"jardim-florido", "Jardim Florido"}, {"quebrado", "Quebrado"},
        {"explosao-de-melancia", "Explosão de Melancia"}, {"pinguins-na-neve", "Pinguins na Neve"},
        {"explosao-de-abobora", "Explosão de Abóbora"}, {"arco-iris", "Arco-Íris"}, {"redstone", "Redstone"},
        {"lula-explosiva", "Lula Explosiva"}, {"galatico", "Galático"}, {"explosao-de-tnt", "Explosão de TNT"},
        {"cacador-de-recompensas", "Caçador de Recompensas"}, {"passe-de-magica", "Passe de Mágica"},
        {"decolando", "Decolando"}, {"vanilla", "Vanilla"}, {"embrulhado", "Embrulhado"},
        {"esqueletico", "Esquelético"}, {"decapitado", "Decapitado"}, {"eletrizante", "Eletrizante"}
    };

    private BedReferenceCatalog() { }

    public static void register() {
        for (String[] entry : BED) {
            BedCollectible item = new BedEffect(entry[0], entry[1]);
            BedCollectibleController.register(item);
        }
        for (String[] entry : FINAL_KILL) {
            BedCollectible item = new KillEffect(entry[0], entry[1]);
            BedCollectibleController.register(item);
        }
    }

    private static final class BedEffect extends BedDestroyCollectible {
        private final String id;
        private final int seed;
        private BedEffect(String id, String name) {
            super(CollectibleRarity.COMUM, name, Item.of(Material.WOOL, Math.abs(id.hashCode() % 16)), 1762200000100L + Math.abs(id.hashCode() % 100000));
            this.id = id;
            this.seed = Math.abs(id.hashCode());
            setLore("§7Efeito especial de destruição", "§7da referência BedWars.");
            setRanks(RankType.VIP);
        }
        @Override public void execute(Location location) {
            Location center = location.clone().add(0.5, 0.5, 0.5);
            ParticleEffect particle = id.contains("neve") || id.contains("friaca") || id.contains("avalanche") ? ParticleEffect.SNOWBALL
                    : id.contains("tornado") || id.contains("baloes") || id.contains("passarinho") ? ParticleEffect.CLOUD
                    : id.contains("agua") || id.contains("tubarao") || id.contains("kraken") ? ParticleEffect.WATER_SPLASH
                    : id.contains("raio") || id.contains("vulcan") || id.contains("fogos") ? ParticleEffect.FLAME
                    : ParticleEffect.FIREWORKS_SPARK;
            BedFx.sound(center, Sound.EXPLODE, 1F, 0.8F + (seed % 5) * 0.1F);
            BedFx.animate(36, tick -> {
                BedFx.ring(center, 0.4 + tick * 0.045, 10, ((seed % 100) / 100F + tick / 36F) % 1F);
                if (tick % 6 == 0) BedFx.burst(particle, center.clone().add(0, 0.3, 0), 18, 0.18F);
                if (tick % 3 == 0) BedFx.particle(particle, center.clone().add(0, tick * 0.035, 0), 0.25F, 0.01F, 4);
            });
        }
    }

    private static final class KillEffect extends FinalKillCollectible {
        private final String id;
        private final int seed;
        private KillEffect(String id, String name) {
            super(CollectibleRarity.COMUM, name, Item.of(Material.DIAMOND_SWORD), 1762200000200L + Math.abs(id.hashCode() % 100000));
            this.id = id;
            this.seed = Math.abs(id.hashCode());
            setLore("§7Efeito especial de abate final", "§7da referência BedWars.");
            setRanks(RankType.VIP);
        }
        @Override public void execute(Location location, String victim) {
            /* "Six Seven" tem animação própria: os dois números sobem sobre o
             * corpo em vez de só um anel de partículas. */
            if (id.equals("six-seven")) {
                sixSeven(location);
                return;
            }

            Location center = location.clone().add(0, 1, 0);
            ParticleEffect particle = id.contains("afogar") ? ParticleEffect.WATER_SPLASH
                    : id.contains("brain") || id.contains("neve") ? ParticleEffect.SNOWBALL
                    : id.contains("raio") || id.contains("incendiar") ? ParticleEffect.FLAME
                    : id.contains("fantasma") || id.contains("portal") ? ParticleEffect.PORTAL
                    : ParticleEffect.FIREWORKS_SPARK;
            BedFx.sound(center, Sound.HURT_FLESH, 1F, 0.8F);
            BedFx.animate(28, tick -> {
                BedFx.ring(center, 0.25 + tick * 0.05, 12, ((seed % 100) / 100F + tick / 28F) % 1F);
                if (tick % 5 == 0) BedFx.burst(particle, center, 22, 0.22F);
                if (tick % 3 == 0) BedFx.shoot(particle, center, new Vector(Math.cos(tick + seed), 0.5, Math.sin(tick + seed)), 0.2F);
            });
        }

        /**
         * "6 7": dois números gigantes (armor stands com nome visível) sobem
         * girando sobre o corpo, com redemoinho de partículas e batida de som.
         */
        private void sixSeven(Location location) {
            Location base = location.clone();
            List<ArmorStand> stands = new ArrayList<>();

            BedFx.sound(base, Sound.ENDERDRAGON_GROWL, 1F, 1.4F);

            for (int i = 0; i < 2; i++) {
                ArmorStand stand = base.getWorld().spawn(base, ArmorStand.class);

                stand.setVisible(false);
                stand.setGravity(false);
                stand.setMarker(true);
                stand.setSmall(false);
                stand.setCustomName("§5§l" + (i == 0 ? "6" : "7"));
                stand.setCustomNameVisible(true);

                stands.add(stand);
            }

            BedFx.animate(40, tick -> {
                double y = 0.6 + Math.sin(tick / 40D * Math.PI) * 1.5;
                double angle = tick / 40D * Math.PI * 2;

                for (int i = 0; i < stands.size(); i++) {
                    ArmorStand stand = stands.get(i);

                    if (!stand.isValid()) continue;

                    stand.teleport(base.clone().add(
                            Math.cos(angle + Math.PI * i) * 0.7,
                            y,
                            Math.sin(angle + Math.PI * i) * 0.7));
                }

                BedFx.particle(ParticleEffect.PORTAL, base.clone().add(0, 0.9, 0), 0.35F, 0.02F, 6);

                if (tick % 4 == 0)
                    BedFx.burst(ParticleEffect.SPELL_WITCH, base.clone().add(0, 0.9, 0), 14, 0.25F);

                if (tick % 10 == 0)
                    BedFx.sound(base, Sound.NOTE_BASS, 1F, 0.7F + tick * 0.02F);
            }, () -> stands.forEach(stand -> {
                if (stand.isValid()) stand.remove();
            }));
        }
    }
}


