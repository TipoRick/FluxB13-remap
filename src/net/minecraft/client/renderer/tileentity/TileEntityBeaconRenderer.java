/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.tileentity;

import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntityBeacon$BeamSegment;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public class TileEntityBeaconRenderer
extends TileEntitySpecialRenderer {
    private static final ResourceLocation beaconBeam;

    @Override
    public boolean func_181055_a() {
        return true;
    }

    public static TileEntityBeaconRenderer() {
        beaconBeam = new ResourceLocation("textures/entity/beacon_beam.png");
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

    /*
     * WARNING - void declaration
     */
    public void renderTileEntityAt(TileEntityBeacon a, double a2, double a3, double a4, float a5, int a6) {
        float a7 = a.shouldBeamRender();
        GlStateManager.alphaFunc(516, 0.1f);
        if (a7 > 0.0f) {
            int a8;
            Tessellator a9 = Tessellator.getInstance();
            WorldRenderer a10 = a9.getWorldRenderer();
            GlStateManager.disableCull();
            List a11 = a.getBeamSegments();
            int a12 = 0;
            int n = a8 = 0;
            while (n < a11.size()) {
                void a13;
                TileEntityBeaconRenderer a14;
                TileEntityBeacon$BeamSegment a15 = (TileEntityBeacon$BeamSegment)a11.get(a8);
                int n2 = a12 + a15.getHeight();
                a14.bindTexture(beaconBeam);
                GL11.glTexParameterf((int)3553, (int)10242, (float)10497.0f);
                GL11.glTexParameterf((int)3553, (int)10243, (float)10497.0f);
                GlStateManager.disableAlpha();
                GlStateManager.enableDepth();
                GlStateManager.<clinit>();
                GlStateManager.depthMask(true);
                GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
                double a16 = (double)a.getWorld().getTotalWorldTime() + (double)a5;
                double a17 = MathHelper.wrapAngleTo180_double(-a16 * 0.2 - (double)MathHelper.floor_double(-a16 * 0.1));
                WorldRenderer worldRenderer = a10;
                TileEntityBeacon$BeamSegment tileEntityBeacon$BeamSegment = a15;
                float a18 = tileEntityBeacon$BeamSegment.getColors()[0];
                float a19 = tileEntityBeacon$BeamSegment.getColors()[1];
                float a20 = tileEntityBeacon$BeamSegment.getColors()[2];
                double a21 = a16 * 0.025 * -1.5;
                double a22 = 0.2;
                double a23 = 0.5 + Math.cos(a21 + 2.356194490192345) * 0.2;
                double a24 = 0.5 + Math.sin(a21 + 2.356194490192345) * 0.2;
                double a25 = 0.5 + Math.cos(a21 + 0.7853981633974483) * 0.2;
                double a26 = 0.5 + Math.sin(a21 + 0.7853981633974483) * 0.2;
                double a27 = 0.5 + Math.cos(a21 + 3.9269908169872414) * 0.2;
                double a28 = 0.5 + Math.sin(a21 + 3.9269908169872414) * 0.2;
                double a29 = 0.5 + Math.cos(a21 + 5.497787143782138) * 0.2;
                double a30 = 0.5 + Math.sin(a21 + 5.497787143782138) * 0.2;
                double a31 = 0.0;
                double a32 = 1.0;
                double a33 = -1.0 + a17;
                double a34 = (double)((float)tileEntityBeacon$BeamSegment.getHeight() * a7) * 2.5 + a33;
                double d = a2;
                WorldRenderer worldRenderer2 = a10;
                double d2 = a2;
                WorldRenderer worldRenderer3 = a10;
                double d3 = a2;
                WorldRenderer worldRenderer4 = a10;
                double d4 = a2;
                WorldRenderer worldRenderer5 = a10;
                double d5 = a2;
                WorldRenderer worldRenderer6 = a10;
                a10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer6.pos(a2 + a23, a3 + (double)a13, a4 + a24).tex(1.0, a34).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer6.pos(a2 + a23, a3 + (double)a12, a4 + a24).tex(1.0, a33).color(a18, a19, a20, 1.0f).noColor();
                a10.pos(d5 + a25, a3 + (double)a12, a4 + a26).tex(0.0, a33).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer5.pos(d5 + a25, a3 + (double)a13, a4 + a26).tex(0.0, a34).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer5.pos(a2 + a29, a3 + (double)a13, a4 + a30).tex(1.0, a34).color(a18, a19, a20, 1.0f).noColor();
                a10.pos(d4 + a29, a3 + (double)a12, a4 + a30).tex(1.0, a33).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer4.pos(d4 + a27, a3 + (double)a12, a4 + a28).tex(0.0, a33).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer4.pos(a2 + a27, a3 + (double)a13, a4 + a28).tex(0.0, a34).color(a18, a19, a20, 1.0f).noColor();
                a10.pos(d3 + a25, a3 + (double)a13, a4 + a26).tex(1.0, a34).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer3.pos(d3 + a25, a3 + (double)a12, a4 + a26).tex(1.0, a33).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer3.pos(a2 + a29, a3 + (double)a12, a4 + a30).tex(0.0, a33).color(a18, a19, a20, 1.0f).noColor();
                a10.pos(d2 + a29, a3 + (double)a13, a4 + a30).tex(0.0, a34).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer2.pos(d2 + a27, a3 + (double)a13, a4 + a28).tex(1.0, a34).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer2.pos(a2 + a27, a3 + (double)a12, a4 + a28).tex(1.0, a33).color(a18, a19, a20, 1.0f).noColor();
                a10.pos(d + a23, a3 + (double)a12, a4 + a24).tex(0.0, a33).color(a18, a19, a20, 1.0f).noColor();
                worldRenderer.pos(d + a23, a3 + (double)a13, a4 + a24).tex(0.0, a34).color(a18, a19, a20, 1.0f).noColor();
                a9.<clinit>();
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.depthMask(false);
                a21 = 0.2;
                a22 = 0.2;
                a23 = 0.8;
                a24 = 0.2;
                a25 = 0.2;
                a26 = 0.8;
                a27 = 0.8;
                a28 = 0.8;
                a29 = 0.0;
                a30 = 1.0;
                a31 = -1.0 + a17;
                a32 = (double)((float)a15.getHeight() * a7) + a31;
                double d6 = a2;
                WorldRenderer worldRenderer7 = a10;
                double d7 = a2;
                WorldRenderer worldRenderer8 = a10;
                double d8 = a2;
                WorldRenderer worldRenderer9 = a10;
                double d9 = a2;
                WorldRenderer worldRenderer10 = a10;
                double d10 = a2;
                WorldRenderer worldRenderer11 = a10;
                a10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer11.pos(a2 + 0.2, a3 + (double)a13, a4 + 0.2).tex(1.0, a32).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer11.pos(a2 + 0.2, a3 + (double)a12, a4 + 0.2).tex(1.0, a31).color(a18, a19, a20, 0.125f).noColor();
                a10.pos(d10 + 0.8, a3 + (double)a12, a4 + 0.2).tex(0.0, a31).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer10.pos(d10 + 0.8, a3 + (double)a13, a4 + 0.2).tex(0.0, a32).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer10.pos(a2 + 0.8, a3 + (double)a13, a4 + 0.8).tex(1.0, a32).color(a18, a19, a20, 0.125f).noColor();
                a10.pos(d9 + 0.8, a3 + (double)a12, a4 + 0.8).tex(1.0, a31).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer9.pos(d9 + 0.2, a3 + (double)a12, a4 + 0.8).tex(0.0, a31).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer9.pos(a2 + 0.2, a3 + (double)a13, a4 + 0.8).tex(0.0, a32).color(a18, a19, a20, 0.125f).noColor();
                a10.pos(d8 + 0.8, a3 + (double)a13, a4 + 0.2).tex(1.0, a32).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer8.pos(d8 + 0.8, a3 + (double)a12, a4 + 0.2).tex(1.0, a31).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer8.pos(a2 + 0.8, a3 + (double)a12, a4 + 0.8).tex(0.0, a31).color(a18, a19, a20, 0.125f).noColor();
                a10.pos(d7 + 0.8, a3 + (double)a13, a4 + 0.8).tex(0.0, a32).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer7.pos(d7 + 0.2, a3 + (double)a13, a4 + 0.8).tex(1.0, a32).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer7.pos(a2 + 0.2, a3 + (double)a12, a4 + 0.8).tex(1.0, a31).color(a18, a19, a20, 0.125f).noColor();
                a10.pos(d6 + 0.2, a3 + (double)a12, a4 + 0.2).tex(0.0, a31).color(a18, a19, a20, 0.125f).noColor();
                worldRenderer.pos(d6 + 0.2, a3 + (double)a13, a4 + 0.2).tex(0.0, a32).color(a18, a19, a20, 0.125f).noColor();
                a9.<clinit>();
                GlStateManager.enableColorLogic();
                GlStateManager.disableNormalize();
                GlStateManager.depthMask(true);
                a12 = a13;
                n = ++a8;
            }
            GlStateManager.method3220();
        }
    }
}

