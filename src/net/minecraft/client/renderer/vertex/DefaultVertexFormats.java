/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.vertex;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;

public class DefaultVertexFormats {
    public static final VertexFormatElement POSITION_3F;
    public static final VertexFormat BLOCK;
    public static final VertexFormatElement COLOR_4UB;
    public static final VertexFormatElement TEX_2F;
    public static final VertexFormatElement TEX_2S;
    public static final VertexFormat ITEM;
    public static final VertexFormatElement NORMAL_3B;
    public static final VertexFormat OLDMODEL_POSITION_TEX_NORMAL;
    public static final VertexFormat PARTICLE_POSITION_TEX_COLOR_LMAP;
    public static final VertexFormatElement PADDING_1B;
    public static final VertexFormat POSITION;
    public static final VertexFormat POSITION_COLOR;
    public static final VertexFormat POSITION_TEX;
    public static final VertexFormat POSITION_NORMAL;
    public static final VertexFormat POSITION_TEX_COLOR;
    public static final VertexFormat POSITION_TEX_NORMAL;
    public static final VertexFormat POSITION_TEX_LMAP_COLOR;
    public static final VertexFormat POSITION_TEX_COLOR_NORMAL;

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

    static {
        VertexFormat vertexFormat;
        VertexFormat vertexFormat2;
        VertexFormat vertexFormat3;
        VertexFormat vertexFormat4;
        VertexFormat vertexFormat5;
        VertexFormat vertexFormat6;
        VertexFormat vertexFormat7;
        VertexFormat vertexFormat8;
        VertexFormat vertexFormat9;
        VertexFormat vertexFormat10;
        VertexFormat vertexFormat11;
        VertexFormat vertexFormat12;
        vertexFormat12.clear();
        OLDMODEL_POSITION_TEX_NORMAL = vertexFormat12;
        vertexFormat11.clear();
        PARTICLE_POSITION_TEX_COLOR_LMAP = vertexFormat11;
        vertexFormat10.clear();
        POSITION_COLOR = vertexFormat10;
        vertexFormat9.clear();
        POSITION_TEX_LMAP_COLOR = vertexFormat9;
        vertexFormat8.clear();
        POSITION_TEX = vertexFormat8;
        vertexFormat7.clear();
        BLOCK = vertexFormat7;
        vertexFormat6.clear();
        POSITION_TEX_COLOR_NORMAL = vertexFormat6;
        vertexFormat5.clear();
        POSITION = vertexFormat5;
        vertexFormat4.clear();
        POSITION_NORMAL = vertexFormat4;
        vertexFormat3.clear();
        ITEM = vertexFormat3;
        vertexFormat2.clear();
        POSITION_TEX_COLOR = vertexFormat2;
        vertexFormat.clear();
        POSITION_TEX_NORMAL = vertexFormat;
        COLOR_4UB = new VertexFormatElement(0, VertexFormatElement$EnumType.BYTE, VertexFormatElement$EnumUsage.UV, 3);
        TEX_2F = new VertexFormatElement(0, VertexFormatElement$EnumType.INT, VertexFormatElement$EnumUsage.COLOR, 4);
        NORMAL_3B = new VertexFormatElement(0, VertexFormatElement$EnumType.BYTE, VertexFormatElement$EnumUsage.PADDING, 2);
        PADDING_1B = new VertexFormatElement(1, VertexFormatElement$EnumType.FLOAT, VertexFormatElement$EnumUsage.PADDING, 2);
        TEX_2S = new VertexFormatElement(0, VertexFormatElement$EnumType.SHORT, VertexFormatElement$EnumUsage.BLEND_WEIGHT, 3);
        POSITION_3F = new VertexFormatElement(0, VertexFormatElement$EnumType.SHORT, VertexFormatElement$EnumUsage.POSITION, 1);
        OLDMODEL_POSITION_TEX_NORMAL.addElement(COLOR_4UB);
        OLDMODEL_POSITION_TEX_NORMAL.addElement(TEX_2F);
        OLDMODEL_POSITION_TEX_NORMAL.addElement(NORMAL_3B);
        OLDMODEL_POSITION_TEX_NORMAL.addElement(PADDING_1B);
        PARTICLE_POSITION_TEX_COLOR_LMAP.addElement(COLOR_4UB);
        PARTICLE_POSITION_TEX_COLOR_LMAP.addElement(TEX_2F);
        PARTICLE_POSITION_TEX_COLOR_LMAP.addElement(NORMAL_3B);
        PARTICLE_POSITION_TEX_COLOR_LMAP.addElement(TEX_2S);
        PARTICLE_POSITION_TEX_COLOR_LMAP.addElement(POSITION_3F);
        POSITION_COLOR.addElement(COLOR_4UB);
        POSITION_COLOR.addElement(NORMAL_3B);
        POSITION_COLOR.addElement(TEX_2S);
        POSITION_COLOR.addElement(POSITION_3F);
        POSITION_TEX_LMAP_COLOR.addElement(COLOR_4UB);
        POSITION_TEX_LMAP_COLOR.addElement(NORMAL_3B);
        POSITION_TEX_LMAP_COLOR.addElement(TEX_2F);
        POSITION_TEX_LMAP_COLOR.addElement(PADDING_1B);
        POSITION_TEX.addElement(COLOR_4UB);
        BLOCK.addElement(COLOR_4UB);
        BLOCK.addElement(TEX_2F);
        POSITION_TEX_COLOR_NORMAL.addElement(COLOR_4UB);
        POSITION_TEX_COLOR_NORMAL.addElement(NORMAL_3B);
        POSITION.addElement(COLOR_4UB);
        POSITION.addElement(TEX_2S);
        POSITION.addElement(POSITION_3F);
        POSITION_NORMAL.addElement(COLOR_4UB);
        POSITION_NORMAL.addElement(NORMAL_3B);
        POSITION_NORMAL.addElement(TEX_2F);
        ITEM.addElement(COLOR_4UB);
        ITEM.addElement(NORMAL_3B);
        ITEM.addElement(TEX_2S);
        ITEM.addElement(POSITION_3F);
        POSITION_TEX_COLOR.addElement(COLOR_4UB);
        POSITION_TEX_COLOR.addElement(NORMAL_3B);
        POSITION_TEX_COLOR.addElement(PADDING_1B);
        POSITION_TEX_COLOR.addElement(TEX_2F);
        POSITION_TEX_NORMAL.addElement(COLOR_4UB);
        POSITION_TEX_NORMAL.addElement(NORMAL_3B);
        POSITION_TEX_NORMAL.addElement(TEX_2F);
        POSITION_TEX_NORMAL.addElement(TEX_2S);
        POSITION_TEX_NORMAL.addElement(POSITION_3F);
    }
}

