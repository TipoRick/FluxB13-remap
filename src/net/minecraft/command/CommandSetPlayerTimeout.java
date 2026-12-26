/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.server.MinecraftServer;

public class CommandSetPlayerTimeout
extends CommandBase {
    @Override
    public int getRequiredPermissionLevel() {
        return 3;
    }

    public CommandSetPlayerTimeout() {
        CommandSetPlayerTimeout a;
    }

    @Override
    public String getCommandName() {
        return "setidletimeout";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandSetPlayerTimeout a3;
        if (a2.length != 1) {
            throw new WrongUsageException("commands.setidletimeout.usage", new Object[0]);
        }
        int a4 = CommandSetPlayerTimeout.parseInt(a2[0], 0);
        MinecraftServer.N().d(a4);
        Object[] objectArray = new Object[1];
        objectArray[0] = a4;
        CommandSetPlayerTimeout.notifyOperators(a, (ICommand)a3, "commands.setidletimeout.success", objectArray);
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.setidletimeout.usage";
    }
}

