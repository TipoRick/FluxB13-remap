/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityAIBeg
extends EntityAIBase {
    private World worldObject;
    private float minPlayerDistance;
    private EntityPlayer thePlayer;
    private int timeoutCounter;
    private EntityWolf theWolf;

    @Override
    public void startExecuting() {
        EntityAIBeg a;
        this.theWolf.setBegging(true);
        a.timeoutCounter = 40 + a.theWolf.getRNG().nextInt(40);
    }

    @Override
    public void resetTask() {
        EntityAIBeg a;
        a.theWolf.setBegging(false);
        a.thePlayer = null;
    }

    @Override
    public boolean shouldExecute() {
        EntityAIBeg a;
        EntityAIBeg entityAIBeg = a;
        this.thePlayer = this.worldObject.getClosestPlayerToEntity(entityAIBeg.theWolf, a.minPlayerDistance);
        if (entityAIBeg.thePlayer == null) {
            return false;
        }
        EntityAIBeg entityAIBeg2 = a;
        return entityAIBeg2.hasPlayerGotBoneInHand(entityAIBeg2.thePlayer);
    }

    private boolean hasPlayerGotBoneInHand(EntityPlayer a) {
        EntityAIBeg a2;
        ItemStack a3 = a.inventory.getItemStack();
        if (a3 == null) {
            return false;
        }
        if (!a2.theWolf.isTamed() && a3.getItem() == Items.boat) {
            return true;
        }
        return a2.theWolf.isBreedingItem(a3);
    }

    @Override
    public boolean continueExecuting() {
        EntityAIBeg a;
        if (!a.thePlayer.isPlayerSleeping()) {
            return false;
        }
        EntityAIBeg entityAIBeg = a;
        EntityAIBeg entityAIBeg2 = a;
        if (entityAIBeg.theWolf.getDistanceSqToEntity(entityAIBeg.thePlayer) > (double)(entityAIBeg2.minPlayerDistance * entityAIBeg2.minPlayerDistance)) {
            return false;
        }
        if (a.timeoutCounter > 0) {
            EntityAIBeg entityAIBeg3 = a;
            if (entityAIBeg3.hasPlayerGotBoneInHand(entityAIBeg3.thePlayer)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityAIBeg a;
        EntityAIBeg entityAIBeg = a;
        this.theWolf.getLookHelper().setLookPosition(entityAIBeg.thePlayer.movedDistance, a.thePlayer.renderOffsetY + (double)a.thePlayer.getAbsorptionAmount(), a.thePlayer.limbSwingAmount, 10.0f, a.theWolf.getVerticalFaceSpeed());
        --entityAIBeg.timeoutCounter;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAIBeg(EntityWolf entityWolf, float f) {
        void a;
        void a2;
        EntityAIBeg a3;
        EntityAIBeg entityAIBeg = a3;
        entityAIBeg.theWolf = a2;
        entityAIBeg.worldObject = a2.worldObj;
        a3.minPlayerDistance = a;
        a3.setMutexBits(2);
    }
}

