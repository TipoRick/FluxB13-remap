/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.EnumFacing;

public class SimpleBakedModel
implements IBakedModel {
    public final boolean ambientOcclusion;
    public final List generalQuads;
    public final List faceQuads;
    public final boolean gui3d;
    public final TextureAtlasSprite texture;
    public final ItemCameraTransforms cameraTransforms;

    @Override
    public boolean isAmbientOcclusion() {
        SimpleBakedModel a;
        return a.ambientOcclusion;
    }

    @Override
    public List getGeneralQuads() {
        SimpleBakedModel a;
        return a.faceQuads;
    }

    @Override
    public ItemCameraTransforms getItemCameraTransforms() {
        SimpleBakedModel a;
        return a.cameraTransforms;
    }

    @Override
    public boolean isGui3d() {
        SimpleBakedModel a;
        return a.gui3d;
    }

    @Override
    public List getFaceQuads(EnumFacing a) {
        SimpleBakedModel a2;
        return (List)a2.generalQuads.get(a.ordinal());
    }

    @Override
    public TextureAtlasSprite getParticleTexture() {
        SimpleBakedModel a;
        return a.texture;
    }

    /*
     * WARNING - void declaration
     */
    public SimpleBakedModel(List list, List list2, boolean bl, boolean bl2, TextureAtlasSprite textureAtlasSprite, ItemCameraTransforms itemCameraTransforms) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        SimpleBakedModel a6;
        SimpleBakedModel simpleBakedModel = a6;
        SimpleBakedModel simpleBakedModel2 = a6;
        SimpleBakedModel simpleBakedModel3 = a6;
        simpleBakedModel3.faceQuads = a5;
        simpleBakedModel3.generalQuads = a4;
        simpleBakedModel2.ambientOcclusion = a3;
        simpleBakedModel2.gui3d = a2;
        simpleBakedModel.texture = a;
        simpleBakedModel.cameraTransforms = itemCameraTransforms;
    }

    @Override
    public boolean isBuiltInRenderer() {
        return false;
    }
}

