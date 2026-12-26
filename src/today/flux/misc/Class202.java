/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.awt.Dimension;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1199;
import today.flux.utility.SystemInfo;

public class Class202 {
    public static final int intValue = 3;
    private ResourceLocation resourceLocation;
    public static final int intValue2 = 4;
    public static final int intValue3 = 0;
    private boolean flag;
    public static final int intValue4 = 6;
    private Class1199[] array;
    private Dimension dimension;
    public static final int intValue5 = 5;
    private DynamicTexture dynamicTexture;
    public static final int intValue6 = 1;
    public static final int intValue7 = 2;
    private ResourceLocation resourceLocation2;
    private BufferedImage bufferedImage;

    public DynamicTexture getDynamicTexture() {
        Class202 a;
        return a.dynamicTexture;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static ModelRenderer method2108(ModelBiped a, int a2) {
        switch (a2) {
            case 0: {
                return a.bipedHead;
            }
            case 1: {
                return a.bipedHeadwear;
            }
            case 2: {
                return a.bipedLeftArm;
            }
            case 3: {
                return a.bipedLeftLeg;
            }
            case 4: {
                return a.bipedRightArm;
            }
            case 5: {
                return a.bipedRightLeg;
            }
        }
        return null;
    }

    public void method2109(ModelBiped a, AbstractClientPlayer a2, float a3, float a4) {
        int a5;
        Class202 a6;
        TextureManager a7 = SystemInfo.method2498();
        if (a6.flag) {
            a7.deleteTexture(a2.getLocationCape());
        } else if (a6.resourceLocation != null) {
            if (a6.dynamicTexture == null && a6.bufferedImage != null) {
                Class202 class202 = a6;
                a6.dynamicTexture = new DynamicTexture(a6.bufferedImage);
                Class202 class2022 = a6;
                Minecraft.getMinecraft().getTextureManager().loadTexture(class2022.resourceLocation, class2022.dynamicTexture);
            }
            a7.deleteTexture(a6.resourceLocation);
        } else {
            a7.deleteTexture(a6.resourceLocation2);
        }
        int n = a5 = 0;
        while (n < a6.array.length) {
            Class1199 a8 = a6.array[a5];
            GlStateManager.disableRescaleNormal();
            if (a2.isSilent()) {
                GlStateManager.translate(0.0f, 0.2f, 0.0f);
            }
            a8.method2346(a, a3);
            GlStateManager.pushMatrix();
            n = ++a5;
        }
    }

    public boolean isFlag() {
        Class202 a;
        return a.flag;
    }

    public void setResourceLocation(ResourceLocation a) {
        a.resourceLocation = a;
    }

    /*
     * WARNING - void declaration
     */
    public Class202(Dimension dimension, boolean bl, Class1199[] class1199Array) {
        void a;
        void a2;
        void a3;
        Class202 a4;
        Class202 class202 = a4;
        a4.dimension = null;
        class202.flag = false;
        class202.array = new Class1199[0];
        Class202 class2022 = a4;
        Class202 class2023 = a4;
        Class202 class2024 = a4;
        class2024.resourceLocation = null;
        class2024.bufferedImage = null;
        class2023.dynamicTexture = null;
        Class202 class2025 = a4;
        class2023.resourceLocation2 = new ResourceLocation("textures/blocks/wool_colored_red.png");
        class2023.dimension = a3;
        class2022.flag = a2;
        class2022.array = a;
    }

    public BufferedImage getBufferedImage() {
        Class202 a;
        return a.bufferedImage;
    }

    public ResourceLocation getResourceLocation() {
        Class202 a;
        return a.resourceLocation;
    }

    public void setBufferedImage(BufferedImage a) {
        a.bufferedImage = a;
    }

    public static String method2115(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4;
        int cfr_ignored_0 = 5 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 5 << 3;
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
}

