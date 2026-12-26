/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandException;

public class SyntaxErrorException
extends CommandException {
    public SyntaxErrorException() {
        a("commands.generic.snytax", new Object[0]);
        SyntaxErrorException a;
    }

    public SyntaxErrorException(String a, Object ... a2) {
        super(a, a2);
        SyntaxErrorException a3;
    }
}

