/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;

public final class PropertyUtils$1 {
    public static final int[] $SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess = new int[VertexFormatElement$EnumUsage.values().length];

    public PropertyUtils$1() {
        PropertyUtils$1 a;
    }

    static {
        try {
            PropertyUtils$1.$SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess[VertexFormatElement$EnumUsage.UV.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PropertyUtils$1.$SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess[VertexFormatElement$EnumUsage.PADDING.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            PropertyUtils$1.$SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess[VertexFormatElement$EnumUsage.COLOR.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

