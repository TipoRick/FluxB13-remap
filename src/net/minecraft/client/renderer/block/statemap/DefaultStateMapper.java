/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.statemap;

import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;

public class DefaultStateMapper
extends StateMapperBase {
    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        DefaultStateMapper a2;
        return new ModelResourceLocation((ResourceLocation)Block.blockRegistry.getNameForObject(a.getBlock()), a2.getPropertyString((Map)a.getProperties()));
    }

    public DefaultStateMapper() {
        DefaultStateMapper a;
    }
}

