package org.metamechanists;

import io.github.pylonmc.rebar.guide.button.ItemButton;
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder;
import io.github.pylonmc.rebar.util.gui.GuiItems;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import xyz.xenondevs.invui.gui.Gui;
import xyz.xenondevs.invui.gui.Markers;
import xyz.xenondevs.invui.gui.PagedGui;
import xyz.xenondevs.invui.window.Window;


public class RankPages {

    public static void openRankItems(@NotNull Rank rank, @NonNull Player player) {
        Gui gui = PagedGui.itemsBuilder()
                .setStructure("I < x x x x x x >")
                .addIngredient('<', GuiItems.pagePrevious())
                .addIngredient('>', GuiItems.pagePrevious())
                .addIngredient('I', ItemStackBuilder.gui(Material.PAPER, new NamespacedKey(RebarRank.instance, "rank-info"))
                        .name(Component.translatable("rebarrank.rank-items-info"))
                )
                .addIngredient('x', Markers.CONTENT_LIST_SLOT_HORIZONTAL)
                .setContent(rank.items().stream().map(ItemButton::new).toList())
                .build();

        Window.builder()
                .setUpperGui(gui)
                .setTitle(Component.translatable("rebarrank.rank-items-title"))
                .open(player);
    }

    public static void openRanks(@NonNull Player player) {
        Gui gui = PagedGui.itemsBuilder()
                .setStructure("< x x x x x x x >")
                .addIngredient('<',GuiItems.pagePrevious())
                .addIngredient('>', GuiItems.pageNext())
                .addIngredient('x', Markers.CONTENT_LIST_SLOT_HORIZONTAL)
                .setContent(Rank.ranks.stream().map(rank -> rank.getButton(player)).toList())
                .build();

        Window.builder()
                .setUpperGui(gui)
                .setTitle(Component.translatable("rebarrank.ranks-page"))
                .open(player);
    }
}
