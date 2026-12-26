/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.model;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBox;
import net.minecraft.client.model.TextureOffset;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class88;

public class ModelRenderer {
    public float textureWidth;
    private int textureOffsetX;
    public float textureHeight;
    public float rotationPointX;
    public boolean compiled;
    public final String boxName;
    public float rotationPointY;
    private boolean mirror;
    public List cubeList;
    private int textureOffsetY;
    public float rotationPointZ;
    public boolean showModel;
    public float rotateAngleX;
    public List childModels;
    public float rotateAngleY;
    public float rotateAngleZ;
    private ModelBase baseModel;
    private int displayList;
    public List list;
    public float offsetX;
    public boolean isHidden;
    public boolean flag;
    public float offsetY;
    public float offsetZ;

    public ModelRenderer(ModelBase a) {
        a2(a, null);
        ModelRenderer a2;
    }

    public void render(float a) {
        block10: {
            ModelRenderer modelRenderer;
            ModelRenderer a2;
            block14: {
                block13: {
                    block11: {
                        block12: {
                            if (a2.flag || !a2.compiled) break block10;
                            if (!a2.mirror) {
                                a2.postRender(a);
                            }
                            ModelRenderer modelRenderer2 = a2;
                            GlStateManager.translate(modelRenderer2.textureWidth, modelRenderer2.offsetX, a2.rotateAngleZ);
                            if (modelRenderer2.offsetY != 0.0f || a2.offsetZ != 0.0f || a2.textureHeight != 0.0f) break block11;
                            if (a2.rotationPointY != 0.0f || a2.rotateAngleX != 0.0f || a2.rotationPointZ != 0.0f) break block12;
                            ModelRenderer modelRenderer3 = a2;
                            GlStateManager.setFog(modelRenderer3.displayList);
                            if (modelRenderer3.childModels != null) {
                                int a3;
                                int n = a3 = 0;
                                while (n < a2.childModels.size()) {
                                    Object e = a2.childModels.get(a3);
                                    ((ModelRenderer)e).render(a);
                                    n = ++a3;
                                }
                            }
                            break block13;
                        }
                        ModelRenderer modelRenderer4 = a2;
                        ModelRenderer modelRenderer5 = a2;
                        GlStateManager.translate(modelRenderer4.rotationPointY * a, a2.rotateAngleX * a, modelRenderer5.rotationPointZ * a);
                        GlStateManager.setFog(modelRenderer5.displayList);
                        if (modelRenderer4.childModels != null) {
                            int a4;
                            int n = a4 = 0;
                            while (n < a2.childModels.size()) {
                                Object e = a2.childModels.get(a4);
                                ((ModelRenderer)e).render(a);
                                n = ++a4;
                            }
                        }
                        ModelRenderer modelRenderer6 = a2;
                        modelRenderer = modelRenderer6;
                        GlStateManager.translate(-modelRenderer6.rotationPointY * a, -a2.rotateAngleX * a, -a2.rotationPointZ * a);
                        break block14;
                    }
                    GlStateManager.disableRescaleNormal();
                    ModelRenderer modelRenderer7 = a2;
                    GlStateManager.translate(a2.rotationPointY * a, a2.rotateAngleX * a, modelRenderer7.rotationPointZ * a);
                    if (modelRenderer7.textureHeight != 0.0f) {
                        GlStateManager.clearColor(a2.textureHeight * 57.295776f, 0.0f, 0.0f, 1.0f);
                    }
                    if (a2.offsetZ != 0.0f) {
                        GlStateManager.clearColor(a2.offsetZ * 57.295776f, 0.0f, 1.0f, 0.0f);
                    }
                    if (a2.offsetY != 0.0f) {
                        GlStateManager.clearColor(a2.offsetY * 57.295776f, 1.0f, 0.0f, 0.0f);
                    }
                    ModelRenderer modelRenderer8 = a2;
                    GlStateManager.setFog(modelRenderer8.displayList);
                    if (modelRenderer8.childModels != null) {
                        int a5;
                        int n = a5 = 0;
                        while (n < a2.childModels.size()) {
                            Object e = a2.childModels.get(a5);
                            ((ModelRenderer)e).render(a);
                            n = ++a5;
                        }
                    }
                    GlStateManager.pushMatrix();
                }
                modelRenderer = a2;
            }
            GlStateManager.translate(-modelRenderer.textureWidth, -a2.offsetX, -a2.rotateAngleZ);
        }
    }

    public ModelRenderer(ModelBase a, String a2) {
        ModelRenderer a3;
        ModelRenderer modelRenderer = a3;
        ModelRenderer modelRenderer2 = a3;
        ModelRenderer modelRenderer3 = a3;
        modelRenderer3.cubeList = new ArrayList();
        modelRenderer2.showModel = false;
        modelRenderer2.rotateAngleY = 64.0f;
        modelRenderer.rotationPointX = 32.0f;
        modelRenderer.compiled = true;
        modelRenderer.list = Lists.newArrayList();
        a3.baseModel = a;
        a3.baseModel.boxList.add(a3);
        a3.boxName = a2;
        a3.setTextureOffset(a.textureWidth, a.textureHeight);
    }

    public void renderWithRotation(float a) {
        ModelRenderer a2;
        if (!a2.flag && a2.compiled) {
            if (!a2.mirror) {
                a2.postRender(a);
            }
            GlStateManager.disableRescaleNormal();
            ModelRenderer modelRenderer = a2;
            GlStateManager.translate(a2.rotationPointY * a, a2.rotateAngleX * a, modelRenderer.rotationPointZ * a);
            if (modelRenderer.offsetZ != 0.0f) {
                GlStateManager.clearColor(a2.offsetZ * 57.295776f, 0.0f, 1.0f, 0.0f);
            }
            if (a2.offsetY != 0.0f) {
                GlStateManager.clearColor(a2.offsetY * 57.295776f, 1.0f, 0.0f, 0.0f);
            }
            if (a2.textureHeight != 0.0f) {
                GlStateManager.clearColor(a2.textureHeight * 57.295776f, 0.0f, 0.0f, 1.0f);
            }
            GlStateManager.setFog(a2.displayList);
            GlStateManager.pushMatrix();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void setRotationPoint(float f, float f2, float f3) {
        void a;
        void a2;
        ModelRenderer a3;
        ModelRenderer modelRenderer = a3;
        a3.rotationPointY = a2;
        modelRenderer.rotateAngleX = a;
        modelRenderer.rotationPointZ = f3;
    }

    public static String method1828(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3 ^ 3;
        int cfr_ignored_0 = 4 << 3 ^ (3 ^ 5);
        int n5 = 5 << 3 ^ 1;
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

    public ModelRenderer addBox(String a, float a2, float a3, float a4, int a5, int a6, int a7) {
        ModelRenderer a8;
        a = new StringBuilder().insert(0, a8.boxName).append(".").append(a).toString();
        ModelRenderer modelRenderer = a8;
        TextureOffset textureOffset = modelRenderer.baseModel.getTextureOffset(a);
        ModelRenderer modelRenderer2 = a8;
        modelRenderer.setTextureSize(textureOffset.textureOffsetY, textureOffset.textureOffsetX);
        ModelRenderer modelRenderer3 = a8;
        modelRenderer2.list.add(new ModelBox(modelRenderer3, a8.textureOffsetY, modelRenderer3.textureOffsetX, a2, a3, a4, a5, a6, a7, 0.0f).setBoxName(a));
        return modelRenderer2;
    }

    private void postRender(float a) {
        int a2;
        ModelRenderer a3;
        a3.displayList = GLAllocation.generateDisplayLists(1);
        GL11.glNewList((int)a3.displayList, (int)4864);
        WorldRenderer a4 = Tessellator.getInstance().getWorldRenderer();
        int n = a2 = 0;
        while (n < a3.list.size()) {
            ModelBox modelBox = (ModelBox)a3.list.get(a2);
            modelBox.render(a4, a);
            n = ++a2;
        }
        int n2 = a2 = 0;
        while (n2 < a3.cubeList.size()) {
            Class88 class88 = (Class88)a3.cubeList.get(a2);
            class88.method2064(Tessellator.getInstance(), a);
            n2 = ++a2;
        }
        GL11.glEndList();
        a3.mirror = true;
    }

    /*
     * WARNING - void declaration
     */
    public ModelRenderer(ModelBase modelBase, int n, int n2) {
        void a;
        void a2;
        ModelRenderer a3;
        ModelRenderer modelRenderer = a3;
        modelRenderer((ModelBase)a2);
        modelRenderer.setTextureSize(n, (int)a);
    }

    public ModelRenderer addBox(float a, float a2, float a3, int a4, int a5, int a6) {
        ModelRenderer a7;
        ModelRenderer modelRenderer = a7;
        ModelRenderer modelRenderer2 = a7;
        modelRenderer.list.add(new ModelBox(modelRenderer2, a7.textureOffsetY, modelRenderer2.textureOffsetX, a, a2, a3, a4, a5, a6, 0.0f));
        return modelRenderer;
    }

    /*
     * WARNING - void declaration
     */
    public ModelRenderer setTextureOffset(int n, int n2) {
        ModelRenderer a;
        void a2;
        a.rotateAngleY = (float)a2;
        a.rotationPointX = n2;
        return a;
    }

    public ModelRenderer addBox(float a, float a2, float a3, int a4, int a5, int a6, boolean a7) {
        ModelRenderer a8;
        ModelRenderer modelRenderer = a8;
        ModelRenderer modelRenderer2 = a8;
        modelRenderer.list.add(new ModelBox(modelRenderer2, a8.textureOffsetY, modelRenderer2.textureOffsetX, a, a2, a3, a4, a5, a6, 0.0f, a7));
        return modelRenderer;
    }

    public void compileDisplayList(float a) {
        ModelRenderer a2;
        if (!a2.flag && a2.compiled) {
            if (!a2.mirror) {
                a2.postRender(a);
            }
            if (a2.offsetY == 0.0f && a2.offsetZ == 0.0f && a2.textureHeight == 0.0f) {
                if (a2.rotationPointY != 0.0f || a2.rotateAngleX != 0.0f || a2.rotationPointZ != 0.0f) {
                    GlStateManager.translate(a2.rotationPointY * a, a2.rotateAngleX * a, a2.rotationPointZ * a);
                    return;
                }
            } else {
                ModelRenderer modelRenderer = a2;
                GlStateManager.translate(modelRenderer.rotationPointY * a, a2.rotateAngleX * a, a2.rotationPointZ * a);
                if (modelRenderer.textureHeight != 0.0f) {
                    GlStateManager.clearColor(a2.textureHeight * 57.295776f, 0.0f, 0.0f, 1.0f);
                }
                if (a2.offsetZ != 0.0f) {
                    GlStateManager.clearColor(a2.offsetZ * 57.295776f, 0.0f, 1.0f, 0.0f);
                }
                if (a2.offsetY != 0.0f) {
                    GlStateManager.clearColor(a2.offsetY * 57.295776f, 1.0f, 0.0f, 0.0f);
                }
            }
        }
    }

    public void addChild(ModelRenderer a) {
        ModelRenderer a2;
        if (a2.childModels == null) {
            a2.childModels = Lists.newArrayList();
        }
        a2.childModels.add(a);
    }

    public void addBox(float a, float a2, float a3, int a4, int a5, int a6, float a7) {
        ModelRenderer a8;
        ModelRenderer modelRenderer = a8;
        a8.cubeList.add(new Class88(modelRenderer, a8.textureOffsetY, modelRenderer.textureOffsetX, a, a2, a3, a4, a5, a6, a7));
    }

    /*
     * WARNING - void declaration
     */
    public ModelRenderer setTextureSize(int n, int n2) {
        ModelRenderer a;
        void a2;
        a.textureOffsetY = a2;
        a.textureOffsetX = n2;
        return a;
    }

    public void method1829(float a, float a2, float a3, int a4, int a5, int a6, float a7) {
        ModelRenderer a8;
        ModelRenderer modelRenderer = a8;
        a8.list.add(new ModelBox(modelRenderer, a8.textureOffsetY, modelRenderer.textureOffsetX, a, a2, a3, a4, a5, a6, a7));
    }
}

