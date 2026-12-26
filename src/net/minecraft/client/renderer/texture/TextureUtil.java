/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer.texture;

import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.IntBuffer;
import javax.imageio.ImageIO;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class1134;
import today.flux.utility.SystemInfo;

public class TextureUtil {
    private static final Logger logger;
    private static final IntBuffer dataBuffer;
    private static final int[] missingTextureData;
    public static final DynamicTexture missingTexture;
    public static final int[] mipmapBuffer;

    public static void method2003(String a, int a2, int a3, int a4, int a5) {
        int a6;
        TextureUtil.bindTexture(a2);
        GL11.glPixelStorei((int)3333, (int)1);
        GL11.glPixelStorei((int)3317, (int)1);
        int n = a6 = 0;
        while (n <= a3) {
            File a7 = new File(new StringBuilder().insert(0, a).append("_").append(a6).append(".png").toString());
            int a8 = a4 >> a6;
            int a9 = a5 >> a6;
            int a10 = a8 * a9;
            IntBuffer a11 = BufferUtils.createIntBuffer((int)a10);
            int[] a12 = new int[a10];
            GL11.glGetTexImage((int)3553, (int)a6, (int)32993, (int)33639, (IntBuffer)a11);
            a11.get(a12);
            BufferedImage a13 = new BufferedImage(a8, a9, 2);
            a13.setRGB(0, 0, a8, a9, a12, 0, a8);
            try {
                ImageIO.write((RenderedImage)a13, "png", a7);
                Object[] objectArray = new Object[1];
                objectArray[0] = a7.getAbsolutePath();
                logger.debug("Exported png to: {}", objectArray);
            }
            catch (Exception a14) {
                logger.debug("Unable to write: ", (Throwable)a14);
            }
            n = ++a6;
        }
    }

    public static int glGenTextures() {
        return GlStateManager.generateTexture();
    }

    private static int blendColorComponent(int a, int a2, int a3, int a4, int a5) {
        float a6 = (float)Math.pow((float)(a >> a5 & 0xFF) / 255.0f, 2.2);
        float a7 = (float)Math.pow((float)(a2 >> a5 & 0xFF) / 255.0f, 2.2);
        float a8 = (float)Math.pow((float)(a3 >> a5 & 0xFF) / 255.0f, 2.2);
        float a9 = (float)Math.pow((float)(a4 >> a5 & 0xFF) / 255.0f, 2.2);
        return (int)((double)((float)Math.pow((double)(a6 + a7 + a8 + a9) * 0.25, 0.45454545454545453)) * 255.0);
    }

    public static int anaglyphColor(int a) {
        int a2 = a >> 24 & 0xFF;
        int a3 = a >> 16 & 0xFF;
        int a4 = a >> 8 & 0xFF;
        int a5 = a & 0xFF;
        int a6 = (a3 * 30 + a4 * 59 + a5 * 11) / 100;
        int a7 = (a3 * 30 + a4 * 70) / 100;
        int a8 = (a3 * 30 + a5 * 70) / 100;
        return a2 << 24 | a6 << 16 | a7 << 8 | a8;
    }

    private static void setTextureClamped(boolean a) {
        if (a) {
            GL11.glTexParameteri((int)3553, (int)10242, (int)33071);
            GL11.glTexParameteri((int)3553, (int)10243, (int)33071);
            return;
        }
        GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
    }

    private static void setTextureBlurred(boolean a) {
        TextureUtil.setTextureBlurMipmap(a, false);
    }

    public static int uploadTextureImage(int a, BufferedImage a2) {
        return TextureUtil.uploadTextureImageAllocate(a, a2, false, false);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public static void deleteTexture(int a) {
        GlStateManager.cullFace(a);
    }

    public static int uploadTextureImageAllocate(int a, BufferedImage a2, boolean a3, boolean a4) {
        TextureUtil.allocateTexture(a, a2.getWidth(), a2.getHeight());
        return TextureUtil.uploadTextureImageSub(a, a2, 0, 0, a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    private static void uploadTextureSub(int a, int[] a2, int a3, int a4, int a5, int a6, boolean a7, boolean a8, boolean a9) {
        int a10;
        int a11 = 0x400000 / a3;
        TextureUtil.setTextureBlurMipmap(a7, a9);
        TextureUtil.setTextureClamped(a8);
        int n = a10 = 0;
        while (n < a3 * a4) {
            void a12;
            int a13 = a10 / a3;
            int a14 = Math.min(a11, a4 - a13);
            int n2 = a3 * a14;
            TextureUtil.copyToBufferPos(a2, a10, (int)a12);
            GL11.glTexSubImage2D((int)3553, (int)a, (int)a5, (int)(a6 + a13), (int)a3, (int)a14, (int)32993, (int)33639, (IntBuffer)dataBuffer);
            n = a10 + a3 * a14;
        }
    }

    private static void uploadTextureImageSubImpl(BufferedImage a, int a2, int a3, boolean a4, boolean a5) {
        int a6;
        BufferedImage bufferedImage = a;
        int a7 = bufferedImage.getWidth();
        int a8 = bufferedImage.getHeight();
        int a9 = 0x400000 / a7;
        int[] a10 = new int[a9 * a7];
        TextureUtil.setTextureBlurred(a4);
        TextureUtil.setTextureClamped(a5);
        int n = a6 = 0;
        while (n < a7 * a8) {
            int a11 = a6 / a7;
            int a12 = Math.min(a9, a8 - a11);
            int a13 = a7 * a12;
            a.getRGB(0, a11, a7, a12, a10, 0, a7);
            TextureUtil.copyToBuffer(a10, a13);
            GL11.glTexSubImage2D((int)3553, (int)0, (int)a2, (int)(a3 + a11), (int)a7, (int)a12, (int)32993, (int)33639, (IntBuffer)dataBuffer);
            n = a6 += a7 * a9;
        }
    }

    private static void copyToBufferPos(int[] a, int a2, int a3) {
        int[] a4 = a;
        if (Minecraft.getMinecraft().gameSettings.flag9) {
            a4 = TextureUtil.updateAnaglyph(a);
        }
        dataBuffer.clear();
        dataBuffer.put(a4, a2, a3);
        dataBuffer.position(0).limit(a3);
    }

    private static void copyToBuffer(int[] a, int a2) {
        TextureUtil.copyToBufferPos(a, 0, a2);
    }

    public static int[][] generateMipmapData(int a, int a2, int[][] a3) {
        int[][] a4 = new int[a + 1][];
        a4[0] = a3[0];
        if (a > 0) {
            int a5;
            boolean a6 = false;
            int n = a5 = 0;
            while (n < a3.length) {
                if (a3[0][a5] >> 24 == 0) {
                    a6 = true;
                    break;
                }
                n = ++a5;
            }
            int n2 = a5 = 1;
            while (n2 <= a) {
                int[][] nArrayArray = a4;
                if (a3[a5] != null) {
                    int n3 = a5;
                    nArrayArray[n3] = a3[n3];
                } else {
                    int a7;
                    int[] a8 = nArrayArray[a5 - 1];
                    int[] a9 = new int[a8.length >> 2];
                    int a10 = a2 >> a5;
                    int a11 = a9.length / a10;
                    int a12 = a10 << 1;
                    int n4 = a7 = 0;
                    while (n4 < a10) {
                        int a13;
                        int n5 = a13 = 0;
                        while (n5 < a11) {
                            int a14 = 2 * (a7 + a13 * a12);
                            int n6 = a7 + a13 * a10;
                            a9[n6] = TextureUtil.blendColors(a8[a14 + 0], a8[a14 + 1], a8[a14 + 0 + a12], a8[a14 + 1 + a12], a6);
                            n5 = ++a13;
                        }
                        n4 = ++a7;
                    }
                    a4[a5] = a9;
                }
                n2 = ++a5;
            }
        }
        return a4;
    }

    public static void allocateTextureImpl(int a, int a2, int a3, int a4) {
        int a5;
        TextureUtil.deleteTexture(a);
        TextureUtil.bindTexture(a);
        if (a2 >= 0) {
            GL11.glTexParameteri((int)3553, (int)33085, (int)a2);
            GL11.glTexParameterf((int)3553, (int)33082, (float)0.0f);
            GL11.glTexParameterf((int)3553, (int)33083, (float)a2);
            GL11.glTexParameterf((int)3553, (int)34049, (float)0.0f);
        }
        int n = a5 = 0;
        while (n <= a2) {
            int n2 = a5;
            int n3 = a4 >> a5;
            GL11.glTexImage2D((int)3553, (int)n2, (int)6408, (int)(a3 >> n2), (int)n3, (int)0, (int)32993, (int)33639, (IntBuffer)null);
            n = ++a5;
        }
    }

    public static void allocateTexture(int a, int a2, int a3) {
        TextureUtil.allocateTextureImpl(a, 0, a2, a3);
    }

    public static void bindTexture(int a) {
        GlStateManager.disableLight(a);
    }

    private static void setTextureBlurMipmap(boolean a, boolean a2) {
        if (a) {
            GL11.glTexParameteri((int)3553, (int)10241, (int)(a2 ? 9987 : 9729));
            GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
            return;
        }
        int a3 = SystemInfo.method2552();
        GL11.glTexParameteri((int)3553, (int)10241, (int)(a2 ? a3 : 9728));
        GL11.glTexParameteri((int)3553, (int)10240, (int)9728);
    }

    static {
        int a;
        logger = LogManager.getLogger();
        dataBuffer = GLAllocation.createDirectIntBuffer(0x400000);
        missingTexture = new DynamicTexture(16, 16);
        mipmapBuffer = missingTexture.getTextureData();
        int a2 = -16777216;
        int a3 = -524040;
        int[] nArray = new int[8];
        nArray[0] = -524040;
        nArray[1] = -524040;
        nArray[2] = -524040;
        nArray[3] = -524040;
        nArray[4] = -524040;
        nArray[5] = -524040;
        nArray[6] = -524040;
        nArray[7] = -524040;
        int[] a4 = nArray;
        int[] nArray2 = new int[8];
        nArray2[0] = -16777216;
        nArray2[1] = -16777216;
        nArray2[2] = -16777216;
        nArray2[3] = -16777216;
        nArray2[4] = -16777216;
        nArray2[5] = -16777216;
        nArray2[6] = -16777216;
        nArray2[7] = -16777216;
        int[] a5 = nArray2;
        int a6 = a4.length;
        int n = a = 0;
        while (true) {
            if (n >= 16) break;
            System.arraycopy(a < a6 ? a4 : a5, 0, mipmapBuffer, 16 * a, a6);
            int[] nArray3 = a < a6 ? a5 : a4;
            int n2 = 16 * a;
            System.arraycopy(nArray3, 0, mipmapBuffer, n2 + a6, a6);
            n = ++a;
        }
        missingTexture.updateDynamicTexture();
        missingTextureData = new int[4];
    }

    public static void processPixelValues(int[] a, int a2, int a3) {
        int a4;
        int[] a5 = new int[a2];
        int a6 = a3 / 2;
        int n = a4 = 0;
        while (n < a6) {
            System.arraycopy(a, a4 * a2, a5, 0, a2);
            System.arraycopy(a, (a3 - 1 - a4) * a2, a, a4 * a2, a2);
            int n2 = a3 - 1 - a4;
            System.arraycopy(a5, 0, a, n2 * a2, a2);
            n = ++a4;
        }
    }

    public static BufferedImage readBufferedImage(InputStream a) throws IOException {
        try {
            BufferedImage a2 = ImageIO.read(a);
            return a2;
        }
        finally {
            IOUtils.closeQuietly((InputStream)a);
        }
    }

    public static int[] readImageData(IResourceManager a, ResourceLocation a2) throws IOException {
        BufferedImage bufferedImage = TextureUtil.readBufferedImage(a.getResource(a2).getInputStream());
        int a3 = bufferedImage.getWidth();
        int a4 = bufferedImage.getHeight();
        int[] a5 = new int[a3 * a4];
        bufferedImage.getRGB(0, 0, a3, a4, a5, 0, a3);
        return a5;
    }

    public static int[] updateAnaglyph(int[] a) {
        int a2;
        int[] a3 = new int[a.length];
        int n = a2 = 0;
        while (n < a.length) {
            int n2 = a2++;
            a3[n2] = TextureUtil.anaglyphColor(a[n2]);
            n = a2;
        }
        return a3;
    }

    public static int uploadTextureImageSub(int a, BufferedImage a2, int a3, int a4, boolean a5, boolean a6) {
        TextureUtil.bindTexture(a);
        TextureUtil.uploadTextureImageSubImpl(a2, a3, a4, a5, a6);
        return a;
    }

    public static void uploadTexture(int a, int[] a2, int a3, int a4) {
        TextureUtil.bindTexture(a);
        TextureUtil.uploadTextureSub(0, a2, a3, a4, 0, 0, false, false, false);
    }

    public static void uploadTextureMipmap(int[][] a, int a2, int a3, int a4, int a5, boolean a6, boolean a7) {
        int a8;
        int n = a8 = 0;
        while (n < a.length) {
            int n2 = a8;
            TextureUtil.uploadTextureSub(n2, a[a8], a2 >> n2, a3 >> a8, a4 >> a8, a5 >> a8, a6, a7, a.length > 1);
            n = ++a8;
        }
    }

    private static int blendColors(int a, int a2, int a3, int a4, boolean a5) {
        return Class1134.method2335(a, a2, a3, a4);
    }
}

