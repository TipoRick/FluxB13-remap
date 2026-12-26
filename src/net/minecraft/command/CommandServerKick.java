/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.PlayerNotFoundException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandServerKick
extends CommandBase {
    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length > 0) {
            if (a2[0].length() > 1) {
                CommandServerKick a3;
                EntityPlayerMP a4 = MinecraftServer.N().ap().getPlayerByUsername(a2[0]);
                String a5 = "Kicked by an operator.";
                boolean a6 = false;
                if (a4 == null) {
                    throw new PlayerNotFoundException();
                }
                if (a2.length >= 2) {
                    a5 = CommandServerKick.getChatComponentFromNthArg(a, a2, 1).getFormattedText();
                    a6 = true;
                }
                a4.playerNetServerHandler.handleSlashCommand(a5);
                if (a6) {
                    Object[] objectArray = new Object[2];
                    objectArray[0] = a4.getName();
                    objectArray[1] = a5;
                    CommandServerKick.notifyOperators(a, (ICommand)a3, "commands.kick.success.reason", objectArray);
                    return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = a4.getName();
                CommandServerKick.notifyOperators(a, (ICommand)a3, "commands.kick.success", objectArray);
                return;
            }
        }
        throw new WrongUsageException("commands.kick.usage", new Object[0]);
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    public CommandServerKick() {
        CommandServerKick a;
    }

    @Override
    public String getCommandName() {
        return "kick";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.kick.usage";
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length >= 1) {
            return CommandServerKick.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().K());
        }
        return null;
    }
}

