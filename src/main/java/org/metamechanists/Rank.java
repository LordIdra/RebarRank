package org.metamechanists;

import io.github.pylonmc.rebar.config.adapter.ConfigAdapter;
import io.github.pylonmc.rebar.item.builder.ItemStackBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;
import xyz.xenondevs.invui.Click;
import xyz.xenondevs.invui.item.AbstractItem;
import xyz.xenondevs.invui.item.Item;
import xyz.xenondevs.invui.item.ItemProvider;

import java.util.List;

public record Rank(
        String key,
        ItemStack icon,
        List<ItemStack> items,
        List<String> requirements,
        List<String> rewards
) {

    public static final List<Rank> ranks = RebarRank.config.getOrThrow("ranks", ConfigAdapter.LIST.from(new RankConfigAdapter()));

    public @NonNull Item getDoneButton() {
        return Item.simple(ItemStackBuilder.gui(Material.LIME_STAINED_GLASS_PANE, "rank-done")
                .name(Component.translatable("rebarrank.ranks." + key + ".name"))
                .lore(Component.translatable("rebarrank.ranks." + key + ".lore"))
                .lore("")
                .lore(Component.translatable("rebarrank.click-to-see-requirements"))
        );
    }

    public @NonNull Item getAvailableButton(Player player, Rank rank) {
        return new AbstractItem() {
            @Override
            public @NonNull ItemProvider getItemProvider(@NonNull Player viewer) {
                return ItemStackBuilder.gui(icon.clone(), "rank-" + key)
                        .name(Component.translatable("rebarrank.ranks." + key + ".name"))
                        .lore(Component.translatable("rebarrank.ranks." + key + ".lore"))
                        .lore("")
                        .lore(Component.translatable("rebarrank.click-to-see-requirements"));
            }

            @Override
            public void handleClick(@NonNull ClickType clickType, @NonNull Player clickingPlayer, @NonNull Click click) {
                RankPages.openRankItems(rank, clickingPlayer);

            }
        };
    }

    public boolean playerHas(@NotNull Player player) {
        return rewards.stream().allMatch(player::hasPermission);
    }

    public @NonNull Item getButton(@NonNull Player player) {
        return playerHas(player)
                ? getDoneButton()
                : getAvailableButton(player, this);
    }
}
