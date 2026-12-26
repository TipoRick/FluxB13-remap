/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.block.model.ItemModelGenerator$SpanFacing;

public class ItemModelGenerator$Span {
    private final int field_178387_b;
    private final ItemModelGenerator$SpanFacing spanFacing;
    private int field_178388_c;
    private int field_178386_d;

    public ItemModelGenerator$SpanFacing func_178383_a() {
        ItemModelGenerator$Span a;
        return a.spanFacing;
    }

    public int func_178385_b() {
        ItemModelGenerator$Span a;
        return a.field_178387_b;
    }

    /*
     * WARNING - void declaration
     */
    public ItemModelGenerator$Span(ItemModelGenerator$SpanFacing itemModelGenerator$SpanFacing, int n, int n2) {
        void a;
        void a2;
        ItemModelGenerator$Span a3;
        ItemModelGenerator$Span itemModelGenerator$Span = a3;
        a3.spanFacing = a2;
        itemModelGenerator$Span.field_178388_c = a3.field_178386_d = a;
        itemModelGenerator$Span.field_178387_b = n2;
    }

    public void func_178382_a(int a) {
        ItemModelGenerator$Span a2;
        if (a < a2.field_178386_d) {
            a2.field_178386_d = a;
            return;
        }
        if (a > a2.field_178388_c) {
            a2.field_178388_c = a;
        }
    }

    public int func_178384_c() {
        ItemModelGenerator$Span a;
        return a.field_178388_c;
    }

    public int func_178381_d() {
        ItemModelGenerator$Span a;
        return a.field_178386_d;
    }
}

