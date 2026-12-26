/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureAtlasSprite$1
implements Callable {
    public final int[][] field_147983_a;
    public final TextureAtlasSprite field_147982_b;

    /*
     * WARNING - void declaration
     */
    public TextureAtlasSprite$1(TextureAtlasSprite textureAtlasSprite, int[][] nArray) {
        TextureAtlasSprite$1 a;
        void a2;
        a.field_147982_b = a2;
        a.field_147983_a = nArray;
    }

    public String call() throws Exception {
        int n;
        TextureAtlasSprite$1 a;
        StringBuilder a2 = new StringBuilder();
        int[][] nArray = a.field_147983_a;
        int n2 = a.field_147983_a.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int[] a3 = nArray[n];
            if (a2.length() > 0) {
                a2.append(", ");
            }
            a2.append(a3 == null ? "null" : Integer.valueOf(a3.length));
            n3 = ++n;
        }
        return a2.toString();
    }
}

