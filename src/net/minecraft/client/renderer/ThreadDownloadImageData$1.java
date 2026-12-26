/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.FileUtils
 */
package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureUtil;
import org.apache.commons.io.FileUtils;

public class ThreadDownloadImageData$1
extends Thread {
    public final ThreadDownloadImageData field_110932_a;

    @Override
    public void run() {
        ThreadDownloadImageData$1 a;
        block11: {
            HttpURLConnection a2;
            block9: {
                block10: {
                    a2 = null;
                    Object[] objectArray = new Object[2];
                    objectArray[0] = ThreadDownloadImageData.access$000(a.field_110932_a);
                    objectArray[1] = ThreadDownloadImageData.access$100(a.field_110932_a);
                    ThreadDownloadImageData.access$200().debug("Downloading http texture from {} to {}", objectArray);
                    HttpURLConnection httpURLConnection = a2 = (HttpURLConnection)new URL(ThreadDownloadImageData.access$000(a.field_110932_a)).openConnection(Minecraft.getMinecraft().getProxy());
                    httpURLConnection.setDoInput(true);
                    a2.setDoOutput(false);
                    httpURLConnection.connect();
                    if (a2.getResponseCode() / 100 == 2) break block9;
                    if (a2 == null) break block10;
                    a2.disconnect();
                }
                a.field_110932_a.boolean = ThreadDownloadImageData.getBufferedImage(a.field_110932_a) != null;
                return;
            }
            try {
                BufferedImage a3;
                ThreadDownloadImageData$1 threadDownloadImageData$1;
                HttpURLConnection httpURLConnection = a2;
                if (ThreadDownloadImageData.access$100(a.field_110932_a) != null) {
                    FileUtils.copyInputStreamToFile((InputStream)httpURLConnection.getInputStream(), (File)ThreadDownloadImageData.access$100(a.field_110932_a));
                    ThreadDownloadImageData$1 threadDownloadImageData$12 = a;
                    threadDownloadImageData$1 = threadDownloadImageData$12;
                    a3 = ImageIO.read(ThreadDownloadImageData.access$100(threadDownloadImageData$12.field_110932_a));
                } else {
                    a3 = TextureUtil.readBufferedImage(httpURLConnection.getInputStream());
                    threadDownloadImageData$1 = a;
                }
                if (ThreadDownloadImageData.access$300(threadDownloadImageData$1.field_110932_a) != null) {
                    a3 = ThreadDownloadImageData.access$300(a.field_110932_a).parseUserSkin(a3);
                }
                a.field_110932_a.setBufferedImage(a3);
                if (a2 == null) break block11;
                a2.disconnect();
            }
            catch (Exception a4) {
                block12: {
                    try {
                        ThreadDownloadImageData.access$200().error("Couldn't download http texture", (Throwable)a4);
                        if (a2 == null) break block12;
                        a2.disconnect();
                    }
                    catch (Throwable throwable) {
                        if (a2 != null) {
                            a2.disconnect();
                        }
                        a.field_110932_a.boolean = ThreadDownloadImageData.getBufferedImage(a.field_110932_a) != null;
                        throw throwable;
                    }
                }
                a.field_110932_a.boolean = ThreadDownloadImageData.getBufferedImage(a.field_110932_a) != null;
                return;
            }
        }
        a.field_110932_a.boolean = ThreadDownloadImageData.getBufferedImage(a.field_110932_a) != null;
        return;
    }

    /*
     * WARNING - void declaration
     */
    public ThreadDownloadImageData$1(ThreadDownloadImageData threadDownloadImageData, String string) {
        ThreadDownloadImageData$1 a;
        void a2;
        a.field_110932_a = a2;
        super(string);
    }
}

