/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderLiving;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerCustomHead;
import net.minecraft.client.renderer.entity.layers.LayerHeldItem;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;

public class RenderBiped
extends RenderLiving {
    private static final ResourceLocation DEFAULT_RES_LOC = new ResourceLocation("textures/entity/steve.png");
    public ModelBiped modelBipedMain;
    public float field_77070_b;

    public ResourceLocation getEntityTexture(EntityLiving a) {
        return DEFAULT_RES_LOC;
    }

    @Override
    public void transformHeldFull3DItemLayer() {
        GlStateManager.translate(0.0f, 0.1875f, 0.0f);
    }

    /*
     * WARNING - void declaration
     */
    public RenderBiped(RenderManager renderManager, ModelBiped modelBiped, float f, float f2) {
        void a;
        void a2;
        RenderBiped a3;
        void a4;
        void v0 = a4;
        super((RenderManager)a2, (ModelBase)v0, (float)a);
        a3.modelBipedMain = v0;
        a3.field_77070_b = f2;
        RenderBiped renderBiped = a3;
        a3.removeLayer(new LayerCustomHead(a4.bipedHeadwear));
    }

    public RenderBiped(RenderManager renderManager, ModelBiped modelBiped, float f) {
        this(renderManager, modelBiped, f, 1.0f);
        RenderBiped a;
        RenderBiped renderBiped = this;
        RenderBiped renderBiped2 = a;
        renderBiped2.removeLayer(new LayerHeldItem(renderBiped2));
    }
}

