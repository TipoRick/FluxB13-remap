/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class TextureMap$2
implements Callable {
    public final TextureMap field_147976_b;
    public final TextureAtlasSprite field_147977_a;

    /*
     * WARNING - void declaration
     */
    public TextureMap$2(TextureMap textureMap, TextureAtlasSprite textureAtlasSprite) {
        TextureMap$2 a;
        void a2;
        a.field_147976_b = a2;
        a.field_147977_a = textureAtlasSprite;
    }

    public String call() throws Exception {
        TextureMap$2 a;
        return a.field_147977_a.getIconHeight() + " x " + a.field_147977_a.getFrameCount();
    }
}

