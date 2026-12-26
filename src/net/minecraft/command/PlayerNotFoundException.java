/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandException;

public class PlayerNotFoundException
extends CommandException {
    public PlayerNotFoundException(String a, Object ... a2) {
        super(a, a2);
        PlayerNotFoundException a3;
    }

    public PlayerNotFoundException() {
        a("commands.generic.player.notFound", new Object[0]);
        PlayerNotFoundException a;
    }
}

