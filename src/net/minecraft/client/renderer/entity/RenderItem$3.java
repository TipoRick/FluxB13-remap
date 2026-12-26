/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.util.concurrent.Callable;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;

public class RenderItem$3
implements Callable {
    public final ItemStack field_147935_a;
    public final RenderItem field_147934_b;

    public String call() throws Exception {
        RenderItem$3 a;
        return String.valueOf(a.field_147935_a.getTagCompound());
    }

    /*
     * WARNING - void declaration
     */
    public RenderItem$3(RenderItem renderItem, ItemStack itemStack) {
        RenderItem$3 a;
        void a2;
        a.field_147934_b = a2;
        a.field_147935_a = itemStack;
    }
}

