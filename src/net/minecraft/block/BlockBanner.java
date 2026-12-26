/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBanner
extends BlockContainer {
    public static final PropertyInteger ROTATION;
    public static final PropertyDirection FACING;

    /*
     * WARNING - void declaration
     */
    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        BlockBanner a6;
        TileEntity a7 = a.getTileEntity(a2);
        if (a7 instanceof TileEntityBanner) {
            void a8;
            ItemStack a9 = new ItemStack(Items.iron_ingot, 1, ((TileEntityBanner)a7).getBaseColor());
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            void v0 = a8;
            a7.readFromNBT((NBTTagCompound)v0);
            void v1 = a8;
            v1.removeTag("x");
            v1.removeTag("y");
            v0.removeTag("z");
            v0.removeTag("id");
            a9.setTagInfo("BlockEntityTag", (NBTBase)a8);
            BlockBanner.spawnAsEntity(a, a2, a9);
            return;
        }
        super.dropBlockAsItemWithChance(a, a2, a3, a4, a5);
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox(World a, BlockPos a2, IBlockState a3) {
        return null;
    }

    public static BlockBanner() {
        FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);
        ROTATION = PropertyInteger.create("rotation", 0, 15);
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        BlockBanner a3;
        if (!a3.func_181087_e(a, a2) && super.canPlaceBlockAt(a, a2)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void harvestBlock(World a, EntityPlayer a2, BlockPos a3, IBlockState a4, TileEntity a5) {
        BlockBanner a6;
        if (a5 instanceof TileEntityBanner) {
            void a7;
            TileEntityBanner a8 = (TileEntityBanner)a5;
            ItemStack a9 = new ItemStack(Items.iron_ingot, 1, ((TileEntityBanner)a5).getBaseColor());
            NBTTagCompound nBTTagCompound = new NBTTagCompound();
            TileEntityBanner.func_181020_a((NBTTagCompound)a7, a8.getBaseColor(), a8.func_181021_d());
            a9.setTagInfo("BlockEntityTag", (NBTBase)a7);
            BlockBanner.spawnAsEntity(a, a3, a9);
            return;
        }
        super.harvestBlock(a, a2, a3, a4, null);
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
    public TileEntity createNewTileEntity(World a, int a2) {
        TileEntityBanner tileEntityBanner;
        tileEntityBanner.initializeBannerData();
        return tileEntityBanner;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public AxisAlignedBB getSelectedBoundingBox(World world, BlockPos blockPos) {
        void a;
        void a2;
        BlockBanner a3;
        BlockBanner blockBanner = a3;
        blockBanner.setBlockBoundsBasedOnState((IBlockAccess)a2, (BlockPos)a);
        return super.getSelectedBoundingBox(world, (BlockPos)a);
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Items.iron_ingot;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public boolean isPassable(IBlockAccess a, BlockPos a2) {
        return true;
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.banner.white.name");
    }

    @Override
    public boolean func_181623_g() {
        return true;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.iron_ingot;
    }
}

