/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.block.BlockQuartz;
import net.minecraft.block.BlockQuartz$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.ItemRenderer$1;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockModelShapes$1
extends StateMapperBase {
    public final BlockModelShapes field_178143_a;

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        BlockQuartz$EnumType a2 = (BlockQuartz$EnumType)((Object)a.getValue(BlockQuartz.VARIANT));
        switch (ItemRenderer$1.field_178094_a[a2.ordinal()]) {
            default: {
                return new ModelResourceLocation("quartz_block", "normal");
            }
            case 2: {
                return new ModelResourceLocation("chiseled_quartz_block", "normal");
            }
            case 3: {
                return new ModelResourceLocation("quartz_column", "axis=y");
            }
            case 4: {
                return new ModelResourceLocation("quartz_column", "axis=x");
            }
            case 5: 
        }
        return new ModelResourceLocation("quartz_column", "axis=z");
    }

    public BlockModelShapes$1(BlockModelShapes a) {
        BlockModelShapes$1 a2;
        a2.field_178143_a = a;
    }
}

