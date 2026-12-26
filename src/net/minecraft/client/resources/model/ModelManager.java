/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.IRegistry;

public class ModelManager
implements IResourceManagerReloadListener {
    private final TextureMap texMap;
    private IBakedModel defaultModel;
    private final BlockModelShapes modelProvider;
    private IRegistry modelRegistry;

    public TextureMap getTextureMap() {
        ModelManager a;
        return a.texMap;
    }

    public ModelManager(TextureMap textureMap) {
        ModelManager a;
        a.texMap = textureMap;
        ModelManager modelManager = a;
        a.modelProvider = new BlockModelShapes(a);
    }

    public IBakedModel getMissingModel() {
        ModelManager a;
        return a.defaultModel;
    }

    public BlockModelShapes getBlockModelShapes() {
        ModelManager a;
        return a.modelProvider;
    }

    public IBakedModel getModel(ModelResourceLocation a) {
        ModelManager a2;
        if (a == null) {
            return a2.defaultModel;
        }
        IBakedModel a3 = (IBakedModel)a2.modelRegistry.getObject(a);
        if (a3 == null) {
            return a2.defaultModel;
        }
        return a3;
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        ModelManager a2;
        ModelManager modelManager = a2;
        ModelBakery a3 = new ModelBakery(a, modelManager.texMap, modelManager.modelProvider);
        a2.modelRegistry = a3.setupModelRegistry();
        a2.defaultModel = (IBakedModel)a2.modelRegistry.getObject(ModelBakery.MODEL_MISSING);
        a2.modelProvider.registerAllBlocks();
    }
}

