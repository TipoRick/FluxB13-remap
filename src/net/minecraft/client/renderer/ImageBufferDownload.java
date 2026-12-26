/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.DataBufferInt;
import net.minecraft.client.renderer.IImageBuffer;

public class ImageBufferDownload
implements IImageBuffer {
    private int[] imageData;
    private int imageWidth;
    private int imageHeight;

    public ImageBufferDownload() {
        ImageBufferDownload a;
    }

    @Override
    public void skinAvailable() {
    }

    private boolean hasTransparency(int a, int a2, int a3, int a4) {
        int a5;
        int n = a5 = a;
        while (n < a3) {
            int n2 = a2;
            while (n2 < a4) {
                int a6;
                ImageBufferDownload a7;
                if ((a7.imageData[a5 + a6 * a7.imageHeight] >> 24 & 0xFF) < 128) {
                    return true;
                }
                n2 = ++a6;
            }
            n = ++a5;
        }
        return false;
    }

    private void setAreaTransparent(int a, int a2, int a3, int a4) {
        ImageBufferDownload a5;
        if (!a5.hasTransparency(a, a2, a3, a4)) {
            int a6;
            int n = a6 = a;
            while (n < a3) {
                int n2 = a2;
                while (n2 < a4) {
                    int a7;
                    int n3 = a6 + a7 * a5.imageHeight;
                    a5.imageData[n3] = a5.imageData[n3] & 0xFFFFFF;
                    n2 = ++a7;
                }
                n = ++a6;
            }
        }
    }

    private void setAreaOpaque(int a, int a2, int a3, int a4) {
        int a5;
        int n = a5 = a;
        while (n < a3) {
            int n2 = a2;
            while (n2 < a4) {
                ImageBufferDownload a6;
                int a7;
                int n3 = a5 + a7 * a6.imageHeight;
                a6.imageData[n3] = a6.imageData[n3] | 0xFF000000;
                n2 = ++a7;
            }
            n = ++a5;
        }
    }

    @Override
    public BufferedImage parseUserSkin(BufferedImage a) {
        ImageBufferDownload a2;
        if (a == null) {
            return null;
        }
        ImageBufferDownload imageBufferDownload = a2;
        BufferedImage bufferedImage = a;
        ImageBufferDownload imageBufferDownload2 = a2;
        imageBufferDownload2.imageHeight = 64;
        imageBufferDownload2.imageWidth = 64;
        int a3 = bufferedImage.getWidth();
        int a4 = bufferedImage.getHeight();
        int a5 = 1;
        while (imageBufferDownload.imageHeight < a3 || a2.imageWidth < a4) {
            imageBufferDownload = a2;
            ImageBufferDownload imageBufferDownload3 = a2;
            imageBufferDownload3.imageHeight *= 2;
            imageBufferDownload3.imageWidth *= 2;
            a5 *= 2;
        }
        ImageBufferDownload imageBufferDownload4 = a2;
        BufferedImage a6 = new BufferedImage(imageBufferDownload4.imageHeight, imageBufferDownload4.imageWidth, 2);
        Graphics a7 = a6.getGraphics();
        a7.drawImage(a, 0, 0, null);
        if (a.getHeight() == 32 * a5) {
            a7.drawImage(a6, 24 * a5, 48 * a5, 20 * a5, 52 * a5, 4 * a5, 16 * a5, 8 * a5, 20 * a5, null);
            a7.drawImage(a6, 28 * a5, 48 * a5, 24 * a5, 52 * a5, 8 * a5, 16 * a5, 12 * a5, 20 * a5, null);
            a7.drawImage(a6, 20 * a5, 52 * a5, 16 * a5, 64 * a5, 8 * a5, 20 * a5, 12 * a5, 32 * a5, null);
            a7.drawImage(a6, 24 * a5, 52 * a5, 20 * a5, 64 * a5, 4 * a5, 20 * a5, 8 * a5, 32 * a5, null);
            a7.drawImage(a6, 28 * a5, 52 * a5, 24 * a5, 64 * a5, 0 * a5, 20 * a5, 4 * a5, 32 * a5, null);
            a7.drawImage(a6, 32 * a5, 52 * a5, 28 * a5, 64 * a5, 12 * a5, 20 * a5, 16 * a5, 32 * a5, null);
            a7.drawImage(a6, 40 * a5, 48 * a5, 36 * a5, 52 * a5, 44 * a5, 16 * a5, 48 * a5, 20 * a5, null);
            a7.drawImage(a6, 44 * a5, 48 * a5, 40 * a5, 52 * a5, 48 * a5, 16 * a5, 52 * a5, 20 * a5, null);
            a7.drawImage(a6, 36 * a5, 52 * a5, 32 * a5, 64 * a5, 48 * a5, 20 * a5, 52 * a5, 32 * a5, null);
            a7.drawImage(a6, 40 * a5, 52 * a5, 36 * a5, 64 * a5, 44 * a5, 20 * a5, 48 * a5, 32 * a5, null);
            a7.drawImage(a6, 44 * a5, 52 * a5, 40 * a5, 64 * a5, 40 * a5, 20 * a5, 44 * a5, 32 * a5, null);
            a7.drawImage(a6, 48 * a5, 52 * a5, 44 * a5, 64 * a5, 52 * a5, 20 * a5, 56 * a5, 32 * a5, null);
        }
        a7.dispose();
        a2.imageData = ((DataBufferInt)a6.getRaster().getDataBuffer()).getData();
        ImageBufferDownload imageBufferDownload5 = a2;
        ImageBufferDownload imageBufferDownload6 = a2;
        ImageBufferDownload imageBufferDownload7 = a2;
        ImageBufferDownload imageBufferDownload8 = a2;
        a2.setAreaOpaque(0, 0, 32 * a5, 16 * a5);
        imageBufferDownload8.setAreaTransparent(32 * a5, 0, 64 * a5, 32 * a5);
        imageBufferDownload8.setAreaOpaque(0, 16 * a5, 64 * a5, 32 * a5);
        imageBufferDownload7.setAreaTransparent(0, 32 * a5, 16 * a5, 48 * a5);
        imageBufferDownload7.setAreaTransparent(16 * a5, 32 * a5, 40 * a5, 48 * a5);
        imageBufferDownload6.setAreaTransparent(40 * a5, 32 * a5, 56 * a5, 48 * a5);
        imageBufferDownload6.setAreaTransparent(0, 48 * a5, 16 * a5, 64 * a5);
        imageBufferDownload5.setAreaOpaque(16 * a5, 48 * a5, 48 * a5, 64 * a5);
        imageBufferDownload5.setAreaTransparent(48 * a5, 48 * a5, 64 * a5, 64 * a5);
        return a6;
    }
}

