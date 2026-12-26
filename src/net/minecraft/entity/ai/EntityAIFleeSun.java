/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import java.util.Random;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityAIFleeSun
extends EntityAIBase {
    private EntityCreature theCreature;
    private World theWorld;
    private double shelterX;
    private double shelterY;
    private double shelterZ;
    private double movementSpeed;

    private Vec3 findPossibleShelter() {
        int a;
        EntityAIFleeSun a2;
        Random a3 = a2.theCreature.getRNG();
        BlockPos a4 = new BlockPos(a2.theCreature.bodyHelper, a2.theCreature.getEntityBoundingBox().minZ, a2.theCreature.limbSwingAmount);
        int n = a = 0;
        while (true) {
            if (n >= 10) break;
            BlockPos a5 = a4.add(a3.nextInt(20) - 10, a3.nextInt(6) - 3, a3.nextInt(20) - 10);
            if (!a2.theWorld.canBlockFreezeWater(a5) && a2.theCreature.getBlockPathWeight(a5) < 0.0f) {
                return new Vec3(a5.getY(), a5.getX(), a5.getZ());
            }
            n = ++a;
        }
        return null;
    }

    @Override
    public boolean shouldExecute() {
        EntityAIFleeSun a;
        if (!a.theWorld.isDaytime()) {
            return false;
        }
        if (!a.theCreature.getAlwaysRenderNameTag()) {
            return false;
        }
        if (!a.theWorld.canBlockFreezeWater(new BlockPos(a.theCreature.bodyHelper, a.theCreature.getEntityBoundingBox().minZ, a.theCreature.limbSwingAmount))) {
            return false;
        }
        Vec3 a2 = a.findPossibleShelter();
        if (a2 == null) {
            return false;
        }
        EntityAIFleeSun entityAIFleeSun = a;
        Vec3 vec3 = a2;
        a.movementSpeed = a2.zCoord;
        entityAIFleeSun.shelterZ = vec3.yCoord;
        entityAIFleeSun.shelterY = vec3.xCoord;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIFleeSun(EntityCreature entityCreature, double d) {
        void a;
        void a2;
        EntityAIFleeSun a3;
        EntityAIFleeSun entityAIFleeSun = a3;
        entityAIFleeSun.theCreature = a2;
        entityAIFleeSun.shelterX = a;
        a3.theWorld = a2.worldObj;
        a3.setMutexBits(1);
    }

    @Override
    public void startExecuting() {
        EntityAIFleeSun a;
        a.theCreature.getNavigator().tryMoveToXYZ(a.movementSpeed, a.shelterZ, a.shelterY, a.shelterX);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIFleeSun a;
        if (!a.theCreature.getNavigator().canNavigate()) {
            return true;
        }
        return false;
    }
}

