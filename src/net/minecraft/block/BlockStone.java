/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.StatCollector;

public class BlockStone
extends Block {
    public static final PropertyEnum VARIANT = PropertyEnum.create("variant", BlockStone$EnumType.class);

    @Override
    public int damageDropped(IBlockState a) {
        return ((BlockStone$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    public BlockStone() {
        BlockStone a;
        BlockStone blockStone = a;
        super(Material.sponge);
        blockStone.setDefaultState(blockStone.blockState.getBaseState().withProperty(VARIANT, (Comparable)((Object)BlockStone$EnumType.STONE)));
        blockStone.setCreativeTab(CreativeTabs.tabDecorations);
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockStone a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockStone$EnumType.byMetadata(a)));
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockStone$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockStone$EnumType[] blockStone$EnumTypeArray = BlockStone$EnumType.values();
        int n2 = blockStone$EnumTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a4;
            BlockStone$EnumType blockStone$EnumType = blockStone$EnumTypeArray[n];
            a3.add(new ItemStack(a, 1, a4.getMetadata()));
            n3 = ++n;
        }
    }

    @Override
    public MapColor getMapColor(IBlockState a) {
        return ((BlockStone$EnumType)((Object)a.getValue(VARIANT))).func_181072_c();
    }

    @Override
    public String getLocalizedName() {
        BlockStone a;
        return StatCollector.translateToLocal(new StringBuilder().insert(0, a.getLocalizedName()).append(".").append(BlockStone$EnumType.STONE.getName()).append(".name").toString());
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        if (a.getValue(VARIANT) == BlockStone$EnumType.STONE) {
            return Item.getItemFromBlock(Blocks.barrier);
        }
        return Item.getItemFromBlock(Blocks.torch);
    }

    @Override
    public BlockState createBlockState() {
        BlockStone a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }
}

