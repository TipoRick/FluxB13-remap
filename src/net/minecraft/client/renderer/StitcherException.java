/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.client.renderer.texture.Stitcher$Holder;

public class StitcherException
extends RuntimeException {
    private final Stitcher$Holder holder;

    /*
     * WARNING - void declaration
     */
    public StitcherException(Stitcher$Holder stitcher$Holder, String string) {
        super((String)a);
        void a;
        StitcherException a2;
        a2.holder = stitcher$Holder;
    }

    public static String method1839(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 5 << 3;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 1;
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

