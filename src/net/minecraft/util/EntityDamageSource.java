/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.StatCollector;

public class EntityDamageSource
extends DamageSource {
    private boolean isThornsDamage;
    public Entity damageSourceEntity;

    public EntityDamageSource setIsThornsDamage() {
        EntityDamageSource a;
        a.isThornsDamage = true;
        return a;
    }

    public boolean getIsThornsDamage() {
        EntityDamageSource a;
        if (a.damageSourceEntity != null && a.damageSourceEntity instanceof EntityLivingBase && !(a.damageSourceEntity instanceof EntityPlayer)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityDamageSource(String string, Entity entity) {
        void a;
        EntityDamageSource a2;
        EntityDamageSource entityDamageSource = a2;
        super((String)a);
        entityDamageSource.isThornsDamage = false;
        entityDamageSource.damageSourceEntity = entity;
    }

    @Override
    public boolean isDifficultyScaled() {
        EntityDamageSource a;
        return a.isThornsDamage;
    }

    @Override
    public Entity getEntity() {
        EntityDamageSource a;
        return a.damageSourceEntity;
    }

    @Override
    public IChatComponent getDeathMessage(EntityLivingBase a) {
        EntityDamageSource a2;
        ItemStack a3 = a2.damageSourceEntity instanceof EntityLivingBase ? ((EntityLivingBase)a2.damageSourceEntity).getHeldItem() : null;
        String a4 = new StringBuilder().insert(0, "death.attack.").append(a2.damageType).toString();
        String a5 = new StringBuilder().insert(0, a4).append(".item").toString();
        if (a3 != null && a3.hasEffect() && StatCollector.canTranslate(a5)) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a.getDisplayName();
            objectArray[1] = a2.damageSourceEntity.getDisplayName();
            objectArray[2] = a3.getChatComponent();
            return new ChatComponentTranslation(a5, objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a.getDisplayName();
        objectArray[1] = a2.damageSourceEntity.getDisplayName();
        return new ChatComponentTranslation(a4, objectArray);
    }
}

