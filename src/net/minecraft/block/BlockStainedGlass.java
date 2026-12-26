/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockBeacon;
import net.minecraft.block.BlockBreakable;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.world.World;

public class BlockStainedGlass
extends BlockBreakable {
    public static final PropertyEnum COLOR = PropertyEnum.create("color", EnumDyeColor.class);

    @Override
    public int damageDropped(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMetadata();
    }

    @Override
    public boolean canSilkHarvest() {
        return false;
    }

    @Override
    public int quantityDropped(Random a) {
        return 0;
    }

    public BlockStainedGlass(Material a) {
        BlockStainedGlass a2;
        BlockStainedGlass blockStainedGlass = a2;
        super(a, false);
        blockStainedGlass.setDefaultState(blockStainedGlass.blockState.getBaseState().withProperty(COLOR, (Comparable)((Object)EnumDyeColor.RED)));
        blockStainedGlass.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockStainedGlass a2;
        return a2.getDefaultState().withProperty(COLOR, (Comparable)((Object)EnumDyeColor.byMetadata(a)));
    }

    @Override
    public void onBlockAdded(World a, BlockPos a2, IBlockState a3) {
        if (!a.scheduledUpdatesAreImmediate) {
            BlockBeacon.updateColorAsync(a, a2);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        EnumDyeColor[] enumDyeColorArray = EnumDyeColor.values();
        int n2 = enumDyeColorArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            EnumDyeColor enumDyeColor = enumDyeColorArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }

    @Override
    public boolean isFullCube() {
        return true;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMetadata();
    }

    @Override
    public BlockState createBlockState() {
        BlockStainedGlass a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = COLOR;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public EnumWorldBlockLayer getBlockLayer() {
        return EnumWorldBlockLayer.TRANSLUCENT;
    }

    @Override
    public void breakBlock(World a, BlockPos a2, IBlockState a3) {
        if (!a.scheduledUpdatesAreImmediate) {
            BlockBeacon.updateColorAsync(a, a2);
        }
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMapColor();
    }
}

