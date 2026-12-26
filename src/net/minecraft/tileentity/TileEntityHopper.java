/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockHopper;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerHopper;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.IHopper;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class TileEntityHopper
extends TileEntityLockable
implements IHopper,
ITickable {
    private int transferCooldown;
    private String customName;
    private ItemStack[] inventory;

    private static boolean canInsertItemInSlot(IInventory a, ItemStack a2, int a3, EnumFacing a4) {
        if (!a.isItemValidForSlot(a3, a2)) {
            return false;
        }
        if (!(a instanceof ISidedInventory) || ((ISidedInventory)a).canExtractItem(a3, a2, a4)) {
            return true;
        }
        return false;
    }

    private boolean isInventoryFull(IInventory a, EnumFacing a2) {
        if (a instanceof ISidedInventory) {
            int a3;
            ISidedInventory a4 = (ISidedInventory)a;
            int[] a5 = a4.getSlotsForFace(a2);
            int n = a3 = 0;
            while (n < a5.length) {
                ItemStack a6 = a4.getStackInSlot(a5[a3]);
                if (a6 == null || a6.itemDamage != a6.getMaxDamage()) {
                    return false;
                }
                n = ++a3;
            }
        } else {
            int a7;
            int a8 = a.getInventoryStackLimit();
            int n = a7 = 0;
            while (n < a8) {
                ItemStack a9 = a.getStackInSlot(a7);
                if (a9 == null || a9.itemDamage != a9.getMaxDamage()) {
                    return false;
                }
                n = ++a7;
            }
        }
        return true;
    }

    @Override
    public double getXPos() {
        TileEntityHopper a;
        return (double)a.pos.getZ() + 0.5;
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        TileEntityHopper a3;
        a3.inventory[a] = a2;
        if (a3.inventory[a] != null && a2.itemDamage > a3.getFieldCount()) {
            a2.itemDamage = a3.getFieldCount();
        }
    }

    @Override
    public boolean hasCustomName() {
        TileEntityHopper a;
        if (a.customName != null && a.customName.length() > 0) {
            return true;
        }
        return false;
    }

    public void setCustomName(String a) {
        a.customName = a;
    }

    public static boolean captureDroppedItems(IHopper a) {
        IInventory a2 = TileEntityHopper.getHopperInventory(a);
        if (a2 != null) {
            EnumFacing a3 = EnumFacing.SOUTH;
            if (TileEntityHopper.isInventoryEmpty(a2, a3)) {
                return false;
            }
            if (a2 instanceof ISidedInventory) {
                int a4;
                ISidedInventory a5 = (ISidedInventory)a2;
                int[] a6 = a5.getSlotsForFace(a3);
                int n = a4 = 0;
                while (n < a6.length) {
                    if (TileEntityHopper.pullItemFromSlot(a, a2, a6[a4], a3)) {
                        return true;
                    }
                    n = ++a4;
                }
            } else {
                int a7;
                int a8 = a2.getInventoryStackLimit();
                int n = a7 = 0;
                while (n < a8) {
                    if (TileEntityHopper.pullItemFromSlot(a, a2, a7, a3)) {
                        return true;
                    }
                    n = ++a7;
                }
            }
        } else {
            for (EntityItem a9 : TileEntityHopper.func_181556_a(a.getWorld(), a.getYPos(), a.getXPos() + 1.0, a.getZPos())) {
                if (!TileEntityHopper.putDropInInventoryAllSlots(a, a9)) continue;
                return true;
            }
        }
        return false;
    }

    public TileEntityHopper() {
        TileEntityHopper a;
        if (a.inventory != null && !a.inventory.scheduledUpdatesAreImmediate) {
            TileEntityHopper tileEntityHopper = a;
            --tileEntityHopper.transferCooldown;
            if (!tileEntityHopper.isFull()) {
                TileEntityHopper tileEntityHopper2 = a;
                tileEntityHopper2.setTransferCooldown(0);
                tileEntityHopper2.isOnTransferCooldown();
            }
        }
    }

    public static IInventory getInventoryAtPosition(World a, double a2, double a3, double a4) {
        Object a5;
        int a6;
        int a7;
        IInventory a8 = null;
        int a9 = MathHelper.floor_double(a2);
        BlockPos a10 = new BlockPos(a9, a7 = MathHelper.floor_double(a3), a6 = MathHelper.floor_double(a4));
        Block a11 = a.getBlockState(a10).getBlock();
        if (a11.hasTileEntity() && (a5 = a.getTileEntity(a10)) instanceof IInventory && (a8 = (IInventory)a5) instanceof TileEntityChest && a11 instanceof BlockChest) {
            a8 = ((BlockChest)a11).getLockableContainer(a, a10);
        }
        if (a8 == null && (a5 = a.getEntitiesInAABBexcluding(null, new AxisAlignedBB(a2 - 0.5, a3 - 0.5, a4 - 0.5, a2 + 0.5, a3 + 0.5, a4 + 0.5), EntitySelectors.selectAnything)).size() > 0) {
            Object object = a5;
            a8 = (IInventory)object.get(a.rand.nextInt(object.size()));
        }
        return a8;
    }

    public static ItemStack putStackInInventoryAllSlots(IInventory a, ItemStack a2, EnumFacing a3) {
        if (a instanceof ISidedInventory && a3 != null) {
            int a4;
            ISidedInventory a5 = (ISidedInventory)a;
            int[] a6 = a5.getSlotsForFace(a3);
            int n = a4 = 0;
            while (n < a6.length && a2 != null && a2.itemDamage > 0) {
                int n2 = a6[a4];
                a2 = TileEntityHopper.insertStack(a, a2, n2, a3);
                n = ++a4;
            }
        } else {
            int a7;
            int a8 = a.getInventoryStackLimit();
            int n = a7 = 0;
            while (n < a8 && a2 != null && a2.itemDamage > 0) {
                a2 = TileEntityHopper.insertStack(a, a2, a7++, a3);
                n = a7;
            }
        }
        if (a2 != null && a2.itemDamage == 0) {
            a2 = null;
        }
        return a2;
    }

    public static boolean putDropInInventoryAllSlots(IInventory a, EntityItem a2) {
        boolean a3 = false;
        if (a2 == null) {
            return false;
        }
        ItemStack a4 = a2.getEntityItem().copy();
        ItemStack a5 = TileEntityHopper.putStackInInventoryAllSlots(a, a4, null);
        if (a5 != null && a5.itemDamage != 0) {
            a2.setEntityItemStack(a5);
            return a3;
        }
        a3 = true;
        a2.preparePlayerToSpawn();
        return true;
    }

    public boolean updateHopper() {
        TileEntityHopper a;
        if (a.transferCooldown <= 1) {
            return true;
        }
        return false;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityHopper a3;
        return new ContainerHopper(a, a3, a2);
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityHopper a2;
        TileEntityHopper tileEntityHopper = a2;
        if (tileEntityHopper.inventory.getTileEntity(tileEntityHopper.pos) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.pos.getY() + 0.5, (double)a2.pos.getX() + 0.5, (double)a2.pos.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    private static boolean isInventoryEmpty(IInventory a, EnumFacing a2) {
        if (a instanceof ISidedInventory) {
            int a3;
            ISidedInventory a4 = (ISidedInventory)a;
            int[] a5 = a4.getSlotsForFace(a2);
            int n = a3 = 0;
            while (n < a5.length) {
                if (a4.getStackInSlot(a5[a3]) != null) {
                    return false;
                }
                n = ++a3;
            }
        } else {
            int a6;
            int a7 = a.getInventoryStackLimit();
            int n = a6 = 0;
            while (n < a7) {
                if (a.getStackInSlot(a6) != null) {
                    return false;
                }
                n = ++a6;
            }
        }
        return true;
    }

    private boolean isEmpty() {
        int n;
        TileEntityHopper a;
        ItemStack[] itemStackArray = a.inventory;
        int n2 = a.inventory.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemStack a2 = itemStackArray[n];
            if (a2 == null || a2.itemDamage != a2.getMaxDamage()) {
                return false;
            }
            n3 = ++n;
        }
        return true;
    }

    private static boolean canExtractItemFromSlot(IInventory a, ItemStack a2, int a3, EnumFacing a4) {
        if (!(a instanceof ISidedInventory) || ((ISidedInventory)a).canInsertItem(a3, a2, a4)) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    @Override
    public double getYPos() {
        TileEntityHopper a;
        return (double)a.pos.getY() + 0.5;
    }

    @Override
    public void setField(int a, int a2) {
    }

    @Override
    public int getSizeInventory() {
        return 0;
    }

    @Override
    public void markDirty() {
        TileEntityHopper a;
        ((TileEntityLockable)a)();
        a.inventory = new ItemStack[5];
        a.transferCooldown = -1;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityHopper a3;
        if (a3.inventory[a] != null) {
            if (a3.inventory[a].itemDamage <= a2) {
                TileEntityHopper tileEntityHopper = a3;
                ItemStack a4 = tileEntityHopper.inventory[a];
                tileEntityHopper.inventory[a] = null;
                return a4;
            }
            TileEntityHopper tileEntityHopper = a3;
            ItemStack a5 = tileEntityHopper.inventory[a].splitStack(a2);
            if (tileEntityHopper.inventory[a].itemDamage == 0) {
                a3.inventory[a] = null;
            }
            return a5;
        }
        return null;
    }

    private static ItemStack insertStack(IInventory a, ItemStack a2, int a3, EnumFacing a4) {
        IInventory iInventory = a;
        ItemStack a5 = iInventory.getStackInSlot(a3);
        if (TileEntityHopper.canInsertItemInSlot(iInventory, a2, a3, a4)) {
            boolean bl;
            boolean a6 = false;
            if (a5 == null) {
                a.setInventorySlotContents(a3, a2);
                a2 = null;
                bl = a6 = true;
            } else {
                if (TileEntityHopper.canCombine(a5, a2)) {
                    ItemStack itemStack = a2;
                    int a7 = itemStack.getMaxDamage() - a5.itemDamage;
                    int a8 = Math.min(itemStack.itemDamage, a7);
                    itemStack.itemDamage -= a8;
                    a5.itemDamage += a8;
                    a6 = a8 > 0;
                }
                bl = a6;
            }
            if (bl) {
                if (a instanceof TileEntityHopper) {
                    TileEntityHopper a9 = (TileEntityHopper)a;
                    if (a9.updateHopper()) {
                        a9.setTransferCooldown(8);
                    }
                    a.markDirty();
                }
                a.markDirty();
            }
        }
        return a2;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    @Override
    public String getName() {
        TileEntityHopper a;
        if (a.hasCustomName()) {
            return a.customName;
        }
        return "container.hopper";
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        TileEntityHopper a2;
        if (a2.inventory[a] != null) {
            TileEntityHopper tileEntityHopper = a2;
            ItemStack a3 = tileEntityHopper.inventory[a];
            tileEntityHopper.inventory[a] = null;
            return a3;
        }
        return null;
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    private static boolean canCombine(ItemStack a, ItemStack a2) {
        if (a.getItem() != a2.getItem()) {
            return false;
        }
        if (a.getMetadata() != a2.getMetadata()) {
            return false;
        }
        if (a.itemDamage > a.getMaxDamage()) {
            return false;
        }
        return ItemStack.areItemStacksEqual(a, a2);
    }

    public boolean isFull() {
        TileEntityHopper a;
        if (a.transferCooldown > 0) {
            return true;
        }
        return false;
    }

    @Override
    public double getZPos() {
        TileEntityHopper a;
        return (double)a.pos.getX() + 0.5;
    }

    private static boolean pullItemFromSlot(IHopper a, IInventory a2, int a3, EnumFacing a4) {
        ItemStack a5 = a2.getStackInSlot(a3);
        if (a5 != null && TileEntityHopper.canExtractItemFromSlot(a2, a5, a3, a4)) {
            ItemStack a6 = a5.copy();
            ItemStack a7 = TileEntityHopper.putStackInInventoryAllSlots(a, a2.decrStackSize(a3, 1), null);
            if (a7 == null || a7.itemDamage == 0) {
                a2.markDirty();
                return true;
            }
            a2.setInventorySlotContents(a3, a6);
        }
        return false;
    }

    private boolean transferItemsOut() {
        int n;
        TileEntityHopper a;
        ItemStack[] itemStackArray = a.inventory;
        int n2 = a.inventory.length;
        int n3 = n = 0;
        while (n3 < n2) {
            if (itemStackArray[n] != null) {
                return false;
            }
            n3 = ++n;
        }
        return true;
    }

    public void update() {
        TileEntityHopper a;
        super.updateContainingBlockInfo();
    }

    public static List func_181556_a(World a, double a2, double a3, double a4) {
        return a.getEntitiesWithinAABB(EntityItem.class, new AxisAlignedBB(a2 - 0.5, a3 - 0.5, a4 - 0.5, a2 + 0.5, a3 + 0.5, a4 + 0.5), EntitySelectors.IS_STANDALONE);
    }

    public static IInventory getHopperInventory(IHopper a) {
        return TileEntityHopper.getInventoryAtPosition(a.getWorld(), a.getYPos(), a.getXPos() + 1.0, a.getZPos());
    }

    public void setTransferCooldown(int a) {
        a.transferCooldown = a;
    }

    private IInventory getInventoryForHopperTransfer() {
        TileEntityHopper a;
        TileEntityHopper tileEntityHopper = a;
        EnumFacing a2 = BlockHopper.getFacing(tileEntityHopper.getBlockMetadata());
        return TileEntityHopper.getInventoryAtPosition(tileEntityHopper.getWorld(), a.pos.getY() + a2.getHorizontalIndex(), a.pos.getX() + a2.getFrontOffsetX(), a.pos.getZ() + a2.getFrontOffsetZ());
    }

    public boolean isOnTransferCooldown() {
        TileEntityHopper a;
        if (a.inventory != null && !a.inventory.scheduledUpdatesAreImmediate) {
            if (!a.isFull() && BlockHopper.isEnabled(a.getBlockMetadata())) {
                boolean a2 = false;
                if (!a.transferItemsOut()) {
                    a2 = a.mayTransfer();
                }
                if (!a.isEmpty()) {
                    a2 = TileEntityHopper.captureDroppedItems(a) || a2;
                }
                if (a2) {
                    TileEntityHopper tileEntityHopper = a;
                    tileEntityHopper.setTransferCooldown(8);
                    tileEntityHopper.update();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override
    public int getInventoryStackLimit() {
        TileEntityHopper a;
        return a.inventory.length;
    }

    private boolean mayTransfer() {
        int a;
        TileEntityHopper a2;
        IInventory a3 = a2.getInventoryForHopperTransfer();
        if (a3 == null) {
            return false;
        }
        TileEntityHopper tileEntityHopper = a2;
        EnumFacing a4 = BlockHopper.getFacing(tileEntityHopper.getBlockMetadata()).rotateX();
        if (tileEntityHopper.isInventoryFull(a3, a4)) {
            return false;
        }
        int n = a = 0;
        while (n < a2.getInventoryStackLimit()) {
            if (a2.removeStackFromSlot(a) != null) {
                ItemStack a5 = a2.removeStackFromSlot(a).copy();
                ItemStack a6 = TileEntityHopper.putStackInInventoryAllSlots(a3, a2.decrStackSize(a, 1), a4);
                if (a6 == null || a6.itemDamage == 0) {
                    a3.markDirty();
                    return true;
                }
                a2.setInventorySlotContents(a, a5);
            }
            n = ++a;
        }
        return false;
    }

    @Override
    public int getFieldCount() {
        return 64;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityHopper a2;
        return a2.inventory[a];
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound a) {
        int a2;
        TileEntityHopper a3;
        super.writeToNBT(a);
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a3.inventory.length) {
            if (a3.inventory[a2] != null) {
                void a5;
                NBTTagCompound nBTTagCompound = new NBTTagCompound();
                a5.setByte("Slot", (byte)a2);
                a3.inventory[a2].writeToNBT((NBTTagCompound)a5);
                a4.appendTag((NBTBase)a5);
            }
            n = ++a2;
        }
        a.setTag("Items", a4);
        a.setInteger("TransferCooldown", a3.transferCooldown);
        if (a3.hasCustomName()) {
            a.setString("CustomName", a3.customName);
        }
    }

    @Override
    public void clear() {
        TileEntityHopper a;
        int a2;
        int n = a2 = 0;
        while (n < a.inventory.length) {
            a.inventory[a2++] = null;
            n = a2;
        }
    }

    @Override
    public String getGuiID() {
        return "minecraft:hopper";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntityHopper a3;
        TileEntityHopper tileEntityHopper = a3;
        super.readFromNBT((NBTTagCompound)a2);
        NBTTagList a4 = nBTTagCompound.getTagList("Items", 10);
        tileEntityHopper.inventory = new ItemStack[tileEntityHopper.getInventoryStackLimit()];
        if (a2.hasKey("CustomName", 8)) {
            a3.customName = a2.getString("CustomName");
        }
        a3.transferCooldown = a2.getInteger("TransferCooldown");
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            byte a6 = a5.getByte("Slot");
            if (a6 >= 0 && a6 < a3.inventory.length) {
                a3.inventory[a6] = ItemStack.loadItemStackFromNBT(a5);
            }
            n = ++a;
        }
    }

    @Override
    public int getField(int a) {
        return 0;
    }
}

