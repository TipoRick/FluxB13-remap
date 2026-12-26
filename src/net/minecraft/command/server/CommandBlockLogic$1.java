/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.concurrent.Callable;
import net.minecraft.command.server.CommandBlockLogic;

public class CommandBlockLogic$1
implements Callable {
    public final CommandBlockLogic field_180325_a;

    public String call() throws Exception {
        CommandBlockLogic$1 a;
        return a.field_180325_a.getName();
    }

    public CommandBlockLogic$1(CommandBlockLogic a) {
        CommandBlockLogic$1 a2;
        a2.field_180325_a = a;
    }
}

