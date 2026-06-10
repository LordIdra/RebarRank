package org.metamechanists;

import io.github.pylonmc.rebar.addon.RebarAddon;
import io.github.pylonmc.rebar.config.Config;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.Getter;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.UserManager;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;
import java.util.Set;

public class RebarRank extends JavaPlugin implements RebarAddon {

    public static RebarRank instance;
    public static Config config;

    @Override
    public void onEnable() {
        instance = this;

        registerWithRebar();

        saveDefaultConfig();

        config = new Config(instance, "config.yml");

        new RankCheckTask().runTaskTimer(this, RankCheckTask.INTERVAL, RankCheckTask.INTERVAL);

        getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
            commands.registrar().register(RebarRankCommand.ROOT);
        });
    }

    @Override
    public @NotNull JavaPlugin getJavaPlugin() {
        return instance;
    }

    @Override
    public @NotNull Set<@NotNull Locale> getLanguages() {
        return Set.of(Locale.ENGLISH);
    }

    @Override
    public @NotNull Material getMaterial() {
        return Material.PINK_TERRACOTTA;
    }
}
