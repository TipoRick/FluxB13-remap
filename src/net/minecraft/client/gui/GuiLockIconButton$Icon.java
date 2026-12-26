/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

public final class GuiLockIconButton$Icon
extends Enum {
    public static final /* enum */ GuiLockIconButton$Icon LOCKED;
    public static final /* enum */ GuiLockIconButton$Icon LOCKED_HOVER;
    private final int field_178914_g;
    public static final /* enum */ GuiLockIconButton$Icon LOCKED_DISABLED;
    public static final /* enum */ GuiLockIconButton$Icon UNLOCKED;
    public static final /* enum */ GuiLockIconButton$Icon UNLOCKED_HOVER;
    private final int field_178920_h;
    private static final GuiLockIconButton$Icon[] $VALUES;
    public static final /* enum */ GuiLockIconButton$Icon UNLOCKED_DISABLED;

    public static GuiLockIconButton$Icon valueOf(String a) {
        return Enum.valueOf(GuiLockIconButton$Icon.class, a);
    }

    static {
        UNLOCKED_DISABLED = new GuiLockIconButton$Icon("LOCKED", 0, 0, 146);
        LOCKED = new GuiLockIconButton$Icon("LOCKED_HOVER", 1, 0, 166);
        UNLOCKED = new GuiLockIconButton$Icon("LOCKED_DISABLED", 2, 0, 186);
        LOCKED_HOVER = new GuiLockIconButton$Icon("UNLOCKED", 3, 20, 146);
        LOCKED_DISABLED = new GuiLockIconButton$Icon("UNLOCKED_HOVER", 4, 20, 166);
        UNLOCKED_HOVER = new GuiLockIconButton$Icon("UNLOCKED_DISABLED", 5, 20, 186);
        GuiLockIconButton$Icon[] guiLockIconButton$IconArray = new GuiLockIconButton$Icon[6];
        guiLockIconButton$IconArray[0] = UNLOCKED_DISABLED;
        guiLockIconButton$IconArray[1] = LOCKED;
        guiLockIconButton$IconArray[2] = UNLOCKED;
        guiLockIconButton$IconArray[3] = LOCKED_HOVER;
        guiLockIconButton$IconArray[4] = LOCKED_DISABLED;
        guiLockIconButton$IconArray[5] = UNLOCKED_HOVER;
        $VALUES = guiLockIconButton$IconArray;
    }

    public static GuiLockIconButton$Icon[] values() {
        return (GuiLockIconButton$Icon[])$VALUES.clone();
    }

    public int func_178910_a() {
        GuiLockIconButton$Icon a;
        return a.field_178914_g;
    }

    public int func_178912_b() {
        GuiLockIconButton$Icon a;
        return a.field_178920_h;
    }

    /*
     * WARNING - void declaration
     */
    private GuiLockIconButton$Icon() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        GuiLockIconButton$Icon a2;
        GuiLockIconButton$Icon guiLockIconButton$Icon = a2;
        guiLockIconButton$Icon.field_178914_g = a;
        guiLockIconButton$Icon.field_178920_h = var4_1;
    }
}

