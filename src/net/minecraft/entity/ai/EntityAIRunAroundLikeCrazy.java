/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;

public class EntityAIRunAroundLikeCrazy
extends EntityAIBase {
    private double speed;
    private double targetX;
    private EntityHorse horseHost;
    private double targetY;
    private double targetZ;

    @Override
    public void startExecuting() {
        EntityAIRunAroundLikeCrazy a;
        if (a.horseHost.getRNG().nextInt(50) == 0) {
            if (a.horseHost.horseJumping instanceof EntityPlayer) {
                EntityAIRunAroundLikeCrazy entityAIRunAroundLikeCrazy = a;
                int a2 = entityAIRunAroundLikeCrazy.horseHost.getTotalArmorValue();
                int a3 = entityAIRunAroundLikeCrazy.horseHost.getTemper();
                if (a3 > 0 && a.horseHost.getRNG().nextInt(a3) < a2) {
                    EntityAIRunAroundLikeCrazy entityAIRunAroundLikeCrazy2 = a;
                    entityAIRunAroundLikeCrazy2.horseHost.setTamedBy((EntityPlayer)entityAIRunAroundLikeCrazy2.horseHost.horseJumping);
                    a.horseHost.worldObj.setEntityState(a.horseHost, (byte)7);
                    return;
                }
                a.horseHost.increaseTemper(5);
            }
            a.horseHost.horseJumping.copyLocationAndAnglesFrom(null);
            EntityAIRunAroundLikeCrazy entityAIRunAroundLikeCrazy = a;
            entityAIRunAroundLikeCrazy.horseHost.horseJumping = null;
            entityAIRunAroundLikeCrazy.horseHost.dropChestItems();
            entityAIRunAroundLikeCrazy.horseHost.worldObj.setEntityState(a.horseHost, (byte)6);
        }
    }

    @Override
    public boolean shouldExecute() {
        EntityAIRunAroundLikeCrazy a;
        if (!a.horseHost.getNavigator().canNavigate() && a.horseHost.horseJumping != null) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIRunAroundLikeCrazy a;
        a.horseHost.getNavigator().tryMoveToXYZ(a.speed, a.targetY, a.targetZ, a.targetX);
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIRunAroundLikeCrazy(EntityHorse entityHorse, double d) {
        void a;
        void a2;
        EntityAIRunAroundLikeCrazy a3;
        a3.horseHost = a2;
        a3.targetX = a;
        a3.setMutexBits(1);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIRunAroundLikeCrazy a;
        if (!a.horseHost.isMovementBlocked() && a.horseHost.horseJumping != null) {
            Vec3 a2 = RandomPositionGenerator.findRandomTarget(a.horseHost, 5, 4);
            if (a2 == null) {
                return false;
            }
            EntityAIRunAroundLikeCrazy entityAIRunAroundLikeCrazy = a;
            Vec3 vec3 = a2;
            a.speed = a2.zCoord;
            entityAIRunAroundLikeCrazy.targetY = vec3.yCoord;
            entityAIRunAroundLikeCrazy.targetZ = vec3.xCoord;
            return true;
        }
        return false;
    }
}

