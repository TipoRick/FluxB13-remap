/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.inventory;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class InventoryHelper {
    private static final Random RANDOM;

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

    public static void dropInventoryItems(World a, BlockPos a2, IInventory a3) {
        InventoryHelper.func_180174_a(a, a2.getY(), a2.getX(), a2.getZ(), a3);
    }

    /*
     * WARNING - void declaration
     */
    private static void spawnItemStack(World a, double a2, double a3, double a4, ItemStack a5) {
        float a6 = RANDOM.nextFloat() * 0.8f + 0.1f;
        float a7 = RANDOM.nextFloat() * 0.8f + 0.1f;
        float a8 = RANDOM.nextFloat() * 0.8f + 0.1f;
        ItemStack itemStack = a5;
        while (itemStack.itemDamage > 0) {
            void a9;
            int a10 = RANDOM.nextInt(21) + 10;
            if (a10 > a5.itemDamage) {
                a10 = a5.itemDamage;
            }
            ItemStack itemStack2 = a5;
            itemStack2.itemDamage -= a10;
            EntityItem a11 = new EntityItem(a, a2 + (double)a6, a3 + (double)a7, a4 + (double)a8, new ItemStack(a5.getItem(), a10, a5.getMetadata()));
            if (itemStack2.isItemEnchantable()) {
                a11.getEntityItem().readFromNBT((NBTTagCompound)a5.getTagCompound().copy());
            }
            float f = 0.05f;
            itemStack = a5;
            a11.posY = RANDOM.nextGaussian() * (double)a9;
            a11.motionZ = RANDOM.nextGaussian() * (double)a9 + (double)0.2f;
            a11.prevPosX = RANDOM.nextGaussian() * (double)a9;
            a.spawnEntityInWorld(a11);
        }
    }

    static {
        RANDOM = new Random();
    }

    private static void func_180174_a(World a, double a2, double a3, double a4, IInventory a5) {
        int a6;
        int n = a6 = 0;
        while (n < a5.getInventoryStackLimit()) {
            ItemStack a7 = a5.getStackInSlot(a6);
            if (a7 != null) {
                InventoryHelper.spawnItemStack(a, a2, a3, a4, a7);
            }
            n = ++a6;
        }
    }

    public static void func_180176_a(World a, Entity a2, IInventory a3) {
        InventoryHelper.func_180174_a(a, a2.lastTickPosX, a2.motionY, a2.posZ, a3);
    }
}

