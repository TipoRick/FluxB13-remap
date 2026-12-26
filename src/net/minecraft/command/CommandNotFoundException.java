/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandException;

public class CommandNotFoundException
extends CommandException {
    public CommandNotFoundException(String a, Object ... a2) {
        super(a, a2);
        CommandNotFoundException a3;
    }

    public CommandNotFoundException() {
        a("commands.generic.notFound", new Object[0]);
        CommandNotFoundException a;
    }
}

