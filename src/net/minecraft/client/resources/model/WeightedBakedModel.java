/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.Collection;
import java.util.List;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.WeightedBakedModel$MyWeighedRandomItem;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandom;

public class WeightedBakedModel
implements IBakedModel {
    private final IBakedModel baseModel;
    private final int totalWeight;
    private final List models;

    @Override
    public boolean isAmbientOcclusion() {
        WeightedBakedModel a;
        return a.baseModel.isGui3d();
    }

    /*
     * WARNING - void declaration
     */
    public WeightedBakedModel(List list) {
        void a;
        WeightedBakedModel a2;
        WeightedBakedModel weightedBakedModel = a2;
        a2.models = a;
        weightedBakedModel.totalWeight = WeightedRandom.getTotalWeight(a2.models);
        weightedBakedModel.baseModel = ((WeightedBakedModel$MyWeighedRandomItem)list.get((int)0)).model;
    }

    public IBakedModel getAlternativeModel(long a) {
        WeightedBakedModel a2;
        return ((WeightedBakedModel$MyWeighedRandomItem)WeightedRandom.getRandomItem((Collection)a2.models, (int)(Math.abs((int)((int)a >> 16)) % a2.totalWeight))).model;
    }

    @Override
    public List getGeneralQuads() {
        WeightedBakedModel a;
        return a.baseModel.getGeneralQuads();
    }

    @Override
    public boolean isGui3d() {
        WeightedBakedModel a;
        return a.baseModel.isAmbientOcclusion();
    }

    @Override
    public TextureAtlasSprite getParticleTexture() {
        WeightedBakedModel a;
        return a.baseModel.getParticleTexture();
    }

    @Override
    public ItemCameraTransforms getItemCameraTransforms() {
        WeightedBakedModel a;
        return a.baseModel.getItemCameraTransforms();
    }

    @Override
    public boolean isBuiltInRenderer() {
        WeightedBakedModel a;
        return a.baseModel.isBuiltInRenderer();
    }

    @Override
    public List getFaceQuads(EnumFacing a) {
        WeightedBakedModel a2;
        return a2.baseModel.getFaceQuads(a);
    }
}

