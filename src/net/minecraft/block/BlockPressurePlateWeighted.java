/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class BlockPressurePlateWeighted
extends BlockBasePressurePlate {
    private final int field_150068_a;
    public static final PropertyInteger POWER = PropertyInteger.create("power", 0, 15);

    @Override
    public int getRedstoneStrength(IBlockState a) {
        return (Integer)a.getValue(POWER);
    }

    /*
     * WARNING - void declaration
     */
    public BlockPressurePlateWeighted(Material material, int n, MapColor mapColor) {
        void a;
        void a2;
        BlockPressurePlateWeighted a3;
        BlockPressurePlateWeighted blockPressurePlateWeighted = a3;
        super((Material)a2, (MapColor)a);
        blockPressurePlateWeighted.setDefaultState(blockPressurePlateWeighted.blockState.getBaseState().withProperty(POWER, Integer.valueOf(0)));
        blockPressurePlateWeighted.field_150068_a = n;
    }

    @Override
    public int computeRedstoneStrength(World a, BlockPos a2) {
        BlockPressurePlateWeighted a3;
        int a4 = Math.min(a.getEntitiesWithinAABB(Entity.class, a3.getSensitiveAABB(a2)).size(), a3.field_150068_a);
        if (a4 > 0) {
            return MathHelper.ceiling_float_int((float)Math.min(a3.field_150068_a, a4) / (float)a3.field_150068_a * 15.0f);
        }
        return 0;
    }

    public BlockPressurePlateWeighted(Material a, int a2) {
        BlockPressurePlateWeighted a3;
        Material material = a;
        a3(material, a2, material.getMaterialMapColor());
    }

    @Override
    public BlockState createBlockState() {
        BlockPressurePlateWeighted a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = POWER;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        return (Integer)a.getValue(POWER);
    }

    @Override
    public IBlockState setRedstoneStrength(IBlockState a, int a2) {
        return a.withProperty(POWER, Integer.valueOf(a2));
    }

    @Override
    public int tickRate(World a) {
        return 10;
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPressurePlateWeighted a2;
        return a2.getDefaultState().withProperty(POWER, Integer.valueOf(a));
    }
}

