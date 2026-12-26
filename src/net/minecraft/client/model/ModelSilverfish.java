/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;

public class ModelSilverfish
extends ModelBase {
    private ModelRenderer[] silverfishBodyParts;
    private float[] field_78170_c;
    private ModelRenderer[] silverfishWings;
    private static final int[][] silverfishBoxLength;
    private static final int[][] silverfishTexturePositions;

    public static ModelSilverfish() {
        int[][] nArrayArray = new int[7][];
        int[] nArray = new int[3];
        nArray[0] = 3;
        nArray[1] = 2;
        nArray[2] = 2;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 4;
        nArray2[1] = 3;
        nArray2[2] = 2;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[3];
        nArray3[0] = 6;
        nArray3[1] = 4;
        nArray3[2] = 3;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[0] = 3;
        nArray4[1] = 3;
        nArray4[2] = 3;
        nArrayArray[3] = nArray4;
        int[] nArray5 = new int[3];
        nArray5[0] = 2;
        nArray5[1] = 2;
        nArray5[2] = 3;
        nArrayArray[4] = nArray5;
        int[] nArray6 = new int[3];
        nArray6[0] = 2;
        nArray6[1] = 1;
        nArray6[2] = 2;
        nArrayArray[5] = nArray6;
        int[] nArray7 = new int[3];
        nArray7[0] = 1;
        nArray7[1] = 1;
        nArray7[2] = 2;
        nArrayArray[6] = nArray7;
        silverfishTexturePositions = nArrayArray;
        int[][] nArrayArray2 = new int[7][];
        int[] nArray8 = new int[2];
        nArray8[0] = 0;
        nArray8[1] = 0;
        nArrayArray2[0] = nArray8;
        int[] nArray9 = new int[2];
        nArray9[0] = 0;
        nArray9[1] = 4;
        nArrayArray2[1] = nArray9;
        int[] nArray10 = new int[2];
        nArray10[0] = 0;
        nArray10[1] = 9;
        nArrayArray2[2] = nArray10;
        int[] nArray11 = new int[2];
        nArray11[0] = 0;
        nArray11[1] = 16;
        nArrayArray2[3] = nArray11;
        int[] nArray12 = new int[2];
        nArray12[0] = 0;
        nArray12[1] = 22;
        nArrayArray2[4] = nArray12;
        int[] nArray13 = new int[2];
        nArray13[0] = 11;
        nArray13[1] = 0;
        nArrayArray2[5] = nArray13;
        int[] nArray14 = new int[2];
        nArray14[0] = 13;
        nArray14[1] = 4;
        nArrayArray2[6] = nArray14;
        silverfishBoxLength = nArrayArray2;
    }

    @Override
    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
        ModelSilverfish a8;
        int a9;
        int n = a9 = 0;
        while (n < a8.silverfishWings.length) {
            a8.silverfishWings[a9].offsetZ = MathHelper.sqrt_float(a3 * 0.9f + (float)a9 * 0.15f * (float)Math.PI) * (float)Math.PI * 0.05f * (float)(1 + Math.abs(a9 - 2));
            ModelRenderer modelRenderer = a8.silverfishWings[a9];
            float f = MathHelper.cos(a3 * 0.9f + (float)a9 * 0.15f * (float)Math.PI) * (float)Math.PI * 0.2f;
            int n2 = Math.abs(a9 - 2);
            modelRenderer.rotationPointY = f * (float)n2;
            n = ++a9;
        }
        ModelSilverfish modelSilverfish = a8;
        modelSilverfish.silverfishBodyParts[0].offsetZ = a8.silverfishWings[2].offsetZ;
        modelSilverfish.silverfishBodyParts[1].offsetZ = a8.silverfishWings[4].offsetZ;
        a8.silverfishBodyParts[1].rotationPointY = a8.silverfishWings[4].rotationPointY;
        modelSilverfish.silverfishBodyParts[2].offsetZ = a8.silverfishWings[1].offsetZ;
        modelSilverfish.silverfishBodyParts[2].rotationPointY = a8.silverfishWings[1].rotationPointY;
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
        ModelSilverfish a9;
        a9.setRotationAngles((float)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (Entity)a2);
        int n = a = 0;
        while (n < a9.silverfishWings.length) {
            a9.silverfishWings[a++].render((float)a3);
            n = a;
        }
        int n2 = a = 0;
        while (n2 < a9.silverfishBodyParts.length) {
            a9.silverfishBodyParts[a++].render((float)a3);
            n2 = a;
        }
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

