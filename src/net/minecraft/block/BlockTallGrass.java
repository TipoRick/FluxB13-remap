/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.IGrowable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ColorizerGrass;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockTallGrass
extends BlockBush
implements IGrowable {
    public static final PropertyEnum TYPE;

    @Override
    public BlockState createBlockState() {
        BlockTallGrass a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = TYPE;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int colorMultiplier(IBlockAccess a, BlockPos a2, int a3) {
        return a.getBiomeGenForCoords(a2).getFoliageColorAtPos(a2);
    }

    @Override
    public void harvestBlock(World a, EntityPlayer a2, BlockPos a3, IBlockState a4, TileEntity a5) {
        BlockTallGrass a6;
        if (!a.scheduledUpdatesAreImmediate && a2.getItemInUse() != null && a2.getItemInUse().getItem() == Items.shears) {
            a2.triggerAchievement(StatList.objectCraftStats[Block.getIdFromBlock(a6)]);
            BlockTallGrass.spawnAsEntity(a, a3, new ItemStack(Blocks.tallgrass, 1, ((BlockTallGrass$EnumType)((Object)a4.getValue(TYPE))).getMeta()));
            return;
        }
        super.harvestBlock(a, a2, a3, a4, a5);
    }

    @Override
    public boolean canGrow(World a, BlockPos a2, IBlockState a3, boolean a4) {
        if (a3.getValue(TYPE) != BlockTallGrass$EnumType.GRASS) {
            return true;
        }
        return false;
    }

    @Override
    public void grow(World a, Random a2, BlockPos a3, IBlockState a4) {
        BlockDoublePlant$EnumPlantType a5 = BlockDoublePlant$EnumPlantType.PAEONIA;
        if (a4.getValue(TYPE) == BlockTallGrass$EnumType.FERN) {
            a5 = BlockDoublePlant$EnumPlantType.SUNFLOWER;
        }
        if (Blocks.double_plant.canPlaceBlockAt(a, a3)) {
            Blocks.double_plant.placeAt(a, a3, a5, 2);
        }
    }

    public static BlockTallGrass() {
        TYPE = PropertyEnum.create("type", BlockTallGrass$EnumType.class);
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
    public int getRenderColor(IBlockState a) {
        BlockTallGrass a2;
        if (a.getBlock() != a2) {
            return super.damageDropped(a);
        }
        if ((BlockTallGrass$EnumType)((Object)a.getValue(TYPE)) == BlockTallGrass$EnumType.GRASS) {
            return 0xFFFFFF;
        }
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    @Override
    public int getDamageValue(World a, BlockPos a2) {
        IBlockState a3 = a.getBlockState(a2);
        return a3.getBlock().getStateId(a3);
    }

    @Override
    public Block$EnumOffsetType getOffsetType() {
        return Block$EnumOffsetType.XYZ;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        if (a2.nextInt(8) == 0) {
            return Items.mushroom_stew;
        }
        return null;
    }

    @Override
    public boolean canBlockStay(World a, BlockPos a2, IBlockState a3) {
        BlockTallGrass a4;
        return a4.canPlaceBlockOn(a.getBlockState(a2.up()).getBlock());
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockTallGrass a2;
        return a2.getDefaultState().withProperty(TYPE, (Comparable)((Object)BlockTallGrass$EnumType.byMetadata(a)));
    }

    @Override
    public boolean isReplaceable(World a, BlockPos a2) {
        return true;
    }

    @Override
    public int quantityDroppedWithBonus(int n, Random random) {
        return 1 + random.nextInt(n * 2 + 1);
    }

    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int a4;
        int n = a4 = 1;
        while (true) {
            if (n >= 3) break;
            a3.add(new ItemStack(a, 1, a4++));
            n = a4;
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockTallGrass$EnumType)((Object)a.getValue(TYPE))).getMeta();
    }

    @Override
    public boolean canUseBonemeal(World a, Random a2, BlockPos a3, IBlockState a4) {
        return true;
    }

    @Override
    public int getBlockColor() {
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }
}

