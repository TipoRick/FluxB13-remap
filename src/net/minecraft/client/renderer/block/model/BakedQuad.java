/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;

public class BakedQuad {
    public final int[] vertexData;
    private int[] array;
    public final int tintIndex;
    public final EnumFacing face;
    private TextureAtlasSprite textureAtlasSprite;

    public int getTintIndex() {
        BakedQuad a;
        return a.tintIndex;
    }

    /*
     * WARNING - void declaration
     */
    public BakedQuad(int[] nArray, int n, EnumFacing enumFacing) {
        void a;
        void a2;
        BakedQuad a3;
        BakedQuad bakedQuad = a3;
        BakedQuad bakedQuad2 = a3;
        a3.textureAtlasSprite = null;
        bakedQuad2.array = null;
        bakedQuad2.vertexData = a2;
        bakedQuad.tintIndex = a;
        bakedQuad.face = enumFacing;
    }

    public String method140() {
        BakedQuad a;
        return new StringBuilder().insert(0, "vertex: ").append(a.vertexData.length / 7).append(", tint: ").append(a.tintIndex).append(", facing: ").append(a.face).append(", sprite: ").append(a.textureAtlasSprite).toString();
    }

    public TextureAtlasSprite getTextureAtlasSprite() {
        BakedQuad a;
        return a.textureAtlasSprite;
    }

    public EnumFacing getFace() {
        BakedQuad a;
        return a.face;
    }

    /*
     * WARNING - void declaration
     */
    public BakedQuad(int[] nArray, int n, EnumFacing enumFacing, TextureAtlasSprite textureAtlasSprite) {
        void a;
        void a2;
        void a3;
        BakedQuad a4;
        BakedQuad bakedQuad = a4;
        BakedQuad bakedQuad2 = a4;
        BakedQuad bakedQuad3 = a4;
        bakedQuad3.textureAtlasSprite = null;
        bakedQuad3.array = null;
        bakedQuad2.vertexData = a3;
        bakedQuad2.tintIndex = a2;
        bakedQuad.face = a;
        bakedQuad.textureAtlasSprite = textureAtlasSprite;
    }

    public boolean hasTintIndex() {
        BakedQuad a;
        if (a.tintIndex != -1) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static int[] method142(int[] a, TextureAtlasSprite a2) {
        int a3;
        int a4;
        int[] a5 = new int[a.length];
        int n = a4 = 0;
        while (n < a5.length) {
            int n2 = a4++;
            a5[n2] = a[n2];
            n = a4;
        }
        TextureAtlasSprite textureAtlasSprite = a2;
        a4 = textureAtlasSprite.width / a2.getIconHeight();
        int a6 = textureAtlasSprite.originY / a2.getFrameCount();
        int n3 = a3 = 0;
        while (true) {
            void a7;
            if (n3 >= 4) break;
            int n4 = a3 * 7;
            int[] nArray = a5;
            float a8 = Float.intBitsToFloat(a5[a7 + 4]);
            float a9 = Float.intBitsToFloat(nArray[a7 + 4 + true]);
            float a10 = a2.method3189(a8);
            float a11 = a2.method3196(a9);
            a5[a7 + 4] = Float.floatToRawIntBits(a10);
            nArray[a7 + 4 + true] = Float.floatToRawIntBits(a11);
            n3 = ++a3;
        }
        return a5;
    }

    public static String method143(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 3 ^ 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ (3 ^ 5);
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

    public int[] getVertexData() {
        BakedQuad a;
        return a.vertexData;
    }

    public int[] method144() {
        BakedQuad a;
        if (a.array == null) {
            a.array = BakedQuad.method142(a.vertexData, a.textureAtlasSprite);
        }
        return a.array;
    }
}

