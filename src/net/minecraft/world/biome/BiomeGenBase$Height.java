/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

public class BiomeGenBase$Height {
    public float rootHeight;
    public float variation;

    public BiomeGenBase$Height attenuate() {
        BiomeGenBase$Height a;
        return new BiomeGenBase$Height(a.variation * 0.8f, a.rootHeight * 0.6f);
    }

    /*
     * WARNING - void declaration
     */
    public BiomeGenBase$Height(float f, float f2) {
        void a;
        BiomeGenBase$Height a2;
        BiomeGenBase$Height biomeGenBase$Height = a2;
        biomeGenBase$Height.variation = a;
        biomeGenBase$Height.rootHeight = f2;
    }
}

