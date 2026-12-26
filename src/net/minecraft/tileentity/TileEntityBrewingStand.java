/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.Arrays;
import java.util.List;
import net.minecraft.block.BlockBrewingStand;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionHelper;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;

public class TileEntityBrewingStand
extends TileEntityLockable
implements ITickable,
ISidedInventory {
    private String customName;
    private Item ingredientID;
    private int brewTime;
    private static final int[] inputSlots;
    private static final int[] outputSlots;
    private boolean[] filledSlots;
    private ItemStack[] brewingItemStacks;

    public void setName(String a) {
        a.customName = a;
    }

    @Override
    public Container createContainer(InventoryPlayer a, EntityPlayer a2) {
        TileEntityBrewingStand a3;
        return new ContainerBrewingStand(a, a3);
    }

    @Override
    public String getName() {
        TileEntityBrewingStand a;
        if (a.canBrew()) {
            return a.customName;
        }
        return "container.brewing";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        void a2;
        TileEntityBrewingStand a3;
        TileEntityBrewingStand tileEntityBrewingStand = a3;
        super.readFromNBT((NBTTagCompound)a2);
        NBTTagList a4 = nBTTagCompound.getTagList("Items", 10);
        tileEntityBrewingStand.brewingItemStacks = new ItemStack[tileEntityBrewingStand.getInventoryStackLimit()];
        int n = a = 0;
        while (n < a4.getTagType()) {
            NBTTagCompound a5 = a4.getCompoundTagAt(a);
            byte a6 = a5.getByte("Slot");
            if (a6 >= 0 && a6 < a3.brewingItemStacks.length) {
                a3.brewingItemStacks[a6] = ItemStack.loadItemStackFromNBT(a5);
            }
            n = ++a;
        }
        a3.brewTime = a2.getShort("BrewTime");
        if (a2.hasKey("CustomName", 8)) {
            a3.customName = a2.getString("CustomName");
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        int a;
        TileEntityBrewingStand a2;
        void a3;
        void v0 = a3;
        super.writeToNBT((NBTTagCompound)v0);
        v0.setShort("BrewTime", (short)a2.brewTime);
        NBTTagList a4 = new NBTTagList();
        int n = a = 0;
        while (n < a2.brewingItemStacks.length) {
            if (a2.brewingItemStacks[a] != null) {
                void a5;
                NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
                a5.setByte("Slot", (byte)a);
                a2.brewingItemStacks[a].writeToNBT((NBTTagCompound)a5);
                a4.appendTag((NBTBase)a5);
            }
            n = ++a;
        }
        a3.setTag("Items", a4);
        if (a2.canBrew()) {
            a3.setString("CustomName", a2.customName);
        }
    }

    public TileEntityBrewingStand() {
        boolean[] a;
        TileEntityBrewingStand tileEntityBrewingStand;
        TileEntityBrewingStand a2;
        block6: {
            block8: {
                block4: {
                    block7: {
                        block5: {
                            if (a2.brewTime <= 0) break block4;
                            TileEntityBrewingStand tileEntityBrewingStand2 = a2;
                            --tileEntityBrewingStand2.brewTime;
                            if (tileEntityBrewingStand2.brewTime != 0) break block5;
                            TileEntityBrewingStand tileEntityBrewingStand3 = a2;
                            tileEntityBrewingStand = tileEntityBrewingStand3;
                            tileEntityBrewingStand3.clear();
                            tileEntityBrewingStand3.updateContainingBlockInfo();
                            break block6;
                        }
                        if (a2.hasCustomName()) break block7;
                        TileEntityBrewingStand tileEntityBrewingStand4 = a2;
                        tileEntityBrewingStand = tileEntityBrewingStand4;
                        tileEntityBrewingStand4.brewTime = 0;
                        tileEntityBrewingStand4.updateContainingBlockInfo();
                        break block6;
                    }
                    TileEntityBrewingStand tileEntityBrewingStand5 = a2;
                    if (tileEntityBrewingStand5.ingredientID == tileEntityBrewingStand5.brewingItemStacks[3].getItem()) break block8;
                    TileEntityBrewingStand tileEntityBrewingStand6 = a2;
                    tileEntityBrewingStand = tileEntityBrewingStand6;
                    tileEntityBrewingStand6.brewTime = 0;
                    tileEntityBrewingStand6.updateContainingBlockInfo();
                    break block6;
                }
                if (a2.hasCustomName()) {
                    a2.brewTime = 400;
                    a2.ingredientID = a2.brewingItemStacks[3].getItem();
                }
            }
            tileEntityBrewingStand = a2;
        }
        if (!tileEntityBrewingStand.brewingItemStacks.scheduledUpdatesAreImmediate && !Arrays.equals(a = a2.func_174902_m(), a2.filledSlots)) {
            int a3;
            a2.filledSlots = a;
            IBlockState a4 = a2.brewingItemStacks.getBlockState(a2.getPos());
            if (!(a4.getBlock() instanceof BlockBrewingStand)) {
                return;
            }
            int n = a3 = 0;
            while (n < BlockBrewingStand.HAS_BOTTLE.length) {
                PropertyBool propertyBool = BlockBrewingStand.HAS_BOTTLE[a3];
                boolean bl = a[a3];
                a4 = a4.withProperty(propertyBool, Boolean.valueOf(bl));
                n = ++a3;
            }
            TileEntityBrewingStand tileEntityBrewingStand7 = a2;
            tileEntityBrewingStand7.brewingItemStacks.setBlockState((BlockPos)tileEntityBrewingStand7.inputSlots, a4, 2);
        }
    }

    @Override
    public int[] getSlotsForFace(EnumFacing a) {
        if (a == EnumFacing.DOWN) {
            return outputSlots;
        }
        return inputSlots;
    }

    @Override
    private boolean hasCustomName() {
        TileEntityBrewingStand a;
        if (a.brewingItemStacks[3] != null) {
            if (a.brewingItemStacks[3].itemDamage > 0) {
                int a2;
                ItemStack a3 = a.brewingItemStacks[3];
                if (!a3.getItem().hasEffect(a3)) {
                    return false;
                }
                boolean a4 = false;
                int n = a2 = 0;
                while (true) {
                    if (n >= 3) break;
                    if (a.brewingItemStacks[a2] != null && a.brewingItemStacks[a2].getItem() == Items.potionitem) {
                        TileEntityBrewingStand tileEntityBrewingStand = a;
                        int a5 = tileEntityBrewingStand.brewingItemStacks[a2].getMetadata();
                        int a6 = tileEntityBrewingStand.getPotionResult(a5, a3);
                        if (!ItemPotion.isEffectInstant(a5) && ItemPotion.isEffectInstant(a6)) {
                            a4 = true;
                            return true;
                        }
                        List a7 = Items.potionitem.getEffects(a5);
                        List a8 = Items.potionitem.getEffects(a6);
                        if (!(a5 > 0 && a7 == a8 || a7 != null && (a7.equals(a8) || a8 == null) || a5 == a6)) {
                            a4 = true;
                            return true;
                        }
                    }
                    n = ++a2;
                }
                return a4;
            }
        }
        return false;
    }

    @Override
    public int getSizeInventory() {
        return 1;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    @Override
    public boolean canInsertItem(int a, ItemStack a2, EnumFacing a3) {
        return true;
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        if (a == 3) {
            return a2.getItem().hasEffect(a2);
        }
        if (a2.getItem() == Items.potionitem || a2.getItem() == Items.reeds) {
            return true;
        }
        return false;
    }

    public void update() {
        TileEntityBrewingStand a;
        ((TileEntityLockable)a)();
        a.brewingItemStacks = new ItemStack[4];
    }

    @Override
    public int getInventoryStackLimit() {
        TileEntityBrewingStand a;
        return a.brewingItemStacks.length;
    }

    public static void brewPotions() {
        int[] nArray = new int[1];
        nArray[0] = 3;
        outputSlots = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 0;
        nArray2[1] = 1;
        nArray2[2] = 2;
        inputSlots = nArray2;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        TileEntityBrewingStand a3;
        if (a >= 0 && a < a3.brewingItemStacks.length) {
            TileEntityBrewingStand tileEntityBrewingStand = a3;
            ItemStack a4 = tileEntityBrewingStand.brewingItemStacks[a];
            tileEntityBrewingStand.brewingItemStacks[a] = null;
            return a4;
        }
        return null;
    }

    public boolean[] func_174902_m() {
        int a;
        boolean[] a2 = new boolean[3];
        int n = a = 0;
        while (true) {
            TileEntityBrewingStand a3;
            if (n >= 3) break;
            if (a3.brewingItemStacks[a] != null) {
                a2[a] = true;
            }
            n = ++a;
        }
        return a2;
    }

    @Override
    public String getGuiID() {
        return "minecraft:brewing_stand";
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        TileEntityBrewingStand a3;
        if (a >= 0 && a < a3.brewingItemStacks.length) {
            a3.brewingItemStacks[a] = a2;
        }
    }

    @Override
    public int getFieldCount() {
        return 64;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        TileEntityBrewingStand a2;
        TileEntityBrewingStand tileEntityBrewingStand = a2;
        if (tileEntityBrewingStand.brewingItemStacks.getTileEntity((BlockPos)tileEntityBrewingStand.inputSlots) != a2) {
            return false;
        }
        if (a.getDistanceSq((double)a2.inputSlots.getY() + 0.5, (double)a2.inputSlots.getX() + 0.5, (double)a2.inputSlots.getZ() + 0.5) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        TileEntityBrewingStand a2;
        if (a >= 0 && a < a2.brewingItemStacks.length) {
            TileEntityBrewingStand tileEntityBrewingStand = a2;
            ItemStack a3 = tileEntityBrewingStand.brewingItemStacks[a];
            tileEntityBrewingStand.brewingItemStacks[a] = null;
            return a3;
        }
        return null;
    }

    @Override
    private void clear() {
        TileEntityBrewingStand a;
        if (a.hasCustomName()) {
            int a2;
            ItemStack a3 = a.brewingItemStacks[3];
            int n = a2 = 0;
            while (true) {
                if (n >= 3) break;
                if (a.brewingItemStacks[a2] != null && a.brewingItemStacks[a2].getItem() == Items.potionitem) {
                    TileEntityBrewingStand tileEntityBrewingStand = a;
                    int a4 = tileEntityBrewingStand.brewingItemStacks[a2].getMetadata();
                    int a5 = tileEntityBrewingStand.getPotionResult(a4, a3);
                    List a6 = Items.potionitem.getEffects(a4);
                    List a7 = Items.potionitem.getEffects(a5);
                    if (a4 > 0 && a6 == a7 || a6 != null && (a6.equals(a7) || a7 == null)) {
                        if (!ItemPotion.isEffectInstant(a4) && ItemPotion.isEffectInstant(a5)) {
                            a.brewingItemStacks[a2].setItemDamage(a5);
                        }
                    } else if (a4 != a5) {
                        a.brewingItemStacks[a2].setItemDamage(a5);
                    }
                }
                n = ++a2;
            }
            TileEntityBrewingStand tileEntityBrewingStand = a;
            if (a3.getItem().isDamageable()) {
                ItemStack itemStack;
                ItemStack[] itemStackArray = tileEntityBrewingStand.brewingItemStacks;
                itemStack.setItem(a3.getItem().setFull3D());
                itemStackArray[3] = itemStack;
                return;
            }
            --tileEntityBrewingStand.brewingItemStacks[3].itemDamage;
            if (a.brewingItemStacks[3].itemDamage <= 0) {
                a.brewingItemStacks[3] = null;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void setField(int a, int a2) {
        switch (a) {
            case 0: {
                a.brewTime = a2;
                return;
            }
        }
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        TileEntityBrewingStand a2;
        if (a >= 0 && a < a2.brewingItemStacks.length) {
            return a2.brewingItemStacks[a];
        }
        return null;
    }

    public boolean canBrew() {
        TileEntityBrewingStand a;
        if (a.customName != null && a.customName.length() > 0) {
            return true;
        }
        return false;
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
    public boolean canExtractItem(int a, ItemStack a2, EnumFacing a3) {
        TileEntityBrewingStand a4;
        return a4.isItemValidForSlot(a, a2);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int getField(int a) {
        switch (a) {
            case 0: {
                TileEntityBrewingStand a2;
                return a2.brewTime;
            }
        }
        return 0;
    }

    private int getPotionResult(int a, ItemStack a2) {
        if (a2 == null) {
            return a;
        }
        if (a2.getItem().hasEffect(a2)) {
            return PotionHelper.applyIngredient(a, a2.getItem().getItemStackDisplayName(a2));
        }
        return a;
    }
}

