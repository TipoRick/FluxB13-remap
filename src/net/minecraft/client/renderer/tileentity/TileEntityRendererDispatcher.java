/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import java.util.Map;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ReportedException;
import net.minecraft.world.World;

public class TileEntityRendererDispatcher {
    public double staticPlayerX;
    private FontRenderer fontRenderer;
    public static double staticPlayerY;
    public TextureManager renderEngine;
    public Entity entity;
    public static double staticPlayerZ;
    public double entityX;
    public static double entityY;
    public float entityYaw;
    public double entityZ;
    public World worldObj;
    private Map mapSpecialRenderers;
    public static TileEntityRendererDispatcher instance;
    public float entityPitch;

    public void renderTileEntity(TileEntity a, float a2, int a3) {
        TileEntityRendererDispatcher a4;
        if (a.getDistanceSq(a4.staticPlayerX, a4.entityZ, a4.entityX) < a.getMaxRenderDistanceSquared()) {
            TileEntityRendererDispatcher tileEntityRendererDispatcher = a4;
            int a5 = tileEntityRendererDispatcher.worldObj.getCombinedLight(a.getPos(), 0);
            int a6 = a5 % 65536;
            int a7 = a5 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a6 / 1.0f, (float)a7 / 1.0f);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            BlockPos a8 = a.getPos();
            tileEntityRendererDispatcher.renderTileEntityAt(a, (double)a8.getY() - staticPlayerY, (double)a8.getX() - staticPlayerZ, (double)a8.getZ() - entityY, a2, a3);
        }
    }

    public void renderTileEntityAt(TileEntity a, double a2, double a3, double a4, float a5) {
        TileEntityRendererDispatcher a6;
        a6.renderTileEntityAt(a, a2, a3, a4, a5, -1);
    }

    public void renderTileEntityAt(TileEntity a, double a2, double a3, double a4, float a5, int a6) {
        TileEntityRendererDispatcher a7;
        TileEntitySpecialRenderer a8 = a7.getSpecialRenderer(a);
        if (a8 != null) {
            try {
                a8.renderTileEntityAt(a, a2, a3, a4, a5, a6);
                return;
            }
            catch (Throwable a9) {
                CrashReport a10 = CrashReport.makeCrashReport(a9, "Rendering Block Entity");
                CrashReportCategory a11 = a10.makeCategory("Block Entity Details");
                a.addInfoToCrashReport(a11);
                throw new ReportedException(a10);
            }
        }
    }

    public static TileEntityRendererDispatcher() {
        TileEntityRendererDispatcher tileEntityRendererDispatcher;
        tileEntityRendererDispatcher.<clinit>();
        instance = tileEntityRendererDispatcher;
    }

    public TileEntitySpecialRenderer getSpecialRendererByClass(Class a) {
        TileEntityRendererDispatcher a2;
        TileEntitySpecialRenderer a3 = (TileEntitySpecialRenderer)a2.mapSpecialRenderers.get(a);
        if (a3 == null && a != TileEntity.class) {
            TileEntityRendererDispatcher tileEntityRendererDispatcher = a2;
            a3 = tileEntityRendererDispatcher.getSpecialRendererByClass(a.getSuperclass());
            tileEntityRendererDispatcher.mapSpecialRenderers.put(a, a3);
        }
        return a3;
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

    public TileEntitySpecialRenderer getSpecialRenderer(TileEntity a) {
        TileEntityRendererDispatcher a2;
        if (a == null) {
            return null;
        }
        return a2.getSpecialRendererByClass(a.getClass());
    }

    public FontRenderer getFontRenderer() {
        TileEntityRendererDispatcher a;
        return a.fontRenderer;
    }

    public void setWorld(World a) {
        a.worldObj = a;
    }

    public void cacheActiveRenderInfo(World a, TextureManager a2, FontRenderer a3, Entity a4, float a5) {
        TileEntityRendererDispatcher a6;
        if (a6.worldObj != a) {
            a6.setWorld(a);
        }
        TileEntityRendererDispatcher tileEntityRendererDispatcher = a6;
        Entity entity = a4;
        TileEntityRendererDispatcher tileEntityRendererDispatcher2 = a6;
        TileEntityRendererDispatcher tileEntityRendererDispatcher3 = a6;
        a6.renderEngine = a2;
        tileEntityRendererDispatcher3.entity = a4;
        tileEntityRendererDispatcher3.fontRenderer = a3;
        Entity entity2 = a4;
        tileEntityRendererDispatcher3.entityYaw = a4.prevRotationYaw + (entity2.prevDistanceWalkedModified - a4.prevRotationYaw) * a5;
        Entity entity3 = a4;
        tileEntityRendererDispatcher2.entityPitch = entity2.entityCollisionReduction + (entity3.stepHeight - entity3.entityCollisionReduction) * a5;
        tileEntityRendererDispatcher2.staticPlayerX = a4.motionX + (a4.lastTickPosX - a4.motionX) * (double)a5;
        tileEntityRendererDispatcher.entityZ = entity.lastTickPosY + (a4.motionY - a4.lastTickPosY) * (double)a5;
        tileEntityRendererDispatcher.entityX = entity.prevPosZ + (a4.posZ - a4.prevPosZ) * (double)a5;
    }
}

