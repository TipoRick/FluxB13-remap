/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.concurrent.Callable;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.EntityRenderer;

public class EntityRenderer$4
implements Callable {
    public final EntityRenderer field_181047_b;
    public final ScaledResolution field_181046_a;

    public String call() throws Exception {
        EntityRenderer$4 a;
        Object[] objectArray = new Object[5];
        objectArray[0] = a.field_181046_a.getScaledWidth();
        objectArray[1] = a.field_181046_a.getScaleFactor();
        objectArray[2] = EntityRenderer.access$000((EntityRenderer)a.field_181047_b).leftClickCounter;
        objectArray[3] = EntityRenderer.access$000((EntityRenderer)a.field_181047_b).tempDisplayHeight;
        objectArray[4] = a.field_181046_a.getScaledHeight();
        return String.format("Scaled: (%d, %d). Absolute: (%d, %d). Scale factor of %d", objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public EntityRenderer$4(EntityRenderer entityRenderer, ScaledResolution scaledResolution) {
        EntityRenderer$4 a;
        void a2;
        a.field_181047_b = a2;
        a.field_181046_a = scaledResolution;
    }
}

