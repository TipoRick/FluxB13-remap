/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;

public class RenderItem$1
implements Callable {
    public final ItemStack field_147929_a;
    public final RenderItem field_147928_b;

    /*
     * WARNING - void declaration
     */
    public RenderItem$1(RenderItem renderItem, ItemStack itemStack) {
        RenderItem$1 a;
        void a2;
        a.field_147928_b = a2;
        a.field_147929_a = itemStack;
    }

    public String call() throws Exception {
        RenderItem$1 a;
        return String.valueOf(a.field_147929_a.getItem());
    }
}

