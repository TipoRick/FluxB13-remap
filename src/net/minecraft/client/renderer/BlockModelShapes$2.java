/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class BlockModelShapes$2
extends StateMapperBase {
    public final BlockModelShapes field_178136_a;

    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        return new ModelResourceLocation("dead_bush", "normal");
    }

    public BlockModelShapes$2(BlockModelShapes a) {
        BlockModelShapes$2 a2;
        a2.field_178136_a = a;
    }
}

