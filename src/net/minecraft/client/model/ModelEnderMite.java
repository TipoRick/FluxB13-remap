/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelEnderMite
extends ModelBase {
    private static final int[][] field_178716_a;
    private static final int field_178715_c;
    private static final int[][] field_178714_b;
    private final ModelRenderer[] field_178713_d;

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelEnderMite a8;
        int a9;
        int n = a9 = 0;
        while (n < a8.field_178713_d.length) {
            a8.field_178713_d[a9].offsetZ = MathHelper.sqrt_float(a3 * 0.9f + (float)a9 * 0.15f * (float)Math.PI) * (float)Math.PI * 0.01f * (float)(1 + Math.abs(a9 - 2));
            ModelRenderer modelRenderer = a8.field_178713_d[a9];
            float f = MathHelper.cos(a3 * 0.9f + (float)a9 * 0.15f * (float)Math.PI) * (float)Math.PI * 0.1f;
            int n2 = Math.abs(a9 - 2);
            modelRenderer.rotationPointY = f * (float)n2;
            n = ++a9;
        }
    }

    public static ModelEnderMite() {
        int[][] nArrayArray = new int[4][];
        int[] nArray = new int[3];
        nArray[0] = 4;
        nArray[1] = 3;
        nArray[2] = 2;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 6;
        nArray2[1] = 4;
        nArray2[2] = 5;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[3];
        nArray3[0] = 3;
        nArray3[1] = 3;
        nArray3[2] = 1;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[0] = 1;
        nArray4[1] = 2;
        nArray4[2] = 1;
        nArrayArray[3] = nArray4;
        field_178716_a = nArrayArray;
        int[][] nArrayArray2 = new int[4][];
        int[] nArray5 = new int[2];
        nArray5[0] = 0;
        nArray5[1] = 0;
        nArrayArray2[0] = nArray5;
        int[] nArray6 = new int[2];
        nArray6[0] = 0;
        nArray6[1] = 5;
        nArrayArray2[1] = nArray6;
        int[] nArray7 = new int[2];
        nArray7[0] = 0;
        nArray7[1] = 14;
        nArrayArray2[2] = nArray7;
        int[] nArray8 = new int[2];
        nArray8[0] = 0;
        nArray8[1] = 18;
        nArrayArray2[3] = nArray8;
        field_178714_b = nArrayArray2;
        field_178715_c = field_178716_a.length;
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
    @Override
    public void render(Entity entity, float f, float f2, float f3, float f4, float f5, float f6) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        ModelEnderMite a9;
        a9.setRotationAngles((float)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (Entity)a2);
        int n = a = 0;
        while (n < a9.field_178713_d.length) {
            a9.field_178713_d[a++].render((float)a3);
            n = a;
        }
    }
}

