/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.realms.RealmsVertexFormat;
import net.minecraft.realms.RealmsVertexFormatElement;

public class RealmsDefaultVertexFormat {
    public static final RealmsVertexFormatElement ELEMENT_POSITION;
    public static final RealmsVertexFormatElement ELEMENT_COLOR;
    public static final RealmsVertexFormat BLOCK;
    public static final RealmsVertexFormatElement ELEMENT_UV0;
    public static final RealmsVertexFormat BLOCK_NORMALS;
    public static final RealmsVertexFormat ENTITY;
    public static final RealmsVertexFormat PARTICLE;
    public static final RealmsVertexFormat POSITION;
    public static final RealmsVertexFormatElement ELEMENT_UV1;
    public static final RealmsVertexFormat POSITION_COLOR;
    public static final RealmsVertexFormat POSITION_TEX;
    public static final RealmsVertexFormat POSITION_NORMAL;
    public static final RealmsVertexFormatElement ELEMENT_NORMAL;
    public static final RealmsVertexFormat POSITION_TEX_COLOR;
    public static final RealmsVertexFormat POSITION_TEX_NORMAL;
    public static final RealmsVertexFormatElement ELEMENT_PADDING;
    public static final RealmsVertexFormat POSITION_TEX2_COLOR;
    public static final RealmsVertexFormat POSITION_TEX_COLOR_NORMAL;

    public static RealmsDefaultVertexFormat() {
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
        POSITION_TEX = new RealmsVertexFormat(vertexFormat12);
        vertexFormat11.clear();
        POSITION_TEX2_COLOR = new RealmsVertexFormat(vertexFormat11);
        vertexFormat10.clear();
        POSITION_TEX_COLOR = new RealmsVertexFormat(vertexFormat10);
        vertexFormat9.clear();
        POSITION = new RealmsVertexFormat(vertexFormat9);
        vertexFormat8.clear();
        PARTICLE = new RealmsVertexFormat(vertexFormat8);
        vertexFormat7.clear();
        ENTITY = new RealmsVertexFormat(vertexFormat7);
        vertexFormat6.clear();
        BLOCK_NORMALS = new RealmsVertexFormat(vertexFormat6);
        vertexFormat5.clear();
        BLOCK = new RealmsVertexFormat(vertexFormat5);
        vertexFormat4.clear();
        POSITION_TEX_NORMAL = new RealmsVertexFormat(vertexFormat4);
        vertexFormat3.clear();
        POSITION_TEX_COLOR_NORMAL = new RealmsVertexFormat(vertexFormat3);
        vertexFormat2.clear();
        POSITION_COLOR = new RealmsVertexFormat(vertexFormat2);
        vertexFormat.clear();
        POSITION_NORMAL = new RealmsVertexFormat(vertexFormat);
        ELEMENT_UV1 = new RealmsVertexFormatElement(new VertexFormatElement(0, VertexFormatElement$EnumType.BYTE, VertexFormatElement$EnumUsage.UV, 3));
        ELEMENT_NORMAL = new RealmsVertexFormatElement(new VertexFormatElement(0, VertexFormatElement$EnumType.INT, VertexFormatElement$EnumUsage.COLOR, 4));
        ELEMENT_PADDING = new RealmsVertexFormatElement(new VertexFormatElement(0, VertexFormatElement$EnumType.BYTE, VertexFormatElement$EnumUsage.PADDING, 2));
        ELEMENT_COLOR = new RealmsVertexFormatElement(new VertexFormatElement(1, VertexFormatElement$EnumType.FLOAT, VertexFormatElement$EnumUsage.PADDING, 2));
        ELEMENT_POSITION = new RealmsVertexFormatElement(new VertexFormatElement(0, VertexFormatElement$EnumType.SHORT, VertexFormatElement$EnumUsage.BLEND_WEIGHT, 3));
        ELEMENT_UV0 = new RealmsVertexFormatElement(new VertexFormatElement(0, VertexFormatElement$EnumType.SHORT, VertexFormatElement$EnumUsage.POSITION, 1));
        POSITION_TEX.addElement(ELEMENT_UV1);
        POSITION_TEX.addElement(ELEMENT_NORMAL);
        POSITION_TEX.addElement(ELEMENT_PADDING);
        POSITION_TEX.addElement(ELEMENT_COLOR);
        POSITION_TEX2_COLOR.addElement(ELEMENT_UV1);
        POSITION_TEX2_COLOR.addElement(ELEMENT_NORMAL);
        POSITION_TEX2_COLOR.addElement(ELEMENT_PADDING);
        POSITION_TEX2_COLOR.addElement(ELEMENT_POSITION);
        POSITION_TEX2_COLOR.addElement(ELEMENT_UV0);
        POSITION_TEX_COLOR.addElement(ELEMENT_UV1);
        POSITION_TEX_COLOR.addElement(ELEMENT_PADDING);
        POSITION_TEX_COLOR.addElement(ELEMENT_POSITION);
        POSITION_TEX_COLOR.addElement(ELEMENT_UV0);
        POSITION.addElement(ELEMENT_UV1);
        POSITION.addElement(ELEMENT_PADDING);
        POSITION.addElement(ELEMENT_NORMAL);
        POSITION.addElement(ELEMENT_COLOR);
        PARTICLE.addElement(ELEMENT_UV1);
        ENTITY.addElement(ELEMENT_UV1);
        ENTITY.addElement(ELEMENT_NORMAL);
        BLOCK_NORMALS.addElement(ELEMENT_UV1);
        BLOCK_NORMALS.addElement(ELEMENT_PADDING);
        BLOCK.addElement(ELEMENT_UV1);
        BLOCK.addElement(ELEMENT_POSITION);
        BLOCK.addElement(ELEMENT_UV0);
        POSITION_TEX_NORMAL.addElement(ELEMENT_UV1);
        POSITION_TEX_NORMAL.addElement(ELEMENT_PADDING);
        POSITION_TEX_NORMAL.addElement(ELEMENT_NORMAL);
        POSITION_TEX_COLOR_NORMAL.addElement(ELEMENT_UV1);
        POSITION_TEX_COLOR_NORMAL.addElement(ELEMENT_PADDING);
        POSITION_TEX_COLOR_NORMAL.addElement(ELEMENT_POSITION);
        POSITION_TEX_COLOR_NORMAL.addElement(ELEMENT_UV0);
        POSITION_COLOR.addElement(ELEMENT_UV1);
        POSITION_COLOR.addElement(ELEMENT_PADDING);
        POSITION_COLOR.addElement(ELEMENT_COLOR);
        POSITION_COLOR.addElement(ELEMENT_NORMAL);
        POSITION_NORMAL.addElement(ELEMENT_UV1);
        POSITION_NORMAL.addElement(ELEMENT_PADDING);
        POSITION_NORMAL.addElement(ELEMENT_NORMAL);
        POSITION_NORMAL.addElement(ELEMENT_POSITION);
        POSITION_NORMAL.addElement(ELEMENT_UV0);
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

