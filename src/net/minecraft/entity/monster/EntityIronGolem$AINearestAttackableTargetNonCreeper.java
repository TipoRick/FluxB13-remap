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
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityIronGolem$AINearestAttackableTargetNonCreeper$1;

public class EntityIronGolem$AINearestAttackableTargetNonCreeper
extends EntityAINearestAttackableTarget {
    public static double access$000(EntityIronGolem$AINearestAttackableTargetNonCreeper a) {
        return a.getTargetDistance();
    }

    public static boolean access$100(EntityIronGolem$AINearestAttackableTargetNonCreeper a, EntityLivingBase a2, boolean a3) {
        return a.isSuitableTarget(a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public EntityIronGolem$AINearestAttackableTargetNonCreeper(EntityCreature entityCreature, Class clazz, int n, boolean bl, boolean bl2, Predicate predicate) {
        super(entityCreature, clazz, n, bl, bl2, predicate);
        void a;
        void a2;
        EntityIronGolem$AINearestAttackableTargetNonCreeper a3;
        EntityIronGolem$AINearestAttackableTargetNonCreeper entityIronGolem$AINearestAttackableTargetNonCreeper = this;
        a3.targetEntitySelector = new EntityIronGolem$AINearestAttackableTargetNonCreeper$1(a3, (Predicate)a2, (EntityCreature)a);
    }
}

