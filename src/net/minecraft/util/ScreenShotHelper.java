/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.util;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.nio.IntBuffer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class ScreenShotHelper {
    private static int[] pixelValues;
    private static final Logger logger;
    private static final DateFormat dateFormat;
    private static IntBuffer pixelBuffer;

    private static File getTimestampedPNGFileForDirectory(File a) {
        String a2 = dateFormat.format(new Date()).toString();
        int a3 = 1;
        while (true) {
            File a4 = new File(a, a2 + (a3 == 1 ? "" : new StringBuilder().insert(0, "_").append(a3).toString()) + ".png");
            if (!a4.exists()) {
                return a4;
            }
            ++a3;
        }
    }

    static {
        logger = LogManager.getLogger();
        dateFormat = new SimpleDateFormat("yyyy-MM-dd_HH.mm.ss");
    }

    /*
     * Unable to fully structure code
     */
    public static IChatComponent saveScreenshot(File a, String a, int a, int a, Framebuffer a) {
        block12: {
            block11: {
                a = new File(a, "screenshots");
                a.mkdir();
                if (OpenGlHelper.isFramebufferEnabled()) {
                    v0 = a;
                    a = v0.framebufferHeight;
                    a = v0.framebufferObject;
                }
                a = a * a;
                if (ScreenShotHelper.pixelBuffer == null || ScreenShotHelper.pixelBuffer.capacity() < a) {
                    ScreenShotHelper.pixelBuffer = BufferUtils.createIntBuffer((int)a);
                    ScreenShotHelper.pixelValues = new int[a];
                }
                GL11.glPixelStorei((int)3333, (int)1);
                GL11.glPixelStorei((int)3317, (int)1);
                ScreenShotHelper.pixelBuffer.clear();
                if (!OpenGlHelper.isFramebufferEnabled()) break block11;
                GlStateManager.disableLight(a.framebufferFilter);
                GL11.glGetTexImage((int)3553, (int)0, (int)32993, (int)33639, (IntBuffer)ScreenShotHelper.pixelBuffer);
                ** GOTO lbl42
            }
            GL11.glReadPixels((int)0, (int)0, (int)a, (int)a, (int)32993, (int)33639, (IntBuffer)ScreenShotHelper.pixelBuffer);
lbl42:
            // 2 sources

            ScreenShotHelper.pixelBuffer.get(ScreenShotHelper.pixelValues);
            TextureUtil.processPixelValues(ScreenShotHelper.pixelValues, a, a);
            var7_8 = null;
            if (!OpenGlHelper.isFramebufferEnabled()) break block12;
            v1 = a;
            a = new BufferedImage(v1.depthBuffer, v1.framebufferTextureWidth, 1);
            v2 = a;
            v3 = a = (a = v2.framebufferObject - v2.framebufferTextureWidth);
            while (v3 < a.framebufferObject) {
                v4 = a = 0;
                while (v4 < a.depthBuffer) {
                    v5 = a;
                    v6 = a * a.framebufferHeight + a;
                    a.setRGB(v5, a - a, ScreenShotHelper.pixelValues[v6]);
                    v4 = ++a;
                }
                ** break block13
            }
            ** GOTO lbl82
lbl-1000:
            // 1 sources

            {
                v3 = ++a;
                continue;
                break;
            }
        }
        try {
            a = new BufferedImage(a, a, 1);
            a.setRGB(0, 0, a, a, ScreenShotHelper.pixelValues, 0, a);
lbl82:
            // 2 sources

            if (a == null) {
                a = ScreenShotHelper.getTimestampedPNGFileForDirectory(a);
                v7 = a;
            } else {
                a = new File(a, a);
                v7 = a;
            }
            ImageIO.write((RenderedImage)v7, "png", a);
            a = new ChatComponentText(a.getName());
            a.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent$Action.CHANGE_PAGE, a.getAbsolutePath()));
            a.getChatStyle().setItalic(true);
            v8 = new Object[1];
            v8[0] = a;
            return new ChatComponentTranslation("screenshot.success", v8);
        }
        catch (Exception a) {
            ScreenShotHelper.logger.warn("Couldn't save screenshot", (Throwable)a);
            v9 = new Object[1];
            v9[0] = a.getMessage();
            return new ChatComponentTranslation("screenshot.failure", v9);
        }
    }

    public static IChatComponent saveScreenshot(File a, int a2, int a3, Framebuffer a4) {
        return ScreenShotHelper.saveScreenshot(a, null, a2, a3, a4);
    }

    public ScreenShotHelper() {
        ScreenShotHelper a;
    }
}

