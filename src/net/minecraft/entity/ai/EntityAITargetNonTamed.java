/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.passive.EntityTameable;

public class EntityAITargetNonTamed
extends EntityAINearestAttackableTarget {
    private EntityTameable theTameable;

    /*
     * WARNING - void declaration
     */
    public EntityAITargetNonTamed(EntityTameable entityTameable, Class clazz, boolean bl, Predicate predicate) {
        super((EntityCreature)a4, (Class)a3, 10, (boolean)a2, false, (Predicate)a);
        void a;
        void a2;
        void a3;
        void a4;
        EntityAITargetNonTamed a5;
        a5.theTameable = entityTameable;
    }

    @Override
    public boolean shouldExecute() {
        EntityAITargetNonTamed a;
        if (!a.theTameable.isTamed() && super.shouldExecute()) {
            return true;
        }
        return false;
    }
}

