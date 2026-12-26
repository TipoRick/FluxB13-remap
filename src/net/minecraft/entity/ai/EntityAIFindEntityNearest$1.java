/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearest;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAIFindEntityNearest$1
implements Predicate {
    public final EntityAIFindEntityNearest field_179877_a;

    /*
     * WARNING - void declaration
     */
    public boolean apply(EntityLivingBase entityLivingBase) {
        void a;
        EntityAIFindEntityNearest$1 a2;
        double a3 = a2.field_179877_a.func_179438_f();
        if (entityLivingBase.isSilent()) {
            a3 *= (double)0.8f;
        }
        if (a.isInvisible()) {
            return false;
        }
        if ((double)a.getDistanceToEntity(EntityAIFindEntityNearest.access$000(a2.field_179877_a)) > a3) {
            return false;
        }
        return EntityAITarget.isSuitableTarget(EntityAIFindEntityNearest.access$000(a2.field_179877_a), (EntityLivingBase)a, false, true);
    }

    public EntityAIFindEntityNearest$1(EntityAIFindEntityNearest a) {
        EntityAIFindEntityNearest$1 a2;
        a2.field_179877_a = a;
    }
}

