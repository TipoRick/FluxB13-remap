/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.vertex;

public final class VertexFormatElement$EnumUsage
extends Enum {
    public static final /* enum */ VertexFormatElement$EnumUsage POSITION;
    public static final /* enum */ VertexFormatElement$EnumUsage NORMAL;
    public static final /* enum */ VertexFormatElement$EnumUsage COLOR;
    public static final /* enum */ VertexFormatElement$EnumUsage UV;
    public static final /* enum */ VertexFormatElement$EnumUsage MATRIX;
    private final String displayName;
    public static final /* enum */ VertexFormatElement$EnumUsage BLEND_WEIGHT;
    private static final VertexFormatElement$EnumUsage[] $VALUES;
    public static final /* enum */ VertexFormatElement$EnumUsage PADDING;

    static {
        UV = new VertexFormatElement$EnumUsage("POSITION", 0, "Position");
        BLEND_WEIGHT = new VertexFormatElement$EnumUsage("NORMAL", 1, "Old");
        COLOR = new VertexFormatElement$EnumUsage("COLOR", 2, "Vertex Color");
        PADDING = new VertexFormatElement$EnumUsage("UV", 3, "UV");
        NORMAL = new VertexFormatElement$EnumUsage("MATRIX", 4, "Bone Matrix");
        MATRIX = new VertexFormatElement$EnumUsage("BLEND_WEIGHT", 5, "Blend Weight");
        POSITION = new VertexFormatElement$EnumUsage("PADDING", 6, "Padding");
        VertexFormatElement$EnumUsage[] vertexFormatElement$EnumUsageArray = new VertexFormatElement$EnumUsage[7];
        vertexFormatElement$EnumUsageArray[0] = UV;
        vertexFormatElement$EnumUsageArray[1] = BLEND_WEIGHT;
        vertexFormatElement$EnumUsageArray[2] = COLOR;
        vertexFormatElement$EnumUsageArray[3] = PADDING;
        vertexFormatElement$EnumUsageArray[4] = NORMAL;
        vertexFormatElement$EnumUsageArray[5] = MATRIX;
        vertexFormatElement$EnumUsageArray[6] = POSITION;
        $VALUES = vertexFormatElement$EnumUsageArray;
    }

    public static VertexFormatElement$EnumUsage valueOf(String a) {
        return Enum.valueOf(VertexFormatElement$EnumUsage.class, a);
    }

    public static VertexFormatElement$EnumUsage[] values() {
        return (VertexFormatElement$EnumUsage[])$VALUES.clone();
    }

    public String getDisplayName() {
        VertexFormatElement$EnumUsage a;
        return a.displayName;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VertexFormatElement$EnumUsage() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        VertexFormatElement$EnumUsage a;
        a.displayName = var3_2;
    }
}

