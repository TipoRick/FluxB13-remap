/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LayeredTexture
extends AbstractTexture {
    private static final Logger logger = LogManager.getLogger();
    public final List layeredTextureNames;

    /*
     * WARNING - void declaration
     */
    @Override
    public void loadTexture(IResourceManager iResourceManager) throws IOException {
        LayeredTexture a;
        a();
        BufferedImage a2 = null;
        try {
            for (String a3 : a.layeredTextureNames) {
                void a4;
                if (a3 == null) continue;
                BufferedImage a5 = TextureUtil.readBufferedImage(a4.getResource(new ResourceLocation(a3)).getInputStream());
                if (a2 == null) {
                    a2 = new BufferedImage(a5.getWidth(), a5.getHeight(), 2);
                }
                a2.getGraphics().drawImage(a5, 0, 0, null);
            }
        }
        catch (IOException a6) {
            logger.error("Couldn't load layered image", (Throwable)a6);
            return;
        }
        TextureUtil.uploadTextureImage(a.getGlTextureId(), a2);
    }

    public LayeredTexture(String ... stringArray) {
        LayeredTexture a;
        a.layeredTextureNames = Lists.newArrayList((Object[])stringArray);
    }
}

