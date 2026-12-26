/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import java.awt.Color;
import net.minecraft.block.BlockChest;
import net.minecraft.client.model.ModelChest;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.ResourceLocation;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.StorageESP;

public class TileEntityChestRenderer
extends TileEntitySpecialRenderer {
    private static final ResourceLocation textureTrappedDouble;
    private ModelChest simpleChest;
    private static final ResourceLocation textureChristmasDouble;
    private boolean isChristams;
    private ModelChest largeChest;
    private static final ResourceLocation textureNormalDouble;
    private static final ResourceLocation textureTrapped;
    private static final ResourceLocation textureChristmas;
    private static final ResourceLocation textureNormal;

    public void renderTileEntityAt(TileEntityChest a, double a2, double a3, double a4, float a5, int a6) {
        int a7;
        Object a8;
        TileEntityChest tileEntityChest;
        GlStateManager.disableLighting();
        GlStateManager.bindTexture(515);
        GlStateManager.depthMask(true);
        if (!a.isInvalid()) {
            boolean bl = false;
            tileEntityChest = a;
        } else {
            TileEntityChest tileEntityChest2 = a;
            a8 = tileEntityChest2.getBlockType();
            a7 = tileEntityChest2.getBlockMetadata();
            if (a8 instanceof BlockChest && a7 == 0) {
                ((BlockChest)a8).checkForSurroundingChests(a.getWorld(), a.getPos(), a.getWorld().getBlockState(a.getPos()));
                a7 = a.getBlockMetadata();
            }
            TileEntityChest tileEntityChest3 = a;
            tileEntityChest = tileEntityChest3;
            tileEntityChest3.invalidate();
        }
        if (tileEntityChest.adjacentChestZNeg == null && a.adjacentChestZPos == null) {
            float a9;
            TileEntityChestRenderer a10;
            if (a.adjacentChestXPos == null && a.adjacentChestXNeg == null) {
                a8 = a10.simpleChest;
                if (a6 >= 0) {
                    a10.bindTexture(textureChristmas[a6]);
                    GlStateManager.matrixMode(5890);
                    GlStateManager.disableRescaleNormal();
                    GlStateManager.scale(4.0f, 4.0f, 1.0f);
                    GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
                    GlStateManager.matrixMode(5888);
                } else if (a.getSizeInventory() == 1) {
                    a10.bindTexture(textureChristmasDouble);
                } else {
                    TileEntityChestRenderer tileEntityChestRenderer = a10;
                    if (a10.isChristams) {
                        tileEntityChestRenderer.bindTexture(textureNormalDouble);
                    } else {
                        tileEntityChestRenderer.bindTexture(textureNormal);
                    }
                }
            } else {
                a8 = a10.largeChest;
                if (a6 >= 0) {
                    a10.bindTexture(textureChristmas[a6]);
                    GlStateManager.matrixMode(5890);
                    GlStateManager.disableRescaleNormal();
                    GlStateManager.scale(8.0f, 4.0f, 1.0f);
                    GlStateManager.translate(0.0625f, 0.0625f, 0.0625f);
                    GlStateManager.matrixMode(5888);
                } else if (a.getSizeInventory() == 1) {
                    a10.bindTexture(textureTrapped);
                } else {
                    TileEntityChestRenderer tileEntityChestRenderer = a10;
                    if (a10.isChristams) {
                        tileEntityChestRenderer.bindTexture(textureChristmas);
                    } else {
                        tileEntityChestRenderer.bindTexture(textureTrappedDouble);
                    }
                }
            }
            GlStateManager.disableRescaleNormal();
            GlStateManager.enableAlpha();
            if (a6 < 0) {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            }
            GlStateManager.translate((float)a2, (float)a3 + 1.0f, (float)a4 + 1.0f);
            GlStateManager.scale(1.0f, -1.0f, -1.0f);
            GlStateManager.translate(0.5f, 0.5f, 0.5f);
            int a11 = 0;
            if (a7 == 2) {
                a11 = 180;
            }
            if (a7 == 3) {
                a11 = 0;
            }
            if (a7 == 4) {
                a11 = 90;
            }
            if (a7 == 5) {
                a11 = -90;
            }
            if (a7 == 2 && a.adjacentChestXPos != null) {
                GlStateManager.translate(1.0f, 0.0f, 0.0f);
            }
            if (a7 == 5 && a.adjacentChestXNeg != null) {
                GlStateManager.translate(0.0f, 0.0f, -1.0f);
            }
            GlStateManager.clearColor(a11, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(-0.5f, -0.5f, -0.5f);
            TileEntityChest tileEntityChest4 = a;
            TileEntityChest tileEntityChest5 = a;
            float a12 = tileEntityChest4.prevLidAngle + (tileEntityChest4.lidAngle - tileEntityChest5.prevLidAngle) * a5;
            if (tileEntityChest5.adjacentChestZNeg != null) {
                float f;
                a9 = a.adjacentChestZNeg.prevLidAngle + (a.adjacentChestZNeg.lidAngle - a.adjacentChestZNeg.prevLidAngle) * a5;
                if (f > a12) {
                    a12 = a9;
                }
            }
            if (a.adjacentChestZPos != null) {
                float f;
                a9 = a.adjacentChestZPos.prevLidAngle + (a.adjacentChestZPos.lidAngle - a.adjacentChestZPos.prevLidAngle) * a5;
                if (f > a12) {
                    a12 = a9;
                }
            }
            float f = a12 = 1.0f - a12;
            a12 = 1.0f - f * f * a12;
            ((ModelChest)a8).chestBelow.offsetY = -(a12 * (float)Math.PI / 2.0f);
            if (Class2798.storageESP.isEnabled() && StorageESP.chest.getValue().booleanValue() && a.isInvalid()) {
                Object object = a8;
                ((ModelChest)object).renderAll();
                RenderUtil.method606();
                ((ModelChest)object).renderAll();
                RenderUtil.method616();
                ((ModelChest)object).renderAll();
                RenderUtil.method628();
                RenderUtil.method617(Class2798.chestStealer.isEnabled() && Class2798.chestStealer.list.contains(a.getPos()) ? new Color(105, 51, 23).getRGB() : new Color(255, 161, 27).getRGB());
                ((ModelChest)a8).renderAll();
                RenderUtil.method661();
            } else {
                ((ModelChest)a8).renderAll();
            }
            GlStateManager.enableCull();
            GlStateManager.pushMatrix();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            if (a6 >= 0) {
                GlStateManager.matrixMode(5890);
                GlStateManager.pushMatrix();
                GlStateManager.matrixMode(5888);
            }
        }
    }

    public static TileEntityChestRenderer() {
        textureTrapped = new ResourceLocation("textures/entity/chest/trapped_double.png");
        textureChristmas = new ResourceLocation("textures/entity/chest/christmas_double.png");
        textureTrappedDouble = new ResourceLocation("textures/entity/chest/normal_double.png");
        textureChristmasDouble = new ResourceLocation("textures/entity/chest/trapped.png");
        textureNormalDouble = new ResourceLocation("textures/entity/chest/christmas.png");
        textureNormal = new ResourceLocation("textures/entity/chest/normal.png");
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

