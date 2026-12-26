/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockSandStone
extends Block {
    public static final PropertyEnum TYPE = PropertyEnum.create("type", BlockSandStone$EnumType.class);

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockSandStone a2;
        return a2.getDefaultState().withProperty(TYPE, (Comparable)((Object)BlockSandStone$EnumType.byMetadata(a)));
    }

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockSandStone$EnumType)((Object)a.getValue(TYPE))).getMetadata();
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockSandStone$EnumType)((Object)a.getValue(TYPE))).getMetadata();
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return MapColor.adobeColor;
    }

    public BlockSandStone() {
        BlockSandStone a;
        BlockSandStone blockSandStone = a;
        super(Material.sponge);
        blockSandStone.setDefaultState(blockSandStone.blockState.getBaseState().withProperty(TYPE, (Comparable)((Object)BlockSandStone$EnumType.DEFAULT)));
        blockSandStone.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public BlockState createBlockState() {
        BlockSandStone a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = TYPE;
        return new BlockState(a, iPropertyArray);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockSandStone$EnumType[] blockSandStone$EnumTypeArray = BlockSandStone$EnumType.values();
        int n2 = blockSandStone$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockSandStone$EnumType blockSandStone$EnumType = blockSandStone$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }
}

