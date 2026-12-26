/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.SyntaxErrorException;
import net.minecraft.command.WrongUsageException;
import net.minecraft.command.server.CommandBanIp;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;

public class CommandPardonIp
extends CommandBase {
    public CommandPardonIp() {
        CommandPardonIp a;
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    @Override
    public String getCommandName() {
        return "pardon-ip";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (a2.length == 1) {
            if (a2[0].length() > 1) {
                if (CommandBanIp.field_147211_a.matcher(a2[0]).matches()) {
                    CommandPardonIp a3;
                    MinecraftServer.N().ap().getBannedIPs().removeEntry(a2[0]);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a2[0];
                    CommandPardonIp.notifyOperators(a, (ICommand)a3, "commands.unbanip.success", objectArray);
                    return;
                }
                throw new SyntaxErrorException("commands.unbanip.invalid", new Object[0]);
            }
        }
        throw new WrongUsageException("commands.unbanip.usage", new Object[0]);
    }

    @Override
    public boolean canCommandSenderUseCommand(ICommandSender a) {
        CommandPardonIp a2;
        if (MinecraftServer.N().ap().getBannedIPs().isLanServer() && super.canCommandSenderUseCommand(a)) {
            return true;
        }
        return false;
    }

    @Override
    public List addTabCompletionOptions(ICommandSender a, String[] a2, BlockPos a3) {
        if (a2.length == 1) {
            return CommandPardonIp.getListOfStringsMatchingLastWord(a2, MinecraftServer.N().ap().getBannedIPs().getKeys());
        }
        return null;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.unbanip.usage";
    }
}

