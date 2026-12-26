/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.client.renderer.GlStateManager$1;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryLargeChest;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;

public class TileEntityChest
extends TileEntityLockable
implements ITickable,
IInventory {
    public TileEntityChest adjacentChestZNeg;
    public float lidAngle;
    public TileEntityChest adjacentChestXPos;
    private int numPlayersUsing;
    public boolean adjacentChestChecked;
    private String customName;
    public float prevLidAngle;
    private int ticksSinceSync;
    public TileEntityChest adjacentChestXNeg;
    public TileEntityChest adjacentChestZPos;
    public int cachedChestType;
    private ItemStack[] chestContents;

    @Override
    public int getSizeInventory() {
        TileEntityChest a;
        if (a.ticksSinceSync == -1) {
            if (a.chestContents == null || !(a.getBlockType() instanceof BlockChest)) {
                return 0;
            }
            a.ticksSinceSync = ((BlockChest)a.getBlockType()).chestType;
        }
        return a.ticksSinceSync;
    }

    public TileEntityChest() {
        TileEntityChest a;
        TileEntityChest tileEntityChest = a;
        tileEntityChest.clear();
        tileEntityChest.invalidate();
    }

    private boolean isChestAt(BlockPos a) {
        TileEntityChest a2;
        if (a2.chestContents == null) {
            return false;
        }
        Block a3 = a2.chestContents.getBlockState(a).getBlock();
        if (a3 instanceof BlockChest && ((BlockChest)a3).chestType == a2.getSizeInventory()) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityChest a2;
        TileEntityChest tileEntityChest = a2;
        if (tileEntityChest.chestContents.getTileEntity((BlockPos)((Object)tileEntityChest.adjacentChestXNeg)) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)((Vec3i)((Object)a2.adjacentChestXNeg)).getY() + 0.5, (double)((Vec3i)((Object)a2.adjacentChestXNeg)).getX() + 0.5, (double)((Vec3i)((Object)a2.adjacentChestXNeg)).getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean receiveClientEvent(int a, int a2) {
        TileEntityChest a3;
        if (a == 1) {
            a3.cachedChestType = a2;
            return true;
        }
        return super.receiveClientEvent(a, a2);
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        TileEntityChest a3;
        a3.chestContents[a] = a2;
        if (a3.chestContents[a] != null && a2.itemDamage > a3.getInventoryStackLimit()) {
            a2.itemDamage = a3.getInventoryStackLimit();
        }
        a3.markDirty();
    }

    @Override
    public int getInventoryStackLimit() {
        return 64;
    }

    @Override
    public void updateContainingBlockInfo() {
        float a;
        TileEntityChest a2;
        TileEntityChest tileEntityChest = a2;
        tileEntityChest.invalidate();
        int a3 = ((Vec3i)((Object)tileEntityChest.adjacentChestXNeg)).getY();
        int a4 = ((Vec3i)((Object)tileEntityChest.adjacentChestXNeg)).getX();
        int a5 = ((Vec3i)((Object)tileEntityChest.adjacentChestXNeg)).getZ();
        ++tileEntityChest.numPlayersUsing;
        if (!tileEntityChest.chestContents.scheduledUpdatesAreImmediate && a2.cachedChestType != 0) {
            if ((a2.numPlayersUsing + a3 + a4 + a5) % 200 == 0) {
                a2.cachedChestType = 0;
                a = 5.0f;
                for (EntityPlayer a6 : a2.chestContents.getEntitiesWithinAABB(EntityPlayer.class, new AxisAlignedBB((float)a3 - a, (float)a4 - a, (float)a5 - a, (float)(a3 + 1) + a, (float)(a4 + 1) + a, (float)(a5 + 1) + a))) {
                    IInventory a7;
                    if (!(a6.inventoryContainer instanceof ContainerChest) || (a7 = ((ContainerChest)a6.inventoryContainer).getLowerChestInventory()) != a2 && (!(a7 instanceof InventoryLargeChest) || !((InventoryLargeChest)a7).isPartOfLargeChest(a2))) continue;
                    ++a2.cachedChestType;
                }
            }
        }
        a2.prevLidAngle = a2.lidAngle;
        a = 0.1f;
        if (a2.cachedChestType > 0 && a2.lidAngle == 0.0f && a2.adjacentChestZNeg == null && a2.adjacentChestZPos == null) {
            double a8 = (double)a3 + 0.5;
            double a9 = (double)a5 + 0.5;
            if (a2.adjacentChestXNeg != null) {
                a9 += 0.5;
            }
            if (a2.adjacentChestXPos != null) {
                a8 += 0.5;
            }
            a2.chestContents.playSoundEffect(a8, (double)a4 + 0.5, a9, "random.chestopen", 0.5f, a2.chestContents.rand.nextFloat() * 0.1f + 0.9f);
        }
        if (a2.cachedChestType == 0 && a2.lidAngle > 0.0f || a2.cachedChestType > 0 && a2.lidAngle < 1.0f) {
            float a10;
            TileEntityChest tileEntityChest2;
            TileEntityChest tileEntityChest3 = a2;
            float a11 = tileEntityChest3.lidAngle;
            if (tileEntityChest3.cachedChestType > 0) {
                TileEntityChest tileEntityChest4 = a2;
                tileEntityChest2 = tileEntityChest4;
                tileEntityChest4.lidAngle += a;
            } else {
                TileEntityChest tileEntityChest5 = a2;
                tileEntityChest2 = tileEntityChest5;
                tileEntityChest5.lidAngle -= a;
            }
            if (tileEntityChest2.lidAngle > 1.0f) {
                a2.lidAngle = 1.0f;
            }
            if (a2.lidAngle < (a10 = 0.5f) && a11 >= a10 && a2.adjacentChestZNeg == null && a2.adjacentChestZPos == null) {
                double a12 = (double)a3 + 0.5;
                double a13 = (double)a5 + 0.5;
                if (a2.adjacentChestXNeg != null) {
                    a13 += 0.5;
                }
                if (a2.adjacentChestXPos != null) {
                    a12 += 0.5;
                }
                a2.chestContents.playSoundEffect(a12, (double)a4 + 0.5, a13, "random.chestclosed", 0.5f, a2.chestContents.rand.nextFloat() * 0.1f + 0.9f);
            }
            if (a2.lidAngle < 0.0f) {
                a2.lidAngle = 0.0f;
            }
        }
    }

    @Override
    public boolean hasCustomName() {
        TileEntityChest a;
        if (a.customName != null && a.customName.length() > 0) {
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void func_174910_a(TileEntityChest a, EnumFacing a2) {
        TileEntityChest a3;
        if (a.func_183000_F()) {
            a3.adjacentChestChecked = false;
            return;
        }
        if (!a3.adjacentChestChecked) return;
        switch (GlStateManager$1.field_179175_a[a2.ordinal()]) {
            case 1: {
                if (a3.adjacentChestZNeg == a) return;
                a3.adjacentChestChecked = false;
                return;
            }
            case 2: {
                if (a3.adjacentChestXNeg == a) return;
                a3.adjacentChestChecked = false;
                return;
            }
            case 3: {
                if (a3.adjacentChestXPos == a) return;
                a3.adjacentChestChecked = false;
                return;
            }
            case 4: {
                if (a3.adjacentChestZPos == a) return;
                a3.adjacentChestChecked = false;
                return;
            }
        }
    }

    public void checkForAdjacentChests() {
        TileEntityChest a;
        ((TileEntityLockable)a)();
        a.chestContents = new ItemStack[27];
        a.ticksSinceSync = -1;
    }

    public int getChestType() {
        return 27;
    }

    @Override
    public void setField(int a, int a2) {
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityChest a3;
        if (a3.chestContents[a] != null) {
            if (a3.chestContents[a].itemDamage <= a2) {
                TileEntityChest tileEntityChest = a3;
                ItemStack a4 = tileEntityChest.chestContents[a];
                tileEntityChest.chestContents[a] = null;
                tileEntityChest.markDirty();
                return a4;
            }
            TileEntityChest tileEntityChest = a3;
            ItemStack a5 = tileEntityChest.chestContents[a].splitStack(a2);
            if (tileEntityChest.chestContents[a].itemDamage == 0) {
                a3.chestContents[a] = null;
            }
            a3.markDirty();
            return a5;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound a) {
        int a2;
        TileEntityChest a3;
        super.writeToNBT(a);
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a3.chestContents.length) {
            if (a3.chestContents[a2] != null) {
                void a5;
                NBTTagCompound nBTTagCompound = new NBTTagCompound();
                a5.setByte("Slot", (byte)a2);
                a3.chestContents[a2].writeToNBT((NBTTagCompound)a5);
                a4.appendTag((NBTBase)a5);
            }
            n = ++a2;
        }
        a.setTag("Items", a4);
        if (a3.hasCustomName()) {
            a.setString("CustomName", a3.customName);
        }
    }

    @Override
    public String getName() {
        return "minecraft:chest";
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityChest a3;
        return new ContainerChest(a, a3, a2);
    }

    public void update() {
        TileEntityChest a;
        int a2;
        int n = a2 = 0;
        while (n < a.chestContents.length) {
            a.chestContents[a2++] = null;
            n = a2;
        }
    }

    @Override
    public void openInventory(EntityPlayer a) {
        TileEntityChest a2;
        if (!a.isUser() && a2.getBlockType() instanceof BlockChest) {
            TileEntityChest tileEntityChest = a2;
            --tileEntityChest.cachedChestType;
            TileEntityChest tileEntityChest2 = a2;
            tileEntityChest.chestContents.addBlockEvent((BlockPos)((Object)a2.adjacentChestXNeg), tileEntityChest2.getBlockType(), 1, a2.cachedChestType);
            tileEntityChest2.chestContents.updateComparatorOutputLevel((BlockPos)((Object)a2.adjacentChestXNeg), a2.getBlockType());
            tileEntityChest.chestContents.updateComparatorOutputLevel(((BlockPos)((Object)a2.adjacentChestXNeg)).up(), a2.getBlockType());
        }
    }

    @Override
    public void closeInventory(EntityPlayer a) {
        if (!a.isUser()) {
            TileEntityChest a2;
            if (a2.cachedChestType < 0) {
                a2.cachedChestType = 0;
            }
            TileEntityChest tileEntityChest = a2;
            ++tileEntityChest.cachedChestType;
            TileEntityChest tileEntityChest2 = a2;
            tileEntityChest.chestContents.addBlockEvent((BlockPos)((Object)a2.adjacentChestXNeg), tileEntityChest2.getBlockType(), 1, a2.cachedChestType);
            tileEntityChest2.chestContents.updateComparatorOutputLevel((BlockPos)((Object)a2.adjacentChestXNeg), a2.getBlockType());
            tileEntityChest.chestContents.updateComparatorOutputLevel(((BlockPos)((Object)a2.adjacentChestXNeg)).up(), a2.getBlockType());
        }
    }

    public void setCustomName(String a) {
        a.customName = a;
    }

    @Override
    public String getGuiID() {
        TileEntityChest a;
        if (a.hasCustomName()) {
            return a.customName;
        }
        return "container.chest";
    }

    public TileEntityChest getAdjacentChest(EnumFacing a) {
        TileEntity a2;
        TileEntityChest a3;
        TileEntityChest tileEntityChest = a3;
        BlockPos a4 = ((BlockPos)((Object)tileEntityChest.adjacentChestXNeg)).offset(a);
        if (tileEntityChest.isChestAt(a4) && (a2 = a3.chestContents.getTileEntity(a4)) instanceof TileEntityChest) {
            TileEntityChest tileEntityChest2 = (TileEntityChest)a2;
            tileEntityChest2.func_174910_a(a3, a.rotateX());
            return tileEntityChest2;
        }
        return null;
    }

    @Override
    public void invalidate() {
        TileEntityChest a;
        if (!a.adjacentChestChecked) {
            TileEntityChest tileEntityChest = a;
            tileEntityChest.adjacentChestChecked = true;
            tileEntityChest.adjacentChestZPos = tileEntityChest.getAdjacentChest(EnumFacing.UP);
            tileEntityChest.adjacentChestXPos = tileEntityChest.getAdjacentChest(EnumFacing.EAST);
            tileEntityChest.adjacentChestZNeg = tileEntityChest.getAdjacentChest(EnumFacing.WEST);
            tileEntityChest.adjacentChestXNeg = tileEntityChest.getAdjacentChest(EnumFacing.NORTH);
        }
    }

    @Override
    public int getFieldCount() {
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntityChest a3;
        TileEntityChest tileEntityChest = a3;
        super.readFromNBT((NBTTagCompound)a2);
        NBTTagList a4 = nBTTagCompound.getTagList("Items", 10);
        tileEntityChest.chestContents = new ItemStack[tileEntityChest.getChestType()];
        if (a2.hasKey("CustomName", 8)) {
            a3.customName = a2.getString("CustomName");
        }
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            int a6 = a5.getByte("Slot") & 0xFF;
            if (a6 >= 0 && a6 < a3.chestContents.length) {
                a3.chestContents[a6] = ItemStack.loadItemStackFromNBT(a5);
            }
            n = ++a;
        }
    }

    @Override
    public int getField(int a) {
        return 0;
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public TileEntityChest(int n) {
        void a;
        TileEntityChest a2;
        a2.chestContents = new ItemStack[27];
        a2.ticksSinceSync = a;
    }

    @Override
    public void clear() {
        TileEntityChest a;
        ((TileEntityLockable)a)();
        a.adjacentChestChecked = false;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        TileEntityChest a2;
        return a2.chestContents[a];
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityChest a2;
        if (a2.chestContents[a] != null) {
            TileEntityChest tileEntityChest = a2;
            ItemStack a3 = tileEntityChest.chestContents[a];
            tileEntityChest.chestContents[a] = null;
            return a3;
        }
        return null;
    }
}

