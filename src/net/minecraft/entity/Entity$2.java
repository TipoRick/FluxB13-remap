/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.concurrent.Callable;
import net.minecraft.command.server.CommandBlockLogic;

public class Entity$2
implements Callable {
    public final CommandBlockLogic commandBlockLogic;

    public Entity$2(CommandBlockLogic a) {
        Entity$2 a2;
        a2.commandBlockLogic = a;
    }

    public String call() throws Exception {
        Entity$2 a;
        return a.commandBlockLogic.getCommand();
    }
}

