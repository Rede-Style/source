package com.minecraft.core.bukkit.menu.server.collectible.head;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.text.Normalizer;
import java.util.List;

import static java.util.Arrays.asList;

/**
 * Categorias do menu de cabeças, no estilo Badlion.
 * <p>
 * Cada categoria é apenas uma visão sobre a categoria {@code HAT} já existente:
 * nenhum chapéu é duplicado ou persistido de novo, apenas agrupado pelo nome.
 */
@Getter
@AllArgsConstructor
public enum HeadCategory {

    CABECAS("Cabeças", "Personagens, heróis e animes.", asList()),

    ANIMAIS("Animais", "Bichinhos para usar na cabeça.", asList(
            "cachorro", "jacaré", "zebra", "peixe", "urso", "macaco", "elefante", "pássaro",
            "leão", "cobra", "tartaruga", "tubarão", "carangueijo", "rottweiller", "bulldog",
            "coruja", "hipopótamo", "abelha", "porco", "javali", "pinto", "galinha", "ovelha",
            "pinguim", "urso polar", "tigre", "rena", "dragão", "dragon", "minhoca", "magikarp",
            "sableye", "charizard", "gamabunta", "pato donald"
    )),

    COMIDAS("Comidas", "Doces e guloseimas na cabeça.", asList(
            "biscoito", "sorvete", "casa de doces"
    )),

    BLOCOS("Blocos", "Objetos e blocos para se destacar.", asList(
            "pokebola", "cubo mágico", "bola de futebol", "bola de basquete", "planeta terra",
            "presente", "televisão", "alto-falante", "câmera", "boneco de neve",
            "esfera do dragão"
    ));

    private final String name;
    private final String description;
    private final List<String> keywords;

    /**
     * Verifica se um chapéu pertence a esta categoria.
     * <p>
     * {@link #CABECAS} funciona como fallback: só recebe o que nenhuma outra categoria reivindica.
     */
    public boolean matchesName(String hatName) {
        if (this == CABECAS)
            return !ANIMAIS.contains(hatName) && !COMIDAS.contains(hatName) && !BLOCOS.contains(hatName);

        return contains(hatName);
    }

    private boolean contains(String hatName) {
        String normalized = normalize(hatName);

        return keywords.stream().anyMatch(keyword -> normalized.contains(normalize(keyword)));
    }

    /**
     * Minúsculas e sem acentos, para comparar "Pássaro" com "passaro".
     */
    public static String normalize(String value) {
        if (value == null) return "";

        String normalized = Normalizer.normalize(value, Normalizer.Form.NFD);

        return normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "").toLowerCase().trim();
    }
}
