/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityLookHelper;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.util.MathHelper;

public class EntityGuardian$GuardianMoveHelper
extends EntityMoveHelper {
    private EntityGuardian entityGuardian;

    /*
     * WARNING - void declaration
     */
    public EntityGuardian$GuardianMoveHelper(EntityGuardian entityGuardian) {
        super((EntityLiving)a);
        void a;
        EntityGuardian$GuardianMoveHelper a2;
        a2.entityGuardian = entityGuardian;
    }

    @Override
    public void onUpdateMoveHelper() {
        EntityGuardian$GuardianMoveHelper a;
        if (a.update && !a.entityGuardian.getNavigator().canNavigate()) {
            EntityGuardian$GuardianMoveHelper entityGuardian$GuardianMoveHelper = a;
            double a2 = entityGuardian$GuardianMoveHelper.posZ - a.entityGuardian.bodyHelper;
            EntityGuardian$GuardianMoveHelper entityGuardian$GuardianMoveHelper2 = a;
            reference var3_2 = entityGuardian$GuardianMoveHelper.entityGuardian - entityGuardian$GuardianMoveHelper2.entityGuardian.entityLivingToAttack;
            double a4 = entityGuardian$GuardianMoveHelper2.posY - a.entityGuardian.limbSwingAmount;
            double d = a2;
            reference v3 = var3_2;
            double d2 = a4;
            double a5 = d * d + v3 * v3 + d2 * d2;
            a5 = MathHelper.sqrt_double(a5);
            var3_2 /= a5;
            float a6 = (float)(MathHelper.abs_max(a4, a2) * 180.0 / Math.PI) - 90.0f;
            EntityGuardian$GuardianMoveHelper entityGuardian$GuardianMoveHelper3 = a;
            entityGuardian$GuardianMoveHelper.entityGuardian.prevDistanceWalkedModified = entityGuardian$GuardianMoveHelper3.limitAngle(entityGuardian$GuardianMoveHelper3.entityGuardian.prevDistanceWalkedModified, a6, 30.0f);
            entityGuardian$GuardianMoveHelper.entityGuardian.cameraPitch = a.entityGuardian.prevDistanceWalkedModified;
            float a7 = (float)(entityGuardian$GuardianMoveHelper.posX * a.entityGuardian.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue());
            entityGuardian$GuardianMoveHelper.entityGuardian.setAIMoveSpeed(a.entityGuardian.getHealth() + (a7 - a.entityGuardian.getHealth()) * 0.125f);
            double a8 = Math.sin((double)(entityGuardian$GuardianMoveHelper.entityGuardian.chunkCoordY + a.entityGuardian.getPortalCooldown()) * 0.5) * 0.05;
            double a9 = Math.cos(entityGuardian$GuardianMoveHelper.entityGuardian.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            double a10 = Math.sin(entityGuardian$GuardianMoveHelper.entityGuardian.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            entityGuardian$GuardianMoveHelper.entityGuardian.dead += a8 * a9;
            entityGuardian$GuardianMoveHelper.entityGuardian.prevPosX += a8 * a10;
            a8 = Math.sin((double)(entityGuardian$GuardianMoveHelper.entityGuardian.chunkCoordY + a.entityGuardian.getPortalCooldown()) * 0.75) * 0.05;
            entityGuardian$GuardianMoveHelper.entityGuardian.jumpMovementFactor += a8 * (a10 + a9) * 0.25;
            entityGuardian$GuardianMoveHelper.entityGuardian.jumpMovementFactor += (double)a.entityGuardian.getHealth() * var3_2 * 0.1;
            EntityLookHelper a11 = entityGuardian$GuardianMoveHelper.entityGuardian.getLookHelper();
            double a12 = entityGuardian$GuardianMoveHelper.entityGuardian.bodyHelper + a2 / a5 * 2.0;
            double a13 = (double)entityGuardian$GuardianMoveHelper.entityGuardian.getEyeHeight() + a.entityGuardian.entityLivingToAttack + var3_2 / a5 * 1.0;
            double a14 = entityGuardian$GuardianMoveHelper.entityGuardian.limbSwingAmount + a4 / a5 * 2.0;
            EntityLookHelper entityLookHelper = a11;
            double a15 = entityLookHelper.getLookPosZ();
            double a16 = entityLookHelper.getLookPosX();
            double a17 = entityLookHelper.getLookPosY();
            if (!entityLookHelper.getIsLooking()) {
                a15 = a12;
                a16 = a13;
                a17 = a14;
            }
            EntityGuardian$GuardianMoveHelper entityGuardian$GuardianMoveHelper4 = a;
            double d5 = a15;
            d5 = a16;
            d5 = a17;
            entityGuardian$GuardianMoveHelper4.entityGuardian.getLookHelper().setLookPosition(d3 + (a12 - d3) * 0.125, d4 + (a13 - d4) * 0.125, d5 + (a14 - d5) * 0.125, 10.0f, 40.0f);
            EntityGuardian.access$200(entityGuardian$GuardianMoveHelper4.entityGuardian, true);
            return;
        }
        EntityGuardian$GuardianMoveHelper entityGuardian$GuardianMoveHelper = a;
        entityGuardian$GuardianMoveHelper.entityGuardian.setAIMoveSpeed(0.0f);
        EntityGuardian.access$200(entityGuardian$GuardianMoveHelper.entityGuardian, false);
    }
}

