/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.biome;

public final class BiomeGenBase$TempCategory
extends Enum {
    private static final BiomeGenBase$TempCategory[] $VALUES;
    public static final /* enum */ BiomeGenBase$TempCategory OCEAN;
    public static final /* enum */ BiomeGenBase$TempCategory COLD;
    public static final /* enum */ BiomeGenBase$TempCategory MEDIUM;
    public static final /* enum */ BiomeGenBase$TempCategory WARM;

    public static BiomeGenBase$TempCategory[] values() {
        return (BiomeGenBase$TempCategory[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BiomeGenBase$TempCategory() {
        void var2_-1;
        void var1_-1;
        BiomeGenBase$TempCategory a;
    }

    static {
        WARM = new BiomeGenBase$TempCategory("OCEAN", 0);
        OCEAN = new BiomeGenBase$TempCategory("COLD", 1);
        COLD = new BiomeGenBase$TempCategory("MEDIUM", 2);
        MEDIUM = new BiomeGenBase$TempCategory("WARM", 3);
        BiomeGenBase$TempCategory[] biomeGenBase$TempCategoryArray = new BiomeGenBase$TempCategory[4];
        biomeGenBase$TempCategoryArray[0] = WARM;
        biomeGenBase$TempCategoryArray[1] = OCEAN;
        biomeGenBase$TempCategoryArray[2] = COLD;
        biomeGenBase$TempCategoryArray[3] = MEDIUM;
        $VALUES = biomeGenBase$TempCategoryArray;
    }

    public static BiomeGenBase$TempCategory valueOf(String a) {
        return Enum.valueOf(BiomeGenBase$TempCategory.class, a);
    }
}

