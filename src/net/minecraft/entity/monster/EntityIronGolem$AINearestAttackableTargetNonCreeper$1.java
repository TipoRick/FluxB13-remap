/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityIronGolem$AINearestAttackableTargetNonCreeper;
import net.minecraft.entity.player.EntityPlayer;

public class EntityIronGolem$AINearestAttackableTargetNonCreeper$1
implements Predicate {
    public final EntityCreature field_180097_b;
    public final Predicate field_180099_a;
    public final EntityIronGolem$AINearestAttackableTargetNonCreeper field_180098_c;

    public boolean apply(EntityLivingBase a) {
        EntityIronGolem$AINearestAttackableTargetNonCreeper$1 a2;
        if (a2.field_180099_a != null && !a2.field_180099_a.apply((Object)a)) {
            return false;
        }
        if (a instanceof EntityCreeper) {
            return false;
        }
        if (a instanceof EntityPlayer) {
            double a3 = EntityIronGolem$AINearestAttackableTargetNonCreeper.access$000(a2.field_180098_c);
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
            if ((double)a.getDistanceToEntity(a2.field_180097_b) > a3) {
                return false;
            }
        }
        return EntityIronGolem$AINearestAttackableTargetNonCreeper.access$100(a2.field_180098_c, a, false);
    }

    /*
     * WARNING - void declaration
     */
    public EntityIronGolem$AINearestAttackableTargetNonCreeper$1(EntityIronGolem$AINearestAttackableTargetNonCreeper entityIronGolem$AINearestAttackableTargetNonCreeper, Predicate predicate, EntityCreature entityCreature) {
        EntityIronGolem$AINearestAttackableTargetNonCreeper$1 a;
        void a2;
        a.field_180098_c = a2;
        a.field_180099_a = predicate;
        a.field_180097_b = entityCreature;
    }
}

