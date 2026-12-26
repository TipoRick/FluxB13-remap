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
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.player.EntityPlayer;

public class EntityAINearestAttackableTarget$1
implements Predicate {
    public final Predicate field_111103_c;
    public final EntityAINearestAttackableTarget field_111102_d;

    public boolean apply(EntityLivingBase a) {
        EntityAINearestAttackableTarget$1 a2;
        if (a2.field_111103_c != null && !a2.field_111103_c.apply((Object)a)) {
            return false;
        }
        if (a instanceof EntityPlayer) {
            double a3 = a2.field_111102_d.getTargetDistance();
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
            if ((double)a.getDistanceToEntity((Entity)((Object)a2.field_111102_d.targetClass)) > a3) {
                return false;
            }
        }
        return a2.field_111102_d.isSuitableTarget(a, false);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAINearestAttackableTarget$1(EntityAINearestAttackableTarget entityAINearestAttackableTarget, Predicate predicate) {
        EntityAINearestAttackableTarget$1 a;
        void a2;
        a.field_111102_d = a2;
        a.field_111103_c = predicate;
    }
}

