/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.command.server;

import java.util.concurrent.Callable;
import net.minecraft.entity.Entity;

public class CommandBlockLogic$2
implements Callable {
    public final Entity entity;

    public String call() throws Exception {
        CommandBlockLogic$2 a;
        return a.entity.getSplashSound();
    }

    public CommandBlockLogic$2(Entity a) {
        CommandBlockLogic$2 a2;
        a2.entity = a;
    }
}

