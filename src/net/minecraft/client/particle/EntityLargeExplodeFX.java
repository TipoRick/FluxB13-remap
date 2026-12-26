/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityLargeExplodeFX
extends EntityFX {
    private static final ResourceLocation EXPLOSION_TEXTURE;
    private int field_70581_a;
    private TextureManager theRenderEngine;
    private float field_70582_as;
    private int field_70584_aq;
    private static final VertexFormat field_181549_az;

    public static void onUpdate() {
        VertexFormat vertexFormat;
        EXPLOSION_TEXTURE = new ResourceLocation("textures/entity/explosion.png");
        vertexFormat.clear();
        field_181549_az = vertexFormat.addElement(DefaultVertexFormats.COLOR_4UB).addElement(DefaultVertexFormats.NORMAL_3B).addElement(DefaultVertexFormats.TEX_2F).addElement(DefaultVertexFormats.PADDING_1B).addElement(DefaultVertexFormats.TEX_2S).addElement(DefaultVertexFormats.POSITION_3F);
    }

    @Override
    public int getFXLayer() {
        return 3;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 61680;
    }

    public EntityLargeExplodeFX(TextureManager a, World a2, double a3, double a4, double a5, double a6, double a7, double a8) {
        super(a2, a3, a4, a5, 0.0, 0.0, 0.0);
        EntityLargeExplodeFX a9;
        a9.theRenderEngine = a;
        a9.field_70584_aq = 6 + a9.particleGravity.nextInt(4);
        a9.particleGreen = a9.particleRed = a9.particleGravity.nextFloat() * 0.6f + 0.4f;
        a9.particleScale = a9.particleRed;
        a9.field_70582_as = 1.0f - (float)a6 * 0.5f;
    }

    @Override
    public void renderParticle(WorldRenderer a, Entity a2, float a3, float a4, float a5, float a6, float a7, float a8) {
        EntityLargeExplodeFX a9;
        int a10 = (int)(((float)a9.field_70581_a + a3) * 15.0f / (float)a9.field_70584_aq);
        if (a10 <= 15) {
            EntityLargeExplodeFX entityLargeExplodeFX = a9;
            EntityLargeExplodeFX entityLargeExplodeFX2 = a9;
            entityLargeExplodeFX2.theRenderEngine.deleteTexture(EXPLOSION_TEXTURE);
            float a11 = (float)(a10 % 4) / 4.0f;
            float a12 = a11 + 0.24975f;
            float a13 = (float)(a10 / 4) / 4.0f;
            float a14 = a13 + 0.24975f;
            float a15 = 2.0f * a9.field_70582_as;
            float a16 = (float)(entityLargeExplodeFX.posX + (a9.particleTextureJitterX - a9.posX) * (double)a3 - field_70584_aq);
            float a17 = (float)(entityLargeExplodeFX2.EXPLOSION_TEXTURE + (a9.motionY - a9.EXPLOSION_TEXTURE) * (double)a3 - theRenderEngine);
            float a18 = entityLargeExplodeFX.field_70582_as + (a9.posZ - a9.field_70582_as) * (double)a3 - interpPosX;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableAlpha();
            RenderHelper.<clinit>();
            WorldRenderer worldRenderer = a;
            float f = a16;
            WorldRenderer worldRenderer2 = a;
            worldRenderer2.begin(7, field_181549_az);
            EntityLargeExplodeFX entityLargeExplodeFX3 = a9;
            worldRenderer2.pos(a16 - a4 * a15 - a7 * a15, a17 - a5 * a15, a18 - a6 * a15 - a8 * a15).tex(a12, a14).color(entityLargeExplodeFX3.particleScale, entityLargeExplodeFX3.particleGreen, a9.particleRed, 1.0f).lightmap(0, 240).normal(0.0f, 1.0f, 0.0f).noColor();
            EntityLargeExplodeFX entityLargeExplodeFX4 = a9;
            a.pos(f - a4 * a15 + a7 * a15, a17 + a5 * a15, a18 - a6 * a15 + a8 * a15).tex(a12, a13).color(entityLargeExplodeFX4.particleScale, entityLargeExplodeFX4.particleGreen, a9.particleRed, 1.0f).lightmap(0, 240).normal(0.0f, 1.0f, 0.0f).noColor();
            EntityLargeExplodeFX entityLargeExplodeFX5 = a9;
            worldRenderer.pos(f + a4 * a15 + a7 * a15, a17 + a5 * a15, a18 + a6 * a15 + a8 * a15).tex(a11, a13).color(entityLargeExplodeFX5.particleScale, entityLargeExplodeFX5.particleGreen, a9.particleRed, 1.0f).lightmap(0, 240).normal(0.0f, 1.0f, 0.0f).noColor();
            EntityLargeExplodeFX entityLargeExplodeFX6 = a9;
            worldRenderer.pos(a16 + a4 * a15 - a7 * a15, a17 - a5 * a15, a18 + a6 * a15 - a8 * a15).tex(a11, a14).color(entityLargeExplodeFX6.particleScale, entityLargeExplodeFX6.particleGreen, a9.particleRed, 1.0f).lightmap(0, 240).normal(0.0f, 1.0f, 0.0f).noColor();
            Tessellator.getInstance().<clinit>();
            GlStateManager.enableColorLogic();
        }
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

