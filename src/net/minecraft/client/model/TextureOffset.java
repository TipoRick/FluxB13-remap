/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

public class TextureOffset {
    public final int textureOffsetX;
    public final int textureOffsetY;

    /*
     * WARNING - void declaration
     */
    public TextureOffset(int n, int n2) {
        void a;
        TextureOffset a2;
        TextureOffset textureOffset = a2;
        textureOffset.textureOffsetY = a;
        textureOffset.textureOffsetX = n2;
    }

    public static String method2733(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int cfr_ignored_0 = (2 ^ 5) << 3;
        int n4 = n2;
        int n5 = 5 << 4 ^ (2 << 2 ^ 3);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }
}

