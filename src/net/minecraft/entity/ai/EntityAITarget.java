/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.StringUtils;

public abstract class EntityAITarget
extends EntityAIBase {
    private int targetSearchStatus;
    private int targetSearchDelay;
    public final EntityCreature taskOwner;
    private boolean shouldCheckSight;
    private int targetUnseenTicks;
    public boolean nearbyOnly;

    public static boolean isSuitableTarget(EntityLiving a, EntityLivingBase a2, boolean a3, boolean a4) {
        if (a2 == null) {
            return false;
        }
        if (a2 == a) {
            return false;
        }
        if (!a2.isPlayerSleeping()) {
            return false;
        }
        if (!a.canAttackClass(a2.getClass())) {
            return false;
        }
        Team a5 = a.getTeam();
        Team a6 = a2.getTeam();
        if (a5 != null && a6 == a5) {
            return false;
        }
        if (a instanceof IEntityOwnable && StringUtils.isNotEmpty((CharSequence)((IEntityOwnable)((Object)a)).getOwnerId())) {
            if (a2 instanceof IEntityOwnable && ((IEntityOwnable)((Object)a)).getOwnerId().equals(((IEntityOwnable)((Object)a2)).getOwnerId())) {
                return false;
            }
            if (a2 == ((IEntityOwnable)((Object)a)).getOwner()) {
                return false;
            }
        } else if (a2 instanceof EntityPlayer && !a3 && ((EntityPlayer)a2).capabilities.allowFlying) {
            return false;
        }
        if (!a4 || a.getEntitySenses().canSee(a2)) {
            return true;
        }
        return false;
    }

    public boolean isSuitableTarget(EntityLivingBase a, boolean a2) {
        EntityAITarget a3;
        if (!EntityAITarget.isSuitableTarget(a3.taskOwner, a, a2, a3.nearbyOnly)) {
            return false;
        }
        if (!a3.taskOwner.isWithinHomeDistanceFromPosition(new BlockPos(a))) {
            return false;
        }
        if (a3.shouldCheckSight) {
            if (--a3.targetSearchStatus <= 0) {
                a3.targetUnseenTicks = 0;
            }
            if (a3.targetUnseenTicks == 0) {
                a3.targetUnseenTicks = a3.canEasilyReach(a) ? 1 : 2;
            }
            if (a3.targetUnseenTicks == 2) {
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAITarget(EntityCreature entityCreature, boolean bl, boolean bl2) {
        void a;
        void a2;
        EntityAITarget a3;
        EntityAITarget entityAITarget = a3;
        a3.taskOwner = a2;
        entityAITarget.nearbyOnly = a;
        entityAITarget.shouldCheckSight = bl2;
    }

    public EntityAITarget(EntityCreature a, boolean a2) {
        a3(a, a2, false);
        EntityAITarget a3;
    }

    /*
     * WARNING - void declaration
     */
    private boolean canEasilyReach(EntityLivingBase entityLivingBase) {
        void a;
        EntityAITarget a2;
        EntityAITarget entityAITarget = a2;
        entityAITarget.targetSearchStatus = 10 + entityAITarget.taskOwner.getRNG().nextInt(5);
        PathEntity a3 = entityAITarget.taskOwner.getNavigator().getPathToEntityLiving((Entity)a);
        if (a3 == null) {
            return false;
        }
        PathPoint a4 = a3.getFinalPathPoint();
        if (a4 == null) {
            return false;
        }
        PathPoint pathPoint = a4;
        int a5 = pathPoint.xCoord - MathHelper.floor_double(a.movedDistance);
        int a6 = pathPoint.zCoord - MathHelper.floor_double(a.limbSwingAmount);
        int n = a5;
        int n2 = a6;
        if ((double)(n * n + n2 * n2) <= 2.25) {
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean continueExecuting() {
        a = a.taskOwner.getAttackTarget();
        if (a == null) {
            return false;
        }
        if (!a.isPlayerSleeping()) {
            return false;
        }
        a = a.taskOwner.getTeam();
        a = a.getTeam();
        if (a != null && a == a) {
            return false;
        }
        v0 = a;
        v1 = a = v0.getTargetDistance();
        if (v0.taskOwner.getDistanceSqToEntity(a) > v1 * v1) {
            return false;
        }
        if (!a.nearbyOnly) ** GOTO lbl33
        if (a.taskOwner.getEntitySenses().canSee(a)) {
            a.targetSearchDelay = 0;
            v2 = a;
        } else {
            if (++a.targetSearchDelay > 60) {
                return false;
            }
lbl33:
            // 3 sources

            v2 = a;
        }
        if (!(v2 instanceof EntityPlayer) || !((EntityPlayer)a).capabilities.allowFlying) {
            return true;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAITarget a;
        EntityAITarget entityAITarget = a;
        a.targetUnseenTicks = 0;
        entityAITarget.targetSearchStatus = 0;
        entityAITarget.targetSearchDelay = 0;
    }

    @Override
    public void resetTask() {
        EntityAITarget a;
        a.taskOwner.setAttackTarget(null);
    }

    public double getTargetDistance() {
        EntityAITarget a;
        IAttributeInstance a2 = a.taskOwner.getEntityAttribute(SharedMonsterAttributes.maxHealth);
        if (a2 == null) {
            return 16.0;
        }
        return a2.getAttributeValue();
    }
}

