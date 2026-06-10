package org.metamechanists;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.tree.LiteralCommandNode;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;


public final class RebarRankCommand {

    private RebarRankCommand() {}

    public static final LiteralCommandNode<CommandSourceStack> ROOT = Commands.literal("rank")
            .executes(ctx -> {
                CommandSender sender = ctx.getSource().getSender();
                if (!(sender instanceof Player player)) {
                    sender.sendRichMessage("<red>You must be a player to use this command");
                    return Command.SINGLE_SUCCESS;
                }
                RankPages.openRanks(player);
                return Command.SINGLE_SUCCESS;
            })
            .build();
}