/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.util.concurrent.Callable;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;

public class TextureMap$1
implements Callable {
    public final EntityFX entityFX;
    public final EffectRenderer effectRenderer;

    public String call() throws Exception {
        TextureMap$1 a;
        return a.entityFX.toString();
    }

    /*
     * WARNING - void declaration
     */
    public TextureMap$1(EffectRenderer effectRenderer, EntityFX entityFX) {
        TextureMap$1 a;
        void a2;
        a.effectRenderer = a2;
        a.entityFX = entityFX;
    }
}

