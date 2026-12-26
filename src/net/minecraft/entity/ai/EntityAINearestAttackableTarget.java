/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.entity.ai;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Collections;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget$1;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget$Sorter;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.util.EntitySelectors;

public class EntityAINearestAttackableTarget
extends EntityAITarget {
    private final int targetChance;
    public final Class targetClass;
    public EntityLivingBase targetEntity;
    public Predicate targetEntitySelector;
    public final EntityAINearestAttackableTarget$Sorter theNearestAttackableTargetSorter;

    /*
     * WARNING - void declaration
     */
    public EntityAINearestAttackableTarget(EntityCreature entityCreature, Class clazz, int n, boolean bl, boolean bl2, Predicate predicate) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        EntityAINearestAttackableTarget a7;
        EntityAINearestAttackableTarget entityAINearestAttackableTarget = a7;
        super((EntityCreature)a6, (boolean)a5, (boolean)a4);
        entityAINearestAttackableTarget.targetClass = a3;
        entityAINearestAttackableTarget.targetChance = a2;
        EntityAINearestAttackableTarget entityAINearestAttackableTarget2 = a7;
        a7.theNearestAttackableTargetSorter = new EntityAINearestAttackableTarget$Sorter((Entity)a6);
        a7.setMutexBits(1);
        EntityAINearestAttackableTarget entityAINearestAttackableTarget3 = a7;
        a7.targetEntitySelector = new EntityAINearestAttackableTarget$1(a7, (Predicate)a);
    }

    public EntityAINearestAttackableTarget(EntityCreature a, Class a2, boolean a3) {
        a4(a, a2, a3, false);
        EntityAINearestAttackableTarget a4;
    }

    public EntityAINearestAttackableTarget(EntityCreature a, Class a2, boolean a3, boolean a4) {
        a5(a, a2, 10, a3, a4, null);
        EntityAINearestAttackableTarget a5;
    }

    @Override
    public boolean shouldExecute() {
        EntityAINearestAttackableTarget a;
        if (a.targetChance > 0 && ((EntityLivingBase)((Object)a.targetClass)).getRNG().nextInt(a.targetChance) != 0) {
            return false;
        }
        EntityAINearestAttackableTarget entityAINearestAttackableTarget = a;
        double a2 = entityAINearestAttackableTarget.getTargetDistance();
        EntityAINearestAttackableTarget entityAINearestAttackableTarget2 = a;
        double d = a2;
        List a3 = ((EntityCreature)((Object)entityAINearestAttackableTarget.targetClass)).worldObj.getEntitiesWithinAABB(entityAINearestAttackableTarget2.targetClass, ((Entity)((Object)entityAINearestAttackableTarget2.targetClass)).getEntityBoundingBox().offset(d, 4.0, d), Predicates.and((Predicate)a.targetEntitySelector, (Predicate)EntitySelectors.NOT_SPECTATING));
        Collections.sort(a3, a.theNearestAttackableTargetSorter);
        if (a3.isEmpty()) {
            return false;
        }
        a.targetEntity = (EntityLivingBase)a3.get(0);
        return true;
    }

    @Override
    public void startExecuting() {
        EntityAINearestAttackableTarget a;
        EntityAINearestAttackableTarget entityAINearestAttackableTarget = a;
        ((EntityLiving)((Object)this.targetClass)).setAttackTarget(entityAINearestAttackableTarget.targetEntity);
        super.startExecuting();
    }
}

