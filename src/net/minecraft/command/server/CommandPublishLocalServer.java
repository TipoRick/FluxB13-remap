/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldSettings$GameType;

public class CommandPublishLocalServer
extends CommandBase {
    public CommandPublishLocalServer() {
        CommandPublishLocalServer a;
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.publish.usage";
    }

    @Override
    public String getCommandName() {
        return "publish";
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        CommandPublishLocalServer a3;
        String a4 = MinecraftServer.N().a(WorldSettings$GameType.NOT_SET, false);
        if (a4 != null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a4;
            CommandPublishLocalServer.notifyOperators(a, (ICommand)a3, "commands.publish.started", objectArray);
            return;
        }
        CommandPublishLocalServer.notifyOperators(a, (ICommand)a3, "commands.publish.failed", new Object[0]);
    }
}

