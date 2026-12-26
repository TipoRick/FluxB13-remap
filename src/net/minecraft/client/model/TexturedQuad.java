/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.Vec3;

public class TexturedQuad {
    public PositionTextureVertex[] vertexPositions;
    public int nVertices;
    private boolean invertNormal;

    /*
     * WARNING - void declaration
     */
    public TexturedQuad(PositionTextureVertex[] positionTextureVertexArray) {
        void a;
        TexturedQuad a2;
        TexturedQuad texturedQuad = a2;
        texturedQuad.vertexPositions = a;
        texturedQuad.nVertices = positionTextureVertexArray.length;
    }

    /*
     * WARNING - void declaration
     */
    public void draw(WorldRenderer worldRenderer, float f) {
        int a;
        void a2;
        TexturedQuad a3;
        TexturedQuad texturedQuad = this;
        TexturedQuad texturedQuad2 = a3;
        Vec3 a4 = texturedQuad.vertexPositions[1].vector3D.add(texturedQuad2.vertexPositions[0].vector3D);
        Vec3 vec3 = texturedQuad.vertexPositions[1].vector3D.add(a3.vertexPositions[2].vector3D).subtract(a4).normalize();
        float a5 = (float)vec3.zCoord;
        float a6 = (float)vec3.yCoord;
        float a7 = (float)vec3.xCoord;
        if (texturedQuad2.invertNormal) {
            a5 = -a5;
            a6 = -a6;
            a7 = -a7;
        }
        a2.begin(7, DefaultVertexFormats.POSITION_COLOR);
        int n = a = 0;
        while (true) {
            void a8;
            if (n >= 4) break;
            PositionTextureVertex a9 = a3.vertexPositions[a];
            a2.pos(a9.vector3D.zCoord * (double)a8, a9.vector3D.yCoord * (double)a8, a9.vector3D.xCoord * (double)a8).tex(a9.texturePositionX, a9.texturePositionY).normal(a5, a6, a7).noColor();
            n = ++a;
        }
        Tessellator.getInstance().<clinit>();
    }

    public void flipFace() {
        int a;
        TexturedQuad a2;
        PositionTextureVertex[] a3 = new PositionTextureVertex[a2.vertexPositions.length];
        int n = a = 0;
        while (n < a2.vertexPositions.length) {
            int n2 = a;
            TexturedQuad texturedQuad = a2;
            PositionTextureVertex positionTextureVertex = texturedQuad.vertexPositions[texturedQuad.vertexPositions.length - a - 1];
            a3[n2] = positionTextureVertex;
            n = ++a;
        }
        a2.vertexPositions = a3;
    }

    public static String method1930(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 ^ 5;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = (3 ^ 5) << 3 ^ 3;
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

    /*
     * WARNING - void declaration
     */
    public TexturedQuad(PositionTextureVertex[] positionTextureVertexArray, int n, int n2, int n3, int n4, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        TexturedQuad a7;
        void a8;
        void v0 = a8;
        a7((PositionTextureVertex[])v0);
        float a9 = 0.0f / a6;
        float a10 = 0.0f / a5;
        void v1 = a8;
        v1[0] = v1[0].setTexturePosition((float)a4 / a6 - a9, (float)a3 / a5 + a10);
        void v2 = a8;
        v2[1] = v2[1].setTexturePosition((float)a2 / a6 + a9, (float)a3 / a5 + a10);
        void v3 = a8;
        v3[2] = v3[2].setTexturePosition((float)a2 / a6 + a9, (float)a / a5 - a10);
        v0[3] = a8[3].setTexturePosition((float)a4 / a6 - a9, (float)a / a5 - a10);
    }
}

