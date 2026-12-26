/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.client.renderer;

import com.google.common.base.Predicate;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.entity.Entity;

public class EntityRenderer$1
implements Predicate {
    public final EntityRenderer field_90032_a;

    public boolean apply(Entity a) {
        return a.isImmuneToExplosions();
    }

    public EntityRenderer$1(EntityRenderer entityRenderer) {
        EntityRenderer$1 a;
        a.field_90032_a = entityRenderer;
    }

    public boolean apply(Object a) {
        EntityRenderer$1 a2;
        return a2.apply((Entity)a);
    }
}

