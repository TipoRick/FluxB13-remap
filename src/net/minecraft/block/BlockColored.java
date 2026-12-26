/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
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

public class BlockColored
extends Block {
    public static final PropertyEnum COLOR = PropertyEnum.create("color", EnumDyeColor.class);

    @Override
    public BlockState createBlockState() {
        BlockColored a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = COLOR;
        return new BlockState(a, iPropertyArray);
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
    public MapColor getMapColor(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMapColor();
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockColored a2;
        return a2.getDefaultState().withProperty(COLOR, (Comparable)((Object)EnumDyeColor.byMetadata(a)));
    }

    @Override
    public int damageDropped(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMetadata();
    }

    public BlockColored(Material a) {
        BlockColored a2;
        BlockColored blockColored = a2;
        super(a);
        blockColored.setDefaultState(blockColored.blockState.getBaseState().withProperty(COLOR, (Comparable)((Object)EnumDyeColor.RED)));
        blockColored.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((EnumDyeColor)((Object)a.getValue(COLOR))).getMetadata();
    }
}

