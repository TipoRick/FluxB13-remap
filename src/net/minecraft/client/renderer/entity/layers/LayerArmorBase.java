/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.entity.layers;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RendererLivingEntity;
import net.minecraft.client.renderer.entity.layers.LayerArmorBase$1;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public abstract class LayerArmorBase
implements LayerRenderer {
    public static final ResourceLocation ENCHANTED_ITEM_GLINT_RES = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    private float alpha;
    private float colorR;
    private boolean field_177193_i;
    private static final Map ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
    private float colorG;
    public ModelBase field_177189_c;
    public ModelBase field_177186_d;
    private final RendererLivingEntity renderer;
    private float colorB;

    public abstract void initArmor();

    private boolean isSlotForLeggings(int a) {
        if (a == 2) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void doRenderLayer(EntityLivingBase entityLivingBase, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        LayerArmorBase a9;
        LayerArmorBase layerArmorBase = a9;
        void v1 = a8;
        void v2 = a7;
        a9.renderLayer((EntityLivingBase)a8, (float)v2, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (float)a, 4);
        a9.renderLayer((EntityLivingBase)v1, (float)v2, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (float)a, 3);
        layerArmorBase.renderLayer((EntityLivingBase)v1, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (float)a, 2);
        layerArmorBase.renderLayer(entityLivingBase, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (float)a, 1);
    }

    public LayerArmorBase(RendererLivingEntity rendererLivingEntity) {
        LayerArmorBase a;
        LayerArmorBase layerArmorBase = a;
        a.colorG = 1.0f;
        layerArmorBase.colorB = 1.0f;
        layerArmorBase.alpha = 1.0f;
        a.colorR = 1.0f;
        a.renderer = rendererLivingEntity;
        a.initArmor();
    }

    public ItemStack getCurrentArmor(EntityLivingBase a, int a2) {
        return a.getCurrentArmor(a2 - 1);
    }

    private ResourceLocation getArmorResource(ItemArmor a, boolean a2) {
        LayerArmorBase a3;
        return a3.getArmorResource(a, a2, null);
    }

    @Override
    public boolean shouldCombineTextures() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private void func_177183_a(EntityLivingBase entityLivingBase, ModelBase modelBase, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        int a;
        void a2;
        void a3;
        float a4 = (float)a3.chunkCoordY + a2;
        this.renderer.bindTexture(ENCHANTED_ITEM_GLINT_RES);
        GlStateManager.enableFog();
        GlStateManager.bindTexture(514);
        GlStateManager.depthMask(false);
        GlStateManager.color(0.5f, 0.5f, 0.5f, 1.0f);
        int n = a = 0;
        while (true) {
            void a5;
            void a6;
            void a7;
            void a8;
            void a9;
            void a10;
            void a11;
            if (n >= 2) break;
            GlStateManager.disableAlpha();
            GlStateManager.blendFunc(768, 1);
            float a12 = 0.76f;
            GlStateManager.color(0.5f * a12, 0.25f * a12, 0.8f * a12, 1.0f);
            GlStateManager.matrixMode(5890);
            GlStateManager.enablePolygonOffset();
            GlStateManager.scale(0.33333334f, 0.33333334f, 0.33333334f);
            GlStateManager.clearColor(30.0f - (float)a * 60.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.translate(0.0f, a4 * (0.001f + (float)a * 0.003f) * 20.0f, 0.0f);
            GlStateManager.matrixMode(5888);
            a11.render((Entity)a3, (float)a10, (float)a9, (float)a8, (float)a7, (float)a6, (float)a5);
            n = ++a;
        }
        GlStateManager.matrixMode(5890);
        GlStateManager.enablePolygonOffset();
        GlStateManager.matrixMode(5888);
        GlStateManager.enableColorLogic();
        GlStateManager.depthMask(true);
        GlStateManager.bindTexture(515);
        GlStateManager.<clinit>();
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private void renderLayer(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7, float a8, int a9) {
        LayerArmorBase a10;
        ItemStack a11 = a10.getCurrentArmor(a, a9);
        if (a11 != null && a11.getItem() instanceof ItemArmor) {
            void a12;
            ItemArmor a13 = (ItemArmor)a11.getItem();
            LayerArmorBase layerArmorBase = a10;
            ModelBase modelBase = layerArmorBase.func_177175_a(a9);
            void v1 = a12;
            a12.setModelAttributes(a10.renderer.getMainModel());
            v1.setLivingAnimations(a, a2, a3, a4);
            layerArmorBase.func_177179_a((ModelBase)v1, a9);
            boolean a14 = layerArmorBase.isSlotForLeggings(a9);
            layerArmorBase.renderer.bindTexture(a10.getArmorResource(a13, a14));
            switch (LayerArmorBase$1.field_178747_a[a13.getArmorMaterial().ordinal()]) {
                case 1: {
                    void a15;
                    int a16 = a13.getColor(a11);
                    float a17 = (float)(a16 >> 16 & 0xFF) / 255.0f;
                    float a18 = (float)(a16 >> 8 & 0xFF) / 255.0f;
                    float f = (float)(a16 & 0xFF) / 255.0f;
                    LayerArmorBase layerArmorBase2 = a10;
                    GlStateManager.color(layerArmorBase2.colorB * a17, a10.alpha * a18, a10.colorR * a15, a10.colorG);
                    a12.render(a, a2, a3, a5, a6, a7, a8);
                    layerArmorBase2.renderer.bindTexture(a10.getArmorResource(a13, a14, "overlay"));
                }
                case 2: 
                case 3: 
                case 4: 
                case 5: {
                    LayerArmorBase layerArmorBase3 = a10;
                    LayerArmorBase layerArmorBase4 = a10;
                    GlStateManager.color(layerArmorBase3.colorB, layerArmorBase3.alpha, layerArmorBase4.colorR, layerArmorBase4.colorG);
                    a12.render(a, a2, a3, a5, a6, a7, a8);
                    break;
                }
            }
            if (!a10.field_177193_i && a11.hasDisplayName()) {
                a10.func_177183_a(a, (ModelBase)a12, a2, a3, a4, a5, a6, a7, a8);
            }
        }
    }

    public ModelBase func_177175_a(int a) {
        LayerArmorBase a2;
        if (a2.isSlotForLeggings(a)) {
            return a2.field_177186_d;
        }
        return a2.field_177189_c;
    }

    private ResourceLocation getArmorResource(ItemArmor a, boolean a2, String a3) {
        String string;
        Object[] objectArray = new Object[3];
        objectArray[0] = a.getArmorMaterial().getName();
        objectArray[1] = a2 ? 2 : 1;
        if (a3 == null) {
            string = "";
        } else {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = a3;
            string = String.format("_%s", objectArray2);
        }
        objectArray[2] = string;
        String a4 = String.format("textures/models/armor/%s_layer_%d%s.png", objectArray);
        ResourceLocation a5 = (ResourceLocation)ARMOR_TEXTURE_RES_MAP.get(a4);
        if (a5 == null) {
            a5 = new ResourceLocation(a4);
            ARMOR_TEXTURE_RES_MAP.put(a4, a5);
        }
        return a5;
    }

    public abstract void func_177179_a(ModelBase var1, int var2);
}

