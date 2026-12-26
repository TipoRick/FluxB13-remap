/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.entity.ai;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.village.Village;
import net.minecraft.village.VillageDoorInfo;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class EntityAIMoveThroughVillage
extends EntityAIBase {
    private PathEntity entityPathNavigate;
    private double movementSpeed;
    private VillageDoorInfo doorInfo;
    private boolean isNocturnal;
    private EntityCreature theEntity;
    private List doorList;

    @Override
    public boolean shouldExecute() {
        float a;
        EntityAIMoveThroughVillage a2;
        if (a2.theEntity.getNavigator().canNavigate()) {
            return false;
        }
        EntityAIMoveThroughVillage entityAIMoveThroughVillage = a2;
        float f = a = entityAIMoveThroughVillage.theEntity.senses + 4.0f;
        if (entityAIMoveThroughVillage.theEntity.getDistanceSqToCenter(a2.doorInfo.getDoorBlockPos()) > (double)(f * f)) {
            return true;
        }
        return false;
    }

    @Override
    public void startExecuting() {
        EntityAIMoveThroughVillage a;
        EntityAIMoveThroughVillage entityAIMoveThroughVillage = a;
        a.theEntity.getNavigator().setPath(entityAIMoveThroughVillage.entityPathNavigate, entityAIMoveThroughVillage.movementSpeed);
    }

    @Override
    public void resetTask() {
        block3: {
            EntityAIMoveThroughVillage a;
            block2: {
                if (a.theEntity.getNavigator().canNavigate()) break block2;
                EntityAIMoveThroughVillage entityAIMoveThroughVillage = a;
                if (!(entityAIMoveThroughVillage.theEntity.getDistanceSqToCenter(entityAIMoveThroughVillage.doorInfo.getDoorBlockPos()) < 16.0)) break block3;
            }
            EntityAIMoveThroughVillage entityAIMoveThroughVillage = a;
            entityAIMoveThroughVillage.doorList.add(entityAIMoveThroughVillage.doorInfo);
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIMoveThroughVillage(EntityCreature entityCreature, double d, boolean bl) {
        void a;
        void a2;
        void a3;
        EntityAIMoveThroughVillage a4;
        EntityAIMoveThroughVillage entityAIMoveThroughVillage = a4;
        a4.doorList = Lists.newArrayList();
        entityAIMoveThroughVillage.theEntity = a3;
        entityAIMoveThroughVillage.movementSpeed = a2;
        a4.isNocturnal = a;
        a4.setMutexBits(1);
        if (!(entityCreature.getNavigator() instanceof PathNavigateGround)) {
            throw new IllegalArgumentException(ImplicitTuple.method711("SKuPvUiWr@b\u0005kJd\u0005`Jt\u0005KJp@RMtJsBnsoIjDa@AJgI"));
        }
    }

    private boolean doesDoorListContain(VillageDoorInfo a) {
        EntityAIMoveThroughVillage a2;
        for (VillageDoorInfo a3 : a2.doorList) {
            if (!a.getDoorBlockPos().equals(a3.getDoorBlockPos())) continue;
            return true;
        }
        return false;
    }

    private VillageDoorInfo findNearestDoor(Village a) {
        VillageDoorInfo a2 = null;
        int a3 = Integer.MAX_VALUE;
        for (VillageDoorInfo a4 : a.getVillageDoorInfoList()) {
            EntityAIMoveThroughVillage a5;
            int a6 = a4.getDistanceSquared(MathHelper.floor_double(a5.theEntity.bodyHelper), MathHelper.floor_double(a5.theEntity.entityLivingToAttack), MathHelper.floor_double(a5.theEntity.limbSwingAmount));
            if (a6 >= a3 || a5.doesDoorListContain(a4)) continue;
            a2 = a4;
            a3 = a6;
        }
        return a2;
    }

    private void resizeDoorList() {
        EntityAIMoveThroughVillage a;
        if (a.doorList.size() > 15) {
            a.doorList.remove(0);
        }
    }

    @Override
    public boolean continueExecuting() {
        PathNavigateGround a;
        EntityAIMoveThroughVillage a2;
        EntityAIMoveThroughVillage entityAIMoveThroughVillage = a2;
        entityAIMoveThroughVillage.resizeDoorList();
        if (entityAIMoveThroughVillage.isNocturnal && a2.theEntity.worldObj.isDaytime()) {
            return false;
        }
        Village a3 = a2.theEntity.worldObj.getVillageCollection().getNearestVillage(new BlockPos(a2.theEntity), 0);
        if (a3 == null) {
            return false;
        }
        EntityAIMoveThroughVillage entityAIMoveThroughVillage2 = a2;
        entityAIMoveThroughVillage2.doorInfo = entityAIMoveThroughVillage2.findNearestDoor(a3);
        if (entityAIMoveThroughVillage2.doorInfo == null) {
            return false;
        }
        PathNavigateGround pathNavigateGround = a = (PathNavigateGround)a2.theEntity.getNavigator();
        boolean a4 = pathNavigateGround.getAvoidsWater();
        pathNavigateGround.setBreakDoors(false);
        a2.entityPathNavigate = a.getPathToPos(a2.doorInfo.getDoorBlockPos());
        a.setBreakDoors(a4);
        if (a2.entityPathNavigate != null) {
            return true;
        }
        Vec3 a5 = RandomPositionGenerator.findRandomTargetBlockTowards(a2.theEntity, 10, 7, new Vec3(a2.doorInfo.getDoorBlockPos().getY(), a2.doorInfo.getDoorBlockPos().getX(), a2.doorInfo.getDoorBlockPos().getZ()));
        if (a5 == null) {
            return false;
        }
        a.setBreakDoors(false);
        a2.entityPathNavigate = a2.theEntity.getNavigator().getPathToXYZ(a5.zCoord, a5.yCoord, a5.xCoord);
        a.setBreakDoors(a4);
        if (a2.entityPathNavigate != null) {
            return true;
        }
        return false;
    }
}

