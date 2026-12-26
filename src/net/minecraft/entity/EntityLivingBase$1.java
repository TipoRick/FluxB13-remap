/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public class EntityLivingBase$1
implements Predicate {
    public final EntityLivingBase field_181170_a;

    public boolean apply(Entity a) {
        return a.isWet();
    }

    public EntityLivingBase$1(EntityLivingBase a) {
        EntityLivingBase$1 a2;
        a2.field_181170_a = a;
    }
}

