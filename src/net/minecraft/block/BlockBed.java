/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed$EnumPartType;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayer$EnumStatus;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;

public class BlockBed
extends BlockDirectional {
    public static final PropertyBool OCCUPIED;
    public static final PropertyEnum PART;

    public static boolean hasRoomForPlayer(World a, BlockPos a2) {
        if (World.doesBlockHaveSolidTopSurface(a, a2.up()) && !a.getBlockState(a2).getBlock().getMaterial().getCanBurn() && !a.getBlockState(a2.east()).getBlock().getMaterial().getCanBurn()) {
            return true;
        }
        return false;
    }

    @Override
    public void onNeighborBlockChange(World a, BlockPos a2, IBlockState a3, Block a4) {
        BlockBed a5;
        EnumFacing a6 = (EnumFacing)((Object)a3.getValue(PART));
        if (a3.getValue(PART) == BlockBed$EnumPartType.FOOT) {
            if (a.getBlockState(a2.offset(a6.rotateX())).getBlock() != a5) {
                a.canLightningStrike(a2);
                return;
            }
        } else if (a.getBlockState(a2.offset(a6)).getBlock() != a5) {
            World world = a;
            world.canLightningStrike(a2);
            if (!world.scheduledUpdatesAreImmediate) {
                a5.dropBlockAsItem(a, a2, a3, 0);
            }
        }
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        return Items.ender_eye;
    }

    public BlockBed() {
        BlockBed a;
        BlockBed blockBed = a;
        super(Material.grass);
        blockBed.setDefaultState(blockBed.blockState.getBaseState().withProperty(PART, (Comparable)((Object)BlockBed$EnumPartType.HEAD)).withProperty(OCCUPIED, Boolean.valueOf(false)));
        blockBed.<clinit>();
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockBed a2;
        EnumFacing a3 = EnumFacing.getFront(a);
        if ((a & 8) > 0) {
            return a2.getDefaultState().withProperty(PART, (Comparable)((Object)BlockBed$EnumPartType.FOOT)).withProperty(PART, (Comparable)((Object)a3)).withProperty(OCCUPIED, Boolean.valueOf((a & 4) > 0));
        }
        return a2.getDefaultState().withProperty(PART, (Comparable)((Object)BlockBed$EnumPartType.HEAD)).withProperty(PART, (Comparable)((Object)a3));
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        if (a.getValue(PART) == BlockBed$EnumPartType.FOOT) {
            return null;
        }
        return Items.ender_eye;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        int a2 = 0;
        a2 = 0 | ((EnumFacing)((Object)a.getValue(PART))).getIndex();
        if (a.getValue(PART) == BlockBed$EnumPartType.FOOT) {
            a2 |= 8;
            if (((Boolean)a.getValue(OCCUPIED)).booleanValue()) {
                a2 |= 4;
            }
        }
        return a2;
    }

    @Override
    public IBlockState getActualState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        BlockBed a4;
        IBlockState a5;
        if (a.getValue(PART) == BlockBed$EnumPartType.HEAD && (a5 = a2.getBlockState(a3.offset((EnumFacing)((Object)a.getValue(PART))))).getBlock() == a4) {
            a = a.withProperty(OCCUPIED, a5.getValue(OCCUPIED));
        }
        return a;
    }

    public static void setBedBounds() {
        PART = PropertyEnum.create("part", BlockBed$EnumPartType.class);
        OCCUPIED = PropertyBool.create("occupied");
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.SOLID;
    }

    @Override
    public boolean onBlockActivated(World a, BlockPos a2, IBlockState a3, EntityPlayer a4, EnumFacing a5, float a6, float a7, float a8) {
        BlockBed a9;
        if (a.scheduledUpdatesAreImmediate) {
            return true;
        }
        if (a3.getValue(PART) != BlockBed$EnumPartType.FOOT && (a3 = a.getBlockState(a2 = a2.offset((EnumFacing)((Object)a3.getValue(PART))))).getBlock() != a9) {
            return true;
        }
        if (a.provider.isSkyColored() && a.getBiomeGenForCoords(a2) != BiomeGenBase.mesaPlateau) {
            Object a10;
            if (((Boolean)a3.getValue(OCCUPIED)).booleanValue()) {
                a10 = a9.getPlayerInBed(a, a2);
                if (a10 != null) {
                    a4.addChatComponentMessage(new ChatComponentTranslation("tile.bed.occupied", new Object[0]));
                    return true;
                }
                a3 = a3.withProperty(OCCUPIED, Boolean.valueOf(false));
                a.setBlockState(a2, a3, 4);
            }
            if ((a10 = a4.trySleep(a2)) == EntityPlayer$EnumStatus.TOO_FAR_AWAY) {
                a3 = a3.withProperty(OCCUPIED, Boolean.valueOf(true));
                a.setBlockState(a2, a3, 4);
                return true;
            }
            if (a10 == EntityPlayer$EnumStatus.NOT_POSSIBLE_HERE) {
                a4.addChatComponentMessage(new ChatComponentTranslation("tile.bed.noSleep", new Object[0]));
            } else if (a10 == EntityPlayer$EnumStatus.NOT_POSSIBLE_NOW) {
                a4.addChatComponentMessage(new ChatComponentTranslation("tile.bed.notSafe", new Object[0]));
            }
            return true;
        }
        a.canLightningStrike(a2);
        BlockPos a11 = a2.offset(((EnumFacing)((Object)a3.getValue(PART))).rotateX());
        if (a.getBlockState(a11).getBlock() == a9) {
            a.canLightningStrike(a11);
        }
        a.newExplosion(null, (double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, 5.0f, true, true);
        return true;
    }

    @Override
    public void setBlockBoundsBasedOnState(IBlockAccess a, BlockPos a2) {
        BlockBed a3;
        a3.<clinit>();
    }

    @Override
    public boolean isFullCube() {
        return false;
    }

    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        if (a3.getValue(PART) == BlockBed$EnumPartType.HEAD) {
            BlockBed a6;
            super.dropBlockAsItemWithChance(a, a2, a3, a4, 0);
        }
    }

    @Override
    public int getMobilityFlag() {
        return 1;
    }

    @Override
    public void onBlockHarvested(World a, BlockPos a2, IBlockState a3, EntityPlayer a4) {
        BlockBed a5;
        BlockPos a6;
        if (a4.capabilities.isCreativeMode && a3.getValue(PART) == BlockBed$EnumPartType.FOOT && a.getBlockState(a6 = a2.offset(((EnumFacing)((Object)a3.getValue(PART))).rotateX())).getBlock() == a5) {
            a.canLightningStrike(a6);
        }
    }

    @Override
    public BlockState createBlockState() {
        BlockBed a;
        IProperty[] iPropertyArray = new IProperty[3];
        iPropertyArray[0] = PART;
        iPropertyArray[1] = PART;
        iPropertyArray[2] = OCCUPIED;
        return new BlockState(a, iPropertyArray);
    }

    public static BlockPos getSafeExitLocation(World a, BlockPos a2, int a3) {
        int a4;
        EnumFacing a5 = (EnumFacing)((Object)a.getBlockState(a2).getValue(PART));
        BlockPos blockPos = a2;
        int a6 = blockPos.getY();
        int a7 = blockPos.getX();
        int a8 = blockPos.getZ();
        int n = a4 = 0;
        while (true) {
            if (n > true) break;
            int a9 = a6 - a5.getHorizontalIndex() * a4 - 1;
            int a10 = a8 - a5.getFrontOffsetZ() * a4 - 1;
            int a11 = a9 + 2;
            int a12 = a10 + 2;
            int n2 = a9;
            while (n2 <= a11) {
                int a13;
                int n3 = a10;
                while (n3 <= a12) {
                    int a14;
                    BlockPos a15 = new BlockPos(a13, a7, a14);
                    if (BlockBed.hasRoomForPlayer(a, a15)) {
                        if (a3 <= 0) {
                            return a15;
                        }
                        --a3;
                    }
                    n3 = ++a14;
                }
                n2 = ++a13;
            }
            n = ++a4;
        }
        return null;
    }

    @Override
    public boolean isOpaqueCube() {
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

    private EntityPlayer getPlayerInBed(World a, BlockPos a2) {
        for (EntityPlayer a3 : a.unloadedEntityList) {
            if (!a3.canTriggerWalking() || !a3.spawnChunk.equals(a2)) continue;
            return a3;
        }
        return null;
    }
}

