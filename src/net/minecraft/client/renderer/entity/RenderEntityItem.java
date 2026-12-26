/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.Random;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.yaml.snakeyaml.Yaml$YamlIterable;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.EventRendererLivingEntity;
import today.flux.misc.Class1528;
import today.flux.misc.Class2798;

public class RenderEntityItem
extends Render {
    private Class1528 class1528;
    private final RenderItem itemRenderer;
    private Random field_177079_e;

    public ResourceLocation getEntityTexture(EntityItem a) {
        return TextureMap.locationBlocksTexture;
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityItem a, double a2, double a3, double a4, float a5, float a6) {
        int a7;
        void a8;
        boolean a9;
        RenderEntityItem a10;
        SafeRepresenter$RepresentEnum.method238(new EventRendererLivingEntity(a));
        ItemStack itemStack = a.getEntityItem();
        a10.field_177079_e.setSeed(187L);
        boolean bl = false;
        if (a10.canRenderName(a)) {
            a10.renderManager.renderEngine.getTexture(a10.getEntityTexture(a)).setBlurMipmap(false, false);
            a9 = true;
        }
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableRescaleNormal();
        RenderEntityItem renderEntityItem = a10;
        IBakedModel a11 = renderEntityItem.itemRenderer.getItemModelMesher().getItemModel((ItemStack)a8);
        int a12 = renderEntityItem.func_177077_a(a, a2, a3, a4, a6, a11);
        int n = a7 = 0;
        while (n < a12) {
            float a13;
            float a14;
            float a15;
            if (a11.isGui3d()) {
                GlStateManager.disableRescaleNormal();
                if (a7 > 0) {
                    RenderEntityItem renderEntityItem2 = a10;
                    a15 = (renderEntityItem2.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    a14 = (renderEntityItem2.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    a13 = (renderEntityItem2.field_177079_e.nextFloat() * 2.0f - 1.0f) * 0.15f;
                    GlStateManager.translate(a15, a14, a13);
                }
                GlStateManager.scale(0.5f, 0.5f, 0.5f);
                a11.getItemCameraTransforms().applyTransform(ItemCameraTransforms$TransformType.FIXED);
                a10.itemRenderer.renderItem((ItemStack)a8, a11);
                GlStateManager.pushMatrix();
            } else {
                GlStateManager.disableRescaleNormal();
                IBakedModel iBakedModel = a11;
                IBakedModel iBakedModel2 = a11;
                iBakedModel2.getItemCameraTransforms().applyTransform(ItemCameraTransforms$TransformType.FIXED);
                a10.itemRenderer.renderItem((ItemStack)a8, a11);
                GlStateManager.pushMatrix();
                a15 = iBakedModel.getItemCameraTransforms().gui.scale.x;
                a14 = iBakedModel2.getItemCameraTransforms().gui.scale.y;
                a13 = iBakedModel.getItemCameraTransforms().gui.scale.z;
                GlStateManager.translate(0.0f * a15, 0.0f * a14, 0.046875f * a13);
            }
            n = ++a7;
        }
        GlStateManager.pushMatrix();
        GlStateManager.enableCull();
        GlStateManager.<clinit>();
        a10.canRenderName(a);
        if (a9) {
            a10.renderManager.renderEngine.getTexture(a10.getEntityTexture(a)).restoreLastBlurMipmap();
        }
        super.doRender(a, a2, a3, a4, a5, a6);
        Yaml$YamlIterable a22 = new Yaml$YamlIterable(a);
        SafeRepresenter$RepresentEnum.method238(a22);
    }

    /*
     * WARNING - void declaration
     */
    public RenderEntityItem(RenderManager renderManager, RenderItem renderItem) {
        void a;
        void a2;
        RenderEntityItem a3;
        RenderEntityItem renderEntityItem = a3;
        RenderEntityItem renderEntityItem2 = a3;
        super((RenderManager)a2);
        RenderEntityItem renderEntityItem3 = a3;
        renderEntityItem2.field_177079_e = new Random();
        RenderEntityItem renderEntityItem4 = a3;
        renderEntityItem2.class1528 = new Class1528();
        renderEntityItem2.itemRenderer = a;
        renderEntityItem.field_177079_e = (Random)0.15f;
        renderEntityItem.class1528 = (Class1528)0.75f;
    }

    private int func_177077_a(EntityItem a, double a2, double a3, double a4, float a5, IBakedModel a6) {
        float a7;
        RenderEntityItem a8;
        ItemStack a9 = a.getEntityItem();
        Item a10 = a9.getItem();
        if (a10 == null) {
            return 0;
        }
        if (Class2798.itemPhysics.isEnabled()) {
            float a11;
            EntityItem entityItem;
            boolean a12 = a6.isAmbientOcclusion();
            int a13 = a8.func_177078_a(a9);
            if (!(a10 instanceof ItemBlock)) {
                GlStateManager.scale((double)((float)a2), (double)((float)a3) + 0.1, (double)((float)a4));
                entityItem = a;
            } else {
                GlStateManager.scale((double)((float)a2), (double)((float)a3) + 0.2, (double)((float)a4));
                entityItem = a;
            }
            float f = a11 = entityItem.isCollidedHorizontally ? 90.0f : a.stepHeight;
            if (a8.class1528.method1328(5.0)) {
                a.stepHeight += 1.0f;
            }
            if (a.stepHeight > 180.0f) {
                a.stepHeight = -180.0f;
            }
            GlStateManager.clearColor(a11, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(a.prevDistanceWalkedModified, 0.0f, 0.0f, 1.0f);
            if (!a12) {
                float a14 = -0.0f * (float)(a13 - 1) * 0.5f;
                float a15 = -0.0f * (float)(a13 - 1) * 0.5f;
                float a16 = -0.046875f * (float)(a13 - 1) * 0.5f;
                GlStateManager.translate(a14, a15, a16);
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            return a13;
        }
        boolean a17 = a6.isGui3d();
        int a18 = a8.func_177078_a(a9);
        float a19 = 0.25f;
        float a20 = MathHelper.cos(((float)a.getAge() + a5) / 10.0f + a.hoverStart) * 0.1f + 0.1f;
        float a21 = a6.getItemCameraTransforms().getTransform((ItemCameraTransforms$TransformType)ItemCameraTransforms$TransformType.FIXED).scale.y;
        GlStateManager.translate((float)a2, (float)a3 + a20 + 0.25f * a21, (float)a4);
        if (a17 || a8.renderManager.options != null) {
            a7 = (((float)a.getAge() + a5) / 20.0f + a.hoverStart) * 57.295776f;
            GlStateManager.clearColor(a7, 0.0f, 1.0f, 0.0f);
        }
        if (!a17) {
            a7 = -0.0f * (float)(a18 - 1) * 0.5f;
            float a22 = -0.0f * (float)(a18 - 1) * 0.5f;
            float a23 = -0.046875f * (float)(a18 - 1) * 0.5f;
            GlStateManager.translate(a7, a22, a23);
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        return a18;
    }

    private int func_177078_a(ItemStack a) {
        int a2 = 1;
        if (a.itemDamage > 48) {
            a2 = 5;
            return 5;
        }
        if (a.itemDamage > 32) {
            a2 = 4;
            return 4;
        }
        if (a.itemDamage > 16) {
            a2 = 3;
            return 3;
        }
        if (a.itemDamage > 1) {
            a2 = 2;
        }
        return a2;
    }
}

