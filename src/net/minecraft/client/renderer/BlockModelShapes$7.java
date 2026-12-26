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
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.BlockStoneSlabNew;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockModelShapes$7
extends StateMapperBase {
    public final BlockModelShapes field_178138_a;

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        LinkedHashMap a2 = Maps.newLinkedHashMap((Map)a.getProperties());
        String a3 = BlockStoneSlabNew.VARIANT.getName((BlockStoneSlab$EnumType)a2.remove(BlockStoneSlabNew.VARIANT));
        a2.remove(BlockStoneSlabNew.SEAMLESS);
        String a4 = (Boolean)a.getValue(BlockStoneSlabNew.SEAMLESS) != false ? "all" : "normal";
        return new ModelResourceLocation(new StringBuilder().insert(0, a3).append("_double_slab").toString(), a4);
    }

    public BlockModelShapes$7(BlockModelShapes a) {
        BlockModelShapes$7 a2;
        a2.field_178138_a = a;
    }
}

