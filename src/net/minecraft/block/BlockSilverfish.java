/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStone;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.S38PacketPlayerListItem$1;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockSilverfish
extends Block {
    public static final PropertyEnum VARIANT = PropertyEnum.create("variant", BlockSilverfish$EnumType.class);

    @Override
    public BlockState createBlockState() {
        BlockSilverfish a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }

    public static boolean canContainSilverfish(IBlockState a) {
        IBlockState iBlockState = a;
        Block a2 = iBlockState.getBlock();
        if (iBlockState == Blocks.torch.getDefaultState().withProperty(BlockStone.VARIANT, (Comparable)((Object)BlockStone$EnumType.STONE)) || a2 == Blocks.barrier || a2 == Blocks.lit_redstone_lamp) {
            return true;
        }
        return false;
    }

    public BlockSilverfish() {
        BlockSilverfish a;
        BlockSilverfish blockSilverfish = a;
        super(Material.air);
        blockSilverfish.setDefaultState(blockSilverfish.blockState.getBaseState().withProperty(VARIANT, (Comparable)((Object)BlockSilverfish$EnumType.CHISELED_STONEBRICK)));
        blockSilverfish.setHardness(0.0f);
        a.setCreativeTab(CreativeTabs.tabFood);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockSilverfish a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockSilverfish$EnumType.byMetadata(a)));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockSilverfish$EnumType[] blockSilverfish$EnumTypeArray = BlockSilverfish$EnumType.values();
        int n2 = blockSilverfish$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockSilverfish$EnumType blockSilverfish$EnumType = blockSilverfish$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }

    @Override
    public ItemStack createStackedBlock(IBlockState a) {
        switch (S38PacketPlayerListItem$1.field_179938_a[((BlockSilverfish$EnumType)((Object)a.getValue(VARIANT))).ordinal()]) {
            case 1: {
                return new ItemStack(Blocks.barrier);
            }
            case 2: {
                return new ItemStack(Blocks.lit_redstone_lamp);
            }
            case 3: {
                return new ItemStack(Blocks.lit_redstone_lamp, 1, BlockStoneBrick$EnumType.DEFAULT.getMetadata());
            }
            case 4: {
                return new ItemStack(Blocks.lit_redstone_lamp, 1, BlockStoneBrick$EnumType.CHISELED.getMetadata());
            }
            case 5: {
                return new ItemStack(Blocks.lit_redstone_lamp, 1, BlockStoneBrick$EnumType.CRACKED.getMetadata());
            }
        }
        return new ItemStack(Blocks.torch);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void dropBlockAsItemWithChance(World a, BlockPos a2, IBlockState a3, float a4, int a5) {
        if (!a.scheduledUpdatesAreImmediate && a.getGameRules().getBoolean("doTileDrops")) {
            void a6;
            EntitySilverfish entitySilverfish = new EntitySilverfish(a);
            void v0 = a6;
            v0.setLocationAndAngles((double)a2.getY() + 0.5, a2.getX(), (double)a2.getZ() + 0.5, 0.0f, 0.0f);
            a.spawnEntityInWorld((Entity)v0);
            a6.method2867();
        }
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockSilverfish$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public int getDamageValue(World a, BlockPos a2) {
        IBlockState a3 = a.getBlockState(a2);
        return a3.getBlock().getStateId(a3);
    }
}

