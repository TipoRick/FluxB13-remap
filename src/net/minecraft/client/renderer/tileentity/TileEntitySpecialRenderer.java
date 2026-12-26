/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.tileentity;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public abstract class TileEntitySpecialRenderer {
    public static final ResourceLocation[] DESTROY_STAGES;
    public TileEntityRendererDispatcher rendererDispatcher;

    public static TileEntitySpecialRenderer() {
        ResourceLocation[] resourceLocationArray = new ResourceLocation[10];
        resourceLocationArray[0] = new ResourceLocation("textures/blocks/destroy_stage_0.png");
        resourceLocationArray[1] = new ResourceLocation("textures/blocks/destroy_stage_1.png");
        resourceLocationArray[2] = new ResourceLocation("textures/blocks/destroy_stage_2.png");
        resourceLocationArray[3] = new ResourceLocation("textures/blocks/destroy_stage_3.png");
        resourceLocationArray[4] = new ResourceLocation("textures/blocks/destroy_stage_4.png");
        resourceLocationArray[5] = new ResourceLocation("textures/blocks/destroy_stage_5.png");
        resourceLocationArray[6] = new ResourceLocation("textures/blocks/destroy_stage_6.png");
        resourceLocationArray[7] = new ResourceLocation("textures/blocks/destroy_stage_7.png");
        resourceLocationArray[8] = new ResourceLocation("textures/blocks/destroy_stage_8.png");
        resourceLocationArray[9] = new ResourceLocation("textures/blocks/destroy_stage_9.png");
        DESTROY_STAGES = resourceLocationArray;
    }

    public boolean func_181055_a() {
        return false;
    }

    public abstract void renderTileEntityAt(TileEntity var1, double var2, double var4, double var6, float var8, int var9);

    public void setRendererDispatcher(TileEntityRendererDispatcher a) {
        a.rendererDispatcher = a;
    }

    public World getWorld() {
        TileEntitySpecialRenderer a;
        return a.rendererDispatcher.worldObj;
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

    public void bindTexture(ResourceLocation a) {
        TileEntitySpecialRenderer a2;
        TextureManager a3 = a2.rendererDispatcher.renderEngine;
        if (a3 != null) {
            a3.deleteTexture(a);
        }
    }

    public FontRenderer getFontRenderer() {
        TileEntitySpecialRenderer a;
        return a.rendererDispatcher.getFontRenderer();
    }
}

