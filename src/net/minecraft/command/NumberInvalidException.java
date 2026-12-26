/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandException;

public class NumberInvalidException
extends CommandException {
    public NumberInvalidException(String a, Object ... a2) {
        super(a, a2);
        NumberInvalidException a3;
    }

    public NumberInvalidException() {
        a("commands.generic.num.invalid", new Object[0]);
        NumberInvalidException a;
    }
}

