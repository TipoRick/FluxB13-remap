/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import java.util.List;
import net.minecraft.client.renderer.WorldRenderer$State;
import net.minecraft.client.renderer.chunk.CompiledChunk$1;
import net.minecraft.client.renderer.chunk.SetVisibility;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;

public class CompiledChunk {
    private WorldRenderer$State state;
    private boolean empty;
    private final boolean[] layersUsed;
    private final List tileEntities;
    private final boolean[] layersStarted;
    public static final CompiledChunk DUMMY;
    private SetVisibility setVisibility;

    public void setState(WorldRenderer$State a) {
        a.state = a;
    }

    public static CompiledChunk() {
        DUMMY = new CompiledChunk$1();
    }

    public boolean isLayerEmpty(EnumWorldBlockLayer a) {
        CompiledChunk a2;
        if (!a2.layersUsed[a.ordinal()]) {
            return true;
        }
        return false;
    }

    public List getTileEntities() {
        CompiledChunk a;
        return a.tileEntities;
    }

    public void addTileEntity(TileEntity a) {
        CompiledChunk a2;
        a2.tileEntities.add(a);
    }

    public void setLayerUsed(EnumWorldBlockLayer a) {
        a.layersStarted[a.ordinal()] = true;
    }

    public void setVisibility(SetVisibility a) {
        a.setVisibility = a;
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

    public boolean isEmpty() {
        CompiledChunk a;
        return a.empty;
    }

    public boolean isLayerStarted(EnumWorldBlockLayer a) {
        CompiledChunk a2;
        return a2.layersStarted[a.ordinal()];
    }

    public void setLayerStarted(EnumWorldBlockLayer a) {
        a.empty = false;
        a.layersUsed[a.ordinal()] = true;
    }

    public boolean isVisible(EnumFacing a, EnumFacing a2) {
        CompiledChunk a3;
        return a3.setVisibility.isVisible(a, a2);
    }

    public WorldRenderer$State getState() {
        CompiledChunk a;
        return a.state;
    }
}

