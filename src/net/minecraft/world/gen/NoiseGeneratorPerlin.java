/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import java.util.Random;
import net.minecraft.world.gen.NoiseGeneratorSimplex;
import today.flux.misc.Class2034;

public class NoiseGeneratorPerlin
extends Class2034 {
    private int field_151602_b;
    private NoiseGeneratorSimplex[] field_151603_a;

    public double func_151601_a(double a, double a2) {
        NoiseGeneratorPerlin a3;
        int a4;
        double a5 = 0.0;
        double a6 = 1.0;
        int n = a4 = 0;
        while (n < a3.field_151602_b) {
            a5 += a3.field_151603_a[a4].func_151605_a(a * a6, a2 * a6) / a6;
            a6 /= 2.0;
            n = ++a4;
        }
        return a5;
    }

    public double[] func_151600_a(double[] a, double a2, double a3, int a4, int a5, double a6, double a7, double a8, double a9) {
        NoiseGeneratorPerlin a10;
        int a11;
        if (a != null && a.length >= a4 * a5) {
            int a12;
            int n = a12 = 0;
            while (n < a.length) {
                a[a12++] = 0.0;
                n = a12;
            }
        } else {
            a = new double[a4 * a5];
        }
        double a13 = 1.0;
        double a14 = 1.0;
        int n = a11 = 0;
        while (n < a10.field_151602_b) {
            a10.field_151603_a[a11].func_151606_a(a, a2, a3, a4, a5, a6 * a14 * a13, a7 * a14 * a13, 0.55 / a13);
            a14 *= a8;
            a13 *= a9;
            n = ++a11;
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public NoiseGeneratorPerlin(Random random, int n) {
        int a;
        void a2;
        NoiseGeneratorPerlin a3;
        NoiseGeneratorPerlin noiseGeneratorPerlin = a3;
        noiseGeneratorPerlin.field_151602_b = a2;
        noiseGeneratorPerlin.field_151603_a = new NoiseGeneratorSimplex[n];
        int n2 = a = 0;
        while (n2 < a2) {
            void a4;
            a3.field_151603_a[a++] = new NoiseGeneratorSimplex((Random)a4);
            n2 = a;
        }
    }

    public double[] func_151599_a(double[] a, double a2, double a3, int a4, int a5, double a6, double a7, double a8) {
        NoiseGeneratorPerlin a9;
        return a9.func_151600_a(a, a2, a3, a4, a5, a6, a7, a8, 0.5);
    }
}

