package com.minecraft.core.bukkit.menu.server.collectible.head;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.api.collectible.Collectible;
import com.minecraft.core.api.collectible.CollectibleCategory;
import com.minecraft.core.api.collectible.type.hat.HatCollectible;
import com.minecraft.core.api.collectible.type.hat.HatList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Agrupa os chapéus existentes ({@link CollectibleCategory#HAT}) nas categorias do menu.
 * <p>
 * Nada é criado ou salvo aqui: é só uma leitura filtrada do controller de colecionáveis,
 * garantindo que cada chapéu apareça em exatamente uma das quatro listas.
 */
public final class HeadGrouping {

    /**
     * Ordem de prioridade na hora de classificar um nome.
     * <p>
     * Blocos e comidas vêm antes de animais para casos como "Esfera do Dragão", que também
     * casaria com a palavra-chave "dragão".
     */
    private static final HeadCategory[] PRIORITY = {
            HeadCategory.BLOCOS,
            HeadCategory.COMIDAS,
            HeadCategory.ANIMAIS
    };

    private HeadGrouping() {
    }

    public static List<HatCollectible> of(HeadCategory category) {
        List<HatCollectible> result = new ArrayList<>();

        if (category == null) return result;

        for (Collectible collectible : Core.getCollectibleController().list(CollectibleCategory.HAT)) {
            if (!(collectible instanceof HatCollectible)) continue;
            if (categoryOf(collectible.getName()) != category) continue;

            result.add((HatCollectible) collectible);
        }

        result.sort(Comparator.comparingInt(hat -> hat.getRarity().ordinal()));

        return result;
    }

    public static int total(HeadCategory category) {
        return of(category).size();
    }

    /**
     * Quantos chapéus desta categoria o jogador já desbloqueou.
     */
    public static int countUnlocked(Account account, HeadCategory category) {
        if (account == null) return 0;

        Set<String> unlocked = new HashSet<>();

        for (Collectible collectible : account.getCollectibles(CollectibleCategory.HAT))
            unlocked.add(HeadCategory.normalize(collectible.getName()));

        int count = 0;

        for (HatCollectible hat : of(category))
            if (unlocked.contains(HeadCategory.normalize(hat.getName())))
                count++;

        return count;
    }

    public static HeadCategory categoryOf(String hatName) {
        for (HeadCategory category : PRIORITY)
            if (category.matchesName(hatName))
                return category;

        return HeadCategory.CABECAS;
    }

    /**
     * Textura base64 de uma cabeça real do chapéu escolhido como ícone da categoria.
     */
    public static String icon(HeadCategory category) {
        if (category == null) return HatList.SOLDADO_MEDIEVAL.getCosmetic().getValue();

        switch (category) {
            case ANIMAIS:
                return HatList.DOG.getCosmetic().getValue();
            case COMIDAS:
                return HatList.BISCOITO.getCosmetic().getValue();
            case BLOCOS:
                return HatList.POKEBOLA.getCosmetic().getValue();
            case CABECAS:
            default:
                return HatList.SOLDADO_MEDIEVAL.getCosmetic().getValue();
        }
    }
}
