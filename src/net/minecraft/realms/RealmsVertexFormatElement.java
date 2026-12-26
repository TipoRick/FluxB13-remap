/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.renderer.vertex.VertexFormatElement;

public class RealmsVertexFormatElement {
    private VertexFormatElement v;

    public boolean isPosition() {
        RealmsVertexFormatElement a;
        return a.v.isPositionElement();
    }

    public VertexFormatElement getVertexFormatElement() {
        RealmsVertexFormatElement a;
        return a.v;
    }

    public int getIndex() {
        RealmsVertexFormatElement a;
        return a.v.getSize();
    }

    public boolean equals(Object a) {
        RealmsVertexFormatElement a2;
        return a2.v.equals(a);
    }

    public RealmsVertexFormatElement(VertexFormatElement vertexFormatElement) {
        RealmsVertexFormatElement a;
        a.v = vertexFormatElement;
    }

    public int getByteSize() {
        RealmsVertexFormatElement a;
        return a.v.getIndex();
    }

    public int getCount() {
        RealmsVertexFormatElement a;
        return a.v.hashCode();
    }

    public String toString() {
        RealmsVertexFormatElement a;
        return a.v.toString();
    }

    public static String method2391(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public int hashCode() {
        RealmsVertexFormatElement a;
        return a.v.getElementCount();
    }
}

