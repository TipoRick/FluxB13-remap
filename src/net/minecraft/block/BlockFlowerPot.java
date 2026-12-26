/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.BlockDeadBush;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockFlowerPot$EnumFlowerType;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockTallGrass;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.StatCollector;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFlowerPot
extends BlockContainer {
    public static final PropertyInteger LEGACY_DATA;
    public static final PropertyEnum CONTENTS;

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        if (!World.doesBlockHaveSolidTopSurface(a, a2.up())) {
            BlockFlowerPot a5;
            World world = a;
            a5.dropBlockAsItem(world, a2, a3, 0);
            world.canLightningStrike(a2);
        }
    }

    @Override
    public boolean canPlaceBlockAt(World a, BlockPos a2) {
        BlockFlowerPot a3;
        if (super.canPlaceBlockAt(a, a2) && World.doesBlockHaveSolidTopSurface(a, a2.up())) {
            return true;
        }
        return false;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(LEGACY_DATA);
    }

    @Override
    public String getLocalizedName() {
        return StatCollector.translateToLocal("item.flowerPot.name");
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public TileEntity createNewTileEntity(World a, int a2) {
        void var3_17;
        TileEntityFlowerPot tileEntityFlowerPot;
        Object var3_3 = null;
        int a3 = 0;
        switch (a2) {
            case 1: {
                BlockFlower blockFlower = Blocks.red_flower;
                a3 = BlockFlower$EnumFlowerType.BLUE_ORCHID.getMeta();
                break;
            }
            case 2: {
                BlockFlower blockFlower = Blocks.yellow_flower;
                break;
            }
            case 3: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.OAK.getMetadata();
                break;
            }
            case 4: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.DARK_OAK.getMetadata();
                break;
            }
            case 5: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.BIRCH.getMetadata();
                break;
            }
            case 6: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.ACACIA.getMetadata();
                break;
            }
            case 7: {
                BlockBush blockBush = Blocks.brown_mushroom;
                break;
            }
            case 8: {
                BlockBush blockBush = Blocks.red_mushroom;
                break;
            }
            case 9: {
                BlockCactus blockCactus = Blocks.cactus;
                break;
            }
            case 10: {
                BlockDeadBush blockDeadBush = Blocks.deadbush;
                break;
            }
            case 11: {
                BlockTallGrass blockTallGrass = Blocks.tallgrass;
                a3 = BlockTallGrass$EnumType.FERN.getMeta();
                break;
            }
            case 12: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.SPRUCE.getMetadata();
                break;
            }
            case 13: {
                Block block = Blocks.wheat;
                a3 = BlockPlanks$EnumType.JUNGLE.getMetadata();
                break;
            }
        }
        tileEntityFlowerPot.setFlowerPotData(Item.getItemFromBlock((Block)var3_17), a3);
        return tileEntityFlowerPot;
    }

    @Override
    public int getDamageValue(World a, BlockPos a2) {
        BlockFlowerPot a3;
        TileEntityFlowerPot a4 = a3.getTileEntity(a, a2);
        if (a4 != null && a4.getFlowerPotItem() != null) {
            return a4.getFlowerPotData();
        }
        return 0;
    }

    @Override
    public BlockState createBlockState() {
        BlockFlowerPot a;
        IProperty[] iPropertyArray = new IProperty[2];
        iPropertyArray[0] = CONTENTS;
        iPropertyArray[1] = LEGACY_DATA;
        return new BlockState(a, iPropertyArray);
    }

    public static BlockFlowerPot() {
        LEGACY_DATA = PropertyInteger.create("legacy_data", 0, 15);
        CONTENTS = PropertyEnum.create("contents", BlockFlowerPot$EnumFlowerType.class);
    }

    @Override
    public void setBlockBoundsForItemRender() {
        BlockFlowerPot a;
        BlockFlowerPot blockFlowerPot = a;
        blockFlowerPot(Material.snow);
        blockFlowerPot.setDefaultState(blockFlowerPot.blockState.getBaseState().withProperty(CONTENTS, (Comparable)((Object)BlockFlowerPot$EnumFlowerType.PINK_TULIP)).withProperty(LEGACY_DATA, Integer.valueOf(0)));
        blockFlowerPot.<clinit>();
    }

    @Override
    public int colorMultiplier(IBlockAccess a, BlockPos a2, int a3) {
        Item a4;
        TileEntity a5 = a.getTileEntity(a2);
        if (a5 instanceof TileEntityFlowerPot && (a4 = ((TileEntityFlowerPot)a5).getFlowerPotItem()) instanceof ItemBlock) {
            return Block.getBlockFromItem(a4).colorMultiplier(a, a2, a3);
        }
        return 0xFFFFFF;
    }

    @Override
    public int getRenderType() {
        return 3;
    }

    @Override
    public boolean isOpaqueCube() {
        return false;
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        return Items.paper;
    }

    @Override
    public boolean isFlowerPot() {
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

    /*
     * WARNING - void declaration
     */
    @Override
    public void onBlockHarvested(World world, BlockPos blockPos, IBlockState iBlockState, EntityPlayer entityPlayer) {
        TileEntityFlowerPot a;
        void a2;
        void a3;
        void a4;
        void a5;
        BlockFlowerPot a6;
        super.onBlockHarvested((World)a5, (BlockPos)a4, (IBlockState)a3, (EntityPlayer)a2);
        if (entityPlayer.capabilities.isCreativeMode && (a = a6.getTileEntity((World)a5, (BlockPos)a4)) != null) {
            a(null, 0);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public IBlockState getActualState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        IBlockState iBlockState;
        TileEntityFlowerPot a4;
        Item a5;
        BlockFlowerPot$EnumFlowerType a6 = BlockFlowerPot$EnumFlowerType.PINK_TULIP;
        TileEntity a7 = a2.getTileEntity(a3);
        if (a7 instanceof TileEntityFlowerPot && (a5 = (a4 = (TileEntityFlowerPot)a7).getFlowerPotItem()) instanceof ItemBlock) {
            int a8 = a4.getFlowerPotData();
            Block a9 = Block.getBlockFromItem(a5);
            if (a9 == Blocks.wheat) {
                switch (BlockPlanks$EnumType.byMetadata(a8)) {
                    case OAK: {
                        a6 = BlockFlowerPot$EnumFlowerType.JUNGLE_SAPLING;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case DARK_OAK: {
                        a6 = BlockFlowerPot$EnumFlowerType.DANDELION;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case BIRCH: {
                        a6 = BlockFlowerPot$EnumFlowerType.RED_TULIP;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case ACACIA: {
                        a6 = BlockFlowerPot$EnumFlowerType.ALLIUM;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case SPRUCE: {
                        a6 = BlockFlowerPot$EnumFlowerType.ORANGE_TULIP;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case JUNGLE: {
                        a6 = BlockFlowerPot$EnumFlowerType.CACTUS;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                }
                a6 = BlockFlowerPot$EnumFlowerType.PINK_TULIP;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.tallgrass) {
                switch (a8) {
                    case 0: {
                        a6 = BlockFlowerPot$EnumFlowerType.OAK_SAPLING;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case 2: {
                        a6 = BlockFlowerPot$EnumFlowerType.HOUSTONIA;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                }
                a6 = BlockFlowerPot$EnumFlowerType.PINK_TULIP;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.yellow_flower) {
                a6 = BlockFlowerPot$EnumFlowerType.ACACIA_SAPLING;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.red_flower) {
                switch (BlockFlower$EnumFlowerType.getType(BlockFlower$EnumFlowerColor.YELLOW, a8)) {
                    case BLUE_ORCHID: {
                        a6 = BlockFlowerPot$EnumFlowerType.WHITE_TULIP;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case DANDELION: {
                        a6 = BlockFlowerPot$EnumFlowerType.MUSHROOM_BROWN;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case WHITE_TULIP: {
                        a6 = BlockFlowerPot$EnumFlowerType.DEAD_BUSH;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case POPPY: {
                        a6 = BlockFlowerPot$EnumFlowerType.OXEYE_DAISY;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case PINK_TULIP: {
                        a6 = BlockFlowerPot$EnumFlowerType.BIRCH_SAPLING;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case HOUSTONIA: {
                        a6 = BlockFlowerPot$EnumFlowerType.SPRUCE_SAPLING;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case ORANGE_TULIP: {
                        a6 = BlockFlowerPot$EnumFlowerType.POPPY;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case OXEYE_DAISY: {
                        a6 = BlockFlowerPot$EnumFlowerType.FERN;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                    case RED_TULIP: {
                        a6 = BlockFlowerPot$EnumFlowerType.MUSHROOM_RED;
                        iBlockState = a;
                        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
                    }
                }
                a6 = BlockFlowerPot$EnumFlowerType.PINK_TULIP;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.brown_mushroom) {
                a6 = BlockFlowerPot$EnumFlowerType.BLUE_ORCHID;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.red_mushroom) {
                a6 = BlockFlowerPot$EnumFlowerType.DARK_OAK_SAPLING;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.deadbush) {
                a6 = BlockFlowerPot$EnumFlowerType.OAK_SAPLING;
                iBlockState = a;
                return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
            }
            if (a9 == Blocks.cactus) {
                a6 = BlockFlowerPot$EnumFlowerType.EMPTY;
            }
        }
        iBlockState = a;
        return iBlockState.withProperty(CONTENTS, (Comparable)((Object)a6));
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        BlockFlowerPot a3;
        TileEntityFlowerPot a4 = a3.getTileEntity(a, a2);
        if (a4 != null && a4.getFlowerPotItem() != null) {
            return a4.getFlowerPotItem();
        }
        return Items.paper;
    }

    private TileEntityFlowerPot getTileEntity(World a, BlockPos a2) {
        TileEntity a3 = a.getTileEntity(a2);
        if (a3 instanceof TileEntityFlowerPot) {
            return (TileEntityFlowerPot)a3;
        }
        return null;
    }

    private boolean canNotContain(Block a, int a2) {
        if (a != Blocks.yellow_flower && a != Blocks.red_flower && a != Blocks.cactus && a != Blocks.red_mushroom && a != Blocks.brown_mushroom && a != Blocks.wheat && a != Blocks.deadbush) {
            if (a == Blocks.tallgrass && a2 == BlockTallGrass$EnumType.FERN.getMeta()) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override
    public void breakBlock(World a, BlockPos a2, IBlockState a3) {
        BlockFlowerPot a4;
        TileEntityFlowerPot a5 = a4.getTileEntity(a, a2);
        if (a5 != null && a5.getFlowerPotItem() != null) {
            BlockFlowerPot.spawnAsEntity(a, a2, new ItemStack(a5.getFlowerPotItem(), 1, a5.getFlowerPotData()));
        }
        super.breakBlock(a, a2, a3);
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        ItemStack a9 = a4.inventory.getItemStack();
        if (a9 != null && a9.getItem() instanceof ItemBlock) {
            BlockFlowerPot a10;
            TileEntityFlowerPot a11 = a10.getTileEntity(a, a2);
            if (a11 == null) {
                return false;
            }
            if (a11.getFlowerPotItem() != null) {
                return false;
            }
            Block a12 = Block.getBlockFromItem(a9.getItem());
            if (!a10.canNotContain(a12, a9.getMetadata())) {
                return false;
            }
            TileEntityFlowerPot tileEntityFlowerPot = a11;
            tileEntityFlowerPot(a9.getItem(), a9.getMetadata());
            tileEntityFlowerPot.updateContainingBlockInfo();
            EntityPlayer entityPlayer = a4;
            a.notifyLightSet(a2);
            entityPlayer.triggerAchievement(StatList.field_181737_U);
            if (!entityPlayer.capabilities.isCreativeMode) {
                if (--a9.itemDamage <= 0) {
                    EntityPlayer entityPlayer2 = a4;
                    entityPlayer2.inventory.setInventorySlotContents(entityPlayer2.inventory.currentItem, null);
                }
            }
            return true;
        }
        return false;
    }
}

