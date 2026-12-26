/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.EnumFacing;

public class BuiltInModel
implements IBakedModel {
    private ItemCameraTransforms cameraTransforms;

    @Override
    public boolean isAmbientOcclusion() {
        return true;
    }

    public BuiltInModel(ItemCameraTransforms itemCameraTransforms) {
        BuiltInModel a;
        a.cameraTransforms = itemCameraTransforms;
    }

    @Override
    public boolean isGui3d() {
        return false;
    }

    @Override
    public List getFaceQuads(EnumFacing a) {
        return null;
    }

    @Override
    public TextureAtlasSprite getParticleTexture() {
        return null;
    }

    @Override
    public ItemCameraTransforms getItemCameraTransforms() {
        BuiltInModel a;
        return a.cameraTransforms;
    }

    @Override
    public boolean isBuiltInRenderer() {
        return true;
    }

    @Override
    public List getGeneralQuads() {
        return null;
    }
}

