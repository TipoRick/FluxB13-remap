/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.block.BlockFarmland$1;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;
import org.lwjgl.opengl.GL11;
import today.flux.Flux;
import today.flux.module.implement.Combat.KillAura;

public class ItemRenderer {
    private static final ResourceLocation RES_MAP_BACKGROUND;
    private float equippedProgress;
    private ItemStack itemToRender;
    private float prevEquippedProgress;
    private static final ResourceLocation RES_UNDERWATER_OVERLAY;
    private final RenderManager renderManager;
    private int equippedItemSlot;
    private final RenderItem itemRenderer;
    private final Minecraft mc;

    public static void func_178103_d() {
        RES_MAP_BACKGROUND = new ResourceLocation("textures/map/map_background.png");
        RES_UNDERWATER_OVERLAY = new ResourceLocation("textures/misc/underwater.png");
    }

    public void updateEquippedItem() {
        ItemRenderer a;
        ItemRenderer itemRenderer = a;
        itemRenderer.equippedProgress = itemRenderer.prevEquippedProgress;
        EntityPlayerSP a2 = itemRenderer.mc.thePlayer;
        ItemStack a3 = a2.inventory.getItemStack();
        boolean a4 = false;
        if (itemRenderer.itemToRender != null && a3 != null) {
            if (!a.itemToRender.isItemEqual(a3)) {
                a4 = true;
            }
        } else {
            a4 = a.itemToRender != null || a3 != null;
        }
        float a5 = 0.4f;
        float a6 = a4 ? 0.0f : 1.0f;
        float a7 = MathHelper.clamp_float(a6 - a.prevEquippedProgress, -a5, a5);
        ItemRenderer itemRenderer2 = a;
        itemRenderer2.prevEquippedProgress += a7;
        if (itemRenderer2.prevEquippedProgress < 0.1f) {
            ItemRenderer itemRenderer3 = a;
            itemRenderer3.itemToRender = a3;
            itemRenderer3.equippedItemSlot = a2.inventory.currentItem;
        }
    }

    private void func_178109_a(AbstractClientPlayer a) {
        ItemRenderer a2;
        int a3 = a2.mc.theWorld.getCombinedLight(new BlockPos(a.movedDistance, a.renderOffsetY + (double)a.getAbsorptionAmount(), a.limbSwingAmount), 0);
        float a4 = a3 & 0xFFFF;
        float a5 = a3 >> 16;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, a4, a5);
    }

    private void func_178098_a(float a, AbstractClientPlayer a2) {
        float f;
        ItemRenderer a3;
        GlStateManager.clearColor(-18.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(-12.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-8.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.translate(-0.9f, 0.2f, 0.0f);
        float a4 = (float)a3.itemToRender.getMaxStackSize() - ((float)a2.getTotalArmorValue() - a + 1.0f);
        float a5 = a4 / 20.0f;
        a5 = (a5 * a5 + a5 * 2.0f) / 3.0f;
        if (f > 1.0f) {
            a5 = 1.0f;
        }
        if (a5 > 0.1f) {
            float a6 = MathHelper.cos((a4 - 0.1f) * 1.3f);
            float a7 = a5 - 0.1f;
            float a8 = a6 * a7;
            GlStateManager.translate(a8 * 0.0f, a8 * 0.01f, a8 * 0.0f);
        }
        GlStateManager.translate(a5 * 0.0f, a5 * 0.0f, a5 * 0.1f);
        GlStateManager.scale(1.0f, 1.0f, 1.0f + a5 * 0.2f);
    }

    private void func_178104_a(AbstractClientPlayer a, float a2) {
        ItemRenderer a3;
        float a4 = (float)a.getTotalArmorValue() - a2 + 1.0f;
        float a5 = a4 / (float)a3.itemToRender.getMaxStackSize();
        float a6 = MathHelper.wrapAngleTo180_float(MathHelper.sqrt_float(a4 / 4.0f * (float)Math.PI) * 0.1f);
        if (a5 >= 0.8f) {
            a6 = 0.0f;
        }
        GlStateManager.translate(0.0f, a6, 0.0f);
        float a7 = 1.0f - (float)Math.pow(a5, 27.0);
        GlStateManager.translate(a7 * 0.6f, a7 * -0.5f, a7 * 0.0f);
        GlStateManager.clearColor(a7 * 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a7 * 10.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(a7 * 30.0f, 0.0f, 0.0f, 1.0f);
    }

    private void renderRightArm(RenderPlayer a) {
        ItemRenderer a2;
        GlStateManager.disableRescaleNormal();
        GlStateManager.clearColor(54.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(64.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(-62.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.translate(0.25f, -0.85f, 0.75f);
        a.renderRightArm(a2.mc.thePlayer);
        GlStateManager.pushMatrix();
    }

    private void func_178105_d(float a) {
        int a2;
        Tessellator a3 = Tessellator.getInstance();
        WorldRenderer a4 = a3.getWorldRenderer();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 0.9f);
        GlStateManager.bindTexture(519);
        GlStateManager.depthMask(false);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        float a5 = 1.0f;
        int n = a2 = 0;
        while (true) {
            ItemRenderer a6;
            if (n >= 2) break;
            GlStateManager.disableRescaleNormal();
            ItemRenderer itemRenderer = a6;
            TextureAtlasSprite a7 = itemRenderer.mc.getTextureMapBlocks().method1981("minecraft:blocks/fire_layer_1");
            itemRenderer.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
            TextureAtlasSprite textureAtlasSprite = a7;
            float a8 = textureAtlasSprite.getMinU();
            float a9 = textureAtlasSprite.getMaxV();
            float a10 = textureAtlasSprite.getMinV();
            float a11 = textureAtlasSprite.getMaxU();
            float a12 = (0.0f - a5) / 2.0f;
            float a13 = a12 + a5;
            float a14 = 0.0f - a5 / 2.0f;
            float a15 = a14 + a5;
            float a16 = -0.5f;
            GlStateManager.translate((float)(-(a2 * 2 - 1)) * 0.24f, -0.3f, 0.0f);
            GlStateManager.clearColor((float)(a2 * 2 - 1) * 10.0f, 0.0f, 1.0f, 0.0f);
            WorldRenderer worldRenderer = a4;
            float f = a13;
            WorldRenderer worldRenderer2 = a4;
            worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            worldRenderer2.pos(a12, a14, a16).tex(a9, a11).noColor();
            a4.pos(f, a14, a16).tex(a8, a11).noColor();
            worldRenderer.pos(f, a15, a16).tex(a8, a10).noColor();
            worldRenderer.pos(a12, a15, a16).tex(a9, a10).noColor();
            a3.<clinit>();
            GlStateManager.pushMatrix();
            n = ++a2;
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.bindTexture(515);
    }

    private void resetEquippedProgress() {
        GlStateManager.translate(-0.5f, 0.2f, 0.0f);
        GlStateManager.clearColor(30.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(60.0f, 0.0f, 1.0f, 0.0f);
    }

    private void func_178101_a(float a, float a2) {
        float f = a2;
        float a3 = MathHelper.cos(f * f * (float)Math.PI);
        GlStateManager.translate(0.56f, -0.52f, -0.71999997f);
        GlStateManager.scale(0.0, (double)(a * -0.6f) - (double)a3 * 0.07, 0.0);
        GlStateManager.clearColor(30.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(-45.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(a3 * -20.0f, 1.0f, 1.0f, 0.0f);
        GlStateManager.scale(0.4f, 0.4f, 0.4f);
    }

    private void transformFirstPersonItem(float a, float a2) {
        GlStateManager.translate(0.56f, -0.52f, -0.71999997f);
        GlStateManager.translate(0.0f, a * -0.6f, 0.0f);
        GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
        float f = a2;
        float a3 = MathHelper.cos(f * f * (float)Math.PI);
        float a4 = MathHelper.cos(MathHelper.abs(a2) * (float)Math.PI);
        GlStateManager.clearColor(a3 * -20.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a4 * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(a4 * -80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.scale(0.4f, 0.4f, 0.4f);
    }

    private void func_178095_a(AbstractClientPlayer a, float a2, float a3) {
        ItemRenderer a4;
        float a5 = -0.3f * MathHelper.cos(MathHelper.abs(a3) * (float)Math.PI);
        float a6 = 0.4f * MathHelper.cos(MathHelper.abs(a3) * (float)Math.PI * 2.0f);
        float a7 = -0.4f * MathHelper.cos(a3 * (float)Math.PI);
        GlStateManager.translate(a5, a6, a7);
        GlStateManager.translate(0.64000005f, -0.6f, -0.71999997f);
        GlStateManager.translate(0.0f, a2 * -0.6f, 0.0f);
        GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
        float f = a3;
        float a8 = MathHelper.cos(f * f * (float)Math.PI);
        GlStateManager.clearColor(MathHelper.cos(MathHelper.abs(a3) * (float)Math.PI) * 70.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a8 * -20.0f, 0.0f, 0.0f, 1.0f);
        ItemRenderer itemRenderer = a4;
        itemRenderer.mc.getTextureManager().deleteTexture(a.getLocationCape());
        GlStateManager.translate(-1.0f, 3.6f, 3.5f);
        GlStateManager.clearColor(120.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(200.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(-135.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.scale(1.0f, 1.0f, 1.0f);
        GlStateManager.translate(5.6f, 0.0f, 0.0f);
        Render a9 = itemRenderer.renderManager.getEntityRenderObject(a4.mc.thePlayer);
        GlStateManager.enableDepth();
        ((RenderPlayer)a9).renderRightArm(a4.mc.thePlayer);
        GlStateManager.disableFog();
    }

    public void renderItem(EntityLivingBase a, ItemStack a2, ItemCameraTransforms$TransformType a3) {
        if (a2 != null) {
            ItemRenderer a4;
            Block a5 = Block.getBlockFromItem(a2.getItem());
            GlStateManager.disableRescaleNormal();
            if (a4.itemRenderer.shouldRenderItemIn3D(a2)) {
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
                if (a4.isBlockTranslucent(a5)) {
                    GlStateManager.depthMask(false);
                }
            }
            a4.itemRenderer.renderItemModelForEntity(a2, a, a3);
            if (a4.isBlockTranslucent(a5)) {
                GlStateManager.depthMask(true);
            }
            GlStateManager.pushMatrix();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public void renderItemInFirstPerson(float a) {
        void a2;
        ItemRenderer a3;
        ItemRenderer itemRenderer = a3;
        float a4 = 1.0f - (itemRenderer.equippedProgress + (itemRenderer.prevEquippedProgress - a3.equippedProgress) * a);
        ItemRenderer itemRenderer2 = a3;
        EntityPlayerSP entityPlayerSP = itemRenderer2.mc.thePlayer;
        float a5 = entityPlayerSP.getSwingProgress(a);
        void v2 = a2;
        float a6 = entityPlayerSP.newRotationPitch + (entityPlayerSP.isJumping - v2.newRotationPitch) * a;
        void v3 = a2;
        float a7 = v2.newPosY + (v3.experienceTotal - v3.newPosY) * a;
        itemRenderer2.method3261(a6, a7);
        itemRenderer2.func_178109_a((AbstractClientPlayer)a2);
        itemRenderer2.func_178110_a((EntityPlayerSP)a2, a);
        GlStateManager.enableAlpha();
        GlStateManager.disableRescaleNormal();
        if (a3.itemToRender != null) {
            ItemRenderer itemRenderer3;
            if (a3.itemToRender.getItem() == Items.filled_map) {
                ItemRenderer itemRenderer4 = a3;
                itemRenderer3 = itemRenderer4;
                itemRenderer4.renderItemMap((AbstractClientPlayer)a2, a6, a4, a5);
            } else {
                if (a2.getTotalArmorValue() > 0 || KillAura.method918()) {
                    EnumAction a8 = a3.itemToRender.getItemUseAction();
                    switch (BlockFarmland$1.field_181625_a[a8.ordinal()]) {
                        case 1: {
                            a3.transformFirstPersonItem(a4, 0.0f);
                            break;
                        }
                        case 2: 
                        case 3: {
                            a3.func_178104_a((AbstractClientPlayer)a2, a);
                            a3.transformFirstPersonItem(a4, 0.0f);
                            break;
                        }
                        case 4: {
                            float a9;
                            float a10;
                            if (Flux.swordAnimation.getValue().equals("Slide") || Flux.swordAnimation.getValue().equals("SlideFull")) {
                                ItemRenderer itemRenderer5 = a3;
                                itemRenderer5.transformFirstPersonItem(a4 - 0.2f, 0.0f);
                                itemRenderer5.resetEquippedProgress();
                                a10 = MathHelper.cos(MathHelper.abs(a5) * (float)Math.PI);
                                GlStateManager.translate(-0.05f, 0.3f, 0.0f);
                                GlStateManager.clearColor(-a10 * 70.0f / 2.0f, -8.0f, -0.0f, 9.0f);
                                GlStateManager.clearColor(-a10 * 70.0f, 1.0f, -0.4f, -0.0f);
                            }
                            if (Flux.swordAnimation.getValue().equals("Push")) {
                                GlStateManager.translate(0.56f, -0.52f, -0.71999997f);
                                GlStateManager.translate(0.0f, a4 * -0.6f, 0.0f);
                                GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
                                float f = a5;
                                a10 = MathHelper.cos(f * f * (float)Math.PI);
                                a9 = MathHelper.cos(MathHelper.abs(a5) * (float)Math.PI);
                                GlStateManager.clearColor(a10 * -20.0f, 0.0f, 1.0f, 0.0f);
                                GlStateManager.clearColor(a9 * -20.0f, 0.0f, 0.0f, 1.0f);
                                GlStateManager.scale(0.4f, 0.4f, 0.4f);
                                a3.resetEquippedProgress();
                            }
                            if (Flux.swordAnimation.getValue().equals("Push1")) {
                                GlStateManager.translate(0.56f, -0.52f, -0.71999997f);
                                GlStateManager.translate(0.0f, a4 * -0.6f, 0.0f);
                                GlStateManager.clearColor(45.0f, 0.0f, 1.0f, 0.0f);
                                float f = a5;
                                a10 = MathHelper.cos(f * f * (float)Math.PI);
                                a9 = MathHelper.cos(MathHelper.abs(a5) * (float)Math.PI);
                                GlStateManager.clearColor(a10 * -20.0f, 0.0f, 1.0f, 0.0f);
                                GlStateManager.clearColor(a10 * -20.0f, 1.0f, 0.0f, 0.0f);
                                GlStateManager.scale(0.4f, 0.4f, 0.4f);
                                a3.resetEquippedProgress();
                            }
                            if (Flux.swordAnimation.getValue().equals("Reverse1")) {
                                ItemRenderer itemRenderer6 = a3;
                                itemRenderer6.transformFirstPersonItem(a4, a5);
                                itemRenderer6.resetEquippedProgress();
                                GL11.glTranslated((double)1.0, (double)-0.1, (double)0.5);
                                GL11.glTranslatef((float)-1.0f, (float)(a3.mc.thePlayer.isUser() ? -0.2f : -0.3f), (float)0.1f);
                            }
                            if (Flux.swordAnimation.getValue().equals("1.7")) {
                                ItemRenderer itemRenderer7 = a3;
                                itemRenderer7.transformFirstPersonItem(a4, a5);
                                itemRenderer7.resetEquippedProgress();
                            }
                            if (Flux.swordAnimation.getValue().equals("Vanilla")) {
                                ItemRenderer itemRenderer8 = a3;
                                itemRenderer8.transformFirstPersonItem(a4, 0.0f);
                                itemRenderer8.resetEquippedProgress();
                            }
                            if (Flux.swordAnimation.getValue().equals("Fixed")) {
                                ItemRenderer itemRenderer9 = a3;
                                itemRenderer9.renderOverlays(a5);
                                itemRenderer9.transformFirstPersonItem(a4, 0.0f);
                                itemRenderer9.resetEquippedProgress();
                            }
                            if (!Flux.swordAnimation.getValue().equals("Reverse")) break;
                            ItemRenderer itemRenderer10 = a3;
                            itemRenderer10.renderOverlays(a5);
                            itemRenderer10.transformFirstPersonItem(a4, a5);
                            itemRenderer10.resetEquippedProgress();
                            break;
                        }
                        case 5: {
                            a3.transformFirstPersonItem(a4, 0.0f);
                            a3.func_178098_a(a, (AbstractClientPlayer)a2);
                        }
                    }
                } else {
                    if (!Flux.swordAnimation.getValue().equals("SlideFull")) {
                        a3.renderOverlays(a5);
                    }
                    a3.transformFirstPersonItem(a4, a5);
                }
                itemRenderer3 = a3;
            }
            itemRenderer3.renderItem((EntityLivingBase)a2, a3.itemToRender, ItemCameraTransforms$TransformType.GUI);
        } else if (!a2.isInvisible()) {
            a3.func_178095_a((AbstractClientPlayer)a2, a4, a5);
        }
        GlStateManager.pushMatrix();
        GlStateManager.enableCull();
        RenderHelper.<clinit>();
    }

    private void renderPlayerArms(AbstractClientPlayer a) {
        ItemRenderer a2;
        ItemRenderer itemRenderer = a2;
        itemRenderer.mc.getTextureManager().deleteTexture(a.getLocationCape());
        RenderPlayer a3 = (RenderPlayer)itemRenderer.renderManager.getEntityRenderObject(a2.mc.thePlayer);
        if (!a.isInvisible()) {
            GlStateManager.enableDepth();
            ItemRenderer itemRenderer2 = a2;
            itemRenderer2.renderRightArm(a3);
            itemRenderer2.renderLeftArm(a3);
            GlStateManager.disableFog();
        }
    }

    /*
     * WARNING - void declaration
     */
    private void func_178108_a(float a, TextureAtlasSprite a2) {
        void a3;
        ItemRenderer a4;
        a4.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a5 = tessellator.getWorldRenderer();
        float a6 = 0.1f;
        GlStateManager.color(0.1f, 0.1f, 0.1f, 0.5f);
        GlStateManager.disableRescaleNormal();
        float a7 = -1.0f;
        float a8 = 1.0f;
        float a9 = -1.0f;
        float a10 = 1.0f;
        float a11 = -0.5f;
        TextureAtlasSprite textureAtlasSprite = a2;
        float a12 = textureAtlasSprite.getMinU();
        float a13 = textureAtlasSprite.getMaxV();
        float a14 = textureAtlasSprite.getMinV();
        float f = textureAtlasSprite.getMaxU();
        WorldRenderer worldRenderer = a5;
        WorldRenderer worldRenderer2 = a5;
        a5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(-1.0, -1.0, -0.5).tex(a13, (double)a3).noColor();
        worldRenderer2.pos(1.0, -1.0, -0.5).tex(a12, (double)a3).noColor();
        worldRenderer.pos(1.0, 1.0, -0.5).tex(a12, a14).noColor();
        worldRenderer.pos(-1.0, 1.0, -0.5).tex(a13, a14).noColor();
        tessellator.<clinit>();
        GlStateManager.pushMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void func_178110_a(EntityPlayerSP a, float a2) {
        EntityPlayerSP entityPlayerSP = a;
        EntityPlayerSP entityPlayerSP2 = a;
        float a3 = entityPlayerSP.prevRenderArmPitch + (entityPlayerSP2.lastReportedYaw - a.prevRenderArmPitch) * a2;
        EntityPlayerSP entityPlayerSP3 = a;
        float a4 = entityPlayerSP.renderArmPitch + (entityPlayerSP3.prevRenderArmYaw - entityPlayerSP3.renderArmPitch) * a2;
        GlStateManager.clearColor((entityPlayerSP2.isJumping - a3) * 0.1f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor((float)((entityPlayerSP.clientBrand - a4) * 0.1f), 0.0f, 1.0f, 0.0f);
    }

    private boolean isBlockTranslucent(Block a) {
        if (a != null && a.getBlockLayer() == EnumWorldBlockLayer.TRANSLUCENT) {
            return true;
        }
        return false;
    }

    private float func_178100_c(float a) {
        float a2 = 1.0f - a / 45.0f + 0.1f;
        a2 = MathHelper.clamp_float(a2, 0.0f, 1.0f);
        a2 = -MathHelper.sqrt_float(a2 * (float)Math.PI) * 0.5f + 0.5f;
        return a2;
    }

    private void renderOverlays(float a) {
        float a2 = -0.4f * MathHelper.cos(MathHelper.abs(a) * (float)Math.PI);
        float a3 = 0.2f * MathHelper.cos(MathHelper.abs(a) * (float)Math.PI * 2.0f);
        float a4 = -0.2f * MathHelper.cos(a * (float)Math.PI);
        GlStateManager.translate(a2, a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    public ItemRenderer(Minecraft minecraft) {
        void a;
        ItemRenderer a2;
        ItemRenderer itemRenderer = a2;
        a2.equippedItemSlot = -1;
        a2.mc = a;
        itemRenderer.renderManager = a2.mc.getRenderManager();
        itemRenderer.itemRenderer = minecraft.getRenderItem();
    }

    private void method3261(float a, float a2) {
        GlStateManager.disableRescaleNormal();
        GlStateManager.clearColor(a, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(a2, 0.0f, 1.0f, 0.0f);
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.pushMatrix();
    }

    /*
     * WARNING - void declaration
     */
    private void renderWaterOverlayTexture(float a) {
        void a2;
        ItemRenderer a3;
        ItemRenderer itemRenderer = a3;
        itemRenderer.mc.getTextureManager().deleteTexture(RES_UNDERWATER_OVERLAY);
        Tessellator a4 = Tessellator.getInstance();
        WorldRenderer a5 = a4.getWorldRenderer();
        float f = itemRenderer.mc.thePlayer.getBrightness(a);
        GlStateManager.color(f, f, f, 0.5f);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableRescaleNormal();
        float a6 = 4.0f;
        float a7 = -1.0f;
        float a8 = 1.0f;
        float a9 = -1.0f;
        float a10 = 1.0f;
        float a11 = -0.5f;
        reference var11_10 = -itemRenderer.mc.thePlayer.clientBrand / 64.0f;
        float f2 = itemRenderer.mc.thePlayer.isJumping / 64.0f;
        WorldRenderer worldRenderer = a5;
        WorldRenderer worldRenderer2 = a5;
        a5.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(-1.0, -1.0, -0.5).tex(4.0f + var11_10, 4.0f + a2).noColor();
        worldRenderer2.pos(1.0, -1.0, -0.5).tex(0.0f + var11_10, 4.0f + a2).noColor();
        worldRenderer.pos(1.0, 1.0, -0.5).tex(0.0f + var11_10, 0.0f + a2).noColor();
        worldRenderer.pos(-1.0, 1.0, -0.5).tex(4.0f + var11_10, 0.0f + a2).noColor();
        a4.<clinit>();
        GlStateManager.pushMatrix();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.<clinit>();
    }

    public void resetEquippedProgress2() {
        a.prevEquippedProgress = 0.0f;
    }

    public void renderFireInFirstPerson(float a) {
        ItemRenderer a2;
        GlStateManager.enableTexture2D();
        if (a2.mc.thePlayer.isSpectator()) {
            int a3;
            ItemRenderer itemRenderer = a2;
            IBlockState a4 = itemRenderer.mc.theWorld.getBlockState(new BlockPos(a2.mc.thePlayer));
            EntityPlayerSP a5 = itemRenderer.mc.thePlayer;
            int n = a3 = 0;
            while (true) {
                if (n >= 8) break;
                EntityPlayerSP entityPlayerSP = a5;
                double a6 = entityPlayerSP.movedDistance + (double)(((float)((a3 >> 0) % 2) - 0.5f) * a5.inventory * 0.8f);
                float a7 = entityPlayerSP.renderOffsetY + (double)(((float)((a3 >> 1) % 2) - 0.5f) * 0.1f);
                double a8 = entityPlayerSP.limbSwingAmount + (double)(((float)((a3 >> 2) % 2) - 0.5f) * a5.inventory * 0.8f);
                BlockPos a9 = new BlockPos(a6, a7 + (double)a5.getAbsorptionAmount(), a8);
                IBlockState a10 = a2.mc.theWorld.getBlockState(a9);
                if (a10.getBlock().canSilkHarvest()) {
                    a4 = a10;
                }
                n = ++a3;
            }
            if (a4.getBlock().getLightValue() != -1) {
                ItemRenderer itemRenderer2 = a2;
                itemRenderer2.func_178108_a(a, itemRenderer2.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(a4));
            }
        }
        if (!a2.mc.thePlayer.isSpectator()) {
            if (a2.mc.thePlayer.isInsideOfMaterial(Material.coral)) {
                a2.renderWaterOverlayTexture(a);
            }
            if (a2.mc.thePlayer.getAlwaysRenderNameTag()) {
                a2.func_178105_d(a);
            }
        }
        GlStateManager.disableTexture2D();
    }

    private void renderItemMap(AbstractClientPlayer a, float a2, float a3, float a4) {
        ItemRenderer a5;
        float a6 = -0.4f * MathHelper.cos(MathHelper.abs(a4) * (float)Math.PI);
        float a7 = 0.2f * MathHelper.cos(MathHelper.abs(a4) * (float)Math.PI * 2.0f);
        float a8 = -0.2f * MathHelper.cos(a4 * (float)Math.PI);
        GlStateManager.translate(a6, a7, a8);
        ItemRenderer itemRenderer = a5;
        float a9 = itemRenderer.func_178100_c(a2);
        GlStateManager.translate(0.0f, 0.04f, -0.72f);
        GlStateManager.translate(0.0f, a3 * -1.2f, 0.0f);
        GlStateManager.translate(0.0f, a9 * -0.5f, 0.0f);
        GlStateManager.clearColor(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a9 * -85.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(0.0f, 1.0f, 0.0f, 0.0f);
        itemRenderer.renderPlayerArms(a);
        float f = a4;
        float a10 = MathHelper.cos(f * f * (float)Math.PI);
        float a11 = MathHelper.cos(MathHelper.abs(a4) * (float)Math.PI);
        GlStateManager.clearColor(a10 * -20.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(a11 * -20.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(a11 * -80.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.scale(0.38f, 0.38f, 0.38f);
        GlStateManager.clearColor(90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.clearColor(0.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.translate(-1.0f, -1.0f, 0.0f);
        GlStateManager.scale(0.015625f, 0.015625f, 0.015625f);
        itemRenderer.mc.getTextureManager().deleteTexture(RES_MAP_BACKGROUND);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a12 = tessellator.getWorldRenderer();
        GL11.glNormal3f((float)0.0f, (float)0.0f, (float)-1.0f);
        WorldRenderer worldRenderer = a12;
        WorldRenderer worldRenderer2 = a12;
        a12.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(-7.0, 135.0, 0.0).tex(0.0, 1.0).noColor();
        worldRenderer2.pos(135.0, 135.0, 0.0).tex(1.0, 1.0).noColor();
        worldRenderer.pos(135.0, -7.0, 0.0).tex(1.0, 0.0).noColor();
        worldRenderer.pos(-7.0, -7.0, 0.0).tex(0.0, 0.0).noColor();
        tessellator.<clinit>();
        ItemRenderer itemRenderer2 = a5;
        MapData a13 = Items.filled_map.getMapData(itemRenderer2.itemToRender, itemRenderer2.mc.theWorld);
        if (a13 != null) {
            a5.mc.entityRenderer.getMapItemRenderer().renderMap(a13, false);
        }
    }

    private void renderLeftArm(RenderPlayer a) {
        ItemRenderer a2;
        GlStateManager.disableRescaleNormal();
        GlStateManager.clearColor(92.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(41.0f, 0.0f, 0.0f, 1.0f);
        GlStateManager.translate(-0.3f, -1.1f, 0.45f);
        a.renderLeftArm(a2.mc.thePlayer);
        GlStateManager.pushMatrix();
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
}

