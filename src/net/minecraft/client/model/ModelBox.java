/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.PositionTextureVertex;
import net.minecraft.client.model.TexturedQuad;
import net.minecraft.client.renderer.WorldRenderer;

public class ModelBox {
    public final float posX1;
    public final float posY1;
    private TexturedQuad[] quadList;
    public final float posZ1;
    public final float posX2;
    private PositionTextureVertex[] vertexPositions;
    public String boxName;
    public final float posY2;
    public final float posZ2;

    public static String method2271(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 5 << 1;
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 1);
        int n5 = 5 << 3 ^ (2 ^ 5);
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

    /*
     * WARNING - void declaration
     */
    public ModelBox(ModelRenderer modelRenderer, int n, int n2, float f, float f2, float f3, int n3, int n4, int n5, float f4, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        void a10;
        void a11;
        ModelBox a12;
        ModelBox modelBox = a12;
        ModelBox modelBox2 = a12;
        ModelBox modelBox3 = a12;
        a12.posZ2 = a11;
        modelBox3.posX1 = a10;
        modelBox3.posY2 = a9;
        modelBox2.posY1 = a11 + (float)a8;
        modelBox2.posZ1 = a10 + (float)a7;
        modelBox.posX2 = a9 + (float)a6;
        modelBox.vertexPositions = new PositionTextureVertex[8];
        a12.quadList = new TexturedQuad[6];
        void a13 = a11 + (float)a8;
        void a14 = a10 + (float)a7;
        void a15 = a9 + (float)a6;
        a11 -= a5;
        a10 -= a5;
        a9 -= a5;
        a13 += a5;
        a14 += a5;
        a15 += a5;
        if (a4 != false) {
            void v3 = a13;
            a13 = a11;
            a11 = v3;
        }
        PositionTextureVertex a16 = new PositionTextureVertex((float)a11, (float)a10, (float)a9, 0.0f, 0.0f);
        PositionTextureVertex a17 = new PositionTextureVertex((float)a13, (float)a10, (float)a9, 0.0f, 8.0f);
        PositionTextureVertex a18 = new PositionTextureVertex((float)a13, (float)a14, (float)a9, 8.0f, 8.0f);
        PositionTextureVertex a19 = new PositionTextureVertex((float)a11, (float)a14, (float)a9, 8.0f, 0.0f);
        PositionTextureVertex a20 = new PositionTextureVertex((float)a11, (float)a10, (float)a15, 0.0f, 0.0f);
        PositionTextureVertex a21 = new PositionTextureVertex((float)a13, (float)a10, (float)a15, 0.0f, 8.0f);
        PositionTextureVertex a22 = new PositionTextureVertex((float)a13, (float)a14, (float)a15, 8.0f, 8.0f);
        PositionTextureVertex a23 = new PositionTextureVertex((float)a11, (float)a14, (float)a15, 8.0f, 0.0f);
        ModelBox modelBox4 = a12;
        modelBox4.vertexPositions[0] = a16;
        modelBox4.vertexPositions[1] = a17;
        modelBox4.vertexPositions[2] = a18;
        modelBox4.vertexPositions[3] = a19;
        modelBox4.vertexPositions[4] = a20;
        modelBox4.vertexPositions[5] = a21;
        modelBox4.vertexPositions[6] = a22;
        modelBox4.vertexPositions[7] = a23;
        PositionTextureVertex[] positionTextureVertexArray = new PositionTextureVertex[4];
        positionTextureVertexArray[0] = a21;
        positionTextureVertexArray[1] = a17;
        positionTextureVertexArray[2] = a18;
        positionTextureVertexArray[3] = a22;
        void v6 = a3;
        modelBox4.quadList[0] = new TexturedQuad(positionTextureVertexArray, (int)(a2 + a6 + a8), (int)(a + a6), (int)(a2 + a6 + a8 + a6), (int)(a + a6 + a7), v6.rotateAngleY, v6.rotationPointX);
        PositionTextureVertex[] positionTextureVertexArray2 = new PositionTextureVertex[4];
        positionTextureVertexArray2[0] = a16;
        positionTextureVertexArray2[1] = a20;
        positionTextureVertexArray2[2] = a23;
        positionTextureVertexArray2[3] = a19;
        void v8 = a2;
        void v9 = a3;
        a12.quadList[1] = new TexturedQuad(positionTextureVertexArray2, (int)v8, (int)(a + a6), (int)(v8 + a6), (int)(a + a6 + a7), v9.rotateAngleY, v9.rotationPointX);
        PositionTextureVertex[] positionTextureVertexArray3 = new PositionTextureVertex[4];
        positionTextureVertexArray3[0] = a21;
        positionTextureVertexArray3[1] = a20;
        positionTextureVertexArray3[2] = a16;
        positionTextureVertexArray3[3] = a17;
        void v11 = a;
        void v12 = a3;
        a12.quadList[2] = new TexturedQuad(positionTextureVertexArray3, (int)(a2 + a6), (int)v11, (int)(a2 + a6 + a8), (int)(v11 + a6), v12.rotateAngleY, v12.rotationPointX);
        PositionTextureVertex[] positionTextureVertexArray4 = new PositionTextureVertex[4];
        positionTextureVertexArray4[0] = a18;
        positionTextureVertexArray4[1] = a19;
        positionTextureVertexArray4[2] = a23;
        positionTextureVertexArray4[3] = a22;
        void v14 = a3;
        a12.quadList[3] = new TexturedQuad(positionTextureVertexArray4, (int)(a2 + a6 + a8), (int)(a + a6), (int)(a2 + a6 + a8 + a8), (int)a, v14.rotateAngleY, v14.rotationPointX);
        PositionTextureVertex[] positionTextureVertexArray5 = new PositionTextureVertex[4];
        positionTextureVertexArray5[0] = a17;
        positionTextureVertexArray5[1] = a16;
        positionTextureVertexArray5[2] = a19;
        positionTextureVertexArray5[3] = a18;
        void v16 = a3;
        a12.quadList[4] = new TexturedQuad(positionTextureVertexArray5, (int)(a2 + a6), (int)(a + a6), (int)(a2 + a6 + a8), (int)(a + a6 + a7), v16.rotateAngleY, v16.rotationPointX);
        PositionTextureVertex[] positionTextureVertexArray6 = new PositionTextureVertex[4];
        positionTextureVertexArray6[0] = a20;
        positionTextureVertexArray6[1] = a21;
        positionTextureVertexArray6[2] = a22;
        positionTextureVertexArray6[3] = a23;
        void v18 = a3;
        a12.quadList[5] = new TexturedQuad(positionTextureVertexArray6, (int)(a2 + a6 + a8 + a6), (int)(a + a6), (int)(a2 + a6 + a8 + a6 + a8), (int)(a + a6 + a7), v18.rotateAngleY, v18.rotationPointX);
        if (a4 != false) {
            int a24;
            int n6 = a24 = 0;
            while (n6 < a12.quadList.length) {
                a12.quadList[a24++].flipFace();
                n6 = a24;
            }
        }
    }

    public ModelBox(ModelRenderer a, int a2, int a3, float a4, float a5, float a6, int a7, int a8, int a9, float a10) {
        a11(a, a2, a3, a4, a5, a6, a7, a8, a9, a10, a.isHidden);
        ModelBox a11;
    }

    public ModelBox setBoxName(String a) {
        ModelBox a2;
        a2.boxName = a;
        return a2;
    }

    public void render(WorldRenderer a, float a2) {
        ModelBox a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.quadList.length) {
            TexturedQuad texturedQuad = a3.quadList[a4];
            texturedQuad.draw(a, a2);
            n = ++a4;
        }
    }
}

