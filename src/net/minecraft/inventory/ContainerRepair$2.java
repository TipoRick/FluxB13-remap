/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import net.minecraft.block.BlockAnvil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ContainerRepair$2
extends Slot {
    public final World field_135071_a;
    public final ContainerRepair field_135068_e;
    public final BlockPos field_178174_b;

    @Override
    public boolean canTakeStack(EntityPlayer a) {
        ContainerRepair$2 a2;
        if ((a.capabilities.isCreativeMode || a.flyToggleTimer >= a2.field_135068_e.materialCost) && a2.field_135068_e.materialCost > 0 && a2.getHasStack()) {
            return true;
        }
        return false;
    }

    @Override
    public void onPickupFromSlot(EntityPlayer a, ItemStack a2) {
        Object a3;
        ContainerRepair$2 a4;
        if (!a.capabilities.isCreativeMode) {
            a.removeExperienceLevel(-a4.field_135068_e.materialCost);
        }
        ContainerRepair.access$000(a4.field_135068_e).setInventorySlotContents(0, null);
        if (ContainerRepair.access$100(a4.field_135068_e) > 0) {
            a3 = ContainerRepair.access$000(a4.field_135068_e).getStackInSlot(1);
            if (a3 != null && ((ItemStack)a3).itemDamage > ContainerRepair.access$100(a4.field_135068_e)) {
                ContainerRepair$2 containerRepair$2 = a4;
                ((ItemStack)a3).itemDamage -= ContainerRepair.access$100(containerRepair$2.field_135068_e);
                ContainerRepair.access$000(containerRepair$2.field_135068_e).setInventorySlotContents(1, (ItemStack)a3);
            } else {
                ContainerRepair.access$000(a4.field_135068_e).setInventorySlotContents(1, null);
            }
        } else {
            ContainerRepair.access$000(a4.field_135068_e).setInventorySlotContents(1, null);
        }
        a4.field_135068_e.materialCost = 0;
        a3 = a4.field_135071_a.getBlockState(a4.field_178174_b);
        if (!a.capabilities.isCreativeMode && !a4.field_135071_a.scheduledUpdatesAreImmediate && a3.getBlock() == Blocks.lever && a.getRNG().nextFloat() < 0.12f) {
            int a5 = (Integer)a3.getValue(BlockAnvil.DAMAGE);
            if (++a5 > 2) {
                ContainerRepair$2 containerRepair$2 = a4;
                containerRepair$2.field_135071_a.canLightningStrike(containerRepair$2.field_178174_b);
                a4.field_135071_a.playAuxSFX(1020, a4.field_178174_b, 0);
                return;
            }
            ContainerRepair$2 containerRepair$2 = a4;
            containerRepair$2.field_135071_a.setBlockState(containerRepair$2.field_178174_b, a3.withProperty(BlockAnvil.DAMAGE, Integer.valueOf(a5)), 2);
            a4.field_135071_a.playAuxSFX(1021, a4.field_178174_b, 0);
            return;
        }
        if (!a4.field_135071_a.scheduledUpdatesAreImmediate) {
            a4.field_135071_a.playAuxSFX(1021, a4.field_178174_b, 0);
        }
    }

    @Override
    public boolean isItemValid(ItemStack a) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerRepair$2(ContainerRepair containerRepair, IInventory iInventory, int n, int n2, int n3, World world, BlockPos blockPos) {
        void a;
        void a2;
        void a3;
        void a4;
        ContainerRepair$2 a5;
        ContainerRepair$2 containerRepair$2 = a5;
        containerRepair$2.field_135068_e = a4;
        containerRepair$2.field_135071_a = world;
        a5.field_178174_b = blockPos;
        super(iInventory, (int)a3, (int)a2, (int)a);
    }
}

