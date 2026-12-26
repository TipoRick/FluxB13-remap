/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class TextureMap$3
implements Callable {
    public final TextureMap field_147973_b;
    public final TextureAtlasSprite field_147974_a;

    /*
     * WARNING - void declaration
     */
    public TextureMap$3(TextureMap textureMap, TextureAtlasSprite textureAtlasSprite) {
        TextureMap$3 a;
        void a2;
        a.field_147973_b = a2;
        a.field_147974_a = textureAtlasSprite;
    }

    public String call() throws Exception {
        TextureMap$3 a;
        return a.field_147974_a.method3195() + " frames";
    }
}

