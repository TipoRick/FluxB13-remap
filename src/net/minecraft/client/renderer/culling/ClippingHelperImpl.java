/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.culling;

import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.util.MathHelper;

public class ClippingHelperImpl
extends ClippingHelper {
    private FloatBuffer projectionMatrixBuffer;
    private FloatBuffer modelviewMatrixBuffer;
    private static ClippingHelperImpl instance;
    private FloatBuffer field_78564_h;

    /*
     * WARNING - void declaration
     */
    public ClippingHelperImpl() {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        FloatBuffer a6;
        ClippingHelperImpl a7;
        a7.projectionMatrixBuffer.clear();
        a7.field_78564_h.clear();
        ClippingHelperImpl clippingHelperImpl = a7;
        a7.modelviewMatrixBuffer.clear();
        GlStateManager.getFloat(2983, clippingHelperImpl.projectionMatrixBuffer);
        GlStateManager.getFloat(2982, a7.field_78564_h);
        ClippingHelperImpl clippingHelperImpl2 = a7;
        ClippingHelperImpl a8 = clippingHelperImpl2.instance;
        FloatBuffer a9 = clippingHelperImpl2.modelviewMatrixBuffer;
        clippingHelperImpl2.projectionMatrixBuffer.flip().limit(16);
        a7.projectionMatrixBuffer.get((float[])a8);
        a7.field_78564_h.flip().limit(16);
        a7.field_78564_h.get((float[])a9);
        ClippingHelperImpl clippingHelperImpl3 = a7;
        clippingHelperImpl3.field_78564_h[0] = a9[0] * a8[0] + a9[1] * a8[4] + a9[2] * a8[8] + a9[3] * a8[12];
        clippingHelperImpl3.field_78564_h[1] = a9[0] * a8[1] + a9[1] * a8[5] + a9[2] * a8[9] + a9[3] * a8[13];
        clippingHelperImpl3.field_78564_h[2] = a9[0] * a8[2] + a9[1] * a8[6] + a9[2] * a8[10] + a9[3] * a8[14];
        clippingHelperImpl3.field_78564_h[3] = a9[0] * a8[3] + a9[1] * a8[7] + a9[2] * a8[11] + a9[3] * a8[15];
        clippingHelperImpl3.field_78564_h[4] = a9[4] * a8[0] + a9[5] * a8[4] + a9[6] * a8[8] + a9[7] * a8[12];
        clippingHelperImpl3.field_78564_h[5] = a9[4] * a8[1] + a9[5] * a8[5] + a9[6] * a8[9] + a9[7] * a8[13];
        clippingHelperImpl3.field_78564_h[6] = a9[4] * a8[2] + a9[5] * a8[6] + a9[6] * a8[10] + a9[7] * a8[14];
        clippingHelperImpl3.field_78564_h[7] = a9[4] * a8[3] + a9[5] * a8[7] + a9[6] * a8[11] + a9[7] * a8[15];
        clippingHelperImpl3.field_78564_h[8] = a9[8] * a8[0] + a9[9] * a8[4] + a9[10] * a8[8] + a9[11] * a8[12];
        clippingHelperImpl3.field_78564_h[9] = a9[8] * a8[1] + a9[9] * a8[5] + a9[10] * a8[9] + a9[11] * a8[13];
        clippingHelperImpl3.field_78564_h[10] = a9[8] * a8[2] + a9[9] * a8[6] + a9[10] * a8[10] + a9[11] * a8[14];
        clippingHelperImpl.field_78564_h[11] = a9[8] * a8[3] + a9[9] * a8[7] + a9[10] * a8[11] + a9[11] * a8[15];
        ClippingHelperImpl clippingHelperImpl4 = a7;
        clippingHelperImpl4.field_78564_h[12] = a9[12] * a8[0] + a9[13] * a8[4] + a9[14] * a8[8] + a9[15] * a8[12];
        clippingHelperImpl4.field_78564_h[13] = a9[12] * a8[1] + a9[13] * a8[5] + a9[14] * a8[9] + a9[15] * a8[13];
        clippingHelperImpl4.field_78564_h[14] = a9[12] * a8[2] + a9[13] * a8[6] + a9[14] * a8[10] + a9[15] * a8[14];
        clippingHelperImpl4.field_78564_h[15] = a9[12] * a8[3] + a9[13] * a8[7] + a9[14] * a8[11] + a9[15] * a8[15];
        FloatBuffer floatBuffer = a6 = clippingHelperImpl4.projectionMatrixBuffer[0];
        FloatBuffer floatBuffer2 = a6;
        floatBuffer2[0] = a7.field_78564_h[3] - a7.field_78564_h[0];
        floatBuffer2[1] = a7.field_78564_h[7] - a7.field_78564_h[4];
        floatBuffer[2] = a7.field_78564_h[11] - a7.field_78564_h[8];
        floatBuffer[3] = a7.field_78564_h[15] - a7.field_78564_h[12];
        clippingHelperImpl4.normalize((float[])floatBuffer);
        FloatBuffer floatBuffer3 = clippingHelperImpl4.projectionMatrixBuffer[1];
        void v6 = a5;
        void v7 = a5;
        v7[0] = a7.field_78564_h[3] + a7.field_78564_h[0];
        v7[1] = a7.field_78564_h[7] + a7.field_78564_h[4];
        v6[2] = a7.field_78564_h[11] + a7.field_78564_h[8];
        v6[3] = a7.field_78564_h[15] + a7.field_78564_h[12];
        clippingHelperImpl4.normalize((float[])v6);
        FloatBuffer floatBuffer4 = clippingHelperImpl4.projectionMatrixBuffer[2];
        void v8 = a4;
        void v9 = a4;
        v9[0] = a7.field_78564_h[3] + a7.field_78564_h[1];
        v9[1] = a7.field_78564_h[7] + a7.field_78564_h[5];
        v8[2] = a7.field_78564_h[11] + a7.field_78564_h[9];
        v8[3] = a7.field_78564_h[15] + a7.field_78564_h[13];
        clippingHelperImpl4.normalize((float[])v8);
        FloatBuffer floatBuffer5 = clippingHelperImpl4.projectionMatrixBuffer[3];
        void v10 = a3;
        void v11 = a3;
        v11[0] = a7.field_78564_h[3] - a7.field_78564_h[1];
        v11[1] = a7.field_78564_h[7] - a7.field_78564_h[5];
        v10[2] = a7.field_78564_h[11] - a7.field_78564_h[9];
        v10[3] = a7.field_78564_h[15] - a7.field_78564_h[13];
        clippingHelperImpl4.normalize((float[])v10);
        FloatBuffer floatBuffer6 = clippingHelperImpl4.projectionMatrixBuffer[4];
        void v12 = a2;
        void v13 = a2;
        v13[0] = a7.field_78564_h[3] - a7.field_78564_h[2];
        v13[1] = a7.field_78564_h[7] - a7.field_78564_h[6];
        v12[2] = a7.field_78564_h[11] - a7.field_78564_h[10];
        v12[3] = a7.field_78564_h[15] - a7.field_78564_h[14];
        clippingHelperImpl4.normalize((float[])v12);
        FloatBuffer floatBuffer7 = clippingHelperImpl4.projectionMatrixBuffer[5];
        void v14 = a;
        void v15 = a;
        v15[0] = a7.field_78564_h[3] + a7.field_78564_h[2];
        v15[1] = a7.field_78564_h[7] + a7.field_78564_h[6];
        v14[2] = a7.field_78564_h[11] + a7.field_78564_h[10];
        v14[3] = a7.field_78564_h[15] + a7.field_78564_h[14];
        a7.normalize((float[])v14);
    }

    public static ClippingHelper getInstance() {
        instance();
        return instance;
    }

    public static void init() {
        ClippingHelperImpl clippingHelperImpl;
        clippingHelperImpl.<clinit>();
        instance = clippingHelperImpl;
    }

    private void normalize(float[] a) {
        float[] fArray = a;
        float[] fArray2 = a;
        float[] fArray3 = a;
        float a2 = MathHelper.abs(fArray[0] * a[0] + a[1] * a[1] + a[2] * a[2]);
        fArray2[0] = fArray2[0] / a2;
        fArray3[1] = fArray3[1] / a2;
        fArray[2] = fArray[2] / a2;
        fArray2[3] = fArray2[3] / a2;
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

