/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.model;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.TextureOffset;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;

public abstract class ModelBase {
    public int textureWidth;
    public boolean isRiding;
    public int textureHeight;
    public boolean isChild;
    public float swingProgress;
    private Map modelTextureMap;
    public List boxList;

    public void setLivingAnimations(EntityLivingBase a, float a2, float a3, float a4) {
    }

    /*
     * WARNING - void declaration
     */
    public void setModelAttributes(ModelBase modelBase) {
        void a;
        ModelBase a2;
        ModelBase modelBase2 = a2;
        void v1 = a;
        a2.swingProgress = v1.swingProgress;
        modelBase2.isChild = v1.isChild;
        modelBase2.isRiding = modelBase.isRiding;
    }

    /*
     * WARNING - void declaration
     */
    public static void copyModelAngles(ModelRenderer modelRenderer, ModelRenderer modelRenderer2) {
        ModelRenderer a;
        void a2;
        void v0 = a2;
        ModelRenderer modelRenderer3 = a;
        void v2 = a2;
        ModelRenderer modelRenderer4 = a;
        a2.offsetY = modelRenderer4.offsetY;
        v2.offsetZ = modelRenderer4.offsetZ;
        v2.textureHeight = a.textureHeight;
        a2.rotationPointY = modelRenderer3.rotationPointY;
        v0.rotateAngleX = modelRenderer3.rotateAngleX;
        v0.rotationPointZ = modelRenderer.rotationPointZ;
    }

    public void render(Entity a, float a2, float a3, float a4, float a5, float a6, float a7) {
    }

    public void setRotationAngles(float a, float a2, float a3, float a4, float a5, float a6, Entity a7) {
    }

    public static String method2280(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 4 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 3;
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

    public TextureOffset getTextureOffset(String a) {
        ModelBase a2;
        return (TextureOffset)a2.modelTextureMap.get(a);
    }

    public ModelRenderer getRandomModelBox(Random a) {
        ModelBase a2;
        return (ModelRenderer)a2.boxList.get(a.nextInt(a2.boxList.size()));
    }

    public void setTextureOffset(String a, int a2, int a3) {
        ModelBase a4;
        a4.modelTextureMap.put(a, new TextureOffset(a2, a3));
    }

    public ModelBase() {
        ModelBase a;
        ModelBase modelBase = a;
        ModelBase modelBase2 = a;
        modelBase2.isRiding = true;
        a.boxList = Lists.newArrayList();
        modelBase2.modelTextureMap = Maps.newHashMap();
        modelBase.textureWidth = 64;
        modelBase.textureHeight = 32;
    }
}

