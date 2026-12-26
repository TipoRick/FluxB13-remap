/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public class EntityAITradePlayer
extends EntityAIBase {
    private EntityVillager villager;

    @Override
    public void startExecuting() {
        EntityAITradePlayer a;
        a.villager.setCustomer(null);
    }

    @Override
    public void resetTask() {
        EntityAITradePlayer a;
        a.villager.getNavigator().onUpdateNavigation();
    }

    /*
     * WARNING - void declaration
     */
    public EntityAITradePlayer(EntityVillager entityVillager) {
        void a;
        EntityAITradePlayer a2;
        a2.villager = a;
        a2.setMutexBits(5);
    }

    @Override
    public boolean shouldExecute() {
        EntityAITradePlayer a;
        if (!a.villager.isPlayerSleeping()) {
            return false;
        }
        if (a.villager.canBeCollidedWith()) {
            return false;
        }
        if (!a.villager.prevLimbSwingAmount) {
            return false;
        }
        if (a.villager.preventEntitySpawning) {
            return false;
        }
        EntityPlayer a2 = a.villager.getCustomer();
        if (a2 == null) {
            return false;
        }
        if (a.villager.getDistanceSqToEntity(a2) > 16.0) {
            return false;
        }
        return a2.inventoryContainer instanceof Container;
    }
}

