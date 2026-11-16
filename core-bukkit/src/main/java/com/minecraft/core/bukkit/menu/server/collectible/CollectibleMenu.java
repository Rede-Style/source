package com.minecraft.core.bukkit.menu.server.collectible;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.api.collectible.Collectible;
import com.minecraft.core.api.collectible.CollectibleCategory;
import com.minecraft.core.api.item.Item;
import com.minecraft.core.api.joinmessage.JoinMessage;
import com.minecraft.core.bukkit.api.menu.Menu;
import com.minecraft.core.bukkit.api.menu.sound.MenuSound;
import com.minecraft.core.bukkit.menu.account.AccountMenu;
import com.minecraft.core.bukkit.menu.account.joinmessage.JoinMessageMenu;
import com.minecraft.core.bukkit.menu.account.max.MaxResourcesMenu;
import com.minecraft.core.bukkit.menu.server.collectible.head.HeadCategory;
import com.minecraft.core.bukkit.menu.server.collectible.head.HeadCategoryMenu;
import com.minecraft.core.bukkit.menu.server.collectible.head.HeadGrouping;
import com.minecraft.core.controller.list.CollectibleController;
import com.minecraft.core.util.Util;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;

import java.util.List;

public class CollectibleMenu extends Menu {

    /**
     * Layout fixo no padrão da referência: 4 itens, 1 centralizado e 4 abaixo,
     * deixando a primeira e a última linha livres.
     */
    private static final int[] SLOTS = {10, 12, 14, 16, 22, 28, 30, 32, 34};

    private final Account account;
    private final CollectibleController controller = Core.getCollectibleController();

    public CollectibleMenu(Player player) {
        super(player, "Cosméticos", 5);

        this.account = Core.getAccountController().of(player.getUniqueId());
    }

    @Override
    public void handle() {
        clear();

        addItem(SLOTS[0], createHeadsItem());

        addCategoryItem(SLOTS[1], Material.GOLD_HELMET, "Chapéus", CollectibleCategory.HAT,
                "§7Coloque chapéus na sua",
                "§7cabeça!");

        addCategoryItem(SLOTS[2], Material.EYE_OF_ENDER, "Partículas", CollectibleCategory.PARTICLE,
                "§7Use partículas e esbanje",
                "§7charme nos lobbys!");

        addCategoryItem(SLOTS[3], Material.GOLD_CHESTPLATE, "Capas", CollectibleCategory.CAPES,
                "§7Utilize capas que são",
                "§7efeitos com partículas!");

        addItem(SLOTS[4], createTitlesItem());

        addCategoryItem(SLOTS[5], Material.CHEST, "Artefatos", CollectibleCategory.ARTIFACT,
                "§7Itens divertidos para",
                "§7usar nos lobbies.");

        addCategoryItem(SLOTS[6], Material.SKULL_ITEM, "Emoções", CollectibleCategory.EMOTION,
                "§7Reações animadas",
                "§7acima da sua cabeça.");

        addCategoryItem(SLOTS[7], Material.BANNER, "Bandeiras", CollectibleCategory.BANNER,
                "§7Mostre suas bandeiras",
                "§7favoritas no lobby.");

        addItem(SLOTS[8], createJoinMessageItem());

        display();
    }

    private Item createHeadsItem() {
        int unlocked = account.getCollectibles(CollectibleCategory.HAT).size();
        int total = controller.list(CollectibleCategory.HAT).size();

        return Item.of(Material.SKULL_ITEM, 3, "§aCabeças",
                        "§7Chapéus, animais, comidas",
                        "§7e blocos em um só lugar.",
                        "",
                        "§7Desbloqueados: " + (unlocked >= total && total > 0 ? "§a" : "§c") + unlocked + "/" + total
                                + " §8(" + Util.percentage(unlocked, Math.max(1, total)) + "%)",
                        "",
                        "§eClique para ver mais!")
                .skullByBase64(HeadGrouping.icon(HeadCategory.CABECAS))
                .flags(ItemFlag.values())
                .click(event -> {
                    sound(MenuSound.PAGINATED);
                    new HeadCategoryMenu(getPlayer(), this).handle();
                });
    }

    private Item createTitlesItem() {
        /* Títulos têm menu próprio, separado por categorias */
        List<com.minecraft.core.api.collectible.type.title.TitleCollectible> titles = new java.util.ArrayList<>();

        for (com.minecraft.core.api.collectible.type.title.TitleCategory group : com.minecraft.core.api.collectible.type.title.TitleCategory.values())
            titles.addAll(com.minecraft.core.api.collectible.type.title.TitleList.list(group));

        long unlocked = titles.stream().filter(title -> title.canUse(account)).count();

        return Item.of(Material.NAME_TAG, "§aTítulos",
                        "§7Títulos são mensagens",
                        "§7acima da sua cabeça.",
                        "",
                        "§7Liberados: " + (unlocked >= titles.size() && !titles.isEmpty() ? "§a" : "§c") + unlocked + "/" + titles.size(),
                        "",
                        "§eClique para ver mais!")
                .flags(ItemFlag.values())
                .click(event -> {
                    sound(MenuSound.PAGINATED);
                    new com.minecraft.core.bukkit.menu.server.collectible.title.TitleCategoryMenu(getPlayer(), this).handle();
                });
    }

    private Item createJoinMessageItem() {
        boolean prime = AccountMenu.isDunkPlus(account);
        JoinMessage current = account.getSelectedJoinMessageEnum();

        return Item.of(Material.BOOK, "§aMensagens de entrada",
                        "§7Anuncie sua entrada no lobby",
                        "§7com estilos exclusivos.",
                        "",
                        "§7Disponíveis: §f" + account.getAvailableJoinMessages().size(),
                        "§7Atual: §f" + (current != null ? current.getName() : "Nenhuma"),
                        "",
                        prime ? "§eClique para ver mais!" : "§cExclusivo Prime+.")
                .click(event -> {
                    if (!prime) {
                        sound(MenuSound.ERROR);
                        account.send(MaxResourcesMenu.EXCLUSIVE_MESSAGE);
                        return;
                    }

                    sound(MenuSound.PAGINATED);
                    new JoinMessageMenu(getPlayer(), this).handle();
                });
    }

    private void addCategoryItem(int slot, Material material, String name, CollectibleCategory category, String... description) {
        int unlocked = account.getCollectibles(category).size();
        int total = controller.list(category).size();

        String[] lore = new String[description.length + 4];

        System.arraycopy(description, 0, lore, 0, description.length);

        lore[description.length] = "";
        lore[description.length + 1] = "§7Desbloqueados: " + (unlocked >= total && total > 0 ? "§a" : "§c") + unlocked + "/" + total
                + " §8(" + Util.percentage(unlocked, Math.max(1, total)) + "%)";
        lore[description.length + 2] = "";
        lore[description.length + 3] = "§eClique para ver mais!";

        Item item = Item.of(material, "§a" + name, lore).flags(ItemFlag.values());

        /* Emoções usam cabeças animadas por URL, então o ícone vem de uma emoção real */
        if (category == CollectibleCategory.EMOTION) {
            List<Collectible> emotions = controller.list(CollectibleCategory.EMOTION);

            if (!emotions.isEmpty() && emotions.get(0).getHeadValue() != null)
                item.skullByUrl(emotions.get(0).getHeadValue());
        }

        addItem(slot, item.click(event -> {
            sound(MenuSound.PAGINATED);
            new CollectibleSelectorMenu(getPlayer(), category, this).handle();
        }));
    }
}
