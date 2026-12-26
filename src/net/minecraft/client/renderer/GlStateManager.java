/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import java.nio.FloatBuffer;
import net.minecraft.client.renderer.GlStateManager$AlphaState;
import net.minecraft.client.renderer.GlStateManager$BlendState;
import net.minecraft.client.renderer.GlStateManager$BooleanState;
import net.minecraft.client.renderer.GlStateManager$ClearState;
import net.minecraft.client.renderer.GlStateManager$Color;
import net.minecraft.client.renderer.GlStateManager$ColorLogicState;
import net.minecraft.client.renderer.GlStateManager$ColorMask;
import net.minecraft.client.renderer.GlStateManager$ColorMaterialState;
import net.minecraft.client.renderer.GlStateManager$CullState;
import net.minecraft.client.renderer.GlStateManager$DepthState;
import net.minecraft.client.renderer.GlStateManager$FogState;
import net.minecraft.client.renderer.GlStateManager$PolygonOffsetState;
import net.minecraft.client.renderer.GlStateManager$StencilState;
import net.minecraft.client.renderer.GlStateManager$TexGen;
import net.minecraft.client.renderer.GlStateManager$TexGenCoord;
import net.minecraft.client.renderer.GlStateManager$TexGenState;
import net.minecraft.client.renderer.GlStateManager$TextureState;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.constructor.Constructor$1;

public class GlStateManager {
    private static GlStateManager$TextureState glStateManager$TextureState;
    private static GlStateManager$StencilState stencilState;
    private static GlStateManager$DepthState depthState;
    private static GlStateManager$PolygonOffsetState polygonOffsetState;
    private static GlStateManager$CullState cullState;
    private static GlStateManager$TexGenState texGenState;
    private static GlStateManager$BooleanState lightingState;
    private static GlStateManager$BlendState blendState;
    private static GlStateManager$Color colorState;
    private static GlStateManager$FogState fogState;
    private static int activeTextureUnit;
    private static GlStateManager$ColorMask colorMaskState;
    private static GlStateManager$AlphaState alphaState;
    private static GlStateManager$ColorLogicState[] array;
    private static GlStateManager$BooleanState normalizeState;
    private static GlStateManager$BooleanState[] lightState;
    public static boolean flag;
    private static GlStateManager$ClearState clearState;
    private static GlStateManager$BooleanState rescaleNormalState;
    private static int activeShadeModel;
    private static GlStateManager$ColorMaterialState colorMaterialState;

    public static void texGen(GlStateManager$TexGen a, int a2) {
        GlStateManager$TexGenCoord a3 = GlStateManager.texGenCoord(a);
        if (a2 != a3.field_179066_c) {
            a3.field_179066_c = a2;
            GL11.glTexGeni((int)a3.field_179065_b, (int)9472, (int)a2);
        }
    }

    public static void pushAttrib() {
        GlStateManager.polygonOffsetState.field_179044_a.setEnabled();
    }

    public static void tryBlendFuncSeparate(int a, int a2, int a3, int a4) {
        if (a != GlStateManager.blendState.srcFactor || a2 != GlStateManager.blendState.dstFactor || a3 != GlStateManager.blendState.dstFactorAlpha || a4 != GlStateManager.blendState.srcFactorAlpha) {
            GlStateManager.blendState.srcFactor = a;
            GlStateManager.blendState.dstFactor = a2;
            GlStateManager.blendState.dstFactorAlpha = a3;
            GlStateManager.blendState.srcFactorAlpha = a4;
            OpenGlHelper.glBlendFunc(a, a2, a3, a4);
        }
    }

    public static void getFloat(int a, FloatBuffer a2) {
        GL11.glGetFloat((int)a, (FloatBuffer)a2);
    }

    public static void popAttrib() {
        lightingState.setEnabled();
    }

    public static void texGen(GlStateManager$TexGen a, int a2, FloatBuffer a3) {
        GL11.glTexGen((int)GlStateManager.texGenCoord((GlStateManager$TexGen)a).field_179065_b, (int)a2, (FloatBuffer)a3);
    }

    public static void disableAlpha() {
        normalizeState.setDisabled();
    }

    public static void multMatrix(FloatBuffer a) {
        GL11.glMultMatrix((FloatBuffer)a);
    }

    public static void enableLight(int a) {
        lightState[a].setEnabled();
    }

    public static void enableAlpha() {
        rescaleNormalState.setEnabled();
    }

    public static void viewport(int a, int a2, int a3, int a4) {
        GL11.glViewport((int)a, (int)a2, (int)a3, (int)a4);
    }

    public static void clearColor(float a, float a2, float a3, float a4) {
        GL11.glRotatef((float)a, (float)a2, (float)a3, (float)a4);
    }

    public static void alphaFunc(int a, float a2) {
        if (a != GlStateManager.alphaState.func || a2 != GlStateManager.alphaState.ref) {
            GlStateManager.alphaState.func = a;
            GlStateManager.alphaState.ref = a2;
            GL11.glAlphaFunc((int)a, (float)a2);
        }
    }

    public static void ortho(double a, double a2, double a3, double a4, double a5, double a6) {
        GL11.glOrtho((double)a, (double)a2, (double)a3, (double)a4, (double)a5, (double)a6);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static GlStateManager$TexGenCoord texGenCoord(GlStateManager$TexGen a) {
        switch (Constructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[a.ordinal()]) {
            case 1: {
                return GlStateManager.texGenState.field_179063_c;
            }
            case 2: {
                return GlStateManager.texGenState.field_179062_b;
            }
            case 3: {
                return GlStateManager.texGenState.field_179061_d;
            }
            case 4: {
                return GlStateManager.texGenState.field_179064_a;
            }
        }
        return GlStateManager.texGenState.field_179063_c;
    }

    public static void disableLight(int a) {
        if (a != GlStateManager.array[GlStateManager.activeShadeModel].field_179196_b) {
            GlStateManager.array[GlStateManager.activeShadeModel].field_179196_b = a;
            GL11.glBindTexture((int)3553, (int)a);
        }
    }

    public static void enableLighting() {
        GlStateManager.glStateManager$TextureState.texture2DState.setDisabled();
    }

    public static void disableLighting() {
        GlStateManager.depthState.depthTest.setEnabled();
    }

    public static void enableColorMaterial() {
        GlStateManager.depthState.depthTest.setDisabled();
    }

    public static void colorMaterial(int a, int a2) {
        if (a != GlStateManager.colorMaterialState.field_179190_c || a2 != GlStateManager.colorMaterialState.field_179189_b) {
            GlStateManager.colorMaterialState.field_179190_c = a;
            GlStateManager.colorMaterialState.field_179189_b = a2;
            GL11.glColorMaterial((int)a, (int)a2);
        }
    }

    public void disableColorMaterial() {
        GlStateManager a;
        a();
    }

    public static void blendFunc(int a, int a2) {
        if (a != GlStateManager.blendState.srcFactor || a2 != GlStateManager.blendState.dstFactor) {
            GlStateManager.blendState.srcFactor = a;
            GlStateManager.blendState.dstFactor = a2;
            GL11.glBlendFunc((int)a, (int)a2);
        }
    }

    public static void disableDepth() {
        GL11.glBindTexture((int)3553, (int)GlStateManager.array[GlStateManager.activeShadeModel].field_179196_b);
    }

    public static void depthFunc(int a) {
        if (a != GlStateManager.glStateManager$TextureState.textureName) {
            GlStateManager.glStateManager$TextureState.textureName = a;
            GL11.glLogicOp((int)a);
        }
    }

    public static void setFog(int a) {
        GL11.glCallList((int)a);
    }

    public static void enableDepth() {
        GlStateManager.cullState.field_179054_a.setDisabled();
    }

    public static void disableBlend() {
        GlStateManager.colorState.red = -1.0f;
        GlStateManager.colorState.alpha = -1.0f;
        GlStateManager.colorState.green = -1.0f;
        GlStateManager.colorState.blue = -1.0f;
    }

    public static void enableBlend() {
        int a;
        alphaState = new GlStateManager$AlphaState(null);
        normalizeState = new GlStateManager$BooleanState(2896);
        lightState = new GlStateManager$BooleanState[8];
        colorMaterialState = new GlStateManager$ColorMaterialState(null);
        blendState = new GlStateManager$BlendState(null);
        depthState = new GlStateManager$DepthState(null);
        fogState = new GlStateManager$FogState(null);
        cullState = new GlStateManager$CullState(null);
        polygonOffsetState = new GlStateManager$PolygonOffsetState(null);
        glStateManager$TextureState = new GlStateManager$TextureState(null);
        texGenState = new GlStateManager$TexGenState(null);
        clearState = new GlStateManager$ClearState(null);
        stencilState = new GlStateManager$StencilState(null);
        lightingState = new GlStateManager$BooleanState(2977);
        activeShadeModel = 0;
        array = new GlStateManager$ColorLogicState[8];
        activeTextureUnit = 7425;
        rescaleNormalState = new GlStateManager$BooleanState(32826);
        colorMaskState = new GlStateManager$ColorMask(null);
        colorState = new GlStateManager$Color();
        flag = true;
        int n = a = 0;
        while (true) {
            if (n >= 8) break;
            int n2 = a;
            GlStateManager$BooleanState glStateManager$BooleanState = new GlStateManager$BooleanState(16384 + a);
            GlStateManager.lightState[n2] = glStateManager$BooleanState;
            n = ++a;
        }
        int n3 = a = 0;
        while (true) {
            if (n3 >= 8) break;
            GlStateManager.array[a++] = new GlStateManager$ColorLogicState(null);
            n3 = a;
        }
    }

    public static void scale(float a, float a2, float a3) {
        GL11.glScalef((float)a, (float)a2, (float)a3);
    }

    public static void enableFog() {
        GlStateManager.blendState.field_179213_a.setEnabled();
    }

    public static void disableFog() {
        GlStateManager.cullState.field_179054_a.setEnabled();
    }

    public static void setFogDensity(float a) {
        if (a != GlStateManager.fogState.field_179048_c) {
            GlStateManager.fogState.field_179048_c = a;
            GL11.glFogf((int)2914, (float)a);
        }
    }

    public static void setFogStart(float a) {
        if (a != GlStateManager.fogState.field_179046_e) {
            GlStateManager.fogState.field_179046_e = a;
            GL11.glFogf((int)2915, (float)a);
        }
    }

    public static void translate(float a, float a2, float a3) {
        GL11.glTranslatef((float)a, (float)a2, (float)a3);
    }

    public static void clearDepth(double a) {
        if (a != GlStateManager.clearState.field_179205_a) {
            GlStateManager.clearState.field_179205_a = a;
            GL11.glClearDepth((double)a);
        }
    }

    public static void cullFace(int a) {
        int n;
        GL11.glDeleteTextures((int)a);
        GlStateManager$ColorLogicState[] glStateManager$ColorLogicStateArray = array;
        int n2 = array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GlStateManager$ColorLogicState a2 = glStateManager$ColorLogicStateArray[n];
            if (a2.field_179196_b == a) {
                a2.field_179196_b = -1;
            }
            n3 = ++n;
        }
    }

    public static void colorLogicOp(int a) {
        if (a != activeTextureUnit) {
            activeTextureUnit = a;
            GL11.glShadeModel((int)a);
        }
    }

    public static void depthMask(boolean a) {
        if (a != GlStateManager.depthState.maskEnabled) {
            GlStateManager.depthState.maskEnabled = a;
            GL11.glDepthMask((boolean)a);
        }
    }

    public static void enableCull() {
        rescaleNormalState.setDisabled();
    }

    public static void disableCull() {
        GlStateManager.fogState.field_179049_a.setDisabled();
    }

    public static void enablePolygonOffset() {
        GL11.glLoadIdentity();
    }

    public static void scale(double a, double a2, double a3) {
        GL11.glTranslated((double)a, (double)a2, (double)a3);
    }

    public static void disablePolygonOffset() {
        GL11.glPopAttrib();
    }

    public static void enableColorLogic() {
        normalizeState.setEnabled();
    }

    public static void rotate(float a, float a2, float a3, float a4) {
        if (a != GlStateManager.clearState.field_179203_b.blue || a2 != GlStateManager.clearState.field_179203_b.green || a3 != GlStateManager.clearState.field_179203_b.alpha || a4 != GlStateManager.clearState.field_179203_b.red) {
            GlStateManager.clearState.field_179203_b.blue = a;
            GlStateManager.clearState.field_179203_b.green = a2;
            GlStateManager.clearState.field_179203_b.alpha = a3;
            GlStateManager.clearState.field_179203_b.red = a4;
            GL11.glClearColor((float)a, (float)a2, (float)a3, (float)a4);
        }
    }

    public static void disableColorLogic() {
        GlStateManager.colorMaterialState.field_179191_a.setEnabled();
    }

    public static void setFogEnd(float a) {
        if (a != GlStateManager.fogState.field_179045_d) {
            GlStateManager.fogState.field_179045_d = a;
            GL11.glFogf((int)2916, (float)a);
        }
    }

    public static void enableTexture2D() {
        GlStateManager.alphaState.field_179208_a.setDisabled();
    }

    public static void translate(double a, double a2, double a3) {
        GL11.glScaled((double)a, (double)a2, (double)a3);
    }

    public static void setActiveTexture(int a) {
        if (a != GlStateManager.fogState.field_179047_b) {
            GlStateManager.fogState.field_179047_b = a;
            GL11.glFogi((int)2917, (int)a);
        }
    }

    public static void disableTexture2D() {
        GlStateManager.alphaState.field_179208_a.setEnabled();
    }

    public static void enableNormalize() {
        GlStateManager.glStateManager$TextureState.texture2DState.setEnabled();
    }

    public static void color(float a, float a2, float a3, float a4) {
        if (a != GlStateManager.colorState.blue || a2 != GlStateManager.colorState.green || a3 != GlStateManager.colorState.alpha || a4 != GlStateManager.colorState.red) {
            GlStateManager.colorState.blue = a;
            GlStateManager.colorState.green = a2;
            GlStateManager.colorState.alpha = a3;
            GlStateManager.colorState.red = a4;
            GL11.glColor4f((float)a, (float)a2, (float)a3, (float)a4);
        }
    }

    public static void disableNormalize() {
        GlStateManager.array[GlStateManager.activeShadeModel].field_179197_a.setEnabled();
    }

    public static int generateTexture() {
        return GL11.glGenTextures();
    }

    public static void deleteTexture(int a) {
        if (flag) {
            GL11.glClear((int)a);
        }
    }

    public static void bindTexture(int a) {
        if (a != GlStateManager.depthState.depthFunc) {
            GlStateManager.depthState.depthFunc = a;
            GL11.glDepthFunc((int)a);
        }
    }

    public static void enableRescaleNormal() {
        GlStateManager.array[GlStateManager.activeShadeModel].field_179197_a.setDisabled();
    }

    public static void colorMask(boolean a, boolean a2, boolean a3, boolean a4) {
        if (a != GlStateManager.colorMaskState.green || a2 != GlStateManager.colorMaskState.red || a3 != GlStateManager.colorMaskState.blue || a4 != GlStateManager.colorMaskState.alpha) {
            GlStateManager.colorMaskState.green = a;
            GlStateManager.colorMaskState.red = a2;
            GlStateManager.colorMaskState.blue = a3;
            GlStateManager.colorMaskState.alpha = a4;
            GL11.glColorMask((boolean)a, (boolean)a2, (boolean)a3, (boolean)a4);
        }
    }

    public static void disableRescaleNormal() {
        GL11.glPushMatrix();
    }

    public static void loadIdentity() {
        GlStateManager.polygonOffsetState.field_179044_a.setDisabled();
    }

    public static void shadeModel(int a) {
        if (activeShadeModel != a - OpenGlHelper.GL_OPERAND2_RGB) {
            activeShadeModel = a - OpenGlHelper.GL_OPERAND2_RGB;
            OpenGlHelper.setActiveTexture(a);
        }
    }

    public static void clear(int a) {
        lightState[a].setDisabled();
    }

    public static void pushMatrix() {
        GL11.glPopMatrix();
    }

    public static void popMatrix() {
        lightingState.setDisabled();
    }

    public static void matrixMode(int a) {
        GL11.glMatrixMode((int)a);
    }

    public static void color(float a, float a2, float a3) {
        GlStateManager.color(a, a2, a3, 1.0f);
    }

    public static void resetColor() {
        GL11.glPushAttrib((int)8256);
    }

    static {
        GlStateManager.blendState.field_179213_a.setDisabled();
    }

    public static void method3219() {
        GlStateManager.colorMaterialState.field_179191_a.setDisabled();
    }

    public static void callList(int a) {
        if (a != GlStateManager.cullState.field_179053_b) {
            GlStateManager.cullState.field_179053_b = a;
            GL11.glCullFace((int)a);
        }
    }

    public static void enableTexGenCoord(GlStateManager$TexGen a) {
        GlStateManager.texGenCoord((GlStateManager$TexGen)a).field_179067_a.setEnabled();
    }

    public static void method3220() {
        GlStateManager.fogState.field_179049_a.setEnabled();
    }

    public static void disableTexGenCoord(GlStateManager$TexGen a) {
        GlStateManager.texGenCoord((GlStateManager$TexGen)a).field_179067_a.setDisabled();
    }

    public static void doPolygonOffset(float a, float a2) {
        if (a != GlStateManager.polygonOffsetState.field_179043_c || a2 != GlStateManager.polygonOffsetState.field_179041_d) {
            GlStateManager.polygonOffsetState.field_179043_c = a;
            GlStateManager.polygonOffsetState.field_179041_d = a2;
            GL11.glPolygonOffset((float)a, (float)a2);
        }
    }
}

