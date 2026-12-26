/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockHugeMushroom$EnumType;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class BlockHugeMushroom
extends Block {
    public static final PropertyEnum VARIANT = PropertyEnum.create("variant", BlockHugeMushroom$EnumType.class);
    private final Block smallBlock;

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public MapColor getMapColor(IBlockState a) {
        BlockHugeMushroom a2;
        switch ((BlockHugeMushroom$EnumType)((Object)a.getValue(VARIANT))) {
            case ALL_INSIDE: {
                return MapColor.sandColor;
            }
            case SOUTH_WEST: {
                return MapColor.adobeColor;
            }
            case WEST: {
                return MapColor.adobeColor;
            }
        }
        return super.getMapColor(a);
    }

    /*
     * WARNING - void declaration
     */
    public BlockHugeMushroom(Material material, MapColor mapColor, Block block) {
        void a;
        void a2;
        BlockHugeMushroom a3;
        BlockHugeMushroom blockHugeMushroom = a3;
        super((Material)a2, (MapColor)a);
        blockHugeMushroom.setDefaultState(blockHugeMushroom.blockState.getBaseState().withProperty(VARIANT, (Comparable)((Object)BlockHugeMushroom$EnumType.ALL_STEM)));
        blockHugeMushroom.smallBlock = block;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return ((BlockHugeMushroom$EnumType)((Object)a.getValue(VARIANT))).getMetadata();
    }

    @Override
    public Item getItem(World a, BlockPos a2) {
        BlockHugeMushroom a3;
        return Item.getItemFromBlock(a3.smallBlock);
    }

    @Override
    public Item getItemDropped(IBlockState a, Random a2, int a3) {
        BlockHugeMushroom a4;
        return Item.getItemFromBlock(a4.smallBlock);
    }

    @Override
    public BlockState createBlockState() {
        BlockHugeMushroom a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = VARIANT;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public IBlockState onBlockPlaced(World a, BlockPos a2, EnumFacing a3, float a4, float a5, float a6, int a7, EntityLivingBase a8) {
        BlockHugeMushroom a9;
        return a9.getDefaultState();
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockHugeMushroom a2;
        return a2.getDefaultState().withProperty(VARIANT, (Comparable)((Object)BlockHugeMushroom$EnumType.byMetadata(a)));
    }

    @Override
    public int quantityDropped(Random a) {
        return Math.max(0, a.nextInt(10) - 7);
    }
}

