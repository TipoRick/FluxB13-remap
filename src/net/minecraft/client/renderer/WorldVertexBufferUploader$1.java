/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.scoreboard.Team$EnumVisible;

public class WorldVertexBufferUploader$1 {
    public static final int[] field_178958_a = new int[Team$EnumVisible.values().length];

    static {
        try {
            WorldVertexBufferUploader$1.field_178958_a[Team$EnumVisible.HIDE_FOR_OTHER_TEAMS.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            WorldVertexBufferUploader$1.field_178958_a[Team$EnumVisible.NEVER.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            WorldVertexBufferUploader$1.field_178958_a[Team$EnumVisible.ALWAYS.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            WorldVertexBufferUploader$1.field_178958_a[Team$EnumVisible.HIDE_FOR_OWN_TEAM.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

