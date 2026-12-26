/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.DrawTextEvent;
import today.flux.event.NameTagRenderEvent;

public abstract class Render {
    public final RenderManager renderManager;
    public float shadowSize;
    private static final ResourceLocation shadowTextures = new ResourceLocation("textures/misc/shadow.png");
    public float shadowOpaque;

    public static void renderOffsetAABB(AxisAlignedBB a, double a2, double a3, double a4) {
        GlStateManager.enableRescaleNormal();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a5 = tessellator.getWorldRenderer();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        WorldRenderer worldRenderer = a5;
        AxisAlignedBB axisAlignedBB = a;
        WorldRenderer worldRenderer2 = a5;
        AxisAlignedBB axisAlignedBB2 = a;
        WorldRenderer worldRenderer3 = a5;
        AxisAlignedBB axisAlignedBB3 = a;
        WorldRenderer worldRenderer4 = a5;
        AxisAlignedBB axisAlignedBB4 = a;
        WorldRenderer worldRenderer5 = a5;
        AxisAlignedBB axisAlignedBB5 = a;
        WorldRenderer worldRenderer6 = a5;
        AxisAlignedBB axisAlignedBB6 = a;
        WorldRenderer worldRenderer7 = a5;
        AxisAlignedBB axisAlignedBB7 = a;
        WorldRenderer worldRenderer8 = a5;
        AxisAlignedBB axisAlignedBB8 = a;
        WorldRenderer worldRenderer9 = a5;
        worldRenderer9.putPosition(a2, a3, a4);
        worldRenderer9.begin(7, DefaultVertexFormats.POSITION);
        a5.pos(axisAlignedBB8.maxZ, a.minY, a.maxX).normal(0.0f, 0.0f, -1.0f).noColor();
        worldRenderer8.pos(axisAlignedBB8.minX, a.minY, a.maxX).normal(0.0f, 0.0f, -1.0f).noColor();
        worldRenderer8.pos(a.minX, a.minZ, a.maxX).normal(0.0f, 0.0f, -1.0f).noColor();
        a5.pos(axisAlignedBB7.maxZ, a.minZ, a.maxX).normal(0.0f, 0.0f, -1.0f).noColor();
        worldRenderer7.pos(axisAlignedBB7.maxZ, a.minZ, a.maxY).normal(0.0f, 0.0f, 1.0f).noColor();
        worldRenderer7.pos(a.minX, a.minZ, a.maxY).normal(0.0f, 0.0f, 1.0f).noColor();
        a5.pos(axisAlignedBB6.minX, a.minY, a.maxY).normal(0.0f, 0.0f, 1.0f).noColor();
        worldRenderer6.pos(axisAlignedBB6.maxZ, a.minY, a.maxY).normal(0.0f, 0.0f, 1.0f).noColor();
        worldRenderer6.pos(a.maxZ, a.minZ, a.maxX).normal(0.0f, -1.0f, 0.0f).noColor();
        a5.pos(axisAlignedBB5.minX, a.minZ, a.maxX).normal(0.0f, -1.0f, 0.0f).noColor();
        worldRenderer5.pos(axisAlignedBB5.minX, a.minZ, a.maxY).normal(0.0f, -1.0f, 0.0f).noColor();
        worldRenderer5.pos(a.maxZ, a.minZ, a.maxY).normal(0.0f, -1.0f, 0.0f).noColor();
        a5.pos(axisAlignedBB4.maxZ, a.minY, a.maxY).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer4.pos(axisAlignedBB4.minX, a.minY, a.maxY).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer4.pos(a.minX, a.minY, a.maxX).normal(0.0f, 1.0f, 0.0f).noColor();
        a5.pos(axisAlignedBB3.maxZ, a.minY, a.maxX).normal(0.0f, 1.0f, 0.0f).noColor();
        worldRenderer3.pos(axisAlignedBB3.maxZ, a.minZ, a.maxY).normal(-1.0f, 0.0f, 0.0f).noColor();
        worldRenderer3.pos(a.maxZ, a.minY, a.maxY).normal(-1.0f, 0.0f, 0.0f).noColor();
        a5.pos(axisAlignedBB2.maxZ, a.minY, a.maxX).normal(-1.0f, 0.0f, 0.0f).noColor();
        worldRenderer2.pos(axisAlignedBB2.maxZ, a.minZ, a.maxX).normal(-1.0f, 0.0f, 0.0f).noColor();
        worldRenderer2.pos(a.minX, a.minZ, a.maxX).normal(1.0f, 0.0f, 0.0f).noColor();
        a5.pos(axisAlignedBB.minX, a.minY, a.maxX).normal(1.0f, 0.0f, 0.0f).noColor();
        worldRenderer.pos(axisAlignedBB.minX, a.minY, a.maxY).normal(1.0f, 0.0f, 0.0f).noColor();
        worldRenderer.pos(a.minX, a.minZ, a.maxY).normal(1.0f, 0.0f, 0.0f).noColor();
        tessellator.<clinit>();
        a5.putPosition(0.0, 0.0, 0.0);
        GlStateManager.disableNormalize();
    }

    public void renderOffsetLivingLabel(Entity a, double a2, double a3, double a4, String a5, float a6, double a7) {
        Render a8;
        a8.renderLivingLabel(a, a5, a2, a3, a4, 64);
    }

    public void renderLivingLabel(Entity a, String a2, double a3, double a4, double a5, int a6) {
        Render a7;
        NameTagRenderEvent nameTagRenderEvent = new NameTagRenderEvent(a, a3, a4, a5);
        SafeRepresenter$RepresentEnum.method238(nameTagRenderEvent);
        if (nameTagRenderEvent.isCancelled()) {
            return;
        }
        int n = a6;
        if (a.getDistanceSqToEntity(a7.renderManager.pointedEntity) <= (double)(n * n)) {
            Render render = a7;
            FontRenderer a8 = render.getFontRendererFromRenderManager();
            float a9 = 1.6f;
            float a10 = 0.016666668f * a9;
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate((float)a3 + 0.0f, (float)a4 + a.width + 0.5f, (float)a5);
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.clearColor(-render.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
            GlStateManager.clearColor(render.renderManager.playerViewY, 1.0f, 0.0f, 0.0f);
            GlStateManager.scale(-a10, -a10, a10);
            GlStateManager.disableAlpha();
            GlStateManager.depthMask(false);
            GlStateManager.enableColorMaterial();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            Tessellator a11 = Tessellator.getInstance();
            WorldRenderer a12 = a11.getWorldRenderer();
            int a13 = 0;
            if (a2.equals("deadmau5")) {
                a13 = -10;
            }
            int a14 = a8.getStringWidth(a2) / 2;
            GlStateManager.enableRescaleNormal();
            WorldRenderer worldRenderer = a12;
            int n2 = a14;
            WorldRenderer worldRenderer2 = a12;
            worldRenderer2.begin(7, DefaultVertexFormats.BLOCK);
            worldRenderer2.pos(-a14 - 1, -1 + a13, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
            a12.pos(-n2 - 1, 8 + a13, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
            worldRenderer.pos(n2 + 1, 8 + a13, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
            worldRenderer.pos(a14 + 1, -1 + a13, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
            a11.<clinit>();
            GlStateManager.disableNormalize();
            DrawTextEvent a15 = new DrawTextEvent(a2);
            SafeRepresenter$RepresentEnum.method238(a15);
            a2 = a15.text;
            FontRenderer fontRenderer = a8;
            fontRenderer.drawString(a2, -fontRenderer.getStringWidth(a2) / 2, a13, 0x20FFFFFF);
            GlStateManager.disableLighting();
            GlStateManager.depthMask(true);
            FontRenderer fontRenderer2 = a8;
            fontRenderer2.drawString(a2, -fontRenderer2.getStringWidth(a2) / 2, a13, -1);
            GlStateManager.enableColorLogic();
            GlStateManager.<clinit>();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.pushMatrix();
        }
    }

    public boolean shouldRender(Entity a, ICamera a2, double a3, double a4, double a5) {
        AxisAlignedBB a6 = a.getEntityBoundingBox();
        if (a6.func_181656_b() || a6.getAverageEdgeLength() == 0.0) {
            a6 = new AxisAlignedBB(a.lastTickPosX - 2.0, a.motionY - 2.0, a.posZ - 2.0, a.lastTickPosX + 2.0, a.motionY + 2.0, a.posZ + 2.0);
        }
        if (a.isInRangeToRender3d(a3, a4, a5) && (a.isOutsideBorder || a2.isBoundingBoxInFrustum(a6))) {
            return true;
        }
        return false;
    }

    public boolean canRenderName(Entity a) {
        Render a2;
        ResourceLocation a3 = a2.getEntityTexture(a);
        if (a3 == null) {
            return false;
        }
        a2.bindTexture(a3);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private void func_180549_a(Block a, double a2, double a3, double a4, BlockPos a5, float a6, float a7, double a8, double a9, double a10) {
        if (a.isOpaqueCube()) {
            double d;
            Render a11;
            WorldRenderer a12 = Tessellator.getInstance().getWorldRenderer();
            double a13 = ((double)a6 - (a3 - ((double)a5.getX() + a9)) / 2.0) * 0.5 * (double)a11.getWorldFromRenderManager().getLightBrightness(a5);
            if (d >= 0.0) {
                void a14;
                if (a13 > 1.0) {
                    a13 = 1.0;
                }
                BlockPos blockPos = a5;
                double a15 = (double)blockPos.getY() + a.getBlockBoundsMaxZ() + a8;
                double a16 = (double)blockPos.getY() + a.getBlockBoundsMaxY() + a8;
                double a17 = (double)blockPos.getX() + a.getBlockBoundsMinZ() + a9 + 0.015625;
                double a18 = (double)blockPos.getZ() + a.getBlockBoundsMinX() + a10;
                double a19 = (double)blockPos.getZ() + a.getBlockBoundsMaxX() + a10;
                float a20 = (float)((a2 - a15) / 2.0 / (double)a7 + 0.5);
                float a21 = (float)((a2 - a16) / 2.0 / (double)a7 + 0.5);
                float a22 = (float)((a4 - a18) / 2.0 / (double)a7 + 0.5);
                float f = (float)((a4 - a19) / 2.0 / (double)a7 + 0.5);
                WorldRenderer worldRenderer = a12;
                WorldRenderer worldRenderer2 = a12;
                worldRenderer2.pos(a15, a17, a18).tex(a20, a22).color(1.0f, 1.0f, 1.0f, (float)a13).noColor();
                worldRenderer2.pos(a15, a17, a19).tex(a20, (double)a14).color(1.0f, 1.0f, 1.0f, (float)a13).noColor();
                worldRenderer.pos(a16, a17, a19).tex(a21, (double)a14).color(1.0f, 1.0f, 1.0f, (float)a13).noColor();
                worldRenderer.pos(a16, a17, a18).tex(a21, a22).color(1.0f, 1.0f, 1.0f, (float)a13).noColor();
            }
        }
    }

    public void doRender(Entity a, double a2, double a3, double a4, float a5, float a6) {
        Render a7;
        a7.renderName(a, a2, a3, a4);
    }

    public abstract ResourceLocation getEntityTexture(Entity var1);

    public void renderName(Entity a, double a2, double a3, double a4) {
        Render a5;
        if (a5.bindEntityTexture(a)) {
            Entity entity = a;
            a5.renderLivingLabel(entity, entity.getDisplayName().getUnformattedTextForChat(), a2, a3, a4, 64);
        }
    }

    public Render(RenderManager renderManager) {
        Render a;
        Render render = a;
        render.shadowSize = 1.0f;
        render.renderManager = renderManager;
    }

    public RenderManager getRenderManager() {
        Render a;
        return a.renderManager;
    }

    public boolean bindEntityTexture(Entity a) {
        if (a.isInLava() && a.shouldSetPosAfterLoading()) {
            return true;
        }
        return false;
    }

    private void renderShadow(Entity a, double a2, double a3, double a4, float a5, float a6) {
        Render a7;
        GlStateManager.enableFog();
        GlStateManager.blendFunc(770, 771);
        Render render = a7;
        render.renderManager.renderEngine.deleteTexture(shadowTextures);
        World a8 = render.getWorldFromRenderManager();
        GlStateManager.depthMask(false);
        float a9 = render.shadowOpaque;
        if (a instanceof EntityLiving) {
            EntityLiving a10 = (EntityLiving)a;
            a9 *= a10.getRenderSizeModifier();
            if (a10.isChild()) {
                a9 *= 0.5f;
            }
        }
        Entity entity = a;
        Entity entity2 = a;
        double a11 = entity.motionX + (entity2.lastTickPosX - a.motionX) * (double)a6;
        double a12 = entity2.lastTickPosY + (a.motionY - a.lastTickPosY) * (double)a6;
        double a13 = entity.prevPosZ + (a.posZ - a.prevPosZ) * (double)a6;
        int a14 = MathHelper.floor_double(a11 - (double)a9);
        int a15 = MathHelper.floor_double(a11 + (double)a9);
        int a16 = MathHelper.floor_double(a12 - (double)a9);
        int a17 = MathHelper.floor_double(a12);
        int a18 = MathHelper.floor_double(a13 - (double)a9);
        int a19 = MathHelper.floor_double(a13 + (double)a9);
        double a20 = a2 - a11;
        double a21 = a3 - a12;
        double a22 = a4 - a13;
        Tessellator a23 = Tessellator.getInstance();
        a23.getWorldRenderer().begin(7, DefaultVertexFormats.POSITION_NORMAL);
        for (BlockPos a24 : BlockPos.getAllInBox(new BlockPos(a14, a16, a18), new BlockPos(a15, a17, a19))) {
            Block a25 = a8.getBlockState(a24.up()).getBlock();
            if (a25.getLightValue() == -1) continue;
            if (a8.getLight(a24) <= 3) continue;
            a7.func_180549_a(a25, a2, a3, a4, a24, a5, a9, a20, a21, a22);
        }
        a23.<clinit>();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.<clinit>();
        GlStateManager.depthMask(true);
    }

    public void bindTexture(ResourceLocation a) {
        Render a2;
        a2.renderManager.renderEngine.deleteTexture(a);
    }

    /*
     * WARNING - void declaration
     */
    private void renderEntityOnFire(Entity a, double a2, double a3, double a4, float a5) {
        Render a6;
        GlStateManager.disableAlpha();
        TextureMap textureMap = Minecraft.getMinecraft().getTextureMapBlocks();
        TextureAtlasSprite a7 = textureMap.method1981("minecraft:blocks/fire_layer_0");
        TextureAtlasSprite a8 = textureMap.method1981("minecraft:blocks/fire_layer_1");
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
        Entity entity = a;
        float a9 = entity.fallDistance * 1.4f;
        GlStateManager.scale(a9, a9, a9);
        Tessellator a10 = Tessellator.getInstance();
        WorldRenderer a11 = a10.getWorldRenderer();
        float a12 = 0.5f;
        float a13 = 0.0f;
        float a14 = entity.width / a9;
        float f = (float)(entity.motionY - a.getEntityBoundingBox().minZ);
        GlStateManager.clearColor(-a6.renderManager.playerViewX, 0.0f, 1.0f, 0.0f);
        GlStateManager.translate(0.0f, 0.0f, -0.3f + (float)((int)a14) * 0.02f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float a15 = 0.0f;
        int a16 = 0;
        a11.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        float f2 = a14;
        while (f2 > 0.0f) {
            void a17;
            void a18;
            TextureAtlasSprite textureAtlasSprite = a16 % 2 == 0 ? a7 : a8;
            a6.bindTexture(TextureMap.locationBlocksTexture);
            void v3 = a18;
            float a19 = v3.getMinU();
            float a20 = v3.getMinV();
            float a21 = a18.getMaxV();
            float a22 = v3.getMaxU();
            if (a16 / 2 % 2 == 0) {
                float f3 = a21;
                a21 = a19;
                a19 = f3;
            }
            WorldRenderer worldRenderer = a11;
            float f4 = a12;
            WorldRenderer worldRenderer2 = a11;
            worldRenderer2.pos(a12 - a13, 0.0f - a17, a15).tex(a21, a22).noColor();
            worldRenderer2.pos(-a12 - a13, 0.0f - a17, a15).tex(a19, a22).noColor();
            worldRenderer.pos(-f4 - a13, 1.4f - a17, a15).tex(a19, a20).noColor();
            worldRenderer.pos(f4 - a13, 1.4f - a17, a15).tex(a21, a20).noColor();
            a17 -= 0.45f;
            a12 *= 0.9f;
            ++a16;
            a15 += 0.03f;
            f2 = a14 -= 0.45f;
        }
        a10.<clinit>();
        GlStateManager.pushMatrix();
        GlStateManager.enableColorLogic();
    }

    private World getWorldFromRenderManager() {
        Render a;
        return a.renderManager.worldObj;
    }

    public void doRenderShadowAndFire(Entity a, double a2, double a3, double a4, float a5, float a6) {
        Render a7;
        if (a7.renderManager.options != null) {
            if (a7.renderManager.options.flag38 && a7.shadowOpaque > 0.0f && !a.isInvisible() && a7.renderManager.isDebugBoundingBox()) {
                float f;
                double a8 = a7.renderManager.getDistanceToCamera(a.lastTickPosX, a.motionY, a.posZ);
                float a9 = (float)((1.0 - a8 / 256.0) * (double)a7.shadowSize);
                if (f > 0.0f) {
                    a7.renderShadow(a, a2, a3, a4, a9, a6);
                }
            }
            if (!(!a.isImmuneToFire() || a instanceof EntityPlayer && ((EntityPlayer)a).isUser())) {
                a7.renderEntityOnFire(a, a2, a3, a4, a6);
            }
        }
    }

    public FontRenderer getFontRendererFromRenderManager() {
        Render a;
        return a.renderManager.getFontRenderer();
    }
}

