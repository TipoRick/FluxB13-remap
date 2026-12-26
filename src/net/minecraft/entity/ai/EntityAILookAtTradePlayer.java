/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;

public class EntityAILookAtTradePlayer
extends EntityAIWatchClosest {
    private final EntityVillager theMerchant;

    @Override
    public boolean shouldExecute() {
        EntityAILookAtTradePlayer a;
        if (a.theMerchant.canDespawn()) {
            a.closestEntity = a.theMerchant.getCustomer();
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityAILookAtTradePlayer(EntityVillager entityVillager) {
        super((EntityLiving)a, EntityPlayer.class, 8.0f);
        void a;
        EntityAILookAtTradePlayer a2;
        a2.theMerchant = entityVillager;
    }
}

