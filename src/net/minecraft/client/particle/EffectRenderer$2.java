/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.particle;

import java.util.concurrent.Callable;
import net.minecraft.client.particle.EffectRenderer;

public class EffectRenderer$2
implements Callable {
    public final EffectRenderer field_147897_b;
    public final int field_147898_a;

    public String call() throws Exception {
        EffectRenderer$2 a;
        if (a.field_147898_a == 0) {
            return "MISC_TEXTURE";
        }
        if (a.field_147898_a == 1) {
            return "TERRAIN_TEXTURE";
        }
        if (a.field_147898_a == 3) {
            return "ENTITY_PARTICLE_TEXTURE";
        }
        return new StringBuilder().insert(0, "Unknown - ").append(a.field_147898_a).toString();
    }

    /*
     * WARNING - void declaration
     */
    public EffectRenderer$2(EffectRenderer effectRenderer, int n) {
        EffectRenderer$2 a;
        void a2;
        a.field_147897_b = a2;
        a.field_147898_a = n;
    }
}

