/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.player.EntityPlayer;

public class EntityAIFindEntityNearestPlayer$1
implements Predicate {
    public final EntityAIFindEntityNearestPlayer field_179881_a;

    public EntityAIFindEntityNearestPlayer$1(EntityAIFindEntityNearestPlayer a) {
        EntityAIFindEntityNearestPlayer$1 a2;
        a2.field_179881_a = a;
    }

    public boolean apply(Entity a) {
        EntityAIFindEntityNearestPlayer$1 a2;
        if (!(a instanceof EntityPlayer)) {
            return false;
        }
        if (((EntityPlayer)a).capabilities.allowFlying) {
            return false;
        }
        double a3 = a2.field_179881_a.func_179431_f();
        if (a.isSilent()) {
            a3 *= (double)0.8f;
        }
        if (a.isInvisible()) {
            float f;
            float a4 = ((EntityPlayer)a).getArmorVisibility();
            if (f < 0.1f) {
                a4 = 0.1f;
            }
            a3 *= (double)(0.7f * a4);
        }
        if ((double)a.getDistanceToEntity(EntityAIFindEntityNearestPlayer.access$000(a2.field_179881_a)) > a3) {
            return false;
        }
        return EntityAITarget.isSuitableTarget(EntityAIFindEntityNearestPlayer.access$000(a2.field_179881_a), (EntityLivingBase)a, false, true);
    }
}

