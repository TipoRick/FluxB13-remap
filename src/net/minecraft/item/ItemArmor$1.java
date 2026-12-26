/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.item;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.block.BlockDispenser;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EntitySelectors$ArmoredMob;

public final class ItemArmor$1
extends BehaviorDefaultDispenseItem {
    /*
     * WARNING - void declaration
     */
    @Override
    public ItemStack dispenseStack(IBlockSource iBlockSource, ItemStack itemStack) {
        ItemArmor$1 a;
        void a2;
        void a3;
        void v0 = a3;
        BlockPos blockPos = iBlockSource.getBlockPos().offset(BlockDispenser.getFacing(v0.getBlockMetadata()));
        int a4 = blockPos.getY();
        int a5 = blockPos.getX();
        int a6 = blockPos.getZ();
        AxisAlignedBB a7 = new AxisAlignedBB(a4, a5, a6, a4 + 1, a5 + 1, a6 + 1);
        List a8 = v0.getWorld().getEntitiesWithinAABB(EntityLivingBase.class, a7, Predicates.and((Predicate)EntitySelectors.NOT_SPECTATING, (Predicate)new EntitySelectors$ArmoredMob((ItemStack)a2)));
        if (a8.size() > 0) {
            void a9;
            EntityLivingBase a10 = (EntityLivingBase)a8.get(0);
            int a11 = a10 instanceof EntityPlayer ? 1 : 0;
            void v2 = a2;
            int a12 = EntityLiving.getArmorPosition((ItemStack)v2);
            ItemStack itemStack2 = v2.copy();
            EntityLivingBase entityLivingBase = a10;
            a9.itemDamage = 1;
            entityLivingBase.setCurrentItemOrArmor(a12 - a11, (ItemStack)a9);
            if (entityLivingBase instanceof EntityLiving) {
                ((EntityLiving)a10).setEquipmentDropChance(a12, 2.0f);
            }
            void v4 = a2;
            --v4.itemDamage;
            return v4;
        }
        return super.dispense((IBlockSource)a3, (ItemStack)a2);
    }

    public ItemArmor$1() {
        ItemArmor$1 a;
    }
}

