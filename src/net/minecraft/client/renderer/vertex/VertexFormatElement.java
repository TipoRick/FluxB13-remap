/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.vertex;

import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class VertexFormatElement {
    private final VertexFormatElement$EnumType type;
    private int index;
    private final VertexFormatElement$EnumUsage usage;
    private int elementCount;
    private static final Logger LOGGER = LogManager.getLogger();

    private final boolean func_177372_a(int a, VertexFormatElement$EnumUsage a2) {
        if (a == 0 || a2 == VertexFormatElement$EnumUsage.PADDING) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public VertexFormatElement(int n, VertexFormatElement$EnumType vertexFormatElement$EnumType, VertexFormatElement$EnumUsage vertexFormatElement$EnumUsage, int n2) {
        void a;
        void a2;
        void a3;
        VertexFormatElement vertexFormatElement;
        void a4;
        VertexFormatElement a5;
        VertexFormatElement vertexFormatElement2 = a5;
        if (!vertexFormatElement2.func_177372_a(n, (VertexFormatElement$EnumUsage)a4)) {
            LOGGER.warn("Multiple vertex elements of the same type other than UVs are not supported. Forcing type to UV.");
            vertexFormatElement = a5;
            a5.usage = VertexFormatElement$EnumUsage.PADDING;
        } else {
            vertexFormatElement = a5;
            a5.usage = a4;
        }
        vertexFormatElement.type = a3;
        VertexFormatElement vertexFormatElement3 = a5;
        vertexFormatElement3.index = a2;
        vertexFormatElement3.elementCount = a;
    }

    public String toString() {
        VertexFormatElement a;
        return a.elementCount + "," + a.usage.getDisplayName() + "," + a.type.getDisplayName();
    }

    public final int getElementCount() {
        VertexFormatElement a;
        return a.index;
    }

    public final VertexFormatElement$EnumUsage getUsage() {
        VertexFormatElement a;
        return a.usage;
    }

    public int getIndex() {
        VertexFormatElement a;
        int a2 = a.type.hashCode();
        a2 = 31 * a2 + a.usage.hashCode();
        a2 = 31 * a2 + a.index;
        a2 = 31 * a2 + a.elementCount;
        return a2;
    }

    public final int getSize() {
        VertexFormatElement a;
        return a.type.getSize() * a.elementCount;
    }

    public final boolean isPositionElement() {
        VertexFormatElement a;
        if (a.usage == VertexFormatElement$EnumUsage.UV) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        VertexFormatElement a;
        return a.elementCount;
    }

    public boolean equals(Object a) {
        VertexFormatElement a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            VertexFormatElement a3 = (VertexFormatElement)a;
            if (a2.elementCount != a3.elementCount) {
                return false;
            }
            if (a2.index != a3.index) {
                return false;
            }
            if (a2.type != a3.type) {
                return false;
            }
            if (a2.usage == a3.usage) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final VertexFormatElement$EnumType getType() {
        VertexFormatElement a;
        return a.type;
    }
}

