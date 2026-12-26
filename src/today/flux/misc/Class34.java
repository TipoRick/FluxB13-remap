/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.awt.image.BufferedImage;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.util.ResourceLocation;

public class Class34
implements IImageBuffer {
    public ImageBufferDownload imageBufferDownload;
    public final ResourceLocation resourceLocation;
    public final AbstractClientPlayer abstractClientPlayer;

    public BufferedImage method15(BufferedImage a) {
        Class34 a2;
        return AbstractClientPlayer.method1786(a2.abstractClientPlayer, a);
    }

    public Class34(AbstractClientPlayer abstractClientPlayer, ResourceLocation resourceLocation) {
        Class34 a;
        this.abstractClientPlayer = abstractClientPlayer;
        this.resourceLocation = resourceLocation;
        Class34 class34 = a;
        class34.imageBufferDownload = new ImageBufferDownload();
    }

    public void method16() {
        Class34 a;
        Class34 class34 = a;
        AbstractClientPlayer.method1788(class34.abstractClientPlayer, class34.resourceLocation);
    }
}

