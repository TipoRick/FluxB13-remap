/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.BlockAnvil$Anvil;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockAnvil
extends BlockFalling {
    public static final PropertyInteger DAMAGE;
    public static final PropertyDirection FACING;

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, 0));
        a2.add(new ItemStack((Item)a, 1, 1));
        a2.add(new ItemStack((Item)a, 1, 2));
    }

    @Override
    public BlockState createBlockState() {
        BlockAnvil a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = FACING;
        iPropertyArray[1] = DAMAGE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockAnvil a9;
        EnumFacing a10 = a8.getHorizontalFacing().rotateYCCW();
        return super.onBlockPlaced(a, a2, a3, a4, a5, a6, a7, a8).withProperty(FACING, (Comparable)((Object)a10)).withProperty(DAMAGE, Integer.valueOf(a7 >> 2));
    }

    @Override
    public int damageDropped(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(FACING))).getIndex();
        return a2 |= (Integer)a.getValue(DAMAGE) << 2;
    }

    @Override
    public IBlockState getStateForEntityRender(IBlockState a) {
        BlockAnvil a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)EnumFacing.NORTH));
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void onEndFalling(World a, BlockPos a2) {
        a.playAuxSFX(1022, a2, 0);
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        if (!a.scheduledUpdatesAreImmediate) {
            a4.displayGui(new BlockAnvil$Anvil(a, a2));
        }
        return true;
    }

    public static BlockAnvil() {
        FACING = PropertyDirection.create("facing", EnumFacing$Plane.VERTICAL);
        DAMAGE = PropertyInteger.create("damage", 0, 2);
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockAnvil a3;
        if (((EnumFacing)((Object)a.getBlockState(a2).getValue(FACING))).getAxis() == EnumFacing$Axis.Y) {
            a3.setBlockBounds(0.0f, 0.0f, 0.125f, 1.0f, 1.0f, 0.875f);
            return;
        }
        a3.setBlockBounds(0.125f, 0.0f, 0.0f, 0.875f, 1.0f, 1.0f);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(DAMAGE);
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public void onStartFalling(EntityFallingBlock a) {
        a.setHurtEntities(true);
    }

    @Override
    public boolean shouldSideBeRendered(IBlockAccess a, BlockPos a2, EnumFacing a3) {
        return true;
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
    public IBlockState getStateFromMeta(int a) {
        BlockAnvil a2;
        return a2.getDefaultState().withProperty(FACING, (Comparable)((Object)EnumFacing.getFront(a & 3))).withProperty(DAMAGE, Integer.valueOf((a & 0xF) >> 2));
    }
}

