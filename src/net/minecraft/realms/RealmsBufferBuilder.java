/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.WorldRenderer$State;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.realms.RealmsVertexFormat;

public class RealmsBufferBuilder {
    private WorldRenderer b;

    public static String method3088(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = 1 << 3 ^ 1;
        int n5 = 4 << 4 ^ (2 << 2 ^ 1);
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

    public void endVertex() {
        RealmsBufferBuilder a;
        a.b.noColor();
    }

    public void fixupVertexColor(float a, float a2, float a3, int a4) {
        RealmsBufferBuilder a5;
        a5.b.putColorMultiplier(a, a2, a3, a4);
    }

    public void offset(double a, double a2, double a3) {
        RealmsBufferBuilder a4;
        a4.b.setTranslation(a, a2, a3);
    }

    public RealmsBufferBuilder(WorldRenderer worldRenderer) {
        RealmsBufferBuilder a;
        a.b = worldRenderer;
    }

    public RealmsVertexFormat getVertexFormat() {
        RealmsBufferBuilder a;
        return new RealmsVertexFormat(a.b.getVertexFormat());
    }

    public void faceTex2(int a, int a2, int a3, int a4) {
        RealmsBufferBuilder a5;
        a5.b.putBrightness4(a, a2, a3, a4);
    }

    public void sortQuads(float a, float a2, float a3) {
        RealmsBufferBuilder a4;
        a4.b.putColorRGB_F4(a, a2, a3);
    }

    public RealmsBufferBuilder vertex(double a, double a2, double a3) {
        RealmsBufferBuilder a4;
        RealmsBufferBuilder realmsBufferBuilder = a4;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.pos(a, a2, a3));
    }

    public void begin(int a, VertexFormat a2) {
        RealmsBufferBuilder a3;
        a3.b.begin(a, a2);
    }

    public RealmsBufferBuilder tex(double a, double a2) {
        RealmsBufferBuilder a3;
        RealmsBufferBuilder realmsBufferBuilder = a3;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.tex(a, a2));
    }

    public void end() {
        RealmsBufferBuilder a;
        a.b.nextVertexFormatIndex();
    }

    public RealmsBufferBuilder color(float a, float a2, float a3, float a4) {
        RealmsBufferBuilder a5;
        RealmsBufferBuilder realmsBufferBuilder = a5;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.color(a, a2, a3, a4));
    }

    public ByteBuffer getBuffer() {
        RealmsBufferBuilder a;
        return a.b.getByteBuffer();
    }

    public int getDrawMode() {
        RealmsBufferBuilder a;
        return a.b.getVertexFormatIndex();
    }

    public void clear() {
        RealmsBufferBuilder a;
        a.b.endVertex();
    }

    public RealmsBufferBuilder normal(float a, float a2, float a3) {
        RealmsBufferBuilder a4;
        RealmsBufferBuilder realmsBufferBuilder = a4;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.normal(a, a2, a3));
    }

    public void postNormal(float a, float a2, float a3) {
        RealmsBufferBuilder a4;
        a4.b.putNormal(a, a2, a3);
    }

    public RealmsBufferBuilder from(WorldRenderer a) {
        RealmsBufferBuilder a2;
        a2.b = a;
        return a2;
    }

    public void fixupQuadColor(int a) {
        RealmsBufferBuilder a2;
        a2.b.growBuffer(a);
    }

    public void postProcessFacePosition(double a, double a2, double a3) {
        RealmsBufferBuilder a4;
        a4.b.putPosition(a, a2, a3);
    }

    public void noColor() {
        RealmsBufferBuilder a;
        a.b.method161();
    }

    public RealmsBufferBuilder tex2(int a, int a2) {
        RealmsBufferBuilder a3;
        RealmsBufferBuilder realmsBufferBuilder = a3;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.lightmap(a, a2));
    }

    public void restoreState(WorldRenderer$State a) {
        RealmsBufferBuilder a2;
        a2.b.setVertexState(a);
    }

    public void faceTint(float a, float a2, float a3, int a4) {
        RealmsBufferBuilder a5;
        a5.b.putColorRGB_F(a, a2, a3, a4);
    }

    public int getVertexCount() {
        RealmsBufferBuilder a;
        return a.b.getDrawMode();
    }

    public RealmsBufferBuilder color(int a, int a2, int a3, int a4) {
        RealmsBufferBuilder a5;
        RealmsBufferBuilder realmsBufferBuilder = a5;
        return realmsBufferBuilder.from(realmsBufferBuilder.b.color(a, a2, a3, a4));
    }

    public void putBulkData(int[] a) {
        RealmsBufferBuilder a2;
        a2.b.addVertexData(a);
    }

    public void fixupQuadColor(float a, float a2, float a3) {
        RealmsBufferBuilder a4;
        a4.b.sortVertexData(a, a2, a3);
    }
}

