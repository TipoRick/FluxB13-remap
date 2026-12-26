/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;

public class EntityGhast$GhastMoveHelper
extends EntityMoveHelper {
    private int courseChangeCooldown;
    private EntityGhast parentEntity;

    /*
     * WARNING - void declaration
     */
    public EntityGhast$GhastMoveHelper(EntityGhast entityGhast) {
        super((EntityLiving)a);
        void a;
        EntityGhast$GhastMoveHelper a2;
        a2.parentEntity = entityGhast;
    }

    private boolean isNotColliding(double a, double a2, double a3, double a4) {
        int a5;
        EntityGhast$GhastMoveHelper a6;
        double a7 = (a - a6.parentEntity.bodyHelper) / a4;
        double a8 = (a2 - a6.parentEntity.entityLivingToAttack) / a4;
        double a9 = (a3 - a6.parentEntity.limbSwingAmount) / a4;
        AxisAlignedBB a10 = a6.parentEntity.getEntityBoundingBox();
        int n = a5 = 1;
        while ((double)n < a4) {
            if (!a6.parentEntity.worldObj.getEntitiesWithinAABBExcludingEntity(a6.parentEntity, a10 = a10.expand(a7, a8, a9)).isEmpty()) {
                return false;
            }
            n = ++a5;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onUpdateMoveHelper() {
        EntityGhast$GhastMoveHelper a;
        if (a.update) {
            void a2;
            EntityGhast$GhastMoveHelper entityGhast$GhastMoveHelper = a;
            int n = entityGhast$GhastMoveHelper.courseChangeCooldown - a.parentEntity.bodyHelper;
            EntityGhast$GhastMoveHelper entityGhast$GhastMoveHelper2 = a;
            reference var3_2 = entityGhast$GhastMoveHelper.parentEntity - entityGhast$GhastMoveHelper2.parentEntity.entityLivingToAttack;
            double a4 = entityGhast$GhastMoveHelper2.posY - a.parentEntity.limbSwingAmount;
            void v2 = a2;
            reference v3 = var3_2;
            double d = a4;
            double a5 = v2 * v2 + v3 * v3 + d * d;
            int n2 = entityGhast$GhastMoveHelper.courseChangeCooldown;
            entityGhast$GhastMoveHelper.courseChangeCooldown = n2 - 1;
            if (n2 <= 0) {
                EntityGhast$GhastMoveHelper entityGhast$GhastMoveHelper3 = a;
                entityGhast$GhastMoveHelper3.courseChangeCooldown += a.parentEntity.getRNG().nextInt(5) + 2;
                a5 = MathHelper.sqrt_double(a5);
                EntityGhast$GhastMoveHelper entityGhast$GhastMoveHelper4 = a;
                if (entityGhast$GhastMoveHelper4.isNotColliding(entityGhast$GhastMoveHelper3.courseChangeCooldown, (double)entityGhast$GhastMoveHelper4.parentEntity, a.posY, a5)) {
                    EntityGhast$GhastMoveHelper entityGhast$GhastMoveHelper5 = a;
                    entityGhast$GhastMoveHelper5.parentEntity.dead += a2 / a5 * 0.1;
                    entityGhast$GhastMoveHelper5.parentEntity.jumpMovementFactor += var3_2 / a5 * 0.1;
                    entityGhast$GhastMoveHelper5.parentEntity.prevPosX += a4 / a5 * 0.1;
                    return;
                }
                a.update = false;
            }
        }
    }
}

