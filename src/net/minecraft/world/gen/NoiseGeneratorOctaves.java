/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.NoiseGeneratorImproved;
import today.flux.misc.Class2034;

public class NoiseGeneratorOctaves
extends Class2034 {
    private NoiseGeneratorImproved[] generatorCollection;
    private int octaves;

    public double[] generateNoiseOctaves(double[] a, int a2, int a3, int a4, int a5, int a6, int a7, double a8, double a9, double a10) {
        NoiseGeneratorOctaves a11;
        int a12;
        if (a == null) {
            a = new double[a5 * a6 * a7];
        } else {
            int a13;
            int n = a13 = 0;
            while (n < a.length) {
                a[a13++] = 0.0;
                n = a13;
            }
        }
        double a14 = 1.0;
        int n = a12 = 0;
        while (n < a11.octaves) {
            double a15 = (double)a2 * a14 * a8;
            double a16 = (double)a3 * a14 * a9;
            double a17 = (double)a4 * a14 * a10;
            long a18 = MathHelper.floor_double_long(a15);
            long a19 = MathHelper.floor_double_long(a17);
            a15 -= (double)a18;
            a17 -= (double)a19;
            a11.generatorCollection[a12].populateNoiseArray(a, a15 += (double)(a18 %= 0x1000000L), a16, a17 += (double)(a19 %= 0x1000000L), a5, a6, a7, a8 * a14, a9 * a14, a10 * a14, a14);
            a14 /= 2.0;
            n = ++a12;
        }
        return a;
    }

    public double[] generateNoiseOctaves(double[] a, int a2, int a3, int a4, int a5, double a6, double a7, double a8) {
        NoiseGeneratorOctaves a9;
        return a9.generateNoiseOctaves(a, a2, 10, a3, a4, 1, a5, a6, 1.0, a7);
    }

    /*
     * WARNING - void declaration
     */
    public NoiseGeneratorOctaves(Random random, int n) {
        int a;
        void a2;
        NoiseGeneratorOctaves a3;
        NoiseGeneratorOctaves noiseGeneratorOctaves = a3;
        noiseGeneratorOctaves.octaves = a2;
        noiseGeneratorOctaves.generatorCollection = new NoiseGeneratorImproved[n];
        int n2 = a = 0;
        while (n2 < a2) {
            void a4;
            a3.generatorCollection[a++] = new NoiseGeneratorImproved((Random)a4);
            n2 = a;
        }
    }
}

