/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;

public class RenderItem$2
implements Callable {
    public final ItemStack field_147926_a;
    public final RenderItem field_147925_b;

    /*
     * WARNING - void declaration
     */
    public RenderItem$2(RenderItem renderItem, ItemStack itemStack) {
        RenderItem$2 a;
        void a2;
        a.field_147925_b = a2;
        a.field_147926_a = itemStack;
    }

    public String call() throws Exception {
        RenderItem$2 a;
        return String.valueOf(a.field_147926_a.getMetadata());
    }
}

