/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.concurrent.Callable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;

public class EntityRenderer$2
implements Callable {
    public final EntityRenderer field_90025_c;

    public EntityRenderer$2(EntityRenderer entityRenderer) {
        EntityRenderer$2 a;
        a.field_90025_c = entityRenderer;
    }

    public String call() throws Exception {
        return Minecraft.getMinecraft().currentScreen.getClass().getCanonicalName();
    }
}

