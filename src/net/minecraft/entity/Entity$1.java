/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.concurrent.Callable;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;

public class Entity$1
implements Callable {
    public final Entity field_85155_a;

    public String call() throws Exception {
        Entity$1 a;
        return new StringBuilder().insert(0, EntityList.getEntityString(a.field_85155_a)).append(" (").append(a.field_85155_a.getClass().getCanonicalName()).append(")").toString();
    }

    public Entity$1(Entity a) {
        Entity$1 a2;
        a2.field_85155_a = a;
    }
}

