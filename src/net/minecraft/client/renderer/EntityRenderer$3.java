/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.renderer;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.EntityRenderer;
import org.lwjgl.input.Mouse;

public class EntityRenderer$3
implements Callable {
    public final EntityRenderer field_90028_b;
    public final int field_181048_a;
    public final int field_181049_b;

    public String call() throws Exception {
        EntityRenderer$3 a;
        Object[] objectArray = new Object[4];
        objectArray[0] = a.field_181049_b;
        objectArray[1] = a.field_181048_a;
        objectArray[2] = Mouse.getX();
        objectArray[3] = Mouse.getY();
        return String.format("Scaled: (%d, %d). Absolute: (%d, %d)", objectArray);
    }

    /*
     * WARNING - void declaration
     */
    public EntityRenderer$3(EntityRenderer entityRenderer, int n, int n2) {
        EntityRenderer$3 a;
        void a2;
        a.field_90028_b = a2;
        a.field_181049_b = n;
        a.field_181048_a = n2;
    }
}

