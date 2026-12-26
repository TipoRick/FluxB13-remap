/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.boss;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;

public final class EntityWither$1
implements Predicate {
    public EntityWither$1() {
        EntityWither$1 a;
    }

    public boolean apply(Entity a) {
        if (a instanceof EntityLivingBase && ((EntityLivingBase)a).getCreatureAttribute() != EnumCreatureAttribute.ARTHROPOD) {
            return true;
        }
        return false;
    }
}

