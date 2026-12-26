/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.IOException;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;

public class DynamicTexture
extends AbstractTexture {
    private final int width;
    private final int[] dynamicTextureData;
    private final int height;

    public void updateDynamicTexture() {
        DynamicTexture a;
        DynamicTexture dynamicTexture = a;
        TextureUtil.uploadTexture(a.getGlTextureId(), dynamicTexture.dynamicTextureData, dynamicTexture.height, a.width);
    }

    public int[] getTextureData() {
        DynamicTexture a;
        return a.dynamicTextureData;
    }

    @Override
    public void loadTexture(IResourceManager a) throws IOException {
    }

    /*
     * WARNING - void declaration
     */
    public DynamicTexture(int n, int n2) {
        void a;
        void a2;
        DynamicTexture a3;
        a3.height = a2;
        a3.width = a;
        a3.dynamicTextureData = new int[n * a];
        TextureUtil.allocateTexture(a3.getGlTextureId(), (int)a2, (int)a);
    }

    /*
     * WARNING - void declaration
     */
    public DynamicTexture(BufferedImage bufferedImage) {
        DynamicTexture a;
        void a2;
        void v0 = a2;
        a(v0.getWidth(), a2.getHeight());
        v0.getRGB(0, 0, a2.getWidth(), a2.getHeight(), a.dynamicTextureData, 0, a2.getWidth());
        a.updateDynamicTexture();
    }
}

