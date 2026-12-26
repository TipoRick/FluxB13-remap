/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;

public interface IBakedModel {
    public boolean isAmbientOcclusion();

    public TextureAtlasSprite getParticleTexture();

    public boolean isGui3d();

    public List getFaceQuads(EnumFacing var1);

    public boolean isBuiltInRenderer();

    public List getGeneralQuads();

    public ItemCameraTransforms getItemCameraTransforms();
}

