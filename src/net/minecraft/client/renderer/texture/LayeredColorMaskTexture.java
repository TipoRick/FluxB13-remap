/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.List;
import net.minecraft.block.material.MapColor;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LayeredColorMaskTexture
extends AbstractTexture {
    private final List field_174949_h;
    private static final Logger LOG = LogManager.getLogger();
    private final List field_174950_i;
    private final ResourceLocation textureLocation;

    /*
     * WARNING - void declaration
     */
    public LayeredColorMaskTexture(ResourceLocation resourceLocation, List list, List list2) {
        void a;
        void a2;
        LayeredColorMaskTexture a3;
        LayeredColorMaskTexture layeredColorMaskTexture = a3;
        a3.textureLocation = a2;
        layeredColorMaskTexture.field_174949_h = a;
        layeredColorMaskTexture.field_174950_i = list2;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void loadTexture(IResourceManager a) throws IOException {
        LayeredColorMaskTexture a2;
        a2();
        try {
            BufferedImage a3 = TextureUtil.readBufferedImage(a.getResource(a2.textureLocation).getInputStream());
            int a4 = a3.getType();
            if (a4 == 0) {
                a4 = 6;
            }
            BufferedImage a5 = new BufferedImage(a3.getWidth(), a3.getHeight(), a4);
            a5.getGraphics().drawImage(a3, 0, 0, null);
            boolean bl = false;
            while (true) {
                void a6;
                block10: {
                    int n;
                    int a7;
                    BufferedImage a8;
                    MapColor a9;
                    block11: {
                        block9: {
                            if (a6 >= 17 || a6 >= a2.field_174949_h.size() || a6 >= a2.field_174950_i.size()) break block9;
                            String a10 = (String)a2.field_174949_h.get((int)a6);
                            a9 = ((EnumDyeColor)a2.field_174950_i.get((int)a6)).getMapColor();
                            if (a10 == null) break block10;
                            a8 = TextureUtil.readBufferedImage(a.getResource(new ResourceLocation(a10)).getInputStream());
                            if (a8.getWidth() != a5.getWidth() || a8.getHeight() != a5.getHeight()) break block10;
                            if (a8.getType() != 6) break block10;
                            n = a7 = 0;
                            break block11;
                        }
                        TextureUtil.uploadTextureImage(a2.getGlTextureId(), a5);
                        return;
                    }
                    while (n < a8.getHeight()) {
                        int a11;
                        int n2 = a11 = 0;
                        while (n2 < a8.getWidth()) {
                            int a12 = a8.getRGB(a11, a7);
                            if ((a12 & 0xFF000000) != 0) {
                                void a13;
                                int n3 = (a12 & 0xFF0000) << 8 & 0xFF000000;
                                int a14 = MathHelper.normalizeAngle(a3.getRGB(a11, a7), a9.colorValue) & 0xFFFFFF;
                                a8.setRGB(a11, a7, a13 | a14);
                            }
                            n2 = ++a11;
                        }
                        n = ++a7;
                    }
                    a5.getGraphics().drawImage(a8, 0, 0, null);
                }
                ++a6;
            }
        }
        catch (IOException a15) {
            LOG.error("Couldn't load layered image", (Throwable)a15);
            return;
        }
    }
}

