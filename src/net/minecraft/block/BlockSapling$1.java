/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;

public class BlockSapling$1 {
    public static final int[] field_177065_a = new int[ItemCameraTransforms$TransformType.values().length];

    static {
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.NONE.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.GUI.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.FIRST_PERSON.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.THIRD_PERSON.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.FIXED.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            BlockSapling$1.field_177065_a[ItemCameraTransforms$TransformType.GROUND.ordinal()] = 6;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

