/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

public final class ItemCameraTransforms$TransformType
extends Enum {
    private static final ItemCameraTransforms$TransformType[] $VALUES;
    public static final /* enum */ ItemCameraTransforms$TransformType NONE;
    public static final /* enum */ ItemCameraTransforms$TransformType THIRD_PERSON;
    public static final /* enum */ ItemCameraTransforms$TransformType FIRST_PERSON;
    public static final /* enum */ ItemCameraTransforms$TransformType HEAD;
    public static final /* enum */ ItemCameraTransforms$TransformType GUI;
    public static final /* enum */ ItemCameraTransforms$TransformType GROUND;
    public static final /* enum */ ItemCameraTransforms$TransformType FIXED;

    public static ItemCameraTransforms$TransformType[] values() {
        return (ItemCameraTransforms$TransformType[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ItemCameraTransforms$TransformType() {
        void var2_-1;
        void var1_-1;
        ItemCameraTransforms$TransformType a;
    }

    static {
        HEAD = new ItemCameraTransforms$TransformType("NONE", 0);
        NONE = new ItemCameraTransforms$TransformType("THIRD_PERSON", 1);
        GUI = new ItemCameraTransforms$TransformType("FIRST_PERSON", 2);
        FIRST_PERSON = new ItemCameraTransforms$TransformType("HEAD", 3);
        THIRD_PERSON = new ItemCameraTransforms$TransformType("GUI", 4);
        FIXED = new ItemCameraTransforms$TransformType("GROUND", 5);
        GROUND = new ItemCameraTransforms$TransformType("FIXED", 6);
        ItemCameraTransforms$TransformType[] itemCameraTransforms$TransformTypeArray = new ItemCameraTransforms$TransformType[7];
        itemCameraTransforms$TransformTypeArray[0] = HEAD;
        itemCameraTransforms$TransformTypeArray[1] = NONE;
        itemCameraTransforms$TransformTypeArray[2] = GUI;
        itemCameraTransforms$TransformTypeArray[3] = FIRST_PERSON;
        itemCameraTransforms$TransformTypeArray[4] = THIRD_PERSON;
        itemCameraTransforms$TransformTypeArray[5] = FIXED;
        itemCameraTransforms$TransformTypeArray[6] = GROUND;
        $VALUES = itemCameraTransforms$TransformTypeArray;
    }

    public static ItemCameraTransforms$TransformType valueOf(String a) {
        return Enum.valueOf(ItemCameraTransforms$TransformType.class, a);
    }
}

