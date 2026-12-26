/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockBasePressurePlate;
import net.minecraft.block.BlockPressurePlate$Sensitivity;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.server.network.NetHandlerHandshakeTCP$1;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class BlockPressurePlate
extends BlockBasePressurePlate {
    private final BlockPressurePlate$Sensitivity sensitivity;
    public static final PropertyBool POWERED = PropertyBool.create("powered");

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public int computeRedstoneStrength(World a, BlockPos a2) {
        List list;
        List a3;
        BlockPressurePlate a4;
        AxisAlignedBB a5 = a4.getSensitiveAABB(a2);
        switch (NetHandlerHandshakeTCP$1.field_151291_a[a4.sensitivity.ordinal()]) {
            case 1: {
                list = a3 = a.getCollidingBoundingBoxes(null, a5);
                break;
            }
            case 2: {
                list = a3 = a.getEntitiesWithinAABB(EntityLivingBase.class, a5);
                break;
            }
            default: {
                return 0;
            }
        }
        if (!list.isEmpty()) {
            Iterator iterator = a3.iterator();
            while (iterator.hasNext()) {
                if (((Entity)iterator.next()).getAlwaysRenderNameTagForRender()) continue;
                return 15;
            }
        }
        return 0;
    }

    @Override
    public BlockState createBlockState() {
        BlockPressurePlate a;
        IProperty[] iPropertyArray = new IProperty[1];
        iPropertyArray[0] = POWERED;
        return new BlockState(a, iPropertyArray);
    }

    @Override
    public IBlockState setRedstoneStrength(IBlockState a, int a2) {
        return a.withProperty(POWERED, Boolean.valueOf(a2 > 0));
    }

    @Override
    public IBlockState getStateFromMeta(int a) {
        BlockPressurePlate a2;
        return a2.getDefaultState().withProperty(POWERED, Boolean.valueOf(a == 1));
    }

    @Override
    public int getRedstoneStrength(IBlockState a) {
        if (((Boolean)a.getValue(POWERED)).booleanValue()) {
            return 1;
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPressurePlate(Material material, BlockPressurePlate$Sensitivity blockPressurePlate$Sensitivity) {
        void a;
        BlockPressurePlate a2;
        BlockPressurePlate blockPressurePlate = a2;
        super((Material)a);
        blockPressurePlate.setDefaultState(blockPressurePlate.blockState.getBaseState().withProperty(POWERED, Boolean.valueOf(false)));
        blockPressurePlate.sensitivity = blockPressurePlate$Sensitivity;
    }

    @Override
    public int getMetaFromState(IBlockState a) {
        if (((Boolean)a.getValue(POWERED)).booleanValue()) {
            return 15;
        }
        return 0;
    }
}

