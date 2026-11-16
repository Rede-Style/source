package com.minecraft.core.member.list.bedwars.objects.metadata.objects.cosmetic;

import com.minecraft.core.account.Account;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.bukkit.Material;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Cosméticos simples do BedWars. IDs REF_ espelham as chaves do catálogo de referência. */
@Getter
@AllArgsConstructor
public enum BedCosmetic {

    /* Efeito de vitória existente */
    VICTORY_FIREWORKS(Category.VICTORY, "Fogos de artifício", "FIREWORK", 0, "§f", true),

    /* Efeitos de vitória da referência */
    REF_FELIZ_NATAL(Category.VICTORY, "Feliz Natal", "FIREWORK", 0, "feliz-natal", true),
    REF_ALTAS_AVENTURAS(Category.VICTORY, "Altas aventuras", "SADDLE", 0, "altas-aventuras", true),
    REF_COLHEITA_DE_ABOBORAS(Category.VICTORY, "Colheita de Abóboras", "PUMPKIN", 0, "colheita-de-aboboras", true),
    REF_VICTORY_APAVORANTE(Category.VICTORY, "Apavorante", "SKULL_ITEM", 0, "apavorante", true),
    REF_VICTORY_DESERTO(Category.VICTORY, "Deserto", "CACTUS", 0, "deserto", true),
    REF_VICTORY_TINTA(Category.VICTORY, "Tinta", "INK_SACK", 0, "tinta", true),
    REF_TREINAR_PORCO(Category.VICTORY, "Como treinar seu... porco?", "SADDLE", 0, "como-treinar-seu-porco", true),
    REF_CONTAGEM_FLASH(Category.VICTORY, "Contagem de Flash", "GOLD_INGOT", 0, "contagem-de-flash", true),
    REF_APOCALIPSE_ZUMBI(Category.VICTORY, "Apocalipse Zumbi", "ROTTEN_FLESH", 0, "apocalipse-zumbi", true),
    REF_AVENTUREIRO(Category.VICTORY, "Aventureiro", "COMPASS", 0, "aventureiro", true),
    REF_NECROMANTE(Category.VICTORY, "Necromante", "BONE", 0, "necromante", true),
    REF_GAROTA_MAGICA(Category.VICTORY, "Garota Mágica", "NETHER_STAR", 0, "garota-magica", true),
    REF_VICTORY_ANOITECER(Category.VICTORY, "Anoitecer", "WATCH", 0, "anoitecer", true),
    REF_VICTORY_ENCANTADO(Category.VICTORY, "Encantado", "ENCHANTMENT_TABLE", 0, "encantado", true),
    REF_TSUNAMI(Category.VICTORY, "Tsunami", "WATER_BUCKET", 0, "tsunami", true),
    REF_INFERNO(Category.VICTORY, "Inferno", "BLAZE_POWDER", 0, "inferno", true),
    REF_FESTIVAL_DOURADO(Category.VICTORY, "Festival Dourado", "GOLD_INGOT", 0, "festival-dourado", true),
    REF_BRUXA(Category.VICTORY, "Bruxa", "CAULDRON_ITEM", 0, "bruxa", true),
    REF_WITHER(Category.VICTORY, "Wither", "SKULL_ITEM", 1, "wither", true),
    REF_DRAGAO(Category.VICTORY, "Dragão", "DRAGON_EGG", 0, "dragao", true),
    REF_O_END(Category.VICTORY, "O End", "ENDER_EYE", 0, "o-end", true),
    REF_CONGELADO(Category.VICTORY, "Congelado", "PACKED_ICE", 0, "congelado", true),

    /* Tipos de madeira existentes (dados da madeira no 1.8) */
    WOOD_OAK(Category.WOOD, "Carvalho", "WOOD", 0, "§f", true),
    WOOD_SPRUCE(Category.WOOD, "Pinheiro", "WOOD", 1, "§f", true),
    WOOD_BIRCH(Category.WOOD, "Bétula", "WOOD", 2, "§f", true),
    WOOD_JUNGLE(Category.WOOD, "Selva", "WOOD", 3, "§f", true),
    WOOD_ACACIA(Category.WOOD, "Acácia", "WOOD", 4, "§f", true),
    WOOD_DARK_OAK(Category.WOOD, "Carvalho escuro", "WOOD", 5, "§f", true),

    /* Tipos de tronco da referência */
    REF_TRONCO_CARVALHO(Category.WOOD, "Tronco de carvalho", "LOG", 0, "§f", true),
    REF_TRONCO_PINHEIRO(Category.WOOD, "Tronco de pinheiro", "LOG", 1, "§f", true),
    REF_TRONCO_EUCALIPTO(Category.WOOD, "Tronco de eucalipto", "LOG", 2, "§f", true),
    REF_TRONCO_SELVA(Category.WOOD, "Tronco de árvore da selva", "LOG", 3, "§f", true),
    REF_TRONCO_ACACIA(Category.WOOD, "Tronco de acácia", "LOG_2", 0, "§f", true),
    REF_TRONCO_CARVALHO_ESCURO(Category.WOOD, "Tronco de carvalho escuro", "LOG_2", 1, "§f", true),

    /* Mensagens de kill existentes */
    KILL_CLASSIC(Category.KILL_MESSAGE, "Clássica", "PAPER", 0, "foi eliminado por", true),
    KILL_PIRATE(Category.KILL_MESSAGE, "Pirata", "PAPER", 0, "foi jogado aos tubarões por", true),
    KILL_MEDIEVAL(Category.KILL_MESSAGE, "Medieval", "PAPER", 0, "foi derrotado em duelo por", true),
    KILL_WESTERN(Category.KILL_MESSAGE, "Faroeste", "PAPER", 0, "foi abatido no saloon por", true),
    KILL_SPACE(Category.KILL_MESSAGE, "Espacial", "PAPER", 0, "foi lançado para o espaço por", true),
    KILL_NINJA(Category.KILL_MESSAGE, "Ninja", "PAPER", 0, "foi silenciado por", true),
    KILL_COOKING(Category.KILL_MESSAGE, "Culinária", "PAPER", 0, "foi assado por", true),
    KILL_FOOTBALL(Category.KILL_MESSAGE, "Futebol", "PAPER", 0, "levou um gol de placa de", true),
    KILL_MAGIC(Category.KILL_MESSAGE, "Mágica", "PAPER", 0, "desapareceu num truque de", true),
    KILL_ROBOT(Category.KILL_MESSAGE, "Robótica", "PAPER", 0, "foi desligado por", true),
    REF_KILL_PADRAO(Category.KILL_MESSAGE, "Padrão", "PAPER", 0, "morreu para", false),
    REF_KILL_ESTATISTICO(Category.KILL_MESSAGE, "Estatístico", "BOOK", 0, "foi a §b{count}ª§7 kill de", true),

    /* Cor preferida (cor da lã / data) */
    COLOR_RED(Category.COLOR, "Vermelho", "WOOL", 14, "§c", true),
    COLOR_BLUE(Category.COLOR, "Azul", "WOOL", 11, "§9", true),
    COLOR_GREEN(Category.COLOR, "Verde", "WOOL", 13, "§a", true),
    COLOR_YELLOW(Category.COLOR, "Amarelo", "WOOL", 4, "§e", true),
    COLOR_CYAN(Category.COLOR, "Ciano", "WOOL", 9, "§b", true),
    COLOR_PINK(Category.COLOR, "Rosa", "WOOL", 6, "§d", true),
    COLOR_WHITE(Category.COLOR, "Branco", "WOOL", 0, "§f", true),
    COLOR_GRAY(Category.COLOR, "Cinza", "WOOL", 7, "§7", true),

    /* Auras da referência */
    REF_AURA_LIGA_MESTRE(Category.AURA, "Liga Mestre", "REDSTONE", 0, "liga-mestre", true),
    REF_AURA_LIGA_DIAMANTE(Category.AURA, "Liga Diamante", "DIAMOND", 0, "liga-diamante", true),

    /* Rastros de projétil existentes (Effect do Bukkit 1.8) */
    TRAIL_FLAME(Category.TRAIL, "Chamas", "BLAZE_POWDER", 0, "MOBSPAWNER_FLAMES", false),
    TRAIL_HEART(Category.TRAIL, "Corações", "RED_ROSE", 0, "HEART", false),
    TRAIL_NOTE(Category.TRAIL, "Notas musicais", "NOTE_BLOCK", 0, "NOTE", false),
    TRAIL_SMOKE(Category.TRAIL, "Fumaça", "COAL", 0, "SMOKE", false),
    TRAIL_MAGIC(Category.TRAIL, "Encantamento", "ENCHANTMENT_TABLE", 0, "FLYING_GLYPH", false),
    TRAIL_WATER(Category.TRAIL, "Água", "WATER_BUCKET", 0, "SPLASH", false),
    TRAIL_HAPPY(Category.TRAIL, "Felicidade", "EMERALD", 0, "HAPPY_VILLAGER", false),
    TRAIL_REDSTONE(Category.TRAIL, "Redstone", "REDSTONE", 0, "COLOURED_DUST", false),
    TRAIL_PORTAL(Category.TRAIL, "Portal", "OBSIDIAN", 0, "PORTAL", false),

    /* Rastros da referência; value contém a chave estável para o dispatcher */
    REF_TRAIL_ESPIRAL_FORTUNA(Category.TRAIL, "Espiral da Fortuna", "DOUBLE_PLANT", 0, "espiral-da-fortuna", true),
    REF_TRAIL_CRITICO(Category.TRAIL, "Crítico", "FIREWORK_CHARGE", 0, "critico", true),
    REF_TRAIL_CHAMAS(Category.TRAIL, "Chamas", "BLAZE_POWDER", 0, "chamas", true),
    REF_TRAIL_ULTRA(Category.TRAIL, "Ultra", "NETHER_STAR", 0, "ultra", true),
    REF_TRAIL_NATALINO(Category.TRAIL, "Natalino", "SNOW_BALL", 0, "natalino", true),
    REF_TRAIL_OSSOS(Category.TRAIL, "Ossos", "BONE", 0, "ossos", true),
    REF_TRAIL_ESPECTRO_VERDE(Category.TRAIL, "Espectro Verde", "SLIME_BALL", 0, "espectro-verde", true),
    REF_TRAIL_CORACOES(Category.TRAIL, "Corações", "RED_ROSE", 0, "coracoes", true),
    REF_TRAIL_MAGIA(Category.TRAIL, "Magia", "ENCHANTMENT_TABLE", 0, "magia", true),
    REF_TRAIL_SORTE_AZUL(Category.TRAIL, "Sorte Azul", "LAPIS_BLOCK", 0, "sorte-azul", true),
    REF_TRAIL_FAISCA_COSMICA(Category.TRAIL, "Faísca Cósmica", "GLOWSTONE_DUST", 0, "faisca-cosmica", true),
    REF_TRAIL_LAVA(Category.TRAIL, "Lava", "LAVA_BUCKET", 0, "lava", true),
    REF_TRAIL_CHROMA(Category.TRAIL, "Chroma", "INK_SACK", 0, "chroma", true),
    REF_TRAIL_FUMACA(Category.TRAIL, "Fumaça", "COAL", 0, "fumaca", true),
    REF_TRAIL_VAPOR(Category.TRAIL, "Vapor", "GLASS_BOTTLE", 0, "vapor", true),
    REF_TRAIL_AGUA(Category.TRAIL, "Água", "WATER_BUCKET", 0, "agua", true),
    REF_TRAIL_ALDEAO_FURIOSO(Category.TRAIL, "Aldeão Furioso", "EMERALD", 0, "aldeao-furioso", true),
    REF_TRAIL_FOGOS(Category.TRAIL, "Fogos de Artifício", "FIREWORK", 0, "fogos-de-artificio", true),
    REF_TRAIL_NOTAS(Category.TRAIL, "Notas Musicais", "NOTE_BLOCK", 0, "notas-musicais", true),
    REF_TRAIL_SANGRENTO(Category.TRAIL, "Sangrento", "REDSTONE", 0, "sangrento", true),
    REF_TRAIL_CRITICO_ENCANTADO(Category.TRAIL, "Crítico Encantado", "DIAMOND_SWORD", 0, "critico-encantado", true),
    REF_TRAIL_MEGA_LOUCURA(Category.TRAIL, "Mega-Loucura", "TNT", 0, "mega-loucura", true),
    REF_TRAIL_ARCO_IRIS(Category.TRAIL, "Arco-íris", "WOOL", 0, "arco-iris", true);

    private final Category category;
    private final String name, material;
    private final int data;

    /* Valor extra: cor, frase da mensagem de kill ou nome da partícula */
    private final String value;

    private final boolean vip;

    public String getKey() {
        String key = name().toLowerCase();
        if (!key.startsWith("ref_")) return key;

        key = key.substring(4);

        for (String prefix : Arrays.asList("victory_", "aura_", "trail_", "kill_")) {
            if (key.startsWith(prefix)) {
                key = key.substring(prefix.length());
                break;
            }
        }

        return key.replace('_', '-');
    }

    public Material getBukkitMaterial() {
        return Material.getMaterial(material);
    }

    public boolean has(Account account) {
        return !vip || account.isVIP();
    }

    public static List<BedCosmetic> of(Category category) {
        return Arrays.stream(values())
                .filter(cosmetic -> cosmetic.getCategory() == category)
                .collect(Collectors.toList());
    }

    public static BedCosmetic of(String key) {
        if (key == null) return null;

        return Arrays.stream(values())
                .filter(cosmetic -> cosmetic.getKey().equalsIgnoreCase(key))
                .findFirst()
                .orElse(null);
    }

    @Getter
    @AllArgsConstructor
    public enum Category {

        VICTORY("Efeito de vitória", "GOLD_INGOT", 0),
        AURA("Aura", "REDSTONE", 0),
        WOOD("Tipos de madeira", "WOOD", 0),
        KILL_MESSAGE("Mensagem de kill", "PAPER", 0),
        COLOR("Cor preferida", "WOOL", 0),
        TRAIL("Rastros de projétil", "ARROW", 0);

        private final String name, material;
        private final int data;
    }
}

