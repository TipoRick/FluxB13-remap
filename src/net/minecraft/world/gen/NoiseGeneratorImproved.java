/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import today.flux.misc.Class2034;

public class NoiseGeneratorImproved
extends Class2034 {
    private static final double[] field_152381_e;
    private static final double[] field_152382_f;
    private static final double[] field_152383_g;
    private static final double[] field_152384_h;
    private int[] permutations;
    public double xCoord;
    public double yCoord;
    private static final double[] field_152385_i;
    public double zCoord;

    /*
     * WARNING - void declaration
     */
    public NoiseGeneratorImproved(Random random) {
        int a;
        void a2;
        NoiseGeneratorImproved a3;
        NoiseGeneratorImproved noiseGeneratorImproved = a3;
        void v1 = a2;
        a3.permutations = new int[512];
        a3.xCoord = v1.nextDouble() * 256.0;
        noiseGeneratorImproved.zCoord = v1.nextDouble() * 256.0;
        noiseGeneratorImproved.yCoord = a2.nextDouble() * 256.0;
        int n = a = 0;
        while (true) {
            if (n >= 256) break;
            int n2 = a++;
            a3.permutations[n2] = n2;
            n = a;
        }
        int n3 = a = 0;
        while (true) {
            if (n3 >= 256) break;
            int a4 = a2.nextInt(256 - a) + a;
            NoiseGeneratorImproved noiseGeneratorImproved2 = a3;
            int a5 = noiseGeneratorImproved2.permutations[a];
            noiseGeneratorImproved2.permutations[a] = a3.permutations[a4];
            noiseGeneratorImproved2.permutations[a4] = a5;
            int n4 = a + 256;
            int n5 = a3.permutations[a];
            noiseGeneratorImproved2.permutations[n4] = n5;
            n3 = ++a;
        }
    }

    public final double func_76309_a(int a, double a2, double a3) {
        int a4 = a & 0xF;
        return field_152381_e[a4] * a2 + field_152383_g[a4] * a3;
    }

    public NoiseGeneratorImproved() {
        a(new Random());
        NoiseGeneratorImproved a;
    }

    static {
        double[] dArray = new double[16];
        dArray[0] = 1.0;
        dArray[1] = -1.0;
        dArray[2] = 1.0;
        dArray[3] = -1.0;
        dArray[4] = 1.0;
        dArray[5] = -1.0;
        dArray[6] = 1.0;
        dArray[7] = -1.0;
        dArray[8] = 0.0;
        dArray[9] = 0.0;
        dArray[10] = 0.0;
        dArray[11] = 0.0;
        dArray[12] = 1.0;
        dArray[13] = 0.0;
        dArray[14] = -1.0;
        dArray[15] = 0.0;
        field_152384_h = dArray;
        double[] dArray2 = new double[16];
        dArray2[0] = 1.0;
        dArray2[1] = 1.0;
        dArray2[2] = -1.0;
        dArray2[3] = -1.0;
        dArray2[4] = 0.0;
        dArray2[5] = 0.0;
        dArray2[6] = 0.0;
        dArray2[7] = 0.0;
        dArray2[8] = 1.0;
        dArray2[9] = -1.0;
        dArray2[10] = 1.0;
        dArray2[11] = -1.0;
        dArray2[12] = 1.0;
        dArray2[13] = -1.0;
        dArray2[14] = 1.0;
        dArray2[15] = -1.0;
        field_152382_f = dArray2;
        double[] dArray3 = new double[16];
        dArray3[0] = 0.0;
        dArray3[1] = 0.0;
        dArray3[2] = 0.0;
        dArray3[3] = 0.0;
        dArray3[4] = 1.0;
        dArray3[5] = 1.0;
        dArray3[6] = -1.0;
        dArray3[7] = -1.0;
        dArray3[8] = 1.0;
        dArray3[9] = 1.0;
        dArray3[10] = -1.0;
        dArray3[11] = -1.0;
        dArray3[12] = 0.0;
        dArray3[13] = 1.0;
        dArray3[14] = 0.0;
        dArray3[15] = -1.0;
        field_152385_i = dArray3;
        double[] dArray4 = new double[16];
        dArray4[0] = 1.0;
        dArray4[1] = -1.0;
        dArray4[2] = 1.0;
        dArray4[3] = -1.0;
        dArray4[4] = 1.0;
        dArray4[5] = -1.0;
        dArray4[6] = 1.0;
        dArray4[7] = -1.0;
        dArray4[8] = 0.0;
        dArray4[9] = 0.0;
        dArray4[10] = 0.0;
        dArray4[11] = 0.0;
        dArray4[12] = 1.0;
        dArray4[13] = 0.0;
        dArray4[14] = -1.0;
        dArray4[15] = 0.0;
        field_152381_e = dArray4;
        double[] dArray5 = new double[16];
        dArray5[0] = 0.0;
        dArray5[1] = 0.0;
        dArray5[2] = 0.0;
        dArray5[3] = 0.0;
        dArray5[4] = 1.0;
        dArray5[5] = 1.0;
        dArray5[6] = -1.0;
        dArray5[7] = -1.0;
        dArray5[8] = 1.0;
        dArray5[9] = 1.0;
        dArray5[10] = -1.0;
        dArray5[11] = -1.0;
        dArray5[12] = 0.0;
        dArray5[13] = 1.0;
        dArray5[14] = 0.0;
        dArray5[15] = -1.0;
        field_152383_g = dArray5;
    }

    public final double lerp(double a, double a2, double a3) {
        return a2 + a * (a3 - a2);
    }

    public final double grad(int a, double a2, double a3, double a4) {
        int a5 = a & 0xF;
        return field_152384_h[a5] * a2 + field_152382_f[a5] * a3 + field_152385_i[a5] * a4;
    }

    /*
     * WARNING - void declaration
     */
    public void populateNoiseArray(double[] a, double a2, double a3, double a4, int a5, int a6, int a7, double a8, double a9, double a10, double a11) {
        NoiseGeneratorImproved a12;
        if (a6 == 1) {
            int a13;
            int a14 = 0;
            int a15 = 0;
            int a16 = 0;
            int a17 = 0;
            double a18 = 0.0;
            double a19 = 0.0;
            int a20 = 0;
            double a21 = 1.0 / a11;
            int n = a13 = 0;
            while (n < a5) {
                int a22;
                double a23 = a2 + (double)a13 * a8 + a12.xCoord;
                int a24 = (int)a23;
                if (a23 < (double)a24) {
                    --a24;
                }
                int a25 = a24 & 0xFF;
                double d = a23 -= (double)a24;
                double a26 = a23 * a23 * a23 * (d * (d * 6.0 - 15.0) + 10.0);
                int n2 = a22 = 0;
                while (n2 < a7) {
                    void a27;
                    double a28 = a4 + (double)a22 * a10 + a12.yCoord;
                    int a29 = (int)a28;
                    if (a28 < (double)a29) {
                        --a29;
                    }
                    int a30 = a29 & 0xFF;
                    double d2 = a28 -= (double)a29;
                    double d3 = a28 * a28 * a28 * (d2 * (d2 * 6.0 - 15.0) + 10.0);
                    NoiseGeneratorImproved noiseGeneratorImproved = a12;
                    a14 = noiseGeneratorImproved.permutations[a25] + 0;
                    a15 = noiseGeneratorImproved.permutations[a14] + a30;
                    a16 = noiseGeneratorImproved.permutations[a25 + 1] + 0;
                    a17 = noiseGeneratorImproved.permutations[a16] + a30;
                    NoiseGeneratorImproved noiseGeneratorImproved2 = a12;
                    NoiseGeneratorImproved noiseGeneratorImproved3 = a12;
                    a18 = noiseGeneratorImproved.lerp(a26, noiseGeneratorImproved2.func_76309_a(noiseGeneratorImproved2.permutations[a15], a23, a28), noiseGeneratorImproved3.grad(noiseGeneratorImproved3.permutations[a17], a23 - 1.0, 0.0, a28));
                    NoiseGeneratorImproved noiseGeneratorImproved4 = a12;
                    NoiseGeneratorImproved noiseGeneratorImproved5 = a12;
                    a19 = noiseGeneratorImproved.lerp(a26, noiseGeneratorImproved4.grad(noiseGeneratorImproved4.permutations[a15 + 1], a23, 0.0, a28 - 1.0), noiseGeneratorImproved5.grad(noiseGeneratorImproved5.permutations[a17 + 1], a23 - 1.0, 0.0, a28 - 1.0));
                    double a31 = noiseGeneratorImproved.lerp((double)a27, a18, a19);
                    int n3 = a20++;
                    a[n3] = a[n3] + a31 * a21;
                    n2 = ++a22;
                }
                n = ++a13;
            }
        } else {
            int a32;
            int a33 = 0;
            double a34 = 1.0 / a11;
            int a35 = -1;
            int a36 = 0;
            int a37 = 0;
            int a38 = 0;
            int a39 = 0;
            int a40 = 0;
            int a41 = 0;
            double a42 = 0.0;
            double a43 = 0.0;
            double a44 = 0.0;
            double a45 = 0.0;
            int n = a32 = 0;
            while (n < a5) {
                int a46;
                double a47 = a2 + (double)a32 * a8 + a12.xCoord;
                int a48 = (int)a47;
                if (a47 < (double)a48) {
                    --a48;
                }
                int a49 = a48 & 0xFF;
                double d = a47 -= (double)a48;
                double a50 = a47 * a47 * a47 * (d * (d * 6.0 - 15.0) + 10.0);
                int n4 = a46 = 0;
                while (n4 < a7) {
                    int a51;
                    double a52 = a4 + (double)a46 * a10 + a12.yCoord;
                    int a53 = (int)a52;
                    if (a52 < (double)a53) {
                        --a53;
                    }
                    int a54 = a53 & 0xFF;
                    double d4 = a52 -= (double)a53;
                    double a55 = a52 * a52 * a52 * (d4 * (d4 * 6.0 - 15.0) + 10.0);
                    int n5 = a51 = 0;
                    while (n5 < a6) {
                        int a56;
                        double a57 = a3 + (double)a51 * a9 + a12.zCoord;
                        int a58 = (int)a57;
                        if (a57 < (double)a58) {
                            --a58;
                        }
                        int a59 = a58 & 0xFF;
                        double d5 = a57 -= (double)a58;
                        double a60 = a57 * a57 * a57 * (d5 * (d5 * 6.0 - 15.0) + 10.0);
                        if (a51 == 0 || a59 != a35) {
                            a35 = a59;
                            NoiseGeneratorImproved noiseGeneratorImproved = a12;
                            a36 = noiseGeneratorImproved.permutations[a49] + a59;
                            a37 = noiseGeneratorImproved.permutations[a36] + a54;
                            a38 = noiseGeneratorImproved.permutations[a36 + 1] + a54;
                            a39 = noiseGeneratorImproved.permutations[a49 + 1] + a59;
                            a40 = noiseGeneratorImproved.permutations[a39] + a54;
                            a41 = noiseGeneratorImproved.permutations[a39 + 1] + a54;
                            NoiseGeneratorImproved noiseGeneratorImproved6 = a12;
                            NoiseGeneratorImproved noiseGeneratorImproved7 = a12;
                            a42 = noiseGeneratorImproved.lerp(a50, noiseGeneratorImproved6.grad(noiseGeneratorImproved6.permutations[a37], a47, a57, a52), noiseGeneratorImproved7.grad(noiseGeneratorImproved7.permutations[a40], a47 - 1.0, a57, a52));
                            NoiseGeneratorImproved noiseGeneratorImproved8 = a12;
                            NoiseGeneratorImproved noiseGeneratorImproved9 = a12;
                            a43 = noiseGeneratorImproved.lerp(a50, noiseGeneratorImproved8.grad(noiseGeneratorImproved8.permutations[a38], a47, a57 - 1.0, a52), noiseGeneratorImproved9.grad(noiseGeneratorImproved9.permutations[a41], a47 - 1.0, a57 - 1.0, a52));
                            NoiseGeneratorImproved noiseGeneratorImproved10 = a12;
                            NoiseGeneratorImproved noiseGeneratorImproved11 = a12;
                            a44 = noiseGeneratorImproved.lerp(a50, noiseGeneratorImproved10.grad(noiseGeneratorImproved10.permutations[a37 + 1], a47, a57, a52 - 1.0), noiseGeneratorImproved11.grad(noiseGeneratorImproved11.permutations[a40 + 1], a47 - 1.0, a57, a52 - 1.0));
                            NoiseGeneratorImproved noiseGeneratorImproved12 = a12;
                            NoiseGeneratorImproved noiseGeneratorImproved13 = a12;
                            a45 = noiseGeneratorImproved.lerp(a50, noiseGeneratorImproved12.grad(noiseGeneratorImproved12.permutations[a38 + 1], a47, a57 - 1.0, a52 - 1.0), noiseGeneratorImproved13.grad(noiseGeneratorImproved13.permutations[a41 + 1], a47 - 1.0, a57 - 1.0, a52 - 1.0));
                        }
                        NoiseGeneratorImproved noiseGeneratorImproved = a12;
                        double a61 = noiseGeneratorImproved.lerp(a60, a42, a43);
                        double a62 = noiseGeneratorImproved.lerp(a60, a44, a45);
                        double a63 = noiseGeneratorImproved.lerp(a55, a61, a62);
                        int n6 = a56 = a33++;
                        a[n6] = a[n6] + a63 * a34;
                        n5 = ++a51;
                    }
                    n4 = ++a46;
                }
                n = ++a32;
            }
        }
    }
}

