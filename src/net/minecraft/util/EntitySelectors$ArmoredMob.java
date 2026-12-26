/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class EntitySelectors$ArmoredMob
implements Predicate {
    private final ItemStack armor;

    public boolean apply(Entity a) {
        EntitySelectors$ArmoredMob a2;
        if (!a.doesEntityNotTriggerPressurePlate()) {
            return false;
        }
        if (!(a instanceof EntityLivingBase)) {
            return false;
        }
        EntityLivingBase a3 = (EntityLivingBase)a;
        if (a3.getEquipmentInSlot(EntityLiving.getArmorPosition(a2.armor)) != null) {
            return false;
        }
        EntityLivingBase entityLivingBase = a3;
        if (a3 instanceof EntityLiving) {
            return ((EntityLiving)entityLivingBase).isServerWorld();
        }
        if (entityLivingBase instanceof EntityArmorStand) {
            return true;
        }
        return a3 instanceof EntityPlayer;
    }

    public EntitySelectors$ArmoredMob(ItemStack itemStack) {
        EntitySelectors$ArmoredMob a;
        a.armor = itemStack;
    }
}

