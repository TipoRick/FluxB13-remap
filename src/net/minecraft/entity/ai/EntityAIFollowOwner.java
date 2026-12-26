/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityAIFollowOwner
extends EntityAIBase {
    private int field_75343_h;
    public float maxDist;
    public World theWorld;
    private boolean field_75344_i;
    private double followSpeed;
    private EntityLivingBase theOwner;
    public float minDist;
    private EntityTameable thePet;
    private PathNavigate petPathfinder;

    private boolean func_181065_a(BlockPos a) {
        EntityAIFollowOwner a2;
        Block a3 = a2.theWorld.getBlockState(a).getBlock();
        if (a3 == Blocks.obsidian) {
            return true;
        }
        if (!a3.isOpaqueCube()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIFollowOwner(EntityTameable entityTameable, double d, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityAIFollowOwner a5;
        EntityAIFollowOwner entityAIFollowOwner = a5;
        EntityAIFollowOwner entityAIFollowOwner2 = a5;
        a5.thePet = a4;
        entityAIFollowOwner2.theWorld = a5.thePet.worldObj;
        entityAIFollowOwner2.followSpeed = a3;
        entityAIFollowOwner.petPathfinder = a4.getNavigator();
        entityAIFollowOwner.maxDist = a2;
        a5.minDist = a;
        a5.setMutexBits(3);
        if (!(entityTameable.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException("Unsupported mob type for FollowOwnerGoal");
        }
    }

    @Override
    public void startExecuting() {
        EntityAIFollowOwner a;
        a.field_75343_h = 0;
        a.field_75344_i = ((PathNavigateGround)a.thePet.getNavigator()).getEnterDoors();
        ((PathNavigateGround)a.thePet.getNavigator()).setAvoidSun(false);
    }

    @Override
    public void resetTask() {
        block8: {
            int a;
            EntityAIFollowOwner a2;
            EntityAIFollowOwner entityAIFollowOwner = a2;
            this.thePet.getLookHelper().setLookPositionWithEntity(entityAIFollowOwner.theOwner, 10.0f, a2.thePet.getMaxFallHeight());
            if (entityAIFollowOwner.thePet.isSitting()) break block8;
            if (--a2.field_75343_h > 0) break block8;
            a2.field_75343_h = 10;
            EntityAIFollowOwner entityAIFollowOwner2 = a2;
            if (a2.petPathfinder.tryMoveToEntityLiving(entityAIFollowOwner2.theOwner, entityAIFollowOwner2.followSpeed) || a2.thePet.allowLeashing()) break block8;
            EntityAIFollowOwner entityAIFollowOwner3 = a2;
            if (!(entityAIFollowOwner3.thePet.getDistanceSqToEntity(entityAIFollowOwner3.theOwner) >= 144.0)) break block8;
            EntityAIFollowOwner entityAIFollowOwner4 = a2;
            int a3 = MathHelper.floor_double(entityAIFollowOwner4.theOwner.movedDistance) - 2;
            int a4 = MathHelper.floor_double(entityAIFollowOwner4.theOwner.limbSwingAmount) - 2;
            int a5 = MathHelper.floor_double(entityAIFollowOwner4.theOwner.getEntityBoundingBox().minZ);
            int n = a = 0;
            while (true) {
                int a6;
                if (n > 4) break;
                int n2 = a6 = 0;
                while (true) {
                    block10: {
                        block9: {
                            if (n2 > 4) break;
                            if (a < 1) break block9;
                            if (a6 < 1) break block9;
                            if (a > 3) break block9;
                            if (a6 <= 3) break block10;
                        }
                        if (World.doesBlockHaveSolidTopSurface(a2.theWorld, new BlockPos(a3 + a, a5 - 1, a4 + a6))) {
                            if (a2.func_181065_a(new BlockPos(a3 + a, a5, a4 + a6))) {
                                if (a2.func_181065_a(new BlockPos(a3 + a, a5 + 1, a4 + a6))) {
                                    EntityAIFollowOwner entityAIFollowOwner5 = a2;
                                    entityAIFollowOwner5.thePet.setLocationAndAngles((float)(a3 + a) + 0.5f, a5, (float)(a4 + a6) + 0.5f, a2.thePet.prevDistanceWalkedModified, a2.thePet.blockPos);
                                    entityAIFollowOwner5.petPathfinder.onUpdateNavigation();
                                    return;
                                }
                            }
                        }
                    }
                    n2 = ++a6;
                }
                n = ++a;
            }
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityAIFollowOwner a;
        if (!a.petPathfinder.canNavigate()) {
            EntityAIFollowOwner entityAIFollowOwner = a;
            EntityAIFollowOwner entityAIFollowOwner2 = a;
            if (entityAIFollowOwner.thePet.getDistanceSqToEntity(entityAIFollowOwner.theOwner) > (double)(entityAIFollowOwner2.minDist * entityAIFollowOwner2.minDist) && !a.thePet.isSitting()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIFollowOwner a;
        EntityAIFollowOwner entityAIFollowOwner = a;
        entityAIFollowOwner.theOwner = null;
        entityAIFollowOwner.petPathfinder.onUpdateNavigation();
        ((PathNavigateGround)entityAIFollowOwner.thePet.getNavigator()).setAvoidSun(true);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIFollowOwner a;
        Entity a2 = a.thePet.getOwner();
        if (a2 == null) {
            return false;
        }
        if (a2 instanceof EntityPlayer && ((EntityPlayer)a2).isUser()) {
            return false;
        }
        if (a.thePet.isSitting()) {
            return false;
        }
        EntityAIFollowOwner entityAIFollowOwner = a;
        if (a.thePet.getDistanceSqToEntity(a2) < (double)(entityAIFollowOwner.maxDist * entityAIFollowOwner.maxDist)) {
            return false;
        }
        a.theOwner = a2;
        return true;
    }
}

