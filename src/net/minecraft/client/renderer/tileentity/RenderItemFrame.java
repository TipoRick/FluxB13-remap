/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureCompass;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import org.lwjgl.opengl.GL11;

public class RenderItemFrame
extends Render {
    private final ModelResourceLocation itemFrameModel;
    private final ModelResourceLocation mapModel;
    private final Minecraft mc;
    private RenderItem itemRenderer;
    private static final ResourceLocation mapBackgroundTextures = new ResourceLocation("textures/map/map_background.png");

    public ResourceLocation getEntityTexture(EntityItemFrame a) {
        return null;
    }

    public void renderName(EntityItemFrame a, double a2, double a3, double a4) {
        RenderItemFrame a5;
        if (Minecraft.isJava64bit() && a.getDisplayedItem() != null && a.getDisplayedItem().hasEffect() && ((RenderManager)((Object)a5.mapModel)).livingPlayer == a) {
            float a6;
            float a7 = 1.6f;
            float a8 = 0.016666668f * a7;
            EntityItemFrame entityItemFrame = a;
            double a9 = entityItemFrame.getDistanceSqToEntity(((RenderManager)((Object)a5.mapModel)).pointedEntity);
            float f = a6 = entityItemFrame.isSilent() ? 32.0f : 64.0f;
            if (a9 < (double)(f * f)) {
                EntityItemFrame entityItemFrame2 = a;
                String a10 = entityItemFrame2.getDisplayedItem().getDisplayName();
                if (entityItemFrame2.isSilent()) {
                    RenderItemFrame renderItemFrame = a5;
                    FontRenderer a11 = renderItemFrame.getFontRendererFromRenderManager();
                    GlStateManager.disableRescaleNormal();
                    GlStateManager.translate((float)a2 + 0.0f, (float)a3 + a.width + 0.5f, (float)a4);
                    GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                    GlStateManager.clearColor(-((RenderManager)((Object)renderItemFrame.mapModel)).playerViewX, 0.0f, 1.0f, 0.0f);
                    GlStateManager.clearColor(((RenderManager)((Object)renderItemFrame.mapModel)).playerViewY, 1.0f, 0.0f, 0.0f);
                    GlStateManager.scale(-a8, -a8, a8);
                    GlStateManager.disableAlpha();
                    GlStateManager.translate(0.0f, 0.25f / a8, 0.0f);
                    GlStateManager.depthMask(false);
                    GlStateManager.enableFog();
                    GlStateManager.blendFunc(770, 771);
                    Tessellator tessellator = Tessellator.getInstance();
                    WorldRenderer a12 = tessellator.getWorldRenderer();
                    int a13 = a11.getStringWidth(a10) / 2;
                    GlStateManager.enableRescaleNormal();
                    WorldRenderer worldRenderer = a12;
                    int n = a13;
                    WorldRenderer worldRenderer2 = a12;
                    worldRenderer2.begin(7, DefaultVertexFormats.BLOCK);
                    worldRenderer2.pos(-a13 - 1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                    a12.pos(-n - 1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                    worldRenderer.pos(n + 1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                    worldRenderer.pos(a13 + 1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                    tessellator.<clinit>();
                    GlStateManager.disableNormalize();
                    GlStateManager.depthMask(true);
                    FontRenderer fontRenderer = a11;
                    fontRenderer.drawString(a10, -fontRenderer.getStringWidth(a10) / 2, 0, 0x20FFFFFF);
                    GlStateManager.enableColorLogic();
                    GlStateManager.<clinit>();
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    GlStateManager.pushMatrix();
                    return;
                }
                a5.renderLivingLabel(a, a10, a2, a3, a4, 64);
            }
        }
    }

    private void renderItem(EntityItemFrame a) {
        ItemStack a2 = a.getDisplayedItem();
        if (a2 != null) {
            RenderItemFrame a3;
            EntityItem a4 = new EntityItem(a.worldObj, 0.0, 0.0, 0.0, a2);
            Item a5 = a4.getEntityItem().getItem();
            a4.getEntityItem().itemDamage = 1;
            a4.hoverStart = 0.0f;
            GlStateManager.disableRescaleNormal();
            GlStateManager.disableAlpha();
            int a6 = a.getHeightPixels();
            if (a5 == Items.filled_map) {
                a6 = a6 % 4 * 2;
            }
            GlStateManager.clearColor((float)a6 * 360.0f / 8.0f, 0.0f, 0.0f, 1.0f);
            if (a5 == Items.filled_map) {
                ((RenderManager)((Object)a3.mapModel)).renderEngine.deleteTexture(mapBackgroundTextures);
                GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
                float a7 = 0.0078125f;
                GlStateManager.scale(0.0078125f, 0.0078125f, 0.0078125f);
                GlStateManager.translate(-64.0f, -64.0f, 0.0f);
                MapData a8 = Items.filled_map.getMapData(a4.getEntityItem(), a.worldObj);
                GlStateManager.translate(0.0f, 0.0f, -1.0f);
                if (a8 != null) {
                    a3.mc.entityRenderer.getMapItemRenderer().renderMap(a8, true);
                }
            } else {
                TextureAtlasSprite a9 = null;
                if (a5 == Items.command_block_minecart) {
                    RenderItemFrame renderItemFrame = a3;
                    a9 = renderItemFrame.mc.getTextureMapBlocks().method1981(TextureCompass.field_176608_l);
                    renderItemFrame.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
                    if (a9 instanceof TextureCompass) {
                        TextureCompass a10;
                        TextureCompass textureCompass = a10 = (TextureCompass)a9;
                        TextureCompass textureCompass2 = a10;
                        double a11 = textureCompass2.angleDelta;
                        double a12 = textureCompass2.currentAngle;
                        textureCompass2.angleDelta = 0.0;
                        textureCompass.currentAngle = 0.0;
                        a10.updateCompass(a.worldObj, a.lastTickPosX, a.posZ, MathHelper.sin(180 + a.facingDirection.getIndex() * 90), false, true);
                        textureCompass.angleDelta = a11;
                        a10.currentAngle = a12;
                    } else {
                        a9 = null;
                    }
                }
                GlStateManager.scale(0.5f, 0.5f, 0.5f);
                if (!a3.itemRenderer.shouldRenderItemIn3D(a4.getEntityItem()) || a5 instanceof ItemSkull) {
                    GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
                }
                GlStateManager.resetColor();
                RenderHelper.enableGUIStandardItemLighting();
                a3.itemRenderer.renderItem(a4.getEntityItem(), ItemCameraTransforms$TransformType.GROUND);
                RenderHelper.<clinit>();
                GlStateManager.disablePolygonOffset();
                if (a9 != null && a9.method3195() > 0) {
                    a9.clearFramesTextureData();
                }
            }
            GlStateManager.enableColorLogic();
            GlStateManager.pushMatrix();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void doRender(EntityItemFrame a, double a2, double a3, double a4, float a5, float a6) {
        RenderItemFrame a7;
        void a8;
        GlStateManager.disableRescaleNormal();
        BlockPos blockPos = a.getHangingPosition();
        void v0 = a8;
        double a9 = (double)v0.getY() - a.lastTickPosX + a2;
        double a10 = (double)v0.getX() - a.motionY + a3;
        double a11 = (double)v0.getZ() - a.posZ + a4;
        GlStateManager.scale(a9 + 0.5, a10 + 0.5, a11 + 0.5);
        EntityItemFrame entityItemFrame = a;
        GlStateManager.clearColor(180.0f - entityItemFrame.prevDistanceWalkedModified, 0.0f, 1.0f, 0.0f);
        ((RenderManager)((Object)a7.mapModel)).renderEngine.deleteTexture(TextureMap.locationBlocksTexture);
        BlockRendererDispatcher a12 = a7.mc.getBlockRendererDispatcher();
        ModelManager a13 = a12.getBlockModelShapes().getModelManager();
        IBakedModel a14 = entityItemFrame.getDisplayedItem() != null && a.getDisplayedItem().getItem() == Items.filled_map ? a13.getModel(a7.mapModel) : a13.getModel(a7.itemFrameModel);
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(-0.5f, -0.5f, -0.5f);
        a12.getBlockModelRenderer().renderModelBrightnessColor(a14, 1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0f, 0.0f, 0.4375f);
        RenderItemFrame renderItemFrame = a7;
        renderItemFrame.renderItem(a);
        GlStateManager.pushMatrix();
        EntityItemFrame entityItemFrame2 = a;
        renderItemFrame.renderName(entityItemFrame2, a2 + (double)((float)entityItemFrame2.facingDirection.getHorizontalIndex() * 0.3f), a3 - 0.25, a4 + (double)((float)a.facingDirection.getFrontOffsetZ() * 0.3f));
    }

    /*
     * WARNING - void declaration
     */
    public RenderItemFrame(RenderManager renderManager, RenderItem renderItem) {
        void a;
        RenderItemFrame a2;
        RenderItemFrame renderItemFrame = a2;
        super((RenderManager)a);
        a2.mc = Minecraft.getMinecraft();
        RenderItemFrame renderItemFrame2 = a2;
        renderItemFrame.itemFrameModel = new ModelResourceLocation("item_frame", "normal");
        RenderItemFrame renderItemFrame3 = a2;
        renderItemFrame.mapModel = new ModelResourceLocation("item_frame", "map");
        renderItemFrame.itemRenderer = renderItem;
    }
}

