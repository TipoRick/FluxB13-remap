/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.stream;

import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;

public final class GuiStreamUnavailable$Reason
extends Enum {
    public static final /* enum */ GuiStreamUnavailable$Reason NO_FBO;
    private static final GuiStreamUnavailable$Reason[] $VALUES;
    public static final /* enum */ GuiStreamUnavailable$Reason LIBRARY_ARCH_MISMATCH;
    public static final /* enum */ GuiStreamUnavailable$Reason LIBRARY_FAILURE;
    public static final /* enum */ GuiStreamUnavailable$Reason UNSUPPORTED_OS_WINDOWS;
    public static final /* enum */ GuiStreamUnavailable$Reason UNSUPPORTED_OS_MAC;
    public static final /* enum */ GuiStreamUnavailable$Reason UNSUPPORTED_OS_OTHER;
    public static final /* enum */ GuiStreamUnavailable$Reason ACCOUNT_NOT_MIGRATED;
    private final IChatComponent field_152574_m;
    public static final /* enum */ GuiStreamUnavailable$Reason ACCOUNT_NOT_BOUND;
    public static final /* enum */ GuiStreamUnavailable$Reason FAILED_TWITCH_AUTH;
    private final IChatComponent field_152575_n;
    public static final /* enum */ GuiStreamUnavailable$Reason FAILED_TWITCH_AUTH_ERROR;
    public static final /* enum */ GuiStreamUnavailable$Reason INITIALIZATION_FAILURE;
    public static final /* enum */ GuiStreamUnavailable$Reason UNKNOWN;

    public IChatComponent func_152561_a() {
        GuiStreamUnavailable$Reason a;
        return a.field_152575_n;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GuiStreamUnavailable$Reason() {
        a2((String)var1_-1, (int)var2_-1, (IChatComponent)a, null);
        void a;
        void var2_-1;
        void var1_-1;
        GuiStreamUnavailable$Reason a2;
    }

    public static GuiStreamUnavailable$Reason[] values() {
        return (GuiStreamUnavailable$Reason[])$VALUES.clone();
    }

    public static GuiStreamUnavailable$Reason valueOf(String a) {
        return Enum.valueOf(GuiStreamUnavailable$Reason.class, a);
    }

    /*
     * WARNING - void declaration
     */
    private GuiStreamUnavailable$Reason() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        GuiStreamUnavailable$Reason a2;
        GuiStreamUnavailable$Reason guiStreamUnavailable$Reason = a2;
        guiStreamUnavailable$Reason.field_152575_n = a;
        guiStreamUnavailable$Reason.field_152574_m = var4_1;
    }

    static {
        ACCOUNT_NOT_BOUND = new GuiStreamUnavailable$Reason("NO_FBO", 0, (IChatComponent)new ChatComponentTranslation("stream.unavailable.no_fbo", new Object[0]));
        INITIALIZATION_FAILURE = new GuiStreamUnavailable$Reason("LIBRARY_ARCH_MISMATCH", 1, (IChatComponent)new ChatComponentTranslation("stream.unavailable.library_arch_mismatch", new Object[0]));
        UNKNOWN = new GuiStreamUnavailable$Reason("LIBRARY_FAILURE", 2, (IChatComponent)new ChatComponentTranslation("stream.unavailable.library_failure", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.report_to_mojang", new Object[0]));
        UNSUPPORTED_OS_OTHER = new GuiStreamUnavailable$Reason("UNSUPPORTED_OS_WINDOWS", 3, (IChatComponent)new ChatComponentTranslation("stream.unavailable.not_supported.windows", new Object[0]));
        UNSUPPORTED_OS_MAC = new GuiStreamUnavailable$Reason("UNSUPPORTED_OS_MAC", 4, (IChatComponent)new ChatComponentTranslation("stream.unavailable.not_supported.mac", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.not_supported.mac.okay", new Object[0]));
        UNSUPPORTED_OS_WINDOWS = new GuiStreamUnavailable$Reason("UNSUPPORTED_OS_OTHER", 5, (IChatComponent)new ChatComponentTranslation("stream.unavailable.not_supported.other", new Object[0]));
        FAILED_TWITCH_AUTH = new GuiStreamUnavailable$Reason("ACCOUNT_NOT_MIGRATED", 6, (IChatComponent)new ChatComponentTranslation("stream.unavailable.account_not_migrated", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.account_not_migrated.okay", new Object[0]));
        NO_FBO = new GuiStreamUnavailable$Reason("ACCOUNT_NOT_BOUND", 7, (IChatComponent)new ChatComponentTranslation("stream.unavailable.account_not_bound", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.account_not_bound.okay", new Object[0]));
        LIBRARY_FAILURE = new GuiStreamUnavailable$Reason("FAILED_TWITCH_AUTH", 8, (IChatComponent)new ChatComponentTranslation("stream.unavailable.failed_auth", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.failed_auth.okay", new Object[0]));
        FAILED_TWITCH_AUTH_ERROR = new GuiStreamUnavailable$Reason("FAILED_TWITCH_AUTH_ERROR", 9, (IChatComponent)new ChatComponentTranslation("stream.unavailable.failed_auth_error", new Object[0]));
        LIBRARY_ARCH_MISMATCH = new GuiStreamUnavailable$Reason("INITIALIZATION_FAILURE", 10, (IChatComponent)new ChatComponentTranslation("stream.unavailable.initialization_failure", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.report_to_mojang", new Object[0]));
        ACCOUNT_NOT_MIGRATED = new GuiStreamUnavailable$Reason("UNKNOWN", 11, (IChatComponent)new ChatComponentTranslation("stream.unavailable.unknown", new Object[0]), (IChatComponent)new ChatComponentTranslation("stream.unavailable.report_to_mojang", new Object[0]));
        GuiStreamUnavailable$Reason[] guiStreamUnavailable$ReasonArray = new GuiStreamUnavailable$Reason[12];
        guiStreamUnavailable$ReasonArray[0] = ACCOUNT_NOT_BOUND;
        guiStreamUnavailable$ReasonArray[1] = INITIALIZATION_FAILURE;
        guiStreamUnavailable$ReasonArray[2] = UNKNOWN;
        guiStreamUnavailable$ReasonArray[3] = UNSUPPORTED_OS_OTHER;
        guiStreamUnavailable$ReasonArray[4] = UNSUPPORTED_OS_MAC;
        guiStreamUnavailable$ReasonArray[5] = UNSUPPORTED_OS_WINDOWS;
        guiStreamUnavailable$ReasonArray[6] = FAILED_TWITCH_AUTH;
        guiStreamUnavailable$ReasonArray[7] = NO_FBO;
        guiStreamUnavailable$ReasonArray[8] = LIBRARY_FAILURE;
        guiStreamUnavailable$ReasonArray[9] = FAILED_TWITCH_AUTH_ERROR;
        guiStreamUnavailable$ReasonArray[10] = LIBRARY_ARCH_MISMATCH;
        guiStreamUnavailable$ReasonArray[11] = ACCOUNT_NOT_MIGRATED;
        $VALUES = guiStreamUnavailable$ReasonArray;
    }

    public IChatComponent func_152559_b() {
        GuiStreamUnavailable$Reason a;
        return a.field_152574_m;
    }
}

