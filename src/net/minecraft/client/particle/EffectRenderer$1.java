/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import java.util.concurrent.Callable;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.particle.EntityFX;

public class EffectRenderer$1
implements Callable {
    public final EntityFX field_147214_a;
    public final EffectRenderer field_147213_b;

    /*
     * WARNING - void declaration
     */
    public EffectRenderer$1(EffectRenderer effectRenderer, EntityFX entityFX) {
        EffectRenderer$1 a;
        void a2;
        a.field_147213_b = a2;
        a.field_147214_a = entityFX;
    }

    public String call() throws Exception {
        EffectRenderer$1 a;
        return a.field_147214_a.toString();
    }
}

