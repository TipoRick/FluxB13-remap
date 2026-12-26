/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.concurrent.Callable;
import net.minecraft.entity.EntityTracker;

public class EntityTracker$1
implements Callable {
    public final EntityTracker field_96569_b;
    public final int field_96570_a;

    /*
     * WARNING - void declaration
     */
    public EntityTracker$1(EntityTracker entityTracker, int n) {
        EntityTracker$1 a;
        void a2;
        a.field_96569_b = a2;
        a.field_96570_a = n;
    }

    public String call() throws Exception {
        EntityTracker$1 a;
        String a2 = new StringBuilder().insert(0, "Once per ").append(a.field_96570_a).append(" ticks").toString();
        if (a.field_96570_a == Integer.MAX_VALUE) {
            a2 = new StringBuilder().insert(0, "Maximum (").append(a2).append(")").toString();
        }
        return a2;
    }
}

