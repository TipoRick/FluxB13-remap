/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFurnace;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemTool;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class TileEntityFurnace
extends TileEntityLockable
implements ITickable,
ISidedInventory {
    private int furnaceBurnTime;
    private int currentItemBurnTime;
    private String furnaceCustomName;
    private static final int[] slotsTop;
    private int cookTime;
    private static final int[] slotsBottom;
    private static final int[] slotsSides;
    private ItemStack[] furnaceItemStacks;
    private int totalCookTime;

    @Override
    public ItemStack getStackInSlot(int a) {
        TileEntityFurnace a2;
        return a2.furnaceItemStacks[a];
    }

    @Override
    public boolean hasCustomName() {
        TileEntityFurnace a;
        if (a.cookTime > 0) {
            return true;
        }
        return false;
    }

    @Override
    public int[] getSlotsForFace(EnumFacing a) {
        if (a == EnumFacing.SOUTH) {
            return slotsSides;
        }
        if (a == EnumFacing.DOWN) {
            return slotsBottom;
        }
        return slotsTop;
    }

    @Override
    public String getName() {
        return "minecraft:furnace";
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setField(int a, int a2) {
        switch (a) {
            case 0: {
                a.cookTime = a2;
                return;
            }
            case 1: {
                a.totalCookTime = a2;
                return;
            }
            case 2: {
                a.currentItemBurnTime = a2;
                return;
            }
            case 3: {
                a.furnaceBurnTime = a2;
                return;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntityFurnace a3;
        TileEntityFurnace tileEntityFurnace = a3;
        super.readFromNBT((NBTTagCompound)a2);
        NBTTagList a4 = nBTTagCompound.getTagList("Items", 10);
        tileEntityFurnace.furnaceItemStacks = new ItemStack[tileEntityFurnace.getSizeInventory()];
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            byte a6 = a5.getByte("Slot");
            if (a6 >= 0 && a6 < a3.furnaceItemStacks.length) {
                a3.furnaceItemStacks[a6] = ItemStack.loadItemStackFromNBT(a5);
            }
            n = ++a;
        }
        TileEntityFurnace tileEntityFurnace2 = a3;
        void v3 = a2;
        a3.cookTime = v3.getShort("BurnTime");
        tileEntityFurnace2.currentItemBurnTime = v3.getShort("CookTime");
        tileEntityFurnace2.furnaceBurnTime = a2.getShort("CookTimeTotal");
        a3.totalCookTime = TileEntityFurnace.getItemBurnTime(a3.furnaceItemStacks[1]);
        if (a2.hasKey("CustomName", 8)) {
            a3.furnaceCustomName = a2.getString("CustomName");
        }
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        if (a == 2) {
            return false;
        }
        if (a != 1) {
            return true;
        }
        if (TileEntityFurnace.isItemFuel(a2) || SlotFurnaceFuel.isItemValid(a2)) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canInsertItem(int a, ItemStack a2, EnumFacing a3) {
        if (a3 == EnumFacing.SOUTH) {
            Item a4;
            if (a == 1 && (a4 = a2.getItem()) != Items.coal && a4 != Items.record_mall) {
                return false;
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound a) {
        int a2;
        TileEntityFurnace a3;
        NBTTagCompound nBTTagCompound = a;
        super.writeToNBT(nBTTagCompound);
        a.setShort("BurnTime", (short)a3.cookTime);
        nBTTagCompound.setShort("CookTime", (short)a3.currentItemBurnTime);
        nBTTagCompound.setShort("CookTimeTotal", (short)a3.furnaceBurnTime);
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a3.furnaceItemStacks.length) {
            if (a3.furnaceItemStacks[a2] != null) {
                void a5;
                NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
                a5.setByte("Slot", (byte)a2);
                a3.furnaceItemStacks[a2].writeToNBT((NBTTagCompound)a5);
                a4.appendTag((NBTBase)a5);
            }
            n = ++a2;
        }
        a.setTag("Items", a4);
        if (a3.isBurning()) {
            a.setString("CustomName", a3.furnaceCustomName);
        }
    }

    @Override
    public int getSizeInventory() {
        TileEntityFurnace a;
        return a.furnaceItemStacks.length;
    }

    public static boolean isItemFuel(ItemStack a) {
        if (TileEntityFurnace.getItemBurnTime(a) > 0) {
            return true;
        }
        return false;
    }

    @Override
    public String getGuiID() {
        TileEntityFurnace a;
        if (a.isBurning()) {
            return a.furnaceCustomName;
        }
        return "container.furnace";
    }

    public boolean isBurning() {
        TileEntityFurnace a;
        if (a.furnaceCustomName != null && a.furnaceCustomName.length() > 0) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityFurnace a2;
        if (a2.furnaceItemStacks[a] != null) {
            TileEntityFurnace tileEntityFurnace = a2;
            ItemStack a3 = tileEntityFurnace.furnaceItemStacks[a];
            tileEntityFurnace.furnaceItemStacks[a] = null;
            return a3;
        }
        return null;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    public static TileEntityFurnace() {
        int[] nArray = new int[1];
        nArray[0] = 0;
        slotsBottom = nArray;
        int[] nArray2 = new int[2];
        nArray2[0] = 2;
        nArray2[1] = 1;
        slotsSides = nArray2;
        int[] nArray3 = new int[1];
        nArray3[0] = 1;
        slotsTop = nArray3;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityFurnace a2;
        TileEntityFurnace tileEntityFurnace = a2;
        if (tileEntityFurnace.totalCookTime.getTileEntity((BlockPos)tileEntityFurnace.slotsBottom) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.slotsBottom.getY() + 0.5, (double)a2.slotsBottom.getX() + 0.5, (double)a2.slotsBottom.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int getField(int a) {
        switch (a) {
            case 0: {
                TileEntityFurnace a2;
                return a2.cookTime;
            }
            case 1: {
                TileEntityFurnace a2;
                return a2.totalCookTime;
            }
            case 2: {
                TileEntityFurnace a2;
                return a2.currentItemBurnTime;
            }
            case 3: {
                TileEntityFurnace a2;
                return a2.furnaceBurnTime;
            }
        }
        return 0;
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityFurnace a3;
        return new ContainerFurnace(a, a3);
    }

    @Override
    public int getInventoryStackLimit() {
        return 4;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityFurnace a3;
        if (a3.furnaceItemStacks[a] != null) {
            if (a3.furnaceItemStacks[a].itemDamage <= a2) {
                TileEntityFurnace tileEntityFurnace = a3;
                ItemStack a4 = tileEntityFurnace.furnaceItemStacks[a];
                tileEntityFurnace.furnaceItemStacks[a] = null;
                return a4;
            }
            TileEntityFurnace tileEntityFurnace = a3;
            ItemStack a5 = tileEntityFurnace.furnaceItemStacks[a].splitStack(a2);
            if (tileEntityFurnace.furnaceItemStacks[a].itemDamage == 0) {
                a3.furnaceItemStacks[a] = null;
            }
            return a5;
        }
        return null;
    }

    public int getCookTime(ItemStack a) {
        return 200;
    }

    public void update() {
        boolean a;
        TileEntityFurnace a2;
        block10: {
            boolean bl;
            block15: {
                boolean a3;
                block14: {
                    block12: {
                        block13: {
                            block11: {
                                TileEntityFurnace tileEntityFurnace = a2;
                                a3 = tileEntityFurnace.hasCustomName();
                                a = false;
                                if (tileEntityFurnace.hasCustomName()) {
                                    --a2.cookTime;
                                }
                                if (a2.totalCookTime.scheduledUpdatesAreImmediate) break block10;
                                if (a2.hasCustomName()) break block11;
                                if (a2.furnaceItemStacks[1] == null) break block12;
                                if (a2.furnaceItemStacks[0] == null) break block12;
                            }
                            if (!a2.hasCustomName() && a2.canSmelt()) {
                                a2.totalCookTime = a2.cookTime = TileEntityFurnace.getItemBurnTime(a2.furnaceItemStacks[1]);
                                if (a2.hasCustomName()) {
                                    a = true;
                                    if (a2.furnaceItemStacks[1] != null) {
                                        TileEntityFurnace tileEntityFurnace = a2;
                                        --tileEntityFurnace.furnaceItemStacks[1].itemDamage;
                                        if (tileEntityFurnace.furnaceItemStacks[1].itemDamage == 0) {
                                            ItemStack itemStack;
                                            TileEntityFurnace tileEntityFurnace2 = a2;
                                            Item a4 = tileEntityFurnace2.furnaceItemStacks[1].getItem().setFull3D();
                                            if (a4 != null) {
                                                ItemStack itemStack2;
                                                itemStack = itemStack2;
                                                itemStack2.setItem(a4);
                                            } else {
                                                itemStack = tileEntityFurnace2.furnaceItemStacks[1] = null;
                                            }
                                        }
                                    }
                                }
                            }
                            if (!a2.hasCustomName() || !a2.canSmelt()) break block13;
                            TileEntityFurnace tileEntityFurnace = a2;
                            ++tileEntityFurnace.currentItemBurnTime;
                            if (tileEntityFurnace.currentItemBurnTime != a2.furnaceBurnTime) break block14;
                            TileEntityFurnace tileEntityFurnace3 = a2;
                            tileEntityFurnace3.currentItemBurnTime = 0;
                            tileEntityFurnace3.furnaceBurnTime = tileEntityFurnace3.getCookTime(tileEntityFurnace3.furnaceItemStacks[0]);
                            tileEntityFurnace3.clear();
                            a = true;
                            bl = a3;
                            break block15;
                        }
                        a2.currentItemBurnTime = 0;
                        bl = a3;
                        break block15;
                    }
                    if (!a2.hasCustomName() && a2.currentItemBurnTime > 0) {
                        a2.currentItemBurnTime = MathHelper.clamp_int(a2.currentItemBurnTime - 2, 0, a2.furnaceBurnTime);
                    }
                }
                bl = a3;
            }
            if (bl != a2.hasCustomName()) {
                a = true;
                TileEntityFurnace tileEntityFurnace = a2;
                BlockFurnace.setState(a2.hasCustomName(), (World)tileEntityFurnace.totalCookTime, (BlockPos)tileEntityFurnace.slotsBottom);
            }
        }
        if (a) {
            a2.updateContainingBlockInfo();
        }
    }

    public static boolean isBurning(IInventory a) {
        if (a.getField(0) > 0) {
            return true;
        }
        return false;
    }

    public void smeltItem() {
        TileEntityFurnace a;
        int a2;
        int n = a2 = 0;
        while (n < a.furnaceItemStacks.length) {
            a.furnaceItemStacks[a2++] = null;
            n = a2;
        }
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        TileEntityFurnace a3;
        boolean a4 = a2 != null && a2.isItemStackEqual(a3.furnaceItemStacks[a]) && ItemStack.areItemStacksEqual(a2, a3.furnaceItemStacks[a]);
        a3.furnaceItemStacks[a] = a2;
        if (a3.furnaceItemStacks[a] != null && a2.itemDamage > a3.getFieldCount()) {
            a2.itemDamage = a3.getFieldCount();
        }
        if (a == 0 && !a4) {
            a3.furnaceBurnTime = a3.getCookTime(a2);
            a3.currentItemBurnTime = 0;
            a3.updateContainingBlockInfo();
        }
    }

    @Override
    public void clear() {
        TileEntityFurnace a;
        if (a.canSmelt()) {
            TileEntityFurnace tileEntityFurnace;
            ItemStack a2 = FurnaceRecipes.instance().getSmeltingResult(a.furnaceItemStacks[0]);
            if (a.furnaceItemStacks[2] == null) {
                TileEntityFurnace tileEntityFurnace2 = a;
                tileEntityFurnace = tileEntityFurnace2;
                tileEntityFurnace2.furnaceItemStacks[2] = a2.copy();
            } else {
                if (a.furnaceItemStacks[2].getItem() == a2.getItem()) {
                    ++a.furnaceItemStacks[2].itemDamage;
                }
                tileEntityFurnace = a;
            }
            if (tileEntityFurnace.furnaceItemStacks[0].getItem() == Item.getItemFromBlock(Blocks.red_mushroom_block)) {
                if (a.furnaceItemStacks[0].getMetadata() == 1) {
                    if (a.furnaceItemStacks[1] != null) {
                        if (a.furnaceItemStacks[1].getItem() == Items.record_mall) {
                            ItemStack itemStack;
                            ItemStack[] itemStackArray = a.furnaceItemStacks;
                            itemStack.setItem(Items.coal);
                            itemStackArray[1] = itemStack;
                        }
                    }
                }
            }
            TileEntityFurnace tileEntityFurnace3 = a;
            --tileEntityFurnace3.furnaceItemStacks[0].itemDamage;
            if (tileEntityFurnace3.furnaceItemStacks[0].itemDamage <= 0) {
                a.furnaceItemStacks[0] = null;
            }
        }
    }

    @Override
    public boolean canExtractItem(int a, ItemStack a2, EnumFacing a3) {
        TileEntityFurnace a4;
        return a4.isItemValidForSlot(a, a2);
    }

    public void setCustomInventoryName(String a) {
        a.furnaceCustomName = a;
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

    private boolean canSmelt() {
        TileEntityFurnace a;
        if (a.furnaceItemStacks[0] == null) {
            return false;
        }
        ItemStack a2 = FurnaceRecipes.instance().getSmeltingResult(a.furnaceItemStacks[0]);
        if (a2 == null) {
            return false;
        }
        if (a.furnaceItemStacks[2] == null) {
            return true;
        }
        if (!a.furnaceItemStacks[2].isItemStackEqual(a2)) {
            return false;
        }
        if (a.furnaceItemStacks[2].itemDamage < a.getFieldCount()) {
            if (a.furnaceItemStacks[2].itemDamage < a.furnaceItemStacks[2].getMaxDamage()) {
                return true;
            }
        }
        if (a.furnaceItemStacks[2].itemDamage < a2.getMaxDamage()) {
            return true;
        }
        return false;
    }

    public static int getItemBurnTime(ItemStack a) {
        if (a == null) {
            return 0;
        }
        Item a2 = a.getItem();
        if (a2 instanceof ItemBlock && Block.getBlockFromItem(a2) != Blocks.obsidian) {
            Block a3 = Block.getBlockFromItem(a2);
            if (a3 == Blocks.wooden_slab) {
                return 150;
            }
            if (a3.getMaterial() == Material.water) {
                return 300;
            }
            if (a3 == Blocks.noteblock) {
                return 16000;
            }
        }
        if (a2 instanceof ItemTool && ((ItemTool)a2).getToolMaterialName().equals("WOOD")) {
            return 200;
        }
        if (a2 instanceof ItemSword && ((ItemSword)a2).getToolMaterialName().equals("WOOD")) {
            return 200;
        }
        if (a2 instanceof ItemHoe && ((ItemHoe)a2).getMaterialName().equals("WOOD")) {
            return 200;
        }
        if (a2 == Items.golden_carrot) {
            return 100;
        }
        if (a2 == Items.slime_ball) {
            return 1600;
        }
        if (a2 == Items.diamond_pickaxe) {
            return 20000;
        }
        if (a2 == Item.getItemFromBlock(Blocks.wheat)) {
            return 100;
        }
        if (a2 == Items.bucket) {
            return 2400;
        }
        return 0;
    }

    @Override
    public int getFieldCount() {
        return 64;
    }
}

