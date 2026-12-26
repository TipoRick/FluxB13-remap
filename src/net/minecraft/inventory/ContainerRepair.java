/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.inventory;

import java.util.Iterator;
import java.util.Map;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerRepair$1;
import net.minecraft.inventory.ContainerRepair$2;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ContainerRepair
extends Container {
    private int maximumCost;
    private BlockPos selfPosition;
    private String repairedItemName;
    private static final Logger logger = LogManager.getLogger();
    public int materialCost;
    private IInventory outputSlot;
    private IInventory inputSlots;
    private World theWorld;
    private final EntityPlayer thePlayer;

    @Override
    public void onCraftGuiOpened(ICrafting a) {
        ContainerRepair a2;
        ContainerRepair containerRepair = a2;
        ICrafting iCrafting = a;
        super.onCraftGuiOpened(iCrafting);
        iCrafting.sendProgressBarUpdate(containerRepair, 0, a2.materialCost);
    }

    /*
     * Enabled aggressive block sorting
     */
    public void updateRepairOutput() {
        int a;
        Map a2;
        ItemStack a3;
        ItemStack a4;
        int a5;
        int a6;
        int a7;
        ContainerRepair a8;
        block39: {
            ContainerRepair containerRepair;
            block38: {
                ItemStack a9;
                block37: {
                    ContainerRepair containerRepair2;
                    block31: {
                        block29: {
                            int a10;
                            int a11;
                            boolean a12;
                            block32: {
                                block33: {
                                    block30: {
                                        int a13;
                                        boolean a14 = false;
                                        boolean a15 = true;
                                        boolean a16 = true;
                                        boolean a17 = true;
                                        int a18 = 2;
                                        boolean a19 = true;
                                        boolean a20 = true;
                                        a9 = a8.outputSlot.getStackInSlot(0);
                                        a8.materialCost = 1;
                                        a7 = 0;
                                        a6 = 0;
                                        a5 = 0;
                                        if (a9 == null) {
                                            a8.inputSlots.setInventorySlotContents(0, null);
                                            a8.materialCost = 0;
                                            return;
                                        }
                                        a4 = a9.copy();
                                        a3 = a8.outputSlot.getStackInSlot(1);
                                        a2 = EnchantmentHelper.getEnchantments(a4);
                                        a12 = false;
                                        a6 = a6 + a9.getRepairCost() + (a3 == null ? 0 : a3.getRepairCost());
                                        a8.maximumCost = 0;
                                        if (a3 == null) break block29;
                                        a12 = a3.getItem() == Items.enchanted_book && Items.enchanted_book.getEnchantments(a3).getTagType() > 0;
                                        if (!a4.isItemStackDamageable() || !a4.getItem().getIsRepairable(a9, a3)) break block30;
                                        a = Math.min(a4.getMaxItemUseDuration(), a4.getItemDamage() / 4);
                                        if (a <= 0) {
                                            a8.inputSlots.setInventorySlotContents(0, null);
                                            a8.materialCost = 0;
                                            return;
                                        }
                                        int n = a;
                                        for (a13 = 0; n > 0 && a13 < a3.itemDamage; ++a7, ++a13) {
                                            ItemStack itemStack = a4;
                                            int a21 = itemStack.getMaxItemUseDuration() - a;
                                            itemStack.setItemDamage(a21);
                                            n = a = Math.min(itemStack.getMaxItemUseDuration(), a4.getItemDamage() / 4);
                                        }
                                        containerRepair2 = a8;
                                        a8.maximumCost = a13;
                                        break block31;
                                    }
                                    if (a12) break block32;
                                    if (a4.getItem() != a3.getItem()) break block33;
                                    if (a4.isItemStackDamageable()) break block32;
                                }
                                a8.inputSlots.setInventorySlotContents(0, null);
                                a8.materialCost = 0;
                                return;
                            }
                            if (a4.isItemStackDamageable() && !a12) {
                                int a22 = a9.getItemDamage() - a9.getMaxItemUseDuration();
                                int a23 = a3.getItemDamage() - a3.getMaxItemUseDuration();
                                ItemStack itemStack = a4;
                                a11 = a23 + itemStack.getItemDamage() * 12 / 100;
                                int a24 = a22 + a11;
                                a10 = itemStack.getItemDamage() - a24;
                                if (a10 < 0) {
                                    a10 = 0;
                                }
                                if (a10 < a4.getMetadata()) {
                                    a7 += 2;
                                    a4.setItemDamage(a10);
                                }
                            }
                            Map a25 = EnchantmentHelper.getEnchantments(a3);
                            Iterator a26 = a25.keySet().iterator();
                            while (a26.hasNext()) {
                                boolean bl;
                                int a27;
                                int a28;
                                block36: {
                                    boolean a29;
                                    Enchantment a30;
                                    block35: {
                                        block34: {
                                            a11 = (Integer)a26.next();
                                            a30 = Enchantment.getEnchantmentById(a11);
                                            if (a30 == null) continue;
                                            a10 = a2.containsKey(a11) ? (Integer)a2.get(a11) : 0;
                                            a28 = (Integer)a25.get(a11);
                                            a28 = a10 == a28 ? ++a28 : Math.max(a28, a10);
                                            a29 = a30.canApply(a9);
                                            if (a8.thePlayer.capabilities.isCreativeMode) break block34;
                                            if (a9.getItem() != Items.enchanted_book) break block35;
                                        }
                                        a29 = true;
                                    }
                                    Iterator a31 = a2.keySet().iterator();
                                    while (a31.hasNext()) {
                                        a27 = (Integer)a31.next();
                                        if (a27 == a11 || a30.canApplyTogether(Enchantment.getEnchantmentById(a27))) continue;
                                        ++a7;
                                        a29 = false;
                                    }
                                    if (!a29) continue;
                                    if (a28 > a30.getWeight()) {
                                        a28 = a30.getWeight();
                                    }
                                    a2.put(a11, a28);
                                    a27 = 0;
                                    switch (a30.getMinLevel()) {
                                        case 1: {
                                            a27 = 8;
                                            bl = a12;
                                            break block36;
                                        }
                                        case 2: {
                                            a27 = 4;
                                        }
                                        default: {
                                            break;
                                        }
                                        case 5: {
                                            a27 = 2;
                                            bl = a12;
                                            break block36;
                                        }
                                        case 10: {
                                            a27 = 1;
                                        }
                                    }
                                    bl = a12;
                                }
                                if (bl) {
                                    a27 = Math.max(1, a27 / 2);
                                }
                                a7 += a27 * a28;
                            }
                        }
                        containerRepair2 = a8;
                    }
                    if (!StringUtils.isBlank((CharSequence)containerRepair2.repairedItemName)) break block37;
                    if (!a9.hasEffect()) break block38;
                    a5 = 1;
                    a7 += a5;
                    containerRepair = a8;
                    a4.<clinit>();
                    break block39;
                }
                if (!a8.repairedItemName.equals(a9.getDisplayName())) {
                    a5 = 1;
                    a7 += a5;
                    a4.setStackDisplayName(a8.repairedItemName);
                }
            }
            containerRepair = a8;
        }
        containerRepair.materialCost = a6 + a7;
        if (a7 <= 0) {
            a4 = null;
        }
        if (a5 == a7 && a5 > 0) {
            if (a8.materialCost >= 40) {
                a8.materialCost = 39;
            }
        }
        if (a8.materialCost >= 40 && !a8.thePlayer.capabilities.isCreativeMode) {
            a4 = null;
        }
        if (a4 != null) {
            a = a4.getRepairCost();
            if (a3 != null && a < a3.getRepairCost()) {
                a = a3.getRepairCost();
            }
            a = a * 2 + 1;
            ItemStack itemStack = a4;
            itemStack.setRepairCost(a);
            EnchantmentHelper.setEnchantments(a2, itemStack);
        }
        ContainerRepair containerRepair = a8;
        containerRepair.inputSlots.setInventorySlotContents(0, a4);
        containerRepair.resetDrag();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public ItemStack transferStackInSlot(EntityPlayer a, int a) {
        block10: {
            block12: {
                block11: {
                    a = null;
                    a = (Slot)a.thePlayer.get(a);
                    if (a == null || !a.getHasStack()) break block10;
                    a = a.getStack();
                    a = a.copy();
                    if (a != 2) break block11;
                    if (!a.mergeItemStack(a, 3, 39, true)) {
                        return null;
                    }
                    a.onSlotChange(a, a);
                    v0 = a;
                    break block12;
                }
                if (a == 0) ** GOTO lbl-1000
                if (a != 1) {
                    if (a >= 3) {
                        if (a < 39) {
                            if (!a.mergeItemStack(a, (int)false, 2, false)) {
                                return null;
                            }
                        }
                    }
                } else if (!a.mergeItemStack(a, 3, 39, false)) {
                    return null;
                }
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

    /*
     * Unable to fully structure code
     */
    public void updateItemName(String var1_1) {
        a.repairedItemName = a;
        if (!a.getSlot(2).getHasStack()) ** GOTO lbl14
        a = a.getSlot(2).getStack();
        if (StringUtils.isBlank((CharSequence)a)) {
            v0 = a;
            a.<clinit>();
        } else {
            a.setStackDisplayName(a.repairedItemName);
lbl14:
            // 2 sources

            v0 = a;
        }
        v0.updateRepairOutput();
    }

    public ContainerRepair(InventoryPlayer a, World a2, EntityPlayer a3) {
        a4(a, a2, BlockPos.ORIGIN, a3);
        ContainerRepair a4;
    }

    /*
     * WARNING - void declaration
     */
    public ContainerRepair(InventoryPlayer inventoryPlayer, World world, BlockPos blockPos, EntityPlayer entityPlayer) {
        void a;
        int a2;
        void a3;
        void a4;
        InventoryCraftResult inventoryCraftResult;
        ContainerRepair a5;
        ContainerRepair containerRepair = a5;
        ContainerRepair containerRepair2 = a5;
        inventoryCraftResult.clear();
        containerRepair.inputSlots = inventoryCraftResult;
        ContainerRepair containerRepair3 = a5;
        containerRepair.outputSlot = new ContainerRepair$1(a5, "Repair", true, 2);
        containerRepair.selfPosition = a4;
        a5.theWorld = a3;
        a5.thePlayer = entityPlayer;
        ContainerRepair containerRepair4 = a5;
        a5.addSlotToContainer(new Slot(a5.outputSlot, 0, 27, 47));
        ContainerRepair containerRepair5 = a5;
        ContainerRepair containerRepair6 = a5;
        containerRepair6.addSlotToContainer(new Slot(containerRepair6.outputSlot, 1, 76, 47));
        ContainerRepair containerRepair7 = a5;
        ContainerRepair containerRepair8 = a5;
        containerRepair8.addSlotToContainer(new ContainerRepair$2(containerRepair8, a5.inputSlots, 2, 134, 47, (World)a3, (BlockPos)a4));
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

    @Override
    public void onCraftMatrixChanged(IInventory a) {
        ContainerRepair a2;
        ContainerRepair containerRepair = a2;
        IInventory iInventory = a;
        super.onCraftMatrixChanged(iInventory);
        if (iInventory == containerRepair.outputSlot) {
            a2.updateRepairOutput();
        }
    }

    @Override
    public void updateProgressBar(int a, int a2) {
        if (a == 0) {
            a.materialCost = a2;
        }
    }

    @Override
    public void onContainerClosed(EntityPlayer a) {
        ContainerRepair a2;
        ContainerRepair containerRepair = a2;
        super.onContainerClosed(a);
        if (!containerRepair.theWorld.scheduledUpdatesAreImmediate) {
            int a3;
            int n = a3 = 0;
            while (n < a2.outputSlot.getInventoryStackLimit()) {
                ItemStack a4 = a2.outputSlot.removeStackFromSlot(a3);
                if (a4 != null) {
                    a.dropPlayerItemWithRandomChoice(a4, false);
                }
                n = ++a3;
            }
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer a) {
        ContainerRepair a2;
        ContainerRepair containerRepair = a2;
        if (containerRepair.theWorld.getBlockState(containerRepair.selfPosition).getBlock() != Blocks.lever) {
            return false;
        }
        if (a.getDistanceSq((double)a2.selfPosition.getY() + 0.5, (double)a2.selfPosition.getX() + 0.5, (double)a2.selfPosition.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    public static int access$100(ContainerRepair a) {
        return a.maximumCost;
    }

    public static IInventory access$000(ContainerRepair a) {
        return a.outputSlot;
    }
}

