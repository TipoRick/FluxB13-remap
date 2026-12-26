/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.vertex;

public final class VertexFormatElement$EnumType
extends Enum {
    public static final /* enum */ VertexFormatElement$EnumType FLOAT;
    private final int size;
    public static final /* enum */ VertexFormatElement$EnumType UBYTE;
    public static final /* enum */ VertexFormatElement$EnumType BYTE;
    private final int glConstant;
    private static final VertexFormatElement$EnumType[] $VALUES;
    public static final /* enum */ VertexFormatElement$EnumType USHORT;
    public static final /* enum */ VertexFormatElement$EnumType SHORT;
    public static final /* enum */ VertexFormatElement$EnumType UINT;
    public static final /* enum */ VertexFormatElement$EnumType INT;
    private final String displayName;

    static {
        BYTE = new VertexFormatElement$EnumType("FLOAT", 0, 4, "Float", 5126);
        INT = new VertexFormatElement$EnumType("UBYTE", 1, 1, "Unsigned Byte", 5121);
        SHORT = new VertexFormatElement$EnumType("BYTE", 2, 1, "Byte", 5120);
        UINT = new VertexFormatElement$EnumType("USHORT", 3, 2, "Unsigned Short", 5123);
        FLOAT = new VertexFormatElement$EnumType("SHORT", 4, 2, "Short", 5122);
        UBYTE = new VertexFormatElement$EnumType("UINT", 5, 4, "Unsigned Int", 5125);
        USHORT = new VertexFormatElement$EnumType("INT", 6, 4, "Int", 5124);
        VertexFormatElement$EnumType[] vertexFormatElement$EnumTypeArray = new VertexFormatElement$EnumType[7];
        vertexFormatElement$EnumTypeArray[0] = BYTE;
        vertexFormatElement$EnumTypeArray[1] = INT;
        vertexFormatElement$EnumTypeArray[2] = SHORT;
        vertexFormatElement$EnumTypeArray[3] = UINT;
        vertexFormatElement$EnumTypeArray[4] = FLOAT;
        vertexFormatElement$EnumTypeArray[5] = UBYTE;
        vertexFormatElement$EnumTypeArray[6] = USHORT;
        $VALUES = vertexFormatElement$EnumTypeArray;
    }

    public static VertexFormatElement$EnumType[] values() {
        return (VertexFormatElement$EnumType[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private VertexFormatElement$EnumType(int n3) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        VertexFormatElement$EnumType a3;
        VertexFormatElement$EnumType vertexFormatElement$EnumType = a3;
        a3.glConstant = a2;
        vertexFormatElement$EnumType.displayName = a;
        vertexFormatElement$EnumType.size = var5_3;
    }

    public String getDisplayName() {
        VertexFormatElement$EnumType a;
        return a.displayName;
    }

    public int getSize() {
        VertexFormatElement$EnumType a;
        return a.glConstant;
    }

    public int getGlConstant() {
        VertexFormatElement$EnumType a;
        return a.size;
    }

    public static VertexFormatElement$EnumType valueOf(String a) {
        return Enum.valueOf(VertexFormatElement$EnumType.class, a);
    }
}

