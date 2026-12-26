/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.realms.RealmsVertexFormatElement;

public class RealmsVertexFormat {
    private VertexFormat v;

    public int getElementCount() {
        RealmsVertexFormat a;
        return a.v.hashCode();
    }

    public int getColorOffset() {
        RealmsVertexFormat a;
        return a.v.getColorOffset();
    }

    /*
     * WARNING - void declaration
     */
    public List getElements() {
        RealmsVertexFormat a;
        Iterator iterator;
        ArrayList<RealmsVertexFormatElement> a2 = new ArrayList<RealmsVertexFormatElement>();
        Iterator iterator2 = iterator = a.v.getElements().iterator();
        while (iterator2.hasNext()) {
            void a3;
            VertexFormatElement vertexFormatElement = (VertexFormatElement)iterator.next();
            iterator2 = iterator;
            a2.add(new RealmsVertexFormatElement((VertexFormatElement)a3));
        }
        return a2;
    }

    public boolean hasColor() {
        RealmsVertexFormat a;
        return a.v.hasPosition();
    }

    public int getVertexSize() {
        RealmsVertexFormat a;
        return a.v.getNextOffset();
    }

    public static String method216(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4;
        int cfr_ignored_0 = 4 << 3 ^ 4;
        int n5 = 4 << 4 ^ 1 << 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public RealmsVertexFormatElement getElement(int a) {
        RealmsVertexFormat a2;
        return new RealmsVertexFormatElement(a2.v.getElement(a));
    }

    public RealmsVertexFormat from(VertexFormat a) {
        RealmsVertexFormat a2;
        a2.v = a;
        return a2;
    }

    public boolean hasUv(int a) {
        RealmsVertexFormat a2;
        return a2.v.hasUvOffset(a);
    }

    public boolean hasNormal() {
        RealmsVertexFormat a;
        return a.v.hasColor();
    }

    public RealmsVertexFormat addElement(RealmsVertexFormatElement a) {
        RealmsVertexFormat a2;
        RealmsVertexFormat realmsVertexFormat = a2;
        return realmsVertexFormat.from(realmsVertexFormat.v.addElement(a.getVertexFormatElement()));
    }

    public int getUvOffset(int a) {
        RealmsVertexFormat a2;
        return a2.v.func_181720_d(a);
    }

    public VertexFormat getVertexFormat() {
        RealmsVertexFormat a;
        return a.v;
    }

    public int getOffset(int a) {
        RealmsVertexFormat a2;
        return a2.v.getUvOffsetById(a);
    }

    public int getNormalOffset() {
        RealmsVertexFormat a;
        return a.v.func_181719_f();
    }

    public int getIntegerSize() {
        RealmsVertexFormat a;
        return a.v.getNormalOffset();
    }

    public boolean equals(Object a) {
        RealmsVertexFormat a2;
        return a2.v.equals(a);
    }

    public int hashCode() {
        RealmsVertexFormat a;
        return a.v.getElementCount();
    }

    public RealmsVertexFormat(VertexFormat vertexFormat) {
        RealmsVertexFormat a;
        a.v = vertexFormat;
    }

    public void clear() {
        RealmsVertexFormat a;
        a.v.<clinit>();
    }

    public String toString() {
        RealmsVertexFormat a;
        return a.v.toString();
    }
}

