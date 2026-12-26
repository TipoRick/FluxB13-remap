/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.MathHelper;

public class SlotFurnaceOutput
extends Slot {
    private EntityPlayer thePlayer;
    private int field_75228_b;

    /*
     * WARNING - void declaration
     */
    public SlotFurnaceOutput(EntityPlayer entityPlayer, IInventory iInventory, int n, int n2, int n3) {
        super((IInventory)a4, (int)a3, (int)a2, (int)a);
        void a;
        void a2;
        void a3;
        void a4;
        SlotFurnaceOutput a5;
        a5.thePlayer = entityPlayer;
    }

    @Override
    public void onCrafting(ItemStack a) {
        SlotFurnaceOutput a2;
        SlotFurnaceOutput slotFurnaceOutput = a2;
        a.onPlayerStoppedUsing(a2.thePlayer.worldObj, slotFurnaceOutput.thePlayer, a2.field_75228_b);
        if (!slotFurnaceOutput.thePlayer.worldObj.scheduledUpdatesAreImmediate) {
            int a3;
            int n;
            int a4 = a2.field_75228_b;
            float a5 = FurnaceRecipes.instance().getSmeltingExperience(a);
            if (a5 == 0.0f) {
                n = a4 = 0;
            } else {
                if (a5 < 1.0f) {
                    a3 = MathHelper.floor_float((float)a4 * a5);
                    if (a3 < MathHelper.ceiling_float_int((float)a4 * a5) && Math.random() < (double)((float)a4 * a5 - (float)a3)) {
                        ++a3;
                    }
                    a4 = a3;
                }
                n = a4;
            }
            while (n > 0) {
                a3 = EntityXPOrb.getXPSplit(a4);
                n = a4 - a3;
                a2.thePlayer.worldObj.spawnEntityInWorld(new EntityXPOrb(a2.thePlayer.worldObj, a2.thePlayer.movedDistance, a2.thePlayer.renderOffsetY + 0.5, a2.thePlayer.limbSwingAmount + 0.5, a3));
            }
        }
        a2.field_75228_b = 0;
        if (a.getItem() == Items.magma_cream) {
            a2.thePlayer.triggerAchievement(AchievementList.killWither);
        }
        if (a.getItem() == Items.snowball) {
            a2.thePlayer.triggerAchievement(AchievementList.acquireIron);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onCrafting(ItemStack itemStack, int n) {
        void a;
        SlotFurnaceOutput a2;
        SlotFurnaceOutput slotFurnaceOutput = a2;
        slotFurnaceOutput.field_75228_b += a;
        slotFurnaceOutput.onCrafting(itemStack);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onPickupFromSlot(EntityPlayer entityPlayer, ItemStack itemStack) {
        void a;
        SlotFurnaceOutput a2;
        SlotFurnaceOutput slotFurnaceOutput = a2;
        slotFurnaceOutput.onCrafting((ItemStack)a);
        super.onPickupFromSlot(entityPlayer, (ItemStack)a);
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        return false;
    }

    @Override
    public ItemStack decrStackSize(int a) {
        SlotFurnaceOutput a2;
        if (a2.getHasStack()) {
            a2.field_75228_b += Math.min(a, a2.getStack().itemDamage);
        }
        return super.decrStackSize(a);
    }
}

