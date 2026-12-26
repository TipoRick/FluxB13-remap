/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.stream;

import net.minecraft.client.gui.stream.GuiStreamUnavailable$Reason;
import net.minecraft.client.stream.IStream$AuthFailureReason;
import net.minecraft.util.Util$EnumOS;

public class GuiStreamUnavailable$1 {
    public static final int[] field_152577_a = new int[IStream$AuthFailureReason.values().length];
    public static final int[] field_152578_b;
    public static final int[] field_152579_c;

    static {
        try {
            GuiStreamUnavailable$1.field_152577_a[IStream$AuthFailureReason.INVALID_TOKEN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152577_a[IStream$AuthFailureReason.ERROR.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_152579_c = new int[Util$EnumOS.values().length];
        try {
            GuiStreamUnavailable$1.field_152579_c[Util$EnumOS.SOLARIS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152579_c[Util$EnumOS.OSX.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        field_152578_b = new int[GuiStreamUnavailable$Reason.values().length];
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.NO_FBO.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.LIBRARY_FAILURE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.FAILED_TWITCH_AUTH.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.UNSUPPORTED_OS_MAC.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.ACCOUNT_NOT_MIGRATED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.UNKNOWN.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            GuiStreamUnavailable$1.field_152578_b[GuiStreamUnavailable$Reason.LIBRARY_ARCH_MISMATCH.ordinal()] = 7;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

