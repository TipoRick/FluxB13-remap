/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Floats
 */
package net.minecraft.client.renderer;

import com.google.common.primitives.Floats;
import java.util.Comparator;
import net.minecraft.client.renderer.WorldRenderer;

public class WorldRenderer$1
implements Comparator {
    public final WorldRenderer field_181660_b;
    public final float[] field_181659_a;

    public int compare(Object a, Object a2) {
        WorldRenderer$1 a3;
        return a3.compare((Integer)a, (Integer)a2);
    }

    /*
     * WARNING - void declaration
     */
    public WorldRenderer$1(WorldRenderer worldRenderer, float[] fArray) {
        void a;
        WorldRenderer$1 a2;
        WorldRenderer$1 worldRenderer$1 = a2;
        worldRenderer$1.field_181660_b = a;
        worldRenderer$1.field_181659_a = fArray;
    }

    public int compare(Integer a, Integer a2) {
        WorldRenderer$1 a3;
        return Floats.compare((float)a3.field_181659_a[a2], (float)a3.field_181659_a[a]);
    }
}

