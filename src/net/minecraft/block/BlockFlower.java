/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.List;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockFlower$1;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public abstract class BlockFlower
extends BlockBush {
    public PropertyEnum type;

    @Override
    public int damageDropped(IBlockState a) {
        BlockFlower a2;
        return ((BlockFlower$EnumFlowerType)((Object)a.getValue(a2.getTypeProperty()))).getMeta();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void getSubBlocks(Item a, CreativeTabs a2, List a3) {
        int n;
        BlockFlower a4;
        BlockFlower$EnumFlowerType[] blockFlower$EnumFlowerTypeArray = BlockFlower$EnumFlowerType.getTypes(a4.getBlockType());
        int n2 = blockFlower$EnumFlowerTypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a5;
            BlockFlower$EnumFlowerType blockFlower$EnumFlowerType = blockFlower$EnumFlowerTypeArray[n];
            a3.add(new ItemStack(a, 1, a5.getMeta()));
            n3 = ++n;
        }
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        BlockFlower a2;
        return ((BlockFlower$EnumFlowerType)((Object)a.getValue(a2.getTypeProperty()))).getMeta();
    }

    public abstract BlockFlower$EnumFlowerColor getBlockType();

    public IProperty getTypeProperty() {
        BlockFlower a;
        if (a.type == null) {
            a.type = PropertyEnum.create("type", BlockFlower$EnumFlowerType.class, new BlockFlower$1(a));
        }
        return a.type;
    }

    @Override
    public Block$EnumOffsetType getOffsetType() {
        return Block$EnumOffsetType.NONE;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockFlower a2;
        return a2.getDefaultState().withProperty(a2.getTypeProperty(), (Comparable)((Object)BlockFlower$EnumFlowerType.getType(a2.getBlockType(), a)));
    }

    @Override
    public BlockState createBlockState() {
        BlockFlower a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = a.getTypeProperty();
        return new BlockState(a, iPropertyArray);
    }

    public BlockFlower() {
        BlockFlower a;
        BlockFlower blockFlower = this;
        BlockFlower blockFlower2 = a;
        blockFlower2.setDefaultState(blockFlower.blockState.getBaseState().withProperty(this.getTypeProperty(), (Comparable)((Object)(blockFlower2.getBlockType() == BlockFlower$EnumFlowerColor.YELLOW ? BlockFlower$EnumFlowerType.BLUE_ORCHID : BlockFlower$EnumFlowerType.ALLIUM))));
    }
}

