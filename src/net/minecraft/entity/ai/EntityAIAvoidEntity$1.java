/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIAvoidEntity;

public class EntityAIAvoidEntity$1
implements Predicate {
    public final EntityAIAvoidEntity field_98219_c;

    public EntityAIAvoidEntity$1(EntityAIAvoidEntity a) {
        EntityAIAvoidEntity$1 a2;
        a2.field_98219_c = a;
    }

    public boolean apply(Entity a) {
        EntityAIAvoidEntity$1 a2;
        if (a.doesEntityNotTriggerPressurePlate() && a2.field_98219_c.theEntity.getEntitySenses().canSee(a)) {
            return true;
        }
        return false;
    }
}

