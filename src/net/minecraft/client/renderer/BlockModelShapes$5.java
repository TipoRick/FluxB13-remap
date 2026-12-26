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
import net.minecraft.block.BlockDirt;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockModelShapes$5
extends StateMapperBase {
    public final BlockModelShapes field_178135_a;

    public BlockModelShapes$5(BlockModelShapes a) {
        BlockModelShapes$5 a2;
        a2.field_178135_a = a;
    }

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        BlockModelShapes$5 a2;
        LinkedHashMap a3 = Maps.newLinkedHashMap((Map)a.getProperties());
        String a4 = BlockDirt.VARIANT.getName((BlockDirt$DirtType)a3.remove(BlockDirt.VARIANT));
        if (BlockDirt$DirtType.COARSE_DIRT != a.getValue(BlockDirt.VARIANT)) {
            a3.remove(BlockDirt.SNOWY);
        }
        return new ModelResourceLocation(a4, a2.getPropertyString(a3));
    }
}

