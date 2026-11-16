package com.minecraft.core.api.collectible.type.title;

import com.minecraft.core.Core;
import com.minecraft.core.account.Account;
import com.minecraft.core.member.context.stats.ArcadeStats;
import com.minecraft.core.member.list.bedwars.BedMember;
import com.minecraft.core.member.list.duels.DuelMember;
import com.minecraft.core.member.list.skywars.SkyMember;
import lombok.Getter;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.function.ToLongFunction;

/**
 * Estatísticas que os títulos mostram ("Vitórias no Bed Wars: 1.234").
 * Os valores são lidos fora da thread principal pelo TitleOperator e guardados em cache.
 */
@Getter
public enum TitleStat {

    /* Bed Wars */
    BEDWARS_WINS(TitleCategory.BEDWARS, "Vitórias no Bed Wars", account -> bedwars(account).getTotalWins()),
    BEDWARS_FINAL_KILLS(TitleCategory.BEDWARS, "Kills Finais no Bed Wars", account -> bedwars(account).getTotalFinalKills()),
    BEDWARS_KILLS(TitleCategory.BEDWARS, "Kills no Bed Wars", account -> bedwars(account).getTotalKills()),
    BEDWARS_BEDS(TitleCategory.BEDWARS, "Camas Destruídas", account -> bedwars(account).getTotalBedDestruction()),
    BEDWARS_WINSTREAK(TitleCategory.BEDWARS, "Winstreak no Bed Wars", account -> bedwars(account).getTotalWinstreak()),
    BEDWARS_HIGH_WINSTREAK(TitleCategory.BEDWARS, "Maior Winstreak no Bed Wars", account -> bedwars(account).getTotalHighWinstreak()),
    BEDWARS_LEVEL(TitleCategory.BEDWARS, "Nível no Bed Wars", account -> bedwars(account).getLevel()),

    /* Duels */
    DUELS_WINS(TitleCategory.DUELS, "Vitórias no Duels", account -> duelsSum(account, ArcadeStats::getWins)),
    DUELS_KILLS(TitleCategory.DUELS, "Kills no Duels", account -> duelsSum(account, ArcadeStats::getKills)),
    DUELS_DEATHS(TitleCategory.DUELS, "Mortes no Duels", account -> duelsSum(account, ArcadeStats::getDeaths)),
    DUELS_WINSTREAK(TitleCategory.DUELS, "Winstreak no Duels", account -> duelsMax(account, ArcadeStats::getWinStreak)),
    DUELS_HIGH_WINSTREAK(TitleCategory.DUELS, "Maior Winstreak no Duels", account -> duelsMax(account, ArcadeStats::getHighWinStreak)),
    DUELS_MATCHES(TitleCategory.DUELS, "Partidas no Duels", account -> duelsSum(account, ArcadeStats::getMatches)),
    DUELS_LEVEL(TitleCategory.DUELS, "Nível no Duels", account -> duels(account).getLevel()),

    /* SkyWars */
    SKYWARS_WINS(TitleCategory.SKYWARS, "Vitórias no SkyWars", account -> skywars(account).getTotalWins()),
    SKYWARS_KILLS(TitleCategory.SKYWARS, "Kills no SkyWars", account -> skywars(account).getTotalKills()),
    SKYWARS_DEATHS(TitleCategory.SKYWARS, "Mortes no SkyWars", account -> skywars(account).getTotalDeaths()),
    SKYWARS_WINSTREAK(TitleCategory.SKYWARS, "Winstreak no SkyWars", account -> skywars(account).getTotalWinstreak()),
    SKYWARS_HIGH_WINSTREAK(TitleCategory.SKYWARS, "Maior Winstreak no SkyWars", account -> skywars(account).getTotalHighWinstreak()),
    SKYWARS_MATCHES(TitleCategory.SKYWARS, "Partidas no SkyWars", account -> skywars(account).getTotalMatches()),
    SKYWARS_LEVEL(TitleCategory.SKYWARS, "Nível no SkyWars", account -> skywars(account).getLevel());

    private final TitleCategory category;
    private final String label;
    private final ToLongFunction<Account> loader;

    /* Valor em milissegundos, exibido em segundos ("12,4s") */
    private final boolean time;

    TitleStat(TitleCategory category, String label, ToLongFunction<Account> loader) {
        this(category, label, loader, false);
    }

    TitleStat(TitleCategory category, String label, ToLongFunction<Account> loader, boolean time) {
        this.category = category;
        this.label = label;
        this.loader = loader;
        this.time = time;
    }

    /**
     * Lê o valor do jogador (consulta o banco; chamar fora da thread principal). Sem dados = 0.
     */
    public long load(Account account) {
        try {
            return loader.applyAsLong(account);
        } catch (Exception e) {
            return 0L;
        }
    }

    public String format(long value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(new Locale("pt", "BR"));

        if (time)
            return value <= 0 ? "--" : new DecimalFormat("0.0", symbols).format(value / 1000D) + "s";

        return new DecimalFormat("#,##0", symbols).format(value);
    }

    /* ---------------- Dados ---------------- */

    private static BedMember bedwars(Account account) {
        return Core.getBedWarsData().of(account.getId(), false);
    }

    private static DuelMember duels(Account account) {
        return Core.getDuelsData().of(account.getId(), false);
    }

    private static SkyMember skywars(Account account) {
        return Core.getSkyWarsData().of(account.getId(), false);
    }

    private static long duelsSum(Account account, ToLongFunction<ArcadeStats> getter) {
        return duels(account).getStats().values().stream().mapToLong(getter).sum();
    }

    private static long duelsMax(Account account, ToLongFunction<ArcadeStats> getter) {
        return duels(account).getStats().values().stream().mapToLong(getter).max().orElse(0L);
    }
}
