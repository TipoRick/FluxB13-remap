/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

public class NibbleArrayReader {
    private final int depthBits;
    public final byte[] data;
    private final int depthBitsPlusFour;

    public int get(int a, int a2, int a3) {
        NibbleArrayReader a4;
        int a5 = a << a4.depthBits | a3 << a4.depthBitsPlusFour | a2;
        int a6 = a5 >> 1;
        if ((a5 & 1) == 0) {
            return a4.data[a6] & 0xF;
        }
        return a4.data[a6] >> 4 & 0xF;
    }

    public static String method2898(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5 << 1;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 2;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3;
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

    /*
     * WARNING - void declaration
     */
    public NibbleArrayReader(byte[] byArray, int n) {
        void a;
        void a2;
        NibbleArrayReader a3;
        NibbleArrayReader nibbleArrayReader = a3;
        a3.data = a2;
        nibbleArrayReader.depthBitsPlusFour = a;
        nibbleArrayReader.depthBits = n + 4;
    }
}

