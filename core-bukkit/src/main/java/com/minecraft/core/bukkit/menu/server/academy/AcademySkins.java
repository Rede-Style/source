package com.minecraft.core.bukkit.menu.server.academy;

import com.minecraft.core.bukkit.api.npc.NpcSkins;
import com.mojang.authlib.properties.Property;

/**
 * Skins padrão dos NPCs da Academy (lobby e servidor de treinos).
 * Todos usam a mesma skin da rede.
 */
public final class AcademySkins {

    public static final Property ARENA = NpcSkins.STYLE;
    public static final Property LAVA = NpcSkins.STYLE;
    public static final Property FPS = NpcSkins.STYLE;
    public static final Property DAMAGE = NpcSkins.STYLE;
    public static final Property EDITOR = NpcSkins.STYLE;
    public static final Property FLAME = NpcSkins.STYLE;

    private AcademySkins() {
    }
}
