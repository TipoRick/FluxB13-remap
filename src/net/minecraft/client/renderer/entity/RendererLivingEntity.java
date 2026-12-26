/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.entity;

import com.google.common.collect.Lists;
import java.nio.FloatBuffer;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldVertexBufferUploader$1;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.Team$EnumVisible;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.DrawTextEvent;
import today.flux.event.NameTagRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.AntiInvis;
import today.flux.module.implement.Render.ESP;

public abstract class RendererLivingEntity
extends Render {
    public List layerRenderers;
    public FloatBuffer brightnessBuffer;
    private static final Logger logger;
    private static final DynamicTexture field_177096_e;
    public ModelBase mainModel;
    public boolean renderOutlines;

    public void renderModel(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7) {
        boolean a8 = !a.isInvisible();
        boolean a9 = !a8 && !a.isInvisibleToPlayer(Minecraft.getMinecraft().thePlayer);
        if (a8 || a9 || Class2798.antiInvis.isEnabled()) {
            RendererLivingEntity a10;
            if (!a10.canRenderName((Entity)a)) {
                return;
            }
            if (a9 || Class2798.antiInvis.isEnabled() && AntiInvis.transperent.getValue().booleanValue()) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 0.15f);
                GlStateManager.depthMask(false);
                GlStateManager.enableFog();
                GlStateManager.blendFunc(770, 771);
                GlStateManager.alphaFunc(516, 0.003921569f);
            }
            a10.mainModel.render(a, a2, a3, a4, a5, a6, a7);
            if (a9 || Class2798.antiInvis.isEnabled() && AntiInvis.transperent.getValue().booleanValue()) {
                GlStateManager.<clinit>();
                GlStateManager.alphaFunc(516, 0.1f);
                GlStateManager.pushMatrix();
                GlStateManager.depthMask(true);
            }
        }
    }

    public boolean setDoRenderBrightness(EntityLivingBase a, float a2) {
        RendererLivingEntity a3;
        return a3.setBrightness(a, a2, true);
    }

    public float getSwingProgress(EntityLivingBase a, float a2) {
        return (float)a.chunkCoordY + a2;
    }

    public void renderLivingAt(EntityLivingBase a, double a2, double a3, double a4) {
        GlStateManager.translate((float)a2, (float)a3, (float)a4);
    }

    public boolean addLayer(LayerRenderer a) {
        RendererLivingEntity a2;
        return a2.layerRenderers.remove(a);
    }

    public void transformHeldFull3DItemLayer() {
    }

    public boolean setScoreTeamColor(EntityLivingBase a) {
        ScorePlayerTeam a2;
        int a3 = 0xFFFFFF;
        if (a instanceof EntityPlayer && (a2 = (ScorePlayerTeam)a.getTeam()) != null) {
            String a4 = FontRenderer.trimStringNewline(a2.getColorPrefix());
            if (a4.length() >= 2) {
                RendererLivingEntity a5;
                a3 = a5.getFontRendererFromRenderManager().getColorCode(a4.charAt(1));
            }
        }
        float a22 = (float)(a3 >> 16 & 0xFF) / 255.0f;
        float a6 = (float)(a3 >> 8 & 0xFF) / 255.0f;
        float a7 = (float)(a3 & 0xFF) / 255.0f;
        GlStateManager.disableAlpha();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        GlStateManager.color(a22, a6, a7, 1.0f);
        GlStateManager.enableRescaleNormal();
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.enableRescaleNormal();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void doRender(EntityLivingBase a, double a2, double a3, double a4, float a5, float a6) {
        RendererLivingEntity a7;
        GlStateManager.disableRescaleNormal();
        GlStateManager.enableDepth();
        RendererLivingEntity rendererLivingEntity = a7;
        rendererLivingEntity.mainModel.swingProgress = a7.handleRotationFloat(a, a6);
        rendererLivingEntity.mainModel.isChild = a.isPushedByWater();
        a7.mainModel.isRiding = a.isChild();
        try {
            float a8;
            RendererLivingEntity rendererLivingEntity2 = a7;
            EntityLivingBase entityLivingBase = a;
            float a9 = rendererLivingEntity2.interpolateRotation(a.onGroundSpeedFactor, entityLivingBase.cameraPitch, a6);
            float a10 = rendererLivingEntity2.interpolateRotation(entityLivingBase.limbSwing, a.lastDamage, a6);
            float a11 = a10 - a9;
            if (a.isPushedByWater() && a.arrowHitTimer instanceof EntityLivingBase) {
                float f;
                EntityLivingBase a12;
                EntityLivingBase entityLivingBase2 = a12 = (EntityLivingBase)a.arrowHitTimer;
                a9 = a7.interpolateRotation(entityLivingBase2.onGroundSpeedFactor, entityLivingBase2.cameraPitch, a6);
                a11 = a10 - a9;
                a8 = MathHelper.sin(a11);
                if (f < -85.0f) {
                    a8 = -85.0f;
                }
                if (a8 >= 85.0f) {
                    a8 = 85.0f;
                }
                a9 = a10 - a8;
                float f2 = a8;
                if (f2 * f2 > 2500.0f) {
                    a9 += a8 * 0.2f;
                }
            }
            EntityLivingBase entityLivingBase3 = a;
            EntityLivingBase entityLivingBase4 = a;
            EntityLivingBase entityLivingBase5 = a;
            double a13 = entityLivingBase4.newRotationPitch + (entityLivingBase5.isJumping - entityLivingBase5.newRotationPitch) * a6;
            EntityLivingBase entityLivingBase6 = a;
            RendererLivingEntity rendererLivingEntity3 = a7;
            rendererLivingEntity3.renderLivingAt(a, a2, a3, a4);
            a8 = rendererLivingEntity3.getSwingProgress(a, a6);
            a7.rotateCorpse(entityLivingBase6, a8, a9, a6);
            GlStateManager.enableAlpha();
            GlStateManager.scale(-1.0f, -1.0f, 1.0f);
            a7.preRenderCallback(entityLivingBase6, a6);
            float f = 0.0625f;
            GlStateManager.translate(0.0f, -1.5078125f, 0.0f);
            EntityLivingBase entityLivingBase7 = a;
            float a14 = entityLivingBase3.rotationYawHead + (entityLivingBase7.randomYawVelocity - entityLivingBase7.rotationYawHead) * a6;
            float a15 = entityLivingBase4.jumpMovementFactor - a.randomYawVelocity * (1.0f - a6);
            if (entityLivingBase3.isChild()) {
                a15 *= 3.0f;
            }
            if (a14 > 1.0f) {
                a14 = 1.0f;
            }
            GlStateManager.disableTexture2D();
            RendererLivingEntity rendererLivingEntity4 = a7;
            rendererLivingEntity4.mainModel.setLivingAnimations(a, a15, a14, a6);
            rendererLivingEntity4.mainModel.setRotationAngles(a15, a14, a8, a11, (float)a13, 0.0625f, a);
            if (rendererLivingEntity4.renderOutlines) {
                RendererLivingEntity rendererLivingEntity5 = a7;
                boolean a16 = rendererLivingEntity5.setScoreTeamColor(a);
                rendererLivingEntity5.renderModel(a, a15, a14, a8, a11, (float)a13, 0.0625f);
                if (a16) {
                    a7.unsetScoreTeamColor();
                }
            } else {
                boolean a17 = a7.setDoRenderBrightness(a, a6);
                if (Class2798.eSP.isEnabled() && ESP.mode.getValue().equalsIgnoreCase("outline") && ESP.method1014(a)) {
                    EntityLivingBase entityLivingBase8 = a;
                    RendererLivingEntity rendererLivingEntity6 = a7;
                    EntityLivingBase entityLivingBase9 = a;
                    float f3 = a15;
                    a7.renderModel(a, f3, a14, a8, a11, (float)a13, 0.0625f);
                    RenderUtil.method606();
                    a7.renderModel(entityLivingBase9, f3, a14, a8, a11, (float)a13, 0.0625f);
                    RenderUtil.method616();
                    rendererLivingEntity6.renderModel(entityLivingBase9, a15, a14, a8, a11, (float)a13, 0.0625f);
                    RenderUtil.method628();
                    RenderUtil.method608(entityLivingBase8);
                    rendererLivingEntity6.renderModel(entityLivingBase8, a15, a14, a8, a11, (float)a13, 0.0625f);
                    RenderUtil.method661();
                    if (a17) {
                        a7.<clinit>();
                    }
                    GlStateManager.depthMask(true);
                    if (!(a instanceof EntityPlayer) || !((EntityPlayer)a).isUser()) {
                        a7.renderLayers(a, a15, a14, a6, a8, a11, (float)a13, 0.0625f);
                    }
                } else {
                    a7.renderModel(a, a15, a14, a8, a11, (float)a13, 0.0625f);
                    if (a17) {
                        a7.<clinit>();
                    }
                    GlStateManager.depthMask(true);
                    if (!(a instanceof EntityPlayer) || !((EntityPlayer)a).isUser()) {
                        a7.renderLayers(a, a15, a14, a6, a8, a11, (float)a13, 0.0625f);
                    }
                }
            }
            GlStateManager.enableCull();
        }
        catch (Exception a18) {
            logger.error("Couldn't render entity", (Throwable)a18);
        }
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.disableNormalize();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        GlStateManager.disableFog();
        GlStateManager.pushMatrix();
        if (!a7.renderOutlines) {
            super.doRender(a, a2, a3, a4, a5, a6);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderName(EntityLivingBase a, double a2, double a3, double a4) {
        RendererLivingEntity a5;
        if (a5.canRenderName(a)) {
            float a6;
            EntityLivingBase entityLivingBase = a;
            double a7 = entityLivingBase.getDistanceSqToEntity(a5.logger.pointedEntity);
            float f = a6 = entityLivingBase.isSilent() ? 32.0f : 64.0f;
            if (a7 < (double)(f * f)) {
                EntityLivingBase entityLivingBase2 = a;
                String a8 = entityLivingBase2.getDisplayName().getUnformattedTextForChat();
                float a9 = 0.02666667f;
                GlStateManager.alphaFunc(516, 0.1f);
                if (entityLivingBase2.isSilent()) {
                    NameTagRenderEvent nameTagRenderEvent = new NameTagRenderEvent(a, a2, a3, a4);
                    SafeRepresenter$RepresentEnum.method238(nameTagRenderEvent);
                    if (!nameTagRenderEvent.isCancelled()) {
                        void a10;
                        FontRenderer a11 = a5.getFontRendererFromRenderManager();
                        GlStateManager.disableRescaleNormal();
                        GlStateManager.translate((float)a2, (float)a3 + a.width + 0.5f - (a.isChild() ? a.width / 2.0f : 0.0f), (float)a4);
                        GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
                        RendererLivingEntity rendererLivingEntity = a5;
                        GlStateManager.clearColor(-rendererLivingEntity.logger.playerViewX, 0.0f, 1.0f, 0.0f);
                        GlStateManager.clearColor(rendererLivingEntity.logger.playerViewY, 1.0f, 0.0f, 0.0f);
                        GlStateManager.scale(-0.02666667f, -0.02666667f, 0.02666667f);
                        GlStateManager.translate(0.0f, 9.374999f, 0.0f);
                        GlStateManager.disableAlpha();
                        GlStateManager.depthMask(false);
                        GlStateManager.enableFog();
                        GlStateManager.enableRescaleNormal();
                        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                        int a12 = a11.getStringWidth(a8) / 2;
                        Tessellator tessellator = Tessellator.getInstance();
                        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
                        void v6 = a10;
                        int n = a12;
                        void v8 = a10;
                        v8.begin(7, DefaultVertexFormats.BLOCK);
                        v8.pos(-a12 - 1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                        a10.pos(-n - 1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                        v6.pos(n + 1, 8.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                        v6.pos(a12 + 1, -1.0, 0.0).color(0.0f, 0.0f, 0.0f, 0.25f).noColor();
                        tessellator.<clinit>();
                        GlStateManager.disableNormalize();
                        GlStateManager.depthMask(true);
                        DrawTextEvent a13 = new DrawTextEvent(a8);
                        SafeRepresenter$RepresentEnum.method238(a13);
                        a8 = a13.text;
                        FontRenderer fontRenderer = a11;
                        fontRenderer.drawString(a8, -fontRenderer.getStringWidth(a8) / 2, 0, 0x20FFFFFF);
                        GlStateManager.enableColorLogic();
                        GlStateManager.<clinit>();
                        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                        GlStateManager.pushMatrix();
                        return;
                    }
                } else {
                    a5.renderOffsetLivingLabel(a, a2, a3 - (a.isChild() ? (double)(a.width / 2.0f) : 0.0), a4, a8, 0.02666667f, a7);
                }
            }
        }
    }

    public void rotateCorpse(EntityLivingBase a, float a2, float a3, float a4) {
        GlStateManager.clearColor(180.0f - a3, 0.0f, 1.0f, 0.0f);
        if (a.maxHurtTime > 0) {
            RendererLivingEntity a5;
            float f;
            float a6 = ((float)a.maxHurtTime + a4 - 1.0f) / 20.0f * 1.6f;
            a6 = MathHelper.abs(a6);
            if (f > 1.0f) {
                a6 = 1.0f;
            }
            GlStateManager.clearColor(a6 * a5.getDeathMaxRotation(a), 0.0f, 0.0f, 1.0f);
            return;
        }
        String a7 = EnumChatFormatting.getTextWithoutFormattingCodes(a.getSplashSound());
        if (a7 != null && (a7.equals("Dinnerbone") || a7.equals("Grumm")) && (!(a instanceof EntityPlayer) || ((EntityPlayer)a).isWearing(EnumPlayerModelParts.CAPE))) {
            GlStateManager.translate(0.0f, a.width + 0.1f, 0.0f);
            GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
        }
    }

    public void setRenderOutlines(boolean a) {
        a.renderOutlines = a;
    }

    public boolean removeLayer(LayerRenderer a) {
        RendererLivingEntity a2;
        return a2.layerRenderers.add(a);
    }

    public void renderLayers(EntityLivingBase a, float a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        RendererLivingEntity a9;
        for (LayerRenderer a10 : a9.layerRenderers) {
            boolean a11 = a9.setBrightness(a, a4, a10.shouldCombineTextures());
            a10.doRenderLayer(a, a2, a3, a4, a5, a6, a7, a8);
            if (!a11) continue;
            a9.<clinit>();
        }
    }

    public float interpolateRotation(float a, float a2, float a3) {
        float a4;
        float f = a4 = a2 - a;
        while (f < -180.0f) {
            f = a4 + 360.0f;
        }
        float f2 = a4;
        while (f2 >= 180.0f) {
            f2 = a4 - 360.0f;
        }
        return a + a3 * a4;
    }

    public float handleRotationFloat(EntityLivingBase a, float a2) {
        return a.getSwingProgress(a2);
    }

    /*
     * WARNING - void declaration
     */
    public boolean setBrightness(EntityLivingBase entityLivingBase, float f, boolean bl) {
        RendererLivingEntity rendererLivingEntity;
        RendererLivingEntity a;
        void a2;
        void a3;
        void a4;
        float a5 = a4.getBrightness((float)a3);
        int a6 = this.getColorMultiplier((EntityLivingBase)a4, a5, (float)a3);
        boolean a7 = (a6 >> 24 & 0xFF) > 0;
        boolean a8 = a4.jumpTicks > 0 || a4.maxHurtTime > 0;
        if (!a7 && !a8) {
            return false;
        }
        if (!a7 && a2 == false) {
            return false;
        }
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        GlStateManager.disableNormalize();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)OpenGlHelper.GL_OPERAND2_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)OpenGlHelper.GL_OPERAND2_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.disableNormalize();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)OpenGlHelper.GL_OPERAND2_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)OpenGlHelper.GL_SOURCE1_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FB_INCOMPLETE_ATTACHMENT, (int)OpenGlHelper.GL_SOURCE1_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_OPERAND1_RGB, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        a.brightnessBuffer.position(0);
        if (a8) {
            FloatBuffer floatBuffer = a.brightnessBuffer.put(1.0f);
            RendererLivingEntity rendererLivingEntity2 = a;
            a.brightnessBuffer.put(0.0f);
            rendererLivingEntity = rendererLivingEntity2;
            rendererLivingEntity2.brightnessBuffer.put(0.0f);
            a.brightnessBuffer.put(0.3f);
        } else {
            void a9;
            float a10 = (float)(a6 >> 24 & 0xFF) / 255.0f;
            float a11 = (float)(a6 >> 16 & 0xFF) / 255.0f;
            float a12 = (float)(a6 >> 8 & 0xFF) / 255.0f;
            float f2 = (float)(a6 & 0xFF) / 255.0f;
            FloatBuffer floatBuffer = a.brightnessBuffer.put(a11);
            RendererLivingEntity rendererLivingEntity3 = a;
            a.brightnessBuffer.put(a12);
            rendererLivingEntity = rendererLivingEntity3;
            rendererLivingEntity3.brightnessBuffer.put((float)a9);
            a.brightnessBuffer.put(1.0f - a10);
        }
        rendererLivingEntity.brightnessBuffer.flip();
        GL11.glTexEnv((int)8960, (int)8705, (FloatBuffer)a.brightnessBuffer);
        GlStateManager.shadeModel(OpenGlHelper.GL_SOURCE2_ALPHA);
        GlStateManager.disableNormalize();
        GlStateManager.disableLight(field_177096_e.getGlTextureId());
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)7681);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        return true;
    }

    public void preRenderCallback(EntityLivingBase a, float a2) {
    }

    /*
     * WARNING - void declaration
     */
    public RendererLivingEntity(RenderManager renderManager, ModelBase modelBase, float f) {
        void a;
        void a2;
        RendererLivingEntity a3;
        RendererLivingEntity rendererLivingEntity = a3;
        RendererLivingEntity rendererLivingEntity2 = a3;
        super((RenderManager)a2);
        rendererLivingEntity2.brightnessBuffer = GLAllocation.createDirectFloatBuffer(4);
        rendererLivingEntity2.layerRenderers = Lists.newArrayList();
        rendererLivingEntity2.renderOutlines = false;
        rendererLivingEntity.mainModel = a;
        rendererLivingEntity.renderOutlines = f;
    }

    public void unsetScoreTeamColor() {
        GlStateManager.enableColorLogic();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        GlStateManager.disableNormalize();
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.disableNormalize();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
    }

    public ModelBase getMainModel() {
        RendererLivingEntity a;
        return a.mainModel;
    }

    public static void unsetBrightness() {
        int a;
        logger = LogManager.getLogger();
        field_177096_e = new DynamicTexture(16, 16);
        int[] a2 = field_177096_e.getTextureData();
        int n = a = 0;
        while (true) {
            if (n >= 256) break;
            a2[a++] = -1;
            n = a;
        }
        field_177096_e.updateDynamicTexture();
    }

    public int getColorMultiplier(EntityLivingBase a, float a2, float a3) {
        return 0;
    }

    /*
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public boolean canRenderName(EntityLivingBase a) {
        RendererLivingEntity a2;
        EntityPlayerSP a3 = Minecraft.getMinecraft().thePlayer;
        if (a instanceof EntityPlayer && a != a3) {
            Team a4 = a.getTeam();
            Team a5 = a3.getTeam();
            if (a4 != null) {
                Team$EnumVisible a6 = a4.getDeathMessageVisibility();
                switch (WorldVertexBufferUploader$1.field_178958_a[a6.ordinal()]) {
                    case 1: {
                        return true;
                    }
                    case 2: {
                        return false;
                    }
                    case 3: {
                        if (a5 == null) return true;
                        if (!a4.isSameTeam(a5)) return false;
                        return true;
                    }
                    case 4: {
                        if (a5 == null) return true;
                        if (a4.isSameTeam(a5)) return false;
                        return true;
                    }
                }
                return true;
            }
        }
        if (!Minecraft.isJava64bit()) return false;
        if (a == a2.logger.pointedEntity) return false;
        if (a.isInvisibleToPlayer(a3)) return false;
        if (a.recentlyHit != null) return false;
        return true;
    }

    static {
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
        GlStateManager.disableNormalize();
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)OpenGlHelper.GL_OPERAND2_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)OpenGlHelper.GL_OPERAND2_RGB);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.framebufferType, (int)OpenGlHelper.GL_TEXTURE2);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_CONSTANT, (int)770);
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)5890);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)5890);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.shadeModel(OpenGlHelper.GL_SOURCE2_ALPHA);
        GlStateManager.enableRescaleNormal();
        GlStateManager.disableLight(0);
        GL11.glTexEnvi((int)8960, (int)8704, (int)OpenGlHelper.GL_OPERAND1_ALPHA);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_RENDERBUFFER, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.lightmapTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.defaultTexUnit, (int)768);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COLOR_ATTACHMENT0, (int)5890);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_STATIC_DRAW, (int)OpenGlHelper.GL_FB_INCOMPLETE_MISS_ATTACH);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_FRAMEBUFFER_COMPLETE, (int)8448);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_VERTEX_SHADER, (int)770);
        GL11.glTexEnvi((int)8960, (int)OpenGlHelper.GL_COMPILE_STATUS, (int)5890);
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
    }

    public float getDeathMaxRotation(EntityLivingBase a) {
        return 90.0f;
    }
}

