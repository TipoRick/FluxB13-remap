/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

public class ColorizerGrass {
    private static int[] grassBuffer = new int[65536];

    public ColorizerGrass() {
        ColorizerGrass a;
    }

    public static void setGrassBiomeColorizer(int[] a) {
        grassBuffer = a;
    }

    public static int getGrassColor(double a, double a2) {
        int a3 = (int)((1.0 - a) * 255.0);
        int a4 = (int)((1.0 - (a2 *= a)) * 255.0) << 8 | a3;
        if (a4 > grassBuffer.length) {
            return -65281;
        }
        return grassBuffer[a4];
    }
}

