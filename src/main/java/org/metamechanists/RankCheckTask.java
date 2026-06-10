package org.metamechanists;

import io.github.pylonmc.rebar.i18n.RebarArgument;
import net.kyori.adventure.text.Component;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.model.user.User;
import net.luckperms.api.model.user.UserManager;
import net.luckperms.api.node.Node;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.scheduler.BukkitRunnable;


public class RankCheckTask extends BukkitRunnable {
    public static final int INTERVAL = 40;

    @Override
    public void run() {
        for (Player player : Bukkit.getServer().getOnlinePlayers()) {
            try {
                int i = 0;
                while (i < Rank.ranks.size() && Rank.ranks.get(i).playerHas(player)) {
                    i++;
                }

                if (i == Rank.ranks.size()) {
                    return; // have all ranks
                }

                Rank rank = Rank.ranks.get(i);

                boolean hasAllItems = true;
                for (ItemStack required : rank.items()) {
                    boolean itemInInventory = false;
                    for (ItemStack stack : player.getInventory()) {
                        if (stack == null) {
                            continue;
                        }
                        if (required.asOne().equals(stack.asOne()) && stack.getAmount() >= required.getAmount()) {
                            itemInInventory = true;
                            break;
                        }
                    }
                    hasAllItems = hasAllItems && itemInInventory;
                }

                if (hasAllItems) {
                    Bukkit.broadcast(Component.translatable("rebarrank.rankup-broadcast").arguments(
                            RebarArgument.of("player", player.displayName()),
                            RebarArgument.of("rank", Component.translatable("rebarrank.ranks." + rank.key() + ".name"))
                    ));

                    UserManager userManager = Bukkit
                            .getServicesManager()
                            .getRegistration(LuckPerms.class)
                            .getProvider()
                            .getUserManager();

                    for (String reward : rank.rewards()) {
                        User user = userManager.getUser(player.getUniqueId());
                        user.data().add(Node.builder(reward).value(true).build());
                        userManager.saveUser(user);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}