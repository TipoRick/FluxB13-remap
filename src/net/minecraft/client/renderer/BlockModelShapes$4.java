/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.BlockStem;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;

public class BlockModelShapes$4
extends StateMapperBase {
    public final BlockModelShapes field_178134_a;

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        BlockModelShapes$4 a2;
        IBlockState iBlockState = a;
        LinkedHashMap a3 = Maps.newLinkedHashMap((Map)iBlockState.getProperties());
        if (iBlockState.getValue(BlockStem.FACING) != EnumFacing.DOWN) {
            a3.remove(BlockStem.AGE);
        }
        return new ModelResourceLocation((ResourceLocation)Block.blockRegistry.getNameForObject(a.getBlock()), a2.getPropertyString(a3));
    }

    public BlockModelShapes$4(BlockModelShapes a) {
        BlockModelShapes$4 a2;
        a2.field_178134_a = a;
    }
}

