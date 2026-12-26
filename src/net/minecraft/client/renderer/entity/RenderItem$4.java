/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;

public class RenderItem$4
implements Callable {
    public final RenderItem field_147931_b;
    public final ItemStack field_147932_a;

    /*
     * WARNING - void declaration
     */
    public RenderItem$4(RenderItem renderItem, ItemStack itemStack) {
        RenderItem$4 a;
        void a2;
        a.field_147931_b = a2;
        a.field_147932_a = itemStack;
    }

    public String call() throws Exception {
        RenderItem$4 a;
        return String.valueOf(a.field_147932_a.isOnItemFrame());
    }
}

