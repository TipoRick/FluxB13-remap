/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.concurrent.Callable;
import net.minecraft.entity.Entity;

public class Entity$4
implements Callable {
    public final Entity field_180117_a;

    public String call() throws Exception {
        Entity$4 a;
        return a.field_180117_a.riddenByEntity.getName();
    }

    public Entity$4(Entity a) {
        Entity$4 a2;
        a2.field_180117_a = a;
    }
}

