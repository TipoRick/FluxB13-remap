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
import net.minecraft.block.BlockStoneSlab;
import net.minecraft.block.BlockStoneSlabNew;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockModelShapes$6
extends StateMapperBase {
    public final BlockModelShapes field_178139_a;

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        LinkedHashMap a2 = Maps.newLinkedHashMap((Map)a.getProperties());
        String a3 = BlockStoneSlab.VARIANT.getName((BlockStoneSlabNew$EnumType)a2.remove(BlockStoneSlab.VARIANT));
        a2.remove(BlockStoneSlabNew.SEAMLESS);
        String a4 = (Boolean)a.getValue(BlockStoneSlab.SEAMLESS) != false ? "all" : "normal";
        return new ModelResourceLocation(new StringBuilder().insert(0, a3).append("_double_slab").toString(), a4);
    }

    public BlockModelShapes$6(BlockModelShapes a) {
        BlockModelShapes$6 a2;
        a2.field_178139_a = a;
    }
}

