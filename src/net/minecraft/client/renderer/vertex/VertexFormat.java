/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.vertex;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VertexFormat {
    private List elements;
    private final List offsets;
    private int nextOffset;
    private int colorElementOffset;
    private static final Logger LOGGER;
    private final List uvOffsetsById;
    private int normalElementOffset;

    public String toString() {
        int a;
        VertexFormat a2;
        String a3 = new StringBuilder().insert(0, "format: ").append(a2.offsets.size()).append(" elements: ").toString();
        int n = a = 0;
        while (n < a2.offsets.size()) {
            a3 = new StringBuilder().insert(0, a3).append(((VertexFormatElement)a2.offsets.get(a)).toString()).toString();
            if (a != a2.offsets.size() - 1) {
                a3 = new StringBuilder().insert(0, a3).append(" ").toString();
            }
            n = ++a;
        }
        return a3;
    }

    public int getNormalOffset() {
        VertexFormat a;
        return a.getNextOffset() / 4;
    }

    public VertexFormatElement getElement(int a) {
        VertexFormat a2;
        return (VertexFormatElement)a2.offsets.get(a);
    }

    public boolean hasUvOffset(int a) {
        VertexFormat a2;
        if (a2.elements.size() - 1 >= a) {
            return true;
        }
        return false;
    }

    private boolean hasNormal() {
        VertexFormat a;
        int a2 = 0;
        int a3 = a.offsets.size();
        int n = a2;
        while (n < a3) {
            if (((VertexFormatElement)a.offsets.get(a2)).isPositionElement()) {
                return true;
            }
            n = ++a2;
        }
        return false;
    }

    public int getColorOffset() {
        VertexFormat a;
        return a.nextOffset;
    }

    public int getUvOffsetById(int a) {
        VertexFormat a2;
        return (Integer)a2.elements.get(a);
    }

    public int func_181719_f() {
        VertexFormat a;
        return a.normalElementOffset;
    }

    public int func_181720_d(int a) {
        VertexFormat a2;
        return (Integer)a2.uvOffsetsById.get(a);
    }

    public static VertexFormat() {
        LOGGER = LogManager.getLogger();
    }

    public boolean hasColor() {
        VertexFormat a;
        if (a.nextOffset >= 0) {
            return true;
        }
        return false;
    }

    public boolean hasPosition() {
        VertexFormat a;
        if (a.normalElementOffset >= 0) {
            return true;
        }
        return false;
    }

    public int getNextOffset() {
        VertexFormat a;
        return a.colorElementOffset;
    }

    public void clear() {
        VertexFormat a;
        VertexFormat vertexFormat = a;
        VertexFormat vertexFormat2 = a;
        ((Object)a)();
        vertexFormat2.offsets = Lists.newArrayList();
        vertexFormat2.uvOffsetsById = Lists.newArrayList();
        vertexFormat2.colorElementOffset = 0;
        vertexFormat.nextOffset = -1;
        vertexFormat.elements = Lists.newArrayList();
        vertexFormat.normalElementOffset = -1;
    }

    public int getElementCount() {
        VertexFormat a;
        int a2 = a.offsets.hashCode();
        a2 = 31 * a2 + a.uvOffsetsById.hashCode();
        a2 = 31 * a2 + a.colorElementOffset;
        return a2;
    }

    public boolean equals(Object a) {
        VertexFormat a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            VertexFormat a3 = (VertexFormat)a;
            if (a2.colorElementOffset != a3.colorElementOffset) {
                return false;
            }
            if (!a2.offsets.equals(a3.offsets)) {
                return false;
            }
            return a2.uvOffsetsById.equals(a3.uvOffsetsById);
        }
        return false;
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

    public List getElements() {
        VertexFormat a;
        return a.offsets;
    }

    public VertexFormat addElement(VertexFormatElement a) {
        VertexFormat a2;
        if (a.isPositionElement() && a2.hasNormal()) {
            LOGGER.warn("VertexFormat error: Trying to add a position VertexFormatElement when one already exists, ignoring.");
            return a2;
        }
        a2.offsets.add(a);
        VertexFormat vertexFormat = a2;
        vertexFormat.uvOffsetsById.add(vertexFormat.colorElementOffset);
        switch (a.getUsage()) {
            case BLEND_WEIGHT: {
                VertexFormat vertexFormat2 = a2;
                while (false) {
                }
                VertexFormat vertexFormat3 = vertexFormat2;
                vertexFormat2.normalElementOffset = vertexFormat2.colorElementOffset;
                break;
            }
            case COLOR: {
                VertexFormat vertexFormat4 = a2;
                VertexFormat vertexFormat3 = vertexFormat4;
                vertexFormat4.nextOffset = vertexFormat4.colorElementOffset;
                break;
            }
            case PADDING: {
                a2.elements.add(a.getElementCount(), a2.colorElementOffset);
            }
            default: {
                VertexFormat vertexFormat3 = a2;
            }
        }
        vertexFormat3.colorElementOffset += a.getSize();
        return a2;
    }

    public int hashCode() {
        VertexFormat a;
        return a.offsets.size();
    }

    /*
     * WARNING - void declaration
     */
    public VertexFormat(VertexFormat vertexFormat) {
        void a;
        int a2;
        VertexFormat a3;
        a3.clear();
        int n = a2 = 0;
        while (n < a.hashCode()) {
            a3.addElement(a.getElement(a2++));
            n = a2;
        }
        a3.colorElementOffset = a.getNextOffset();
    }
}

