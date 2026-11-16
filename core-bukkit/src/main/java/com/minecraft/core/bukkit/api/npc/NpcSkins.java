package com.minecraft.core.bukkit.api.npc;

import com.mojang.authlib.properties.Property;

import java.util.Locale;

/**
 * Skins padrão dos NPCs da rede.
 */
public final class NpcSkins {

    public static final Property PX7THEGOAT = new Property("textures",
            "ewogICJ0aW1lc3RhbXAiIDogMTc5NDY3MzU1NzYxMSwKICAicHJvZmlsZUlkIiA6ICJjNjY3ODE5OGQ2ZGI0NzI0YjNhNmE3M2IxZmQ4OGY1MCIsCiAgInByb2ZpbGVOYW1lIiA6ICJQeDdUaGVHb2F0IiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzVmNjQ3MTNjYTQxMGNmN2YwNDE0ODZlY2I3MWUyMWVkNmJhNjgzMjAyZGJjM2FjNzQxYTY5MzZjNDMxYzRiNTQiLAogICAgICAibWV0YWRhdGEiIDogewogICAgICAgICJtb2RlbCIgOiAic2xpbSIKICAgICAgfQogICAgfSwKICAgICJDQVBFIiA6IHsKICAgICAgInVybCIgOiAiaHR0cDovL3RleHR1cmVzLm1pbmVjcmFmdC5uZXQvdGV4dHVyZS8yYzU3OTk2OGM2NGMxNzE5NzQwZmQ4YzJhNDUxNDYxODc5YjIzODAwMjU3NGZjZTQ4ZjdkMWE3YzM2YTFjN2Q0IgogICAgfQogIH0KfQ==",
            "miCJwHxT98OCN0NP5MKsv4PbbO/ZhHAEs7h0K1d4u4qXHuT5S4a1/xIwR8yD7vRxVLnNo8WblwLKrVKATNWjnAmBHrLe9O486nZPpPiNsUnvaazsWpmjbmzpacYQoIsUBHDU4ZilfTW8dz08oMjtpQUd49xjSHtDIiUxKAaja1x3vU4HQYdQmZreell1PFca5+kw5UpMYg6pME1jZHutHcG4RiiDP6cjZ/emrFn8OidFOBuayH0LQBi68fKZp0k4RH8FQbgBhwIGCRV29U6unc4rCYbOXyeTIh0tXbvMxxj1yLs27HHOtKYnVGOTrzEw7/Tza4LIcwzWtuu6RGAZAw//Bb7JKYYaUl15GMRrpvE1ECO8WV3ltPOJcd959B4ifhxILkTimuKq8a0fSgx1V/F/jSYrZCL7/arKmSl2o+vcrAhD2g5/xffYlNd82Iogx8Rgho+GhYRD8p6p/FiXDiXt7f+tPqE7wpXR8vni+9xAxROgHNC1Ead+yy1NNFDMbJUcMIYbb+dmgSEuqA6vhTK0PYvSfNKwcVfzaIPKKr5mlmHwPNsna07hNf5gESJK3ds0nFaQe8YVU5TUmZCP7f4hkvG8PFVjiOjHIjOBwns52vzJLymXJq3ILl23cUSl9VU1keG4t1QLb/lhgQkVMxG0YbmB5ECFqMqsqTvfJa0=");

    public static final Property FROSTSIDE0 = new Property("textures",
            "ewogICJ0aW1lc3RhbXAiIDogMTc5NDY3MzU1Nzc1NywKICAicHJvZmlsZUlkIiA6ICIxYTYzNGJmOWQyNTY0NWU2OWFhYmVhNzJlNzNhOTljMiIsCiAgInByb2ZpbGVOYW1lIiA6ICJGcm9zdFNpZGUwIiwKICAic2lnbmF0dXJlUmVxdWlyZWQiIDogdHJ1ZSwKICAidGV4dHVyZXMiIDogewogICAgIlNLSU4iIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzdlNzhiMmZhNDAzYWZlZGMwOTc2YzU2ZGMwYTdhZmJmODNmYTViYjA2NDY5ZmQwZTE4ZjAwODFkZTkyZDEwOTYiCiAgICB9LAogICAgIkNBUEUiIDogewogICAgICAidXJsIiA6ICJodHRwOi8vdGV4dHVyZXMubWluZWNyYWZ0Lm5ldC90ZXh0dXJlLzFkZTIxNDE5MDA5ZGI0ODM5MDBkYTYyOThhMWU2Y2JmOWYxYmMxNTIzYTBkY2RjMTYyNjNmYWIxNTA2OTNlZGQiCiAgICB9CiAgfQp9",
            "k7c4iOVQcxOJgxxrKOKYbFNnmL/qLMX9l+ytFxDbWYU+iNT+4sxvBqkoOfHwD/jyqDaniz3faLNrFDZDyXqv81UceUnPI3jZfjS9UsFwxq7Q5aYBsbaleRMBwzObFb/HZozKKeS/A2xRr1lVmPFflleJGtpjJn99vIJkLM7222iZcLIgDYqcaXNjaH/CoZQ2mYH62VaOqRftG43Bz96i5CVAz0WLVvlOB79BYmrO0a6GOn5cICQ0Am0J/Wj+n/06Z4BZBCOq8qI8MMn/kr0cMivmrAVR7g92V2+5P8zMDaiPqpg9kAI+4HQjXEER/eWzhgIE3zYo8QIH2S7E2BifleYbQQRld22lNeY9cWWOK31Nv9U+M95UnnK7yJwzU0V5i0e7TjOTSwxX39H6WeK2C12E/PWXwC2K1QNELy3TEOW20rmlY7n7gQ6NSlCmQ4YYRwR5169MoGyn8Q53e04UHyHqVuhCIOfL9Cm3r2CVIe9rvNEuvZ1CVPt5ajZjocQ3EBvhY4UvH3Gn34OkavXvh/h87vt3Eu9FG/NaWCAC+L7HeP6h0DsHPAgTnMrpwn7Y52o9L5efW+obsPjJZnHXVwwHdKrlD6caCtMhio7E2+eVSEaqomt/9sKe1Jo8uZIBNrZkPUaUJG7dShT7HqyhYjb8hDZJAnlR67HzQ6knz6o=");

    public static final Property MUCASZ = new Property("textures",
            "ewogICJ0aW1lc3RhbXAiIDogMTc5NDY3MzU1Nzg5NCwKICAicHJvZmlsZUlkIiA6ICJjMTE4MDgxYzc3OGI0YmM5YTJkZWI2ZWJlOTgwOWVkNSIsCiAgInByb2ZpbGVOYW1lIiA6ICJtdWNhc3oiLAogICJzaWduYXR1cmVSZXF1aXJlZCIgOiB0cnVlLAogICJ0ZXh0dXJlcyIgOiB7CiAgICAiU0tJTiIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzAyZjMxY2YxY2I1OGU3MzBkZDg3ZmI5OTBjNDRkNWVmYTQ5MzExNWRiMzU0NWQxMDhiY2M2YzlmZDY5MDQ5NiIKICAgIH0sCiAgICAiQ0FQRSIgOiB7CiAgICAgICJ1cmwiIDogImh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMmM1Nzk5NjhjNjRjMTcxOTc0MGZkOGMyYTQ1MTQ2MTg3OWIyMzgwMDI1NzRmY2U0OGY3ZDFhN2MzNmExYzdkNCIKICAgIH0KICB9Cn0=",
            "gIlhGE2immKXlU8TxeKtdr22r55nhDbjtzBGGTCpQriQ7Wk8UaX2ZfpUOuFMzOzxy1LTHN07xoDGmXUiZi4oWR8ot+sxBbIpyxtdy3PsUVWHKWtc2VywiHWVDZ8eoUTwD9/KTUuYMEw1xfltLgj4ApbdZe/2O5jUO5uoHoyyIEFb/R935/hY9Yr70GJFGFeIjQpKXxCWQ8e/t3nBhkpezYMGzkOx1dhU4GvC4zo9Qrha0jbiWFOpnCoIbhbn4agMOjbXCk6DYn0CTrL9541zLRLhWhsDcExwlcj8VdyTEABIBYn2+IQ5BoTFnRrFDQDqU0wviY4ZITp/bTIMsVJQcU55u7fpixcd32B8VsR2yOfzP+NSO7vARS5hrYhmI+aEwmVCfohxn8S+mKSSGfu9nD/1Hh4r2vKVyMkfb8zpjU6pwG+OlA96f9qmslhPy4FRD1ZqCbSFCG/zazgbiOkbzkGg/QO/FNPJcT99SYx/fahXo/oEsHcadM2KrXyLrf297Nm9QPIzAIlkZGOhBtNeEA3eSVKuvcZtypNAhhwvrN6Vuaqu0RSorUik5VR8A8KZ2cdrlqrXZINu+xn0sc4PSY5skQjbuUKlymG9kU1l5q6Ivu9FRMiDSeOq+iGyXiNI1pnMYHOt4AKYx9K3t3RLTgWJCeHNAby36WtxuY0lYOM=");

    /**
     * Compatibilidade: skin base usada quando nenhum modo é informado.
     */
    public static final Property STYLE = PX7THEGOAT;

    private static final Property[] POOL = {PX7THEGOAT, FROSTSIDE0, MUCASZ};

    /**
     * Skin estável por modo: cada modo sempre recebe a mesma skin da lista,
     * distribuindo as três entre os NPCs da rede.
     */
    public static Property forMode(String mode) {
        if (mode == null || mode.isEmpty()) return STYLE;

        switch (mode.toLowerCase(Locale.ROOT)) {
            case "bedwars":
            case "hub_bedwars":
                return FROSTSIDE0;
            case "duels":
            case "hub_duels":
                return PX7THEGOAT;
            case "skywars":
            case "hub_skywars":
                return MUCASZ;
            default:
                break;
        }

        return POOL[Math.floorMod(mode.toLowerCase(Locale.ROOT).hashCode(), POOL.length)];
    }

    private NpcSkins() {
    }
}
