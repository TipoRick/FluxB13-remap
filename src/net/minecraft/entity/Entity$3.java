/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.concurrent.Callable;
import net.minecraft.entity.Entity;

public class Entity$3
implements Callable {
    public final Entity field_180119_a;

    public Entity$3(Entity a) {
        Entity$3 a2;
        a2.field_180119_a = a;
    }

    public String call() throws Exception {
        Entity$3 a;
        return a.field_180119_a.ridingEntity.getName();
    }
}

