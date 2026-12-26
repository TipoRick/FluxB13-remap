/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BlockPlanks
extends Block {
    public static final PropertyEnum VARIANT = PropertyEnum.create("variant", BlockPlanks$EnumType.class);

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    public BlockPlanks() {
        BlockPlanks a;
        BlockPlanks blockPlanks = a;
        super(Material.water);
        blockPlanks.setDefaultState(blockPlanks.blockState.getBaseState().withProperty(VARIANT, (Comparable)((Object)BlockPlanks$EnumType.OAK)));
        blockPlanks.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPlanks a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockPlanks$EnumType.byMetadata(a)));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockPlanks$EnumType[] blockPlanks$EnumTypeArray = BlockPlanks$EnumType.values();
        int n2 = blockPlanks$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockPlanks$EnumType blockPlanks$EnumType = blockPlanks$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).func_181070_c();
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockPlanks$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public BlockState createBlockState() {
        BlockPlanks a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }
}

