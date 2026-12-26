/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.WorldServer;

public class CommandSaveOn
extends CommandBase {
    public CommandSaveOn() {
        CommandSaveOn a;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        int a3;
        MinecraftServer a4 = MinecraftServer.N();
        boolean a5 = false;
        int n = a3 = 0;
        while (n < a4.d.length) {
            if (a4.d[a3] != null) {
                WorldServer a6 = a4.d[a3];
                if (a6.allPlayersSleeping) {
                    a6.allPlayersSleeping = false;
                    a5 = true;
                }
            }
            n = ++a3;
        }
        if (a5) {
            CommandSaveOn a7;
            CommandSaveOn.notifyOperators(a, (ICommand)a7, "commands.save.enabled", new Object[0]);
            return;
        }
        throw new CommandException("commands.save-on.alreadyOn", new Object[0]);
    }

    @Override
    public String getCommandName() {
        return "save-on";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return "commands.save-on.usage";
    }
}

