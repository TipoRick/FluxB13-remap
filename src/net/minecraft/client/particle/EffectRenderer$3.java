/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class EffectRenderer$3
implements Callable {
    public final TextureAtlasSprite textureAtlasSprite;
    public final TextureMap textureMap;

    /*
     * WARNING - void declaration
     */
    public EffectRenderer$3(TextureMap textureMap, TextureAtlasSprite textureAtlasSprite) {
        EffectRenderer$3 a;
        void a2;
        a.textureMap = a2;
        a.textureAtlasSprite = textureAtlasSprite;
    }

    public String call() throws Exception {
        EffectRenderer$3 a;
        return a.textureAtlasSprite.getIconName();
    }
}

