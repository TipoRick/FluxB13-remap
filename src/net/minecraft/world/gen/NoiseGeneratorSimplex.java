/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;

public class NoiseGeneratorSimplex {
    public static final double field_151614_a;
    private static int[][] field_151611_e;
    public double field_151612_b;
    private int[] field_151608_f;
    public double field_151613_c;
    private static final double field_151610_d;
    private static final double field_151609_g;
    public double field_151615_h;

    private static double func_151604_a(int[] a, double a2, double a3) {
        return (double)a[0] * a2 + (double)a[1] * a3;
    }

    private static int func_151607_a(double a) {
        if (a > 0.0) {
            return (int)a;
        }
        return (int)a - 1;
    }

    public static NoiseGeneratorSimplex() {
        int[][] nArrayArray = new int[12][];
        int[] nArray = new int[3];
        nArray[0] = 1;
        nArray[1] = 1;
        nArray[2] = 0;
        nArrayArray[0] = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = -1;
        nArray2[1] = 1;
        nArray2[2] = 0;
        nArrayArray[1] = nArray2;
        int[] nArray3 = new int[3];
        nArray3[0] = 1;
        nArray3[1] = -1;
        nArray3[2] = 0;
        nArrayArray[2] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[0] = -1;
        nArray4[1] = -1;
        nArray4[2] = 0;
        nArrayArray[3] = nArray4;
        int[] nArray5 = new int[3];
        nArray5[0] = 1;
        nArray5[1] = 0;
        nArray5[2] = 1;
        nArrayArray[4] = nArray5;
        int[] nArray6 = new int[3];
        nArray6[0] = -1;
        nArray6[1] = 0;
        nArray6[2] = 1;
        nArrayArray[5] = nArray6;
        int[] nArray7 = new int[3];
        nArray7[0] = 1;
        nArray7[1] = 0;
        nArray7[2] = -1;
        nArrayArray[6] = nArray7;
        int[] nArray8 = new int[3];
        nArray8[0] = -1;
        nArray8[1] = 0;
        nArray8[2] = -1;
        nArrayArray[7] = nArray8;
        int[] nArray9 = new int[3];
        nArray9[0] = 0;
        nArray9[1] = 1;
        nArray9[2] = 1;
        nArrayArray[8] = nArray9;
        int[] nArray10 = new int[3];
        nArray10[0] = 0;
        nArray10[1] = -1;
        nArray10[2] = 1;
        nArrayArray[9] = nArray10;
        int[] nArray11 = new int[3];
        nArray11[0] = 0;
        nArray11[1] = 1;
        nArray11[2] = -1;
        nArrayArray[10] = nArray11;
        int[] nArray12 = new int[3];
        nArray12[0] = 0;
        nArray12[1] = -1;
        nArray12[2] = -1;
        nArrayArray[11] = nArray12;
        field_151611_e = nArrayArray;
        field_151614_a = Math.sqrt(3.0);
        field_151610_d = 0.5 * (field_151614_a - 1.0);
        field_151609_g = (3.0 - field_151614_a) / 6.0;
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
    public void func_151606_a(double[] a, double a2, double a3, int a4, int a5, double a6, double a7, double a8) {
        int a9;
        int a10 = 0;
        int n = a9 = 0;
        while (n < a5) {
            int a11;
            NoiseGeneratorSimplex a12;
            double a13 = (a3 + (double)a9) * a7 + a12.field_151615_h;
            int n2 = a11 = 0;
            while (n2 < a4) {
                int a14;
                double a15;
                int n3;
                double d;
                double a16;
                double d2;
                double a17;
                double d3;
                void a18;
                boolean a19;
                double d4;
                int a20;
                double a21;
                double a22;
                int a23;
                double a24;
                double a25 = (a2 + (double)a11) * a6 + a12.field_151612_b;
                double a26 = (a25 + a13) * field_151610_d;
                int a27 = NoiseGeneratorSimplex.func_151607_a(a25 + a26);
                double a28 = (double)a27 - (a24 = (double)(a27 + (a23 = NoiseGeneratorSimplex.func_151607_a(a13 + a26))) * field_151609_g);
                double a29 = a25 - a28;
                if (a29 > (a22 = a13 - (a21 = (double)a23 - a24))) {
                    a20 = 1;
                    boolean bl = false;
                    d4 = a29;
                } else {
                    a20 = 0;
                    a19 = true;
                    d4 = a29;
                }
                double a30 = d4 - (double)a20 + field_151609_g;
                double a31 = a22 - (double)a19 + field_151609_g;
                double a32 = a29 - 1.0 + 2.0 * field_151609_g;
                double a33 = a22 - 1.0 + 2.0 * field_151609_g;
                int a34 = a27 & 0xFF;
                int n4 = a23 & 0xFF;
                NoiseGeneratorSimplex noiseGeneratorSimplex = a12;
                int a35 = noiseGeneratorSimplex.field_151608_f[a34 + a12.field_151608_f[n4]] % 12;
                NoiseGeneratorSimplex noiseGeneratorSimplex2 = a12;
                int a36 = noiseGeneratorSimplex.field_151608_f[a34 + a20 + noiseGeneratorSimplex2.field_151608_f[a18 + a19]] % 12;
                int a37 = noiseGeneratorSimplex2.field_151608_f[a34 + 1 + a12.field_151608_f[a18 + true]] % 12;
                double d5 = a29;
                double d6 = a22;
                double a38 = 0.5 - d5 * d5 - d6 * d6;
                if (d3 < 0.0) {
                    a17 = 0.0;
                } else {
                    double d7 = a38;
                    a38 = d7 * d7;
                    a17 = a38 * a38 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a35], a29, a22);
                }
                double d8 = a30;
                double d9 = a31;
                double a39 = 0.5 - d8 * d8 - d9 * d9;
                if (d2 < 0.0) {
                    a16 = 0.0;
                } else {
                    double d10 = a39;
                    a39 = d10 * d10;
                    a16 = a39 * a39 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a36], a30, a31);
                }
                double d11 = a32;
                double d12 = a33;
                double a40 = 0.5 - d11 * d11 - d12 * d12;
                if (d < 0.0) {
                    double d13 = 0.0;
                    n3 = a10;
                } else {
                    double d14 = a40;
                    a40 = d14 * d14;
                    a15 = a40 * a40 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a37], a32, a33);
                    n3 = a10;
                }
                ++a10;
                int n5 = a14 = n3;
                a[n5] = a[n5] + 70.0 * (a17 + a16 + a15) * a8;
                n2 = ++a11;
            }
            n = ++a9;
        }
    }

    /*
     * WARNING - void declaration
     */
    public double func_151605_a(double a, double a2) {
        double a3;
        double d;
        double a4;
        double d2;
        double a5;
        double d3;
        void a6;
        NoiseGeneratorSimplex a7;
        boolean a8;
        double d4;
        int a9;
        double a10;
        double a11;
        double a12;
        int a13;
        double a14;
        double a15 = 0.5 * (field_151614_a - 1.0);
        double a16 = (a + a2) * a15;
        int a17 = NoiseGeneratorSimplex.func_151607_a(a + a16);
        double a18 = (double)a17 - (a14 = (double)(a17 + (a13 = NoiseGeneratorSimplex.func_151607_a(a2 + a16))) * (a12 = (3.0 - field_151614_a) / 6.0));
        double a19 = a - a18;
        if (a19 > (a11 = a2 - (a10 = (double)a13 - a14))) {
            a9 = 1;
            boolean bl = false;
            d4 = a19;
        } else {
            a9 = 0;
            a8 = true;
            d4 = a19;
        }
        double a20 = d4 - (double)a9 + a12;
        double a21 = a11 - (double)a8 + a12;
        double a22 = a19 - 1.0 + 2.0 * a12;
        double a23 = a11 - 1.0 + 2.0 * a12;
        int a24 = a17 & 0xFF;
        int n = a13 & 0xFF;
        NoiseGeneratorSimplex noiseGeneratorSimplex = a7;
        int a25 = noiseGeneratorSimplex.field_151608_f[a24 + a7.field_151608_f[n]] % 12;
        NoiseGeneratorSimplex noiseGeneratorSimplex2 = a7;
        int a26 = noiseGeneratorSimplex.field_151608_f[a24 + a9 + noiseGeneratorSimplex2.field_151608_f[a6 + a8]] % 12;
        int a27 = noiseGeneratorSimplex2.field_151608_f[a24 + 1 + a7.field_151608_f[a6 + true]] % 12;
        double d5 = a19;
        double d6 = a11;
        double a28 = 0.5 - d5 * d5 - d6 * d6;
        if (d3 < 0.0) {
            a5 = 0.0;
        } else {
            double d7 = a28;
            a28 = d7 * d7;
            a5 = a28 * a28 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a25], a19, a11);
        }
        double d8 = a20;
        double d9 = a21;
        double a29 = 0.5 - d8 * d8 - d9 * d9;
        if (d2 < 0.0) {
            a4 = 0.0;
        } else {
            double d10 = a29;
            a29 = d10 * d10;
            a4 = a29 * a29 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a26], a20, a21);
        }
        double d11 = a22;
        double d12 = a23;
        double a30 = 0.5 - d11 * d11 - d12 * d12;
        if (d < 0.0) {
            a3 = 0.0;
        } else {
            double d13 = a30;
            a30 = d13 * d13;
            a3 = a30 * a30 * NoiseGeneratorSimplex.func_151604_a(field_151611_e[a27], a22, a23);
        }
        return 70.0 * (a5 + a4 + a3);
    }

    /*
     * WARNING - void declaration
     */
    public NoiseGeneratorSimplex(Random random) {
        int a;
        void a2;
        NoiseGeneratorSimplex a3;
        NoiseGeneratorSimplex noiseGeneratorSimplex = a3;
        void v1 = a2;
        a3.field_151608_f = new int[512];
        a3.field_151612_b = v1.nextDouble() * 256.0;
        noiseGeneratorSimplex.field_151615_h = v1.nextDouble() * 256.0;
        noiseGeneratorSimplex.field_151613_c = a2.nextDouble() * 256.0;
        int n = a = 0;
        while (true) {
            if (n >= 256) break;
            int n2 = a++;
            a3.field_151608_f[n2] = n2;
            n = a;
        }
        int n3 = a = 0;
        while (true) {
            if (n3 >= 256) break;
            int a4 = a2.nextInt(256 - a) + a;
            NoiseGeneratorSimplex noiseGeneratorSimplex2 = a3;
            int a5 = noiseGeneratorSimplex2.field_151608_f[a];
            noiseGeneratorSimplex2.field_151608_f[a] = a3.field_151608_f[a4];
            noiseGeneratorSimplex2.field_151608_f[a4] = a5;
            int n4 = a + 256;
            int n5 = a3.field_151608_f[a];
            noiseGeneratorSimplex2.field_151608_f[n4] = n5;
            n3 = ++a;
        }
    }
}

