/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommand;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.MovementInput;

public class CommandStop
extends CommandBase {
    public CommandStop() {
        CommandStop a;
    }

    @Override
    public void processCommand(ICommandSender a, String[] a2) throws CommandException {
        if (MinecraftServer.N().d != null) {
            CommandStop a3;
            CommandStop.notifyOperators(a, (ICommand)a3, MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0012r\u000evOu\u0015g\u0013r"), new Object[0]);
        }
        MinecraftServer.N().run();
    }

    @Override
    public String getCommandName() {
        return "stop";
    }

    @Override
    public String getCommandUsage(ICommandSender a) {
        return MovementInput.method163("e\u000ek\fg\u000fb\u0012(\u0012r\u000evOs\u0012g\u0006c");
    }
}

