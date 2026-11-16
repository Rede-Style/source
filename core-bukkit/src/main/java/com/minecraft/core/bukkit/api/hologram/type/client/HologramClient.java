package com.minecraft.core.bukkit.api.hologram.type.client;

import com.minecraft.core.bukkit.api.hologram.Hologram;
import com.minecraft.core.bukkit.api.hologram.row.HologramRow;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.List;
import java.util.stream.Collectors;

@Getter
public class HologramClient extends Hologram {

    /* Espaçamento padrão entre as linhas */
    private static final double DEFAULT_SPACING = 0.25D, SPACIOUS_SPACING = 0.30D;

    private final Player receiver;

    /* Quando true a última linha fica na localização do holograma e o texto cresce para cima. */
    private boolean bottomAnchored;

    private double spacing = DEFAULT_SPACING;

    public HologramClient(Player receiver, String tag, Location location) {
        super(tag, location);

        this.receiver = receiver;
    }

    public HologramClient(Player receiver, String tag, Location location, long expiresAt) {
        super(tag, location, expiresAt);

        this.receiver = receiver;
    }

    public synchronized void setTextRows(List<HologramRow> lines) {
        setText(lines.stream().map(HologramRow::getText).collect(Collectors.toList()));
    }

    public synchronized void setSpaciousText(List<String> lines) {
        layout(lines, isBottomAnchored(), SPACIOUS_SPACING);
    }

    /**
     * Monta o holograma com mais respiro entre as linhas.
     *
     * @param anchorBottom quando {@code true}, a última linha fica exatamente na localização
     *                     do holograma e as demais sobem — assim um ranking definido no chão
     *                     cresce para fora do bloco em vez de afundar nele.
     */
    public synchronized void setSpaciousText(List<String> lines, boolean anchorBottom) {
        layout(lines, anchorBottom, SPACIOUS_SPACING);
    }

    @Override
    public synchronized void setText(List<String> lines) {
        layout(lines, isBottomAnchored(), DEFAULT_SPACING);
    }

    @Override
    public void repositionRows() {
        if (getRows().isEmpty()) return;

        List<String> texts = getRows().stream().map(HologramRow::getText).collect(Collectors.toList());

        layout(texts, isBottomAnchored(), getSpacing());
    }

    @Override
    public void teleport(Location location) {
        setLocation(location);

        repositionRows();
    }

    private synchronized void layout(List<String> lines, boolean anchorBottom, double spacing) {
        Location base = getLocation();

        if (base == null) return;

        this.bottomAnchored = anchorBottom;
        this.spacing = spacing;

        getEntityIds().clear();

        int size = lines.size();

        /* Remove as linhas que sobraram */
        while (getRows().size() > size) {
            HologramRow row = getRows().remove(getRows().size() - 1);

            row.despawn(receiver);
        }

        /* Cria as que faltam; a posição definitiva é aplicada no laço abaixo */
        while (getRows().size() < size)
            getRows().add(new HologramRow(this, base.clone(), ""));

        Location origin = anchorBottom ? anchorAboveFloor(base) : base.clone();
        double top = anchorBottom ? spacing * Math.max(0, size - 1) : 0D;

        boolean viewer = getViewers().contains(receiver);

        for (int i = 0; i < size; i++) {
            HologramRow row = getRows().get(i);

            Location target = origin.clone().add(0D, top - spacing * i, 0D);

            Location current = row.getLocation();

            boolean moved = current == null
                    || current.getWorld() != target.getWorld()
                    || current.distanceSquared(target) > 1.0E-6;

            row.setText(lines.get(i));

            if (moved || !viewer) {
                row.teleport(target);
                row.setLocation(target);

                /* Entidade já enviada ao cliente só muda de lugar sendo recriada */
                if (viewer)
                    row.despawn(receiver);

                row.spawn(receiver);
            } else
                row.update(receiver);
        }

        getViewers().add(receiver);
    }

    /**
     * Quando o ponto do ranking está dentro de um bloco sólido, sobe até a face de cima
     * para o texto não nascer dentro do chão/parede.
     */
    private Location anchorAboveFloor(Location base) {
        Location location = base.clone();

        if (location.getWorld() == null) return location;

        /* O ranking pode ser montado de forma assíncrona: nunca força o carregamento de chunk */
        if (!location.getWorld().isChunkLoaded(location.getBlockX() >> 4, location.getBlockZ() >> 4))
            return location;

        if (location.getBlock().getType().isSolid())
            location.setY(location.getBlockY() + 1D);

        return location;
    }

    @Override
    public void updateRows() {
        getRows().forEach(row -> {
            row.update(receiver);

            if (!isEntityId(row.getId()))
                getEntityIds().add(row.getId());
        });
    }
}
