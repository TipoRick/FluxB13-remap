/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import java.util.List;
import java.util.Random;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerEnchantment$1;
import net.minecraft.inventory.ContainerEnchantment$2;
import net.minecraft.inventory.ContainerEnchantment$3;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class ContainerEnchantment
extends Container {
    public int xpSeed;
    private Random rand;
    public int[] enchantLevels;
    private BlockPos position;
    private World worldPointer;
    public int[] field_178151_h;
    public IInventory tableInventory;

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block13: {
            block18: {
                block17: {
                    block16: {
                        block15: {
                            block14: {
                                a = null;
                                a = (Slot)a.tableInventory.get(a);
                                if (a == null || !a.getHasStack()) break block13;
                                a = a.getStack();
                                a = a.copy();
                                if (a != 0) break block14;
                                if (!a.mergeItemStack(a, 2, 38, true)) {
                                    return null;
                                }
                                ** GOTO lbl67
                            }
                            if (a != 1) break block15;
                            if (!a.mergeItemStack(a, 2, 38, true)) {
                                return null;
                            }
                            ** GOTO lbl67
                        }
                        if (a.getItem() != Items.flint_and_steel || EnumDyeColor.byDyeDamage(a.getMetadata()) != EnumDyeColor.GREEN) break block16;
                        if (!a.mergeItemStack(a, (int)true, 2, true)) {
                            return null;
                        }
                        ** GOTO lbl67
                    }
                    if (((Slot)a.tableInventory.get(0)).getHasStack()) break block17;
                    if (((Slot)a.tableInventory.get(0)).isItemValid(a)) break block18;
                }
                return null;
            }
            if (!a.isItemEnchantable()) ** GOTO lbl-1000
            if (a.itemDamage == 1) {
                ((Slot)a.tableInventory.get(0)).putStack(a.copy());
                v0 = a;
                a.itemDamage = 0;
            } else lbl-1000:
            // 2 sources

            {
                if (a.itemDamage >= 1) {
                    ((Slot)a.tableInventory.get(0)).putStack(new ItemStack(a.getItem(), 1, a.getMetadata()));
                    --a.itemDamage;
                }
lbl67:
                // 6 sources

                v0 = a;
            }
            v1 = a;
            if (v0.itemDamage == 0) {
                v1.putStack(null);
                v2 = a;
            } else {
                v1.onSlotChanged();
                v2 = a;
            }
            if (v2.itemDamage == a.itemDamage) {
                return null;
            }
            a.onPickupFromSlot(a, a);
        }
        return a;
    }

    @Override
    public boolean enchantItem(EntityPlayer a, int a2) {
        ContainerEnchantment a3;
        ContainerEnchantment containerEnchantment = a3;
        ItemStack a4 = containerEnchantment.tableInventory.getStackInSlot(0);
        ItemStack a5 = containerEnchantment.tableInventory.getStackInSlot(1);
        int a6 = a2 + 1;
        if (!(a5 != null && a5.itemDamage >= a6 || a.capabilities.isCreativeMode)) {
            return false;
        }
        if (a3.field_178151_h[a2] > 0 && a4 != null && (a.flyToggleTimer >= a6 && a.flyToggleTimer >= a3.field_178151_h[a2] || a.capabilities.isCreativeMode)) {
            if (!a3.worldPointer.scheduledUpdatesAreImmediate) {
                ContainerEnchantment containerEnchantment2 = a3;
                List a7 = containerEnchantment2.func_178148_a(a4, a2, containerEnchantment2.field_178151_h[a2]);
                boolean a8 = a4.getItem() == Items.iron_axe;
                if (a7 != null) {
                    int a9;
                    a.addExperience(a6);
                    if (a8) {
                        a4(Items.enchanted_book);
                    }
                    int n = a9 = 0;
                    while (n < a7.size()) {
                        EnchantmentData a10 = (EnchantmentData)a7.get(a9);
                        if (a8) {
                            Items.enchanted_book.addEnchantment(a4, a10);
                        } else {
                            EnchantmentData enchantmentData = a10;
                            a4.addEnchantment(enchantmentData.enchantmentobj, enchantmentData.enchantmentLevel);
                        }
                        n = ++a9;
                    }
                    if (!a.capabilities.isCreativeMode) {
                        ItemStack itemStack = a5;
                        itemStack.itemDamage -= a6;
                        if (itemStack.itemDamage <= 0) {
                            a3.tableInventory.setInventorySlotContents(1, null);
                        }
                    }
                    a.triggerAchievement(StatList.field_181738_V);
                    ContainerEnchantment containerEnchantment3 = a3;
                    containerEnchantment3.tableInventory.markDirty();
                    a3.xpSeed = a.getScore();
                    a3.onCraftMatrixChanged(containerEnchantment3.tableInventory);
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerEnchantment a2;
        ContainerEnchantment containerEnchantment = a2;
        ICrafting iCrafting = a;
        super.onCraftGuiOpened(iCrafting);
        ICrafting iCrafting2 = a;
        ContainerEnchantment containerEnchantment2 = a2;
        ICrafting iCrafting3 = a;
        ContainerEnchantment containerEnchantment3 = a2;
        a.sendProgressBarUpdate(containerEnchantment3, 0, a2.field_178151_h[0]);
        iCrafting3.sendProgressBarUpdate(containerEnchantment3, 1, a2.field_178151_h[1]);
        iCrafting3.sendProgressBarUpdate(a2, 2, a2.field_178151_h[2]);
        a.sendProgressBarUpdate(containerEnchantment2, 3, a2.xpSeed & 0xFFFFFFF0);
        iCrafting2.sendProgressBarUpdate(containerEnchantment2, 4, a2.enchantLevels[0]);
        iCrafting2.sendProgressBarUpdate(a2, 5, a2.enchantLevels[1]);
        iCrafting.sendProgressBarUpdate(containerEnchantment, 6, a2.enchantLevels[2]);
    }

    public int getLapisAmount() {
        ContainerEnchantment a;
        ItemStack a2 = a.tableInventory.getStackInSlot(1);
        if (a2 == null) {
            return 0;
        }
        return a2.itemDamage;
    }

    public ContainerEnchantment(InventoryPlayer a, World a2) {
        a3(a, a2, BlockPos.ORIGIN);
        ContainerEnchantment a3;
    }

    @Override
    public void updateProgressBar(int a, int a2) {
        ContainerEnchantment a3;
        if (a >= 0) {
            if (a <= 2) {
                a3.field_178151_h[a] = a2;
                return;
            }
        }
        if (a == 3) {
            a3.xpSeed = a2;
            return;
        }
        if (a >= 4) {
            if (a <= 6) {
                a3.enchantLevels[a - 4] = a2;
                return;
            }
        }
        super.updateProgressBar(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void detectAndSendChanges() {
        int a;
        ContainerEnchantment a2;
        super.resetDrag();
        int n = a = 0;
        while (n < a2.inventoryItemStacks.size()) {
            void a3;
            ICrafting iCrafting = (ICrafting)a2.inventoryItemStacks.get(a);
            void v1 = a3;
            ContainerEnchantment containerEnchantment = a2;
            void v3 = a3;
            ContainerEnchantment containerEnchantment2 = a2;
            ContainerEnchantment containerEnchantment3 = a2;
            a3.sendProgressBarUpdate(containerEnchantment3, 0, containerEnchantment3.field_178151_h[0]);
            a3.sendProgressBarUpdate(containerEnchantment2, 1, a2.field_178151_h[1]);
            v3.sendProgressBarUpdate(containerEnchantment2, 2, a2.field_178151_h[2]);
            v3.sendProgressBarUpdate(a2, 3, a2.xpSeed & 0xFFFFFFF0);
            a3.sendProgressBarUpdate(containerEnchantment, 4, a2.enchantLevels[0]);
            v1.sendProgressBarUpdate(containerEnchantment, 5, a2.enchantLevels[1]);
            v1.sendProgressBarUpdate(a2, 6, a2.enchantLevels[2]);
            n = ++a;
        }
    }

    @Override
    public void onCraftMatrixChanged(IInventory a) {
        ContainerEnchantment a2;
        if (a == a2.tableInventory) {
            ItemStack a3 = a.getStackInSlot(0);
            if (a3 != null && a3.isItemDamaged()) {
                if (!a2.worldPointer.scheduledUpdatesAreImmediate) {
                    int a4;
                    int a5 = 0;
                    int n = a4 = -1;
                    while (true) {
                        int a6;
                        if (n > 1) break;
                        int n2 = a6 = -1;
                        while (true) {
                            if (n2 > 1) break;
                            if (a4 != 0 || a6 != 0) {
                                ContainerEnchantment containerEnchantment = a2;
                                if (containerEnchantment.worldPointer.isBlockFullCube(containerEnchantment.position.add(a6, 0, a4))) {
                                    ContainerEnchantment containerEnchantment2 = a2;
                                    if (containerEnchantment2.worldPointer.isBlockFullCube(containerEnchantment2.position.add(a6, 1, a4))) {
                                        ContainerEnchantment containerEnchantment3 = a2;
                                        if (containerEnchantment3.worldPointer.getBlockState(containerEnchantment3.position.add(a6 * 2, 0, a4 * 2)).getBlock() == Blocks.wall_banner) {
                                            ++a5;
                                        }
                                        ContainerEnchantment containerEnchantment4 = a2;
                                        if (containerEnchantment4.worldPointer.getBlockState(containerEnchantment4.position.add(a6 * 2, 1, a4 * 2)).getBlock() == Blocks.wall_banner) {
                                            ++a5;
                                        }
                                        if (a6 != 0 && a4 != 0) {
                                            ContainerEnchantment containerEnchantment5 = a2;
                                            if (containerEnchantment5.worldPointer.getBlockState(containerEnchantment5.position.add(a6 * 2, 0, a4)).getBlock() == Blocks.wall_banner) {
                                                ++a5;
                                            }
                                            ContainerEnchantment containerEnchantment6 = a2;
                                            if (containerEnchantment6.worldPointer.getBlockState(containerEnchantment6.position.add(a6 * 2, 1, a4)).getBlock() == Blocks.wall_banner) {
                                                ++a5;
                                            }
                                            ContainerEnchantment containerEnchantment7 = a2;
                                            if (containerEnchantment7.worldPointer.getBlockState(containerEnchantment7.position.add(a6, 0, a4 * 2)).getBlock() == Blocks.wall_banner) {
                                                ++a5;
                                            }
                                            ContainerEnchantment containerEnchantment8 = a2;
                                            if (containerEnchantment8.worldPointer.getBlockState(containerEnchantment8.position.add(a6, 1, a4 * 2)).getBlock() == Blocks.wall_banner) {
                                                ++a5;
                                            }
                                        }
                                    }
                                }
                            }
                            n2 = ++a6;
                        }
                        n = ++a4;
                    }
                    ContainerEnchantment containerEnchantment = a2;
                    containerEnchantment.rand.setSeed(containerEnchantment.xpSeed);
                    int n3 = a4 = 0;
                    while (true) {
                        if (n3 >= 3) break;
                        ContainerEnchantment containerEnchantment9 = a2;
                        ContainerEnchantment containerEnchantment10 = a2;
                        containerEnchantment9.field_178151_h[a4] = EnchantmentHelper.calcItemStackEnchantability(containerEnchantment10.rand, a4, a5, a3);
                        containerEnchantment10.enchantLevels[a4] = -1;
                        if (containerEnchantment9.field_178151_h[a4] < a4 + 1) {
                            a2.field_178151_h[a4] = 0;
                        }
                        n3 = ++a4;
                    }
                    int n4 = a4 = 0;
                    while (true) {
                        if (n4 >= 3) break;
                        if (a2.field_178151_h[a4] > 0) {
                            ContainerEnchantment containerEnchantment11 = a2;
                            List a7 = containerEnchantment11.func_178148_a(a3, a4, containerEnchantment11.field_178151_h[a4]);
                            if (a7 != null && !a7.isEmpty()) {
                                List list = a7;
                                EnchantmentData a8 = (EnchantmentData)list.get(a2.rand.nextInt(list.size()));
                                a2.enchantLevels[a4] = a8.enchantmentobj.effectId | a8.enchantmentLevel << 8;
                            }
                        }
                        n4 = ++a4;
                    }
                    a2.detectAndSendChanges();
                    return;
                }
            } else {
                int a9;
                int n = a9 = 0;
                while (true) {
                    if (n >= 3) break;
                    ContainerEnchantment containerEnchantment = a2;
                    containerEnchantment.field_178151_h[a9] = 0;
                    containerEnchantment.enchantLevels[a9++] = -1;
                    n = a9;
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    private List func_178148_a(ItemStack itemStack, int n, int n2) {
        void a;
        void a2;
        void a3;
        ContainerEnchantment a4;
        ContainerEnchantment containerEnchantment = a4;
        this.rand.setSeed(containerEnchantment.xpSeed + a3);
        List a5 = EnchantmentHelper.buildEnchantmentList(containerEnchantment.rand, (ItemStack)a2, (int)a);
        if (a2.getItem() == Items.iron_axe && a5 != null) {
            if (a5.size() > 1) {
                List list = a5;
                list.remove(a4.rand.nextInt(list.size()));
            }
        }
        return a5;
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerEnchantment a2;
        ContainerEnchantment containerEnchantment = a2;
        if (containerEnchantment.worldPointer.getBlockState(containerEnchantment.position).getBlock() != Blocks.stone_stairs) {
            return false;
        }
        if (a.getDistanceSq((double)a2.position.getY() + 0.5, (double)a2.position.getX() + 0.5, (double)a2.position.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerEnchantment a2;
        ContainerEnchantment containerEnchantment = a2;
        super.onContainerClosed(a);
        if (!containerEnchantment.worldPointer.scheduledUpdatesAreImmediate) {
            int a3;
            int n = a3 = 0;
            while (n < a2.tableInventory.getInventoryStackLimit()) {
                ItemStack a4 = a2.tableInventory.removeStackFromSlot(a3);
                if (a4 != null) {
                    a.dropPlayerItemWithRandomChoice(a4, false);
                }
                n = ++a3;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public ContainerEnchantment(InventoryPlayer inventoryPlayer, World world, BlockPos blockPos) {
        void a;
        int a2;
        void a3;
        void a4;
        ContainerEnchantment a5;
        ContainerEnchantment containerEnchantment = a5;
        ContainerEnchantment containerEnchantment2 = a5;
        ContainerEnchantment containerEnchantment3 = a5;
        containerEnchantment2.tableInventory = new ContainerEnchantment$1(a5, "Enchant", true, 2);
        ContainerEnchantment containerEnchantment4 = a5;
        containerEnchantment2.rand = new Random();
        containerEnchantment2.field_178151_h = new int[3];
        int[] nArray = new int[3];
        nArray[0] = -1;
        nArray[1] = -1;
        nArray[2] = -1;
        containerEnchantment.enchantLevels = nArray;
        containerEnchantment.worldPointer = a4;
        a5.position = a3;
        a5.xpSeed = inventoryPlayer.player.getScore();
        ContainerEnchantment containerEnchantment5 = a5;
        ContainerEnchantment containerEnchantment6 = a5;
        a5.addSlotToContainer(new ContainerEnchantment$2(containerEnchantment6, containerEnchantment6.tableInventory, 0, 15, 47));
        ContainerEnchantment containerEnchantment7 = a5;
        ContainerEnchantment containerEnchantment8 = a5;
        containerEnchantment8.addSlotToContainer(new ContainerEnchantment$3(containerEnchantment8, a5.tableInventory, 1, 35, 47));
        boolean bl = false;
        int n = a2;
        while (true) {
            int a6;
            if (n >= 3) break;
            int n2 = a6 = 0;
            while (true) {
                if (n2 >= 9) break;
                int n3 = a6 + a2 * 9 + 9;
                int n4 = 8 + a6 * 18;
                a5.addSlotToContainer(new Slot((IInventory)a, n3, n4, 84 + a2 * 18));
                n2 = ++a6;
            }
            n = ++a2;
        }
        int n5 = a2 = 0;
        while (true) {
            if (n5 >= 9) break;
            int n6 = a2++;
            a5.addSlotToContainer(new Slot((IInventory)a, n6, 8 + n6 * 18, 142));
            n5 = a2;
        }
    }
}

