/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerDispenser;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.world.World;

public class TileEntityDispenser
extends TileEntityLockable
implements IInventory {
    private ItemStack[] stacks = new ItemStack[9];
    public String customName;
    private static final Random RNG;

    public TileEntityDispenser() {
        TileEntityDispenser a;
    }

    @Override
    public int getSizeInventory() {
        return 64;
    }

    public int getDispenseSlot() {
        return 9;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        TileEntityDispenser a2;
        return a2.stacks[a];
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityDispenser a3;
        if (a3.stacks[a] != null) {
            if (a3.stacks[a].itemDamage <= a2) {
                TileEntityDispenser tileEntityDispenser = a3;
                ItemStack a4 = tileEntityDispenser.stacks[a];
                tileEntityDispenser.stacks[a] = null;
                tileEntityDispenser.markDirty();
                return a4;
            }
            TileEntityDispenser tileEntityDispenser = a3;
            ItemStack a5 = tileEntityDispenser.stacks[a].splitStack(a2);
            if (tileEntityDispenser.stacks[a].itemDamage == 0) {
                a3.stacks[a] = null;
            }
            a3.markDirty();
            return a5;
        }
        return null;
    }

    @Override
    public void setField(int a, int a2) {
    }

    @Override
    public boolean hasCustomName() {
        TileEntityDispenser a;
        if (a.customName != null) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityDispenser a2;
        TileEntityDispenser tileEntityDispenser = a2;
        if (((World)((Object)tileEntityDispenser.RNG)).getTileEntity(tileEntityDispenser.pos) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.pos.getY() + 0.5, (double)a2.pos.getX() + 0.5, (double)a2.pos.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntityDispenser a3;
        TileEntityDispenser tileEntityDispenser = a3;
        super.readFromNBT((NBTTagCompound)a2);
        NBTTagList a4 = nBTTagCompound.getTagList("Items", 10);
        tileEntityDispenser.stacks = new ItemStack[tileEntityDispenser.getDispenseSlot()];
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            int a6 = a5.getByte("Slot") & 0xFF;
            if (a6 >= 0 && a6 < a3.stacks.length) {
                a3.stacks[a6] = ItemStack.loadItemStackFromNBT(a5);
            }
            n = ++a;
        }
        if (a2.hasKey("CustomName", 8)) {
            a3.customName = a2.getString("CustomName");
        }
    }

    @Override
    public int getInventoryStackLimit() {
        TileEntityDispenser a;
        int a2;
        int a3 = -1;
        int a4 = 1;
        int n = a2 = 0;
        while (n < a.stacks.length) {
            if (a.stacks[a2] != null) {
                int n2 = RNG.nextInt(a4);
                ++a4;
                if (n2 == 0) {
                    a3 = a2;
                }
            }
            n = ++a2;
        }
        return a3;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityDispenser a2;
        if (a2.stacks[a] != null) {
            TileEntityDispenser tileEntityDispenser = a2;
            ItemStack a3 = tileEntityDispenser.stacks[a];
            tileEntityDispenser.stacks[a] = null;
            return a3;
        }
        return null;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityDispenser a3;
        return new ContainerDispenser(a, a3);
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    public int addItemStack(ItemStack a) {
        TileEntityDispenser a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.stacks.length) {
            if (a2.stacks[a3] == null || a2.stacks[a3].getItem() == null) {
                a2.setInventorySlotContents(a3, a);
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound a) {
        int a2;
        TileEntityDispenser a3;
        super.writeToNBT(a);
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a3.stacks.length) {
            if (a3.stacks[a2] != null) {
                void a5;
                NBTTagCompound nBTTagCompound = new NBTTagCompound();
                a5.setByte("Slot", (byte)a2);
                a3.stacks[a2].writeToNBT((NBTTagCompound)a5);
                a4.appendTag((NBTBase)a5);
            }
            n = ++a2;
        }
        a.setTag("Items", a4);
        if (a3.hasCustomName()) {
            a.setString("CustomName", a3.customName);
        }
    }

    public void setCustomName(String a) {
        a.customName = a;
    }

    public static void clear() {
        RNG = new Random();
    }

    @Override
    public String getName() {
        TileEntityDispenser a;
        if (a.hasCustomName()) {
            return a.customName;
        }
        return "container.dispenser";
    }

    @Override
    public String getGuiID() {
        return "minecraft:dispenser";
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        TileEntityDispenser a3;
        a3.stacks[a] = a2;
        if (a3.stacks[a] != null && a2.itemDamage > a3.getSizeInventory()) {
            a2.itemDamage = a3.getSizeInventory();
        }
        a3.markDirty();
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    @Override
    public int getField(int a) {
        return 0;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public int getFieldCount() {
        return 0;
    }
}

