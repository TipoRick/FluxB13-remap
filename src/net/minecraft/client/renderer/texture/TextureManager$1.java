/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;

public class TextureManager$1
implements Callable {
    public final TextureManager field_135061_b;
    public final ITextureObject field_135062_a;

    /*
     * WARNING - void declaration
     */
    public TextureManager$1(TextureManager textureManager, ITextureObject iTextureObject) {
        TextureManager$1 a;
        void a2;
        a.field_135061_b = a2;
        a.field_135062_a = iTextureObject;
    }

    public String call() throws Exception {
        TextureManager$1 a;
        return a.field_135062_a.getClass().getName();
    }
}

