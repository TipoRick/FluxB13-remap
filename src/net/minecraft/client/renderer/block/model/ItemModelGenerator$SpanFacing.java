/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.util.EnumFacing;

public final class ItemModelGenerator$SpanFacing
extends Enum {
    public static final /* enum */ ItemModelGenerator$SpanFacing UP;
    private final int field_178373_f;
    private static final ItemModelGenerator$SpanFacing[] $VALUES;
    public static final /* enum */ ItemModelGenerator$SpanFacing DOWN;
    private final EnumFacing facing;
    public static final /* enum */ ItemModelGenerator$SpanFacing LEFT;
    private final int field_178374_g;
    public static final /* enum */ ItemModelGenerator$SpanFacing RIGHT;

    public EnumFacing getFacing() {
        ItemModelGenerator$SpanFacing a;
        return a.facing;
    }

    private boolean func_178369_d() {
        ItemModelGenerator$SpanFacing a;
        if (a == RIGHT || a == DOWN) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ItemModelGenerator$SpanFacing(int n) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        ItemModelGenerator$SpanFacing a3;
        ItemModelGenerator$SpanFacing itemModelGenerator$SpanFacing = a3;
        a3.facing = a2;
        itemModelGenerator$SpanFacing.field_178373_f = a;
        itemModelGenerator$SpanFacing.field_178374_g = var5_3;
    }

    public static ItemModelGenerator$SpanFacing[] values() {
        return (ItemModelGenerator$SpanFacing[])$VALUES.clone();
    }

    public int func_178372_b() {
        ItemModelGenerator$SpanFacing a;
        return a.field_178373_f;
    }

    static {
        DOWN = new ItemModelGenerator$SpanFacing("UP", 0, EnumFacing.DOWN, 0, -1);
        RIGHT = new ItemModelGenerator$SpanFacing("DOWN", 1, EnumFacing.SOUTH, 0, 1);
        UP = new ItemModelGenerator$SpanFacing("LEFT", 2, EnumFacing.EAST, -1, 0);
        LEFT = new ItemModelGenerator$SpanFacing("RIGHT", 3, EnumFacing.UP, 1, 0);
        ItemModelGenerator$SpanFacing[] itemModelGenerator$SpanFacingArray = new ItemModelGenerator$SpanFacing[4];
        itemModelGenerator$SpanFacingArray[0] = DOWN;
        itemModelGenerator$SpanFacingArray[1] = RIGHT;
        itemModelGenerator$SpanFacingArray[2] = UP;
        itemModelGenerator$SpanFacingArray[3] = LEFT;
        $VALUES = itemModelGenerator$SpanFacingArray;
    }

    public static ItemModelGenerator$SpanFacing valueOf(String a) {
        return Enum.valueOf(ItemModelGenerator$SpanFacing.class, a);
    }

    public int func_178371_c() {
        ItemModelGenerator$SpanFacing a;
        return a.field_178374_g;
    }

    public static boolean access$000(ItemModelGenerator$SpanFacing a) {
        return a.func_178369_d();
    }
}

