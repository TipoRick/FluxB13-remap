/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.tileentity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBanner;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.LayeredColorMaskTexture;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$TimedBannerTexture;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.tileentity.TileEntityBanner$EnumBannerPattern;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TileEntityBannerRenderer
extends TileEntitySpecialRenderer {
    private static final ResourceLocation BANNERTEXTURES;
    private static final Map DESIGNS;
    private ModelBanner bannerModel;

    public static TileEntityBannerRenderer() {
        DESIGNS = Maps.newHashMap();
        BANNERTEXTURES = new ResourceLocation("textures/entity/banner_base.png");
    }

    /*
     * WARNING - void declaration
     */
    public void renderTileEntityAt(TileEntityBanner a, double a2, double a3, double a4, float a5, int a6) {
        TileEntityBannerRenderer a7;
        void a8;
        TileEntityBanner tileEntityBanner;
        float a9;
        boolean a10 = a.getWorld() != null;
        boolean a11 = !a10 || a.getBlockType() == Blocks.cocoa;
        int a12 = a10 ? a.getBlockMetadata() : 0;
        long a13 = a10 ? a.getWorld().getTotalWorldTime() : 0L;
        GlStateManager.disableRescaleNormal();
        float a14 = 0.6666667f;
        if (a11) {
            GlStateManager.translate((float)a2 + 0.5f, (float)a3 + 0.75f * a14, (float)a4 + 0.5f);
            a9 = (float)(a12 * 360) / 16.0f;
            GlStateManager.clearColor(-a9, 0.0f, 1.0f, 0.0f);
            tileEntityBanner = a;
            a7.bannerModel.bannerStand.compiled = true;
        } else {
            a9 = 0.0f;
            if (a12 == 2) {
                a9 = 180.0f;
            }
            if (a12 == 4) {
                a9 = 90.0f;
            }
            if (a12 == 5) {
                a9 = -90.0f;
            }
            GlStateManager.translate((float)a2 + 0.5f, (float)a3 - 0.25f * a14, (float)a4 + 0.5f);
            GlStateManager.clearColor(-a9, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -0.3125f, -0.4375f);
            tileEntityBanner = a;
            a7.bannerModel.bannerStand.compiled = false;
        }
        BlockPos a15 = tileEntityBanner.getPos();
        float f = (float)(a15.getY() * 7 + a15.getX() * 9 + a15.getZ() * 13) + (float)a13 + a5;
        a7.bannerModel.bannerSlate.offsetY = (-0.0125f + 0.01f * MathHelper.sqrt_float((float)(a8 * (float)Math.PI * 0.02f))) * (float)Math.PI;
        GlStateManager.enableAlpha();
        ResourceLocation a16 = a7.func_178463_a(a);
        if (a16 != null) {
            TileEntityBannerRenderer tileEntityBannerRenderer = a7;
            tileEntityBannerRenderer.bindTexture(a16);
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(a14, -a14, -a14);
            tileEntityBannerRenderer.bannerModel.renderBanner();
            GlStateManager.pushMatrix();
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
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

    private ResourceLocation func_178463_a(TileEntityBanner a) {
        String a2 = a.func_175116_e();
        if (a2.isEmpty()) {
            return null;
        }
        TileEntityBannerRenderer$TimedBannerTexture a3 = (TileEntityBannerRenderer$TimedBannerTexture)DESIGNS.get(a2);
        if (a3 == null) {
            Iterator iterator;
            Object a4;
            Object a5;
            if (DESIGNS.size() >= 256) {
                long a6 = System.currentTimeMillis();
                a5 = DESIGNS.keySet().iterator();
                while (a5.hasNext()) {
                    String a7 = (String)a5.next();
                    a4 = (TileEntityBannerRenderer$TimedBannerTexture)DESIGNS.get(a7);
                    if (a6 - ((TileEntityBannerRenderer$TimedBannerTexture)a4).systemTime <= 60000L) continue;
                    Minecraft.getMinecraft().getTextureManager().bindTexture(((TileEntityBannerRenderer$TimedBannerTexture)a4).bannerTexture);
                    a5.remove();
                }
                if (DESIGNS.size() >= 256) {
                    return null;
                }
            }
            TileEntityBanner tileEntityBanner = a;
            List a8 = tileEntityBanner.getPatternList();
            List a9 = tileEntityBanner.getColorList();
            a5 = Lists.newArrayList();
            Iterator iterator2 = iterator = a8.iterator();
            while (iterator2.hasNext()) {
                a4 = (TileEntityBanner$EnumBannerPattern)((Object)iterator.next());
                iterator2 = iterator;
                a5.add("textures/entity/banner/" + ((TileEntityBanner$EnumBannerPattern)((Object)a4)).getPatternID() + ".png");
            }
            TileEntityBannerRenderer$TimedBannerTexture tileEntityBannerRenderer$TimedBannerTexture = a3 = new TileEntityBannerRenderer$TimedBannerTexture(null);
            tileEntityBannerRenderer$TimedBannerTexture.bannerTexture = new ResourceLocation(a2);
            Minecraft.getMinecraft().getTextureManager().loadTexture(a3.bannerTexture, new LayeredColorMaskTexture(BANNERTEXTURES, (List)a5, a9));
            DESIGNS.put(a2, a3);
        }
        a3.systemTime = System.currentTimeMillis();
        return a3.bannerTexture;
    }
}

