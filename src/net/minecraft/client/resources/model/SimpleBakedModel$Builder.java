/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.resources.model;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.EnumFacing;

public class SimpleBakedModel$Builder {
    private boolean builderAmbientOcclusion;
    private final List builderGeneralQuads;
    private final boolean builderGui3d;
    private TextureAtlasSprite builderTexture;
    private ItemCameraTransforms builderCameraTransforms;
    private final List builderFaceQuads;

    public SimpleBakedModel$Builder(ModelBlock a) {
        a2(a.isGui3d(), a.isAmbientOcclusion(), a.func_181682_g());
        SimpleBakedModel$Builder a2;
    }

    /*
     * WARNING - void declaration
     */
    private void addFaceBreakingFours(IBakedModel a, TextureAtlasSprite a2, EnumFacing a3) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.getFaceQuads(a3).iterator();
        while (iterator2.hasNext()) {
            void a4;
            SimpleBakedModel$Builder a5;
            BakedQuad bakedQuad = (BakedQuad)iterator.next();
            iterator2 = iterator;
            a5.addFaceQuad(a3, new BreakingFour((BakedQuad)a4, a2));
        }
    }

    public SimpleBakedModel$Builder addGeneralQuad(BakedQuad a) {
        SimpleBakedModel$Builder a2;
        SimpleBakedModel$Builder simpleBakedModel$Builder = a2;
        simpleBakedModel$Builder.builderFaceQuads.add(a);
        return simpleBakedModel$Builder;
    }

    public SimpleBakedModel$Builder setTexture(TextureAtlasSprite a) {
        SimpleBakedModel$Builder a2;
        a2.builderTexture = a;
        return a2;
    }

    public IBakedModel makeBakedModel() {
        SimpleBakedModel$Builder a;
        if (a.builderTexture == null) {
            throw new RuntimeException("Missing particle!");
        }
        SimpleBakedModel$Builder simpleBakedModel$Builder = a;
        SimpleBakedModel$Builder simpleBakedModel$Builder2 = a;
        SimpleBakedModel$Builder simpleBakedModel$Builder3 = a;
        return new SimpleBakedModel(simpleBakedModel$Builder.builderFaceQuads, simpleBakedModel$Builder.builderGeneralQuads, simpleBakedModel$Builder2.builderGui3d, simpleBakedModel$Builder2.builderAmbientOcclusion, simpleBakedModel$Builder3.builderTexture, simpleBakedModel$Builder3.builderCameraTransforms);
    }

    /*
     * WARNING - void declaration
     */
    private SimpleBakedModel$Builder(boolean bl, boolean bl2, ItemCameraTransforms itemCameraTransforms) {
        void a;
        void a2;
        void a3;
        int n;
        SimpleBakedModel$Builder a4;
        a4.builderFaceQuads = Lists.newArrayList();
        a4.builderGeneralQuads = Lists.newArrayListWithCapacity((int)6);
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a5 = enumFacingArray[n];
            a4.builderGeneralQuads.add(Lists.newArrayList());
            n3 = ++n;
        }
        SimpleBakedModel$Builder simpleBakedModel$Builder = a4;
        simpleBakedModel$Builder.builderGui3d = a3;
        simpleBakedModel$Builder.builderAmbientOcclusion = a2;
        a4.builderCameraTransforms = a;
    }

    /*
     * WARNING - void declaration
     */
    private SimpleBakedModel$Builder(IBakedModel a, TextureAtlasSprite a2) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.getGeneralQuads().iterator();
        while (iterator2.hasNext()) {
            void a3;
            SimpleBakedModel$Builder a4;
            BakedQuad bakedQuad = (BakedQuad)iterator.next();
            iterator2 = iterator;
            a4.addGeneralQuad(new BreakingFour((BakedQuad)a3, a2));
        }
    }

    public SimpleBakedModel$Builder addFaceQuad(EnumFacing a, BakedQuad a2) {
        SimpleBakedModel$Builder a3;
        ((List)a3.builderGeneralQuads.get(a.ordinal())).add(a2);
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public void addGeneralBreakingFours(IBakedModel iBakedModel, TextureAtlasSprite textureAtlasSprite) {
        void a;
        int n;
        void a2;
        SimpleBakedModel$Builder a3;
        a3(a2.isAmbientOcclusion(), a2.isGui3d(), a2.getItemCameraTransforms());
        a3.builderTexture = iBakedModel.getParticleTexture();
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a4 = enumFacingArray[n];
            a3.addFaceBreakingFours((IBakedModel)a2, (TextureAtlasSprite)a, a4);
            n3 = ++n;
        }
        a3((IBakedModel)a2, (TextureAtlasSprite)a);
    }
}

