/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command;

import net.minecraft.command.CommandException;

public class EntityNotFoundException
extends CommandException {
    public EntityNotFoundException(String a, Object ... a2) {
        super(a, a2);
        EntityNotFoundException a3;
    }

    public EntityNotFoundException() {
        a("commands.generic.entity.notFound", new Object[0]);
        EntityNotFoundException a;
    }
}

