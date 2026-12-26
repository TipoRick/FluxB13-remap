/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.TextureAtlasSprite$1;
import net.minecraft.client.renderer.texture.TextureClock;
import net.minecraft.client.renderer.texture.TextureCompass;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.data.AnimationFrame;
import net.minecraft.client.resources.data.AnimationMetadataSection;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class TextureAtlasSprite {
    private float minU;
    public int originX;
    public int originY;
    public int width;
    public int height;
    public boolean rotated;
    private static String iconName;
    public TextureAtlasSprite textureAtlasSprite;
    private float maxU;
    public float minV;
    private AnimationMetadataSection animationMetadata;
    public int frameCounter;
    private static String locationNameClock;
    private float maxV;
    private float floatValue;
    private int tickCounter;
    private final String locationNameCompass;
    public int intValue;
    public boolean flag;
    public int intValue2;
    public int[][] interpolatedFrameData;
    public int intValue3;
    public float floatValue2;
    public List framesTextureData;
    public int intValue4;
    public int intValue5;

    /*
     * WARNING - void declaration
     */
    public float getInterpolatedU(double d) {
        void a;
        TextureAtlasSprite a2;
        TextureAtlasSprite textureAtlasSprite = a2;
        float a3 = this.maxV - textureAtlasSprite.maxU;
        return textureAtlasSprite.maxU + a3 * (float)a / 16.0f;
    }

    public float getMinU() {
        TextureAtlasSprite a;
        return a.maxU;
    }

    /*
     * WARNING - void declaration
     */
    public float getInterpolatedV(double d) {
        void a;
        TextureAtlasSprite a2;
        TextureAtlasSprite textureAtlasSprite = a2;
        float a3 = this.minU - textureAtlasSprite.floatValue;
        return textureAtlasSprite.floatValue + a3 * ((float)a / 16.0f);
    }

    public static TextureAtlasSprite(String a) {
        iconName = a;
    }

    public boolean method3187(IResourceManager a, ResourceLocation a2) {
        return true;
    }

    private void method3188(int[] a) {
        if (a != null) {
            int a2;
            int a3;
            int a4;
            int a5;
            int a6;
            int a7;
            long a8 = 0L;
            long a9 = 0L;
            long a10 = 0L;
            long a11 = 0L;
            int n = a7 = 0;
            while (n < a.length) {
                a6 = a[a7];
                a5 = a6 >> 24 & 0xFF;
                if (a5 >= 16) {
                    a4 = a6 >> 16 & 0xFF;
                    a3 = a6 >> 8 & 0xFF;
                    a2 = a6 & 0xFF;
                    a8 += (long)a4;
                    a9 += (long)a3;
                    a10 += (long)a2;
                    ++a11;
                }
                n = ++a7;
            }
            if (a11 > 0L) {
                a7 = (int)(a8 / a11);
                a6 = (int)(a9 / a11);
                a5 = (int)(a10 / a11);
                a4 = a7 << 16 | a6 << 8 | a5;
                int n2 = a3 = 0;
                while (n2 < a.length) {
                    a2 = a[a3];
                    if ((a2 >> 24 & 0xFF) <= 16) {
                        a[a3] = a4;
                    }
                    n2 = ++a3;
                }
            }
        }
    }

    public int getOriginX() {
        TextureAtlasSprite a;
        return a.tickCounter;
    }

    public void updateAnimation() {
        TextureAtlasSprite a;
        TextureAtlasSprite textureAtlasSprite = a;
        textureAtlasSprite.framesTextureData.clear();
        if (textureAtlasSprite.textureAtlasSprite != null) {
            a.textureAtlasSprite.updateAnimation();
        }
    }

    /*
     * WARNING - void declaration
     */
    private void copyFrom(TextureAtlasSprite textureAtlasSprite) {
        void a;
        TextureAtlasSprite a2;
        TextureAtlasSprite textureAtlasSprite2 = a2;
        TextureAtlasSprite textureAtlasSprite3 = a2;
        TextureAtlasSprite textureAtlasSprite4 = a2;
        a2();
        a2.framesTextureData = Lists.newArrayList();
        a2.tickCounter = -1;
        textureAtlasSprite4.intValue4 = -1;
        textureAtlasSprite4.textureAtlasSprite = null;
        textureAtlasSprite3.rotated = false;
        textureAtlasSprite3.height = 0;
        textureAtlasSprite2.locationNameCompass = a.locationNameCompass;
        textureAtlasSprite2.rotated = true;
    }

    public float method3189(float a) {
        TextureAtlasSprite a2;
        a -= a2.minV;
        float a3 = (float)a2.width / (float)a2.originX;
        return a *= a3;
    }

    public void updateAnimationInterpolated() {
        TextureAtlasSprite a;
        if (a.intValue4 < 0) {
            a.intValue4 = TextureUtil.glGenTextures();
            TextureAtlasSprite textureAtlasSprite = a;
            TextureUtil.allocateTextureImpl(a.intValue4, textureAtlasSprite.height, textureAtlasSprite.originX, a.intValue5);
            Class655.method274();
        }
        Class655.method266(a.intValue4);
    }

    private static int[][] getFrameTextureData(int[][] a, int a2, int a3, int a4) {
        int a5;
        int[][] a6 = new int[a.length][];
        int n = a5 = 0;
        while (n < a.length) {
            int[] a7 = a[a5];
            if (a7 != null) {
                int n2 = a5;
                a6[n2] = new int[(a2 >> a5) * (a3 >> n2)];
                System.arraycopy(a7, a4 * a6[a5].length, a6[a5], 0, a6[a5].length);
            }
            n = ++a5;
        }
        return a6;
    }

    public void loadSprite(BufferedImage[] a, AnimationMetadataSection a2) throws IOException {
        int a3;
        Object a4;
        int a5;
        TextureAtlasSprite a6;
        TextureAtlasSprite textureAtlasSprite = a6;
        a6.resetSprite();
        int a7 = a[0].getWidth();
        int a8 = a[0].getHeight();
        textureAtlasSprite.originX = a7;
        textureAtlasSprite.intValue5 = a8;
        int[][] a9 = new int[a.length][];
        int n = a5 = 0;
        while (n < a.length) {
            BufferedImage a10 = a[a5];
            if (a10 != null) {
                if (a5 > 0 && (a10.getWidth() != a7 >> a5 || a10.getHeight() != a8 >> a5)) {
                    Object[] objectArray = new Object[5];
                    objectArray[0] = a5;
                    objectArray[1] = a10.getWidth();
                    objectArray[2] = a10.getHeight();
                    objectArray[3] = a7 >> a5;
                    objectArray[4] = a8 >> a5;
                    throw new RuntimeException(String.format("Unable to load miplevel: %d, image is size: %dx%d, expected %dx%d", objectArray));
                }
                a9[a5] = new int[a10.getWidth() * a10.getHeight()];
                BufferedImage bufferedImage = a10;
                bufferedImage.getRGB(0, 0, bufferedImage.getWidth(), a10.getHeight(), a9[a5], 0, a10.getWidth());
            }
            n = ++a5;
        }
        if (a2 == null) {
            if (a8 != a7) {
                throw new RuntimeException("broken aspect ratio and not an animation");
            }
            a6.framesTextureData.add(a9);
        } else {
            int a11;
            a5 = a8 / a7;
            int a12 = a7;
            int n2 = a7;
            a6.intValue5 = a6.originX;
            if (a2.getFrameHeight() > 0) {
                Object object = a4 = a2.getFrameIndexSet().iterator();
                while (object.hasNext()) {
                    a11 = (Integer)a4.next();
                    if (a11 >= a5) {
                        throw new RuntimeException(new StringBuilder().insert(0, "invalid frameindex ").append(a11).toString());
                    }
                    TextureAtlasSprite textureAtlasSprite2 = a6;
                    textureAtlasSprite2.setIconWidth(a11);
                    textureAtlasSprite2.framesTextureData.set(a11, TextureAtlasSprite.getFrameTextureData(a9, a12, a3, a11));
                    object = a4;
                }
                a6.animationMetadata = a2;
            } else {
                a4 = Lists.newArrayList();
                int n3 = a11 = 0;
                while (n3 < a5) {
                    a6.framesTextureData.add(TextureAtlasSprite.getFrameTextureData(a9, a12, a3, a11));
                    int n4 = a11++;
                    ((ArrayList)a4).add(new AnimationFrame(n4, -1));
                    n3 = a11;
                }
                TextureAtlasSprite textureAtlasSprite3 = a6;
                a6.animationMetadata = new AnimationMetadataSection((List)a4, textureAtlasSprite3.originX, textureAtlasSprite3.intValue5, a2.getFrameCount(), a2.isInterpolate());
            }
        }
        int n5 = a5 = 0;
        while (n5 < a6.framesTextureData.size()) {
            int[][] a13 = (int[][])a6.framesTextureData.get(a5);
            if (a13 != null && !a6.locationNameCompass.startsWith("minecraft:blocks/leaves_")) {
                int n6 = a3 = 0;
                while (n6 < a13.length) {
                    a4 = a13[a3];
                    a6.method3188((int[])a4);
                    n6 = ++a3;
                }
            }
            n5 = ++a5;
        }
        if (a6.textureAtlasSprite != null) {
            a6.textureAtlasSprite.loadSprite(a, a2);
        }
    }

    public int getOriginY() {
        TextureAtlasSprite a;
        return a.frameCounter;
    }

    public String getIconName() {
        TextureAtlasSprite a;
        return a.locationNameCompass;
    }

    public double method3190(float a) {
        TextureAtlasSprite a2;
        TextureAtlasSprite textureAtlasSprite = a2;
        float a3 = textureAtlasSprite.minU - textureAtlasSprite.floatValue;
        return (a - a2.floatValue) / a3 * 16.0f;
    }

    public boolean method3191(IResourceManager a, ResourceLocation a2) {
        return false;
    }

    public float getMaxU() {
        TextureAtlasSprite a;
        return a.minU;
    }

    public float getMinV() {
        TextureAtlasSprite a;
        return a.floatValue;
    }

    public int getIconWidth() {
        TextureAtlasSprite a;
        return a.intValue3;
    }

    public void clearFramesTextureData() {
        TextureAtlasSprite a;
        TextureAtlasSprite textureAtlasSprite = a;
        ++textureAtlasSprite.intValue2;
        TextureAtlasSprite textureAtlasSprite2 = a;
        if (textureAtlasSprite.intValue2 >= textureAtlasSprite2.animationMetadata.getFrameIndex(textureAtlasSprite2.intValue)) {
            TextureAtlasSprite textureAtlasSprite3 = a;
            int a2 = a.animationMetadata.getFrameTimeSingle(textureAtlasSprite3.intValue);
            int n = textureAtlasSprite3.animationMetadata.getFrameHeight() == 0 ? a.framesTextureData.size() : a.animationMetadata.getFrameHeight();
            TextureAtlasSprite textureAtlasSprite4 = a;
            textureAtlasSprite4.intValue = (textureAtlasSprite4.intValue + 1) % n;
            textureAtlasSprite4.intValue2 = 0;
            TextureAtlasSprite textureAtlasSprite5 = a;
            int a3 = textureAtlasSprite4.animationMetadata.getFrameTimeSingle(textureAtlasSprite5.intValue);
            boolean a4 = false;
            boolean a5 = textureAtlasSprite5.rotated;
            if (a2 != a3 && a3 >= 0 && a3 < a.framesTextureData.size()) {
                TextureAtlasSprite textureAtlasSprite6 = a;
                TextureAtlasSprite textureAtlasSprite7 = a;
                TextureUtil.uploadTextureMipmap((int[][])a.framesTextureData.get(a3), textureAtlasSprite6.originX, textureAtlasSprite6.intValue5, textureAtlasSprite7.intValue3, textureAtlasSprite7.frameCounter, a4, a5);
                return;
            }
        } else if (a.animationMetadata.isInterpolate()) {
            a.<clinit>();
        }
    }

    public boolean hasAnimationMetadata() {
        TextureAtlasSprite a;
        if (a.animationMetadata != null) {
            return true;
        }
        return false;
    }

    private void setIconWidth(int a) {
        TextureAtlasSprite a2;
        if (a2.framesTextureData.size() <= a) {
            int a3;
            int n = a3 = a2.framesTextureData.size();
            while (n <= a) {
                a2.framesTextureData.add(null);
                n = ++a3;
            }
        }
        if (a2.textureAtlasSprite != null) {
            a2.textureAtlasSprite.setIconWidth(a);
        }
    }

    public void setIconHeight(int a) {
        a.tickCounter = a;
    }

    /*
     * WARNING - void declaration
     */
    public void generateMipmaps(int a) {
        TextureAtlasSprite a2;
        int a3;
        ArrayList a4 = Lists.newArrayList();
        int n = a3 = 0;
        while (n < a2.framesTextureData.size()) {
            int[][] a5 = (int[][])a2.framesTextureData.get(a3);
            if (a5 != null) {
                try {
                    a4.add(TextureUtil.generateMipmapData(a, a2.originX, a5));
                }
                catch (Throwable a6) {
                    void a7;
                    CrashReport a8 = CrashReport.makeCrashReport(a6, "Generating mipmaps for frame");
                    CrashReportCategory crashReportCategory = a8.makeCategory("Frame being iterated");
                    void v1 = a7;
                    v1.addCrashSection("Frame index", a3);
                    v1.addCrashSectionCallable("Frame sizes", new TextureAtlasSprite$1(a2, a5));
                    throw new ReportedException(a8);
                }
            }
            n = ++a3;
        }
        TextureAtlasSprite textureAtlasSprite = a2;
        textureAtlasSprite.setFramesTextureData(a4);
        if (textureAtlasSprite.textureAtlasSprite != null) {
            a2.textureAtlasSprite.generateMipmaps(a);
        }
    }

    private void resetSprite() {
        TextureAtlasSprite a;
        a.animationMetadata = null;
        a.setFramesTextureData(Lists.newArrayList());
        a.intValue = 0;
        a.intValue2 = 0;
        if (a.textureAtlasSprite != null) {
            a.textureAtlasSprite.resetSprite();
        }
    }

    public float getMaxV() {
        TextureAtlasSprite a;
        return a.maxV;
    }

    public void allocateFrameTextureData(int a) {
        TextureAtlasSprite a2;
        a2.intValue5 = a;
        if (a2.textureAtlasSprite != null) {
            TextureAtlasSprite textureAtlasSprite = a2;
            textureAtlasSprite.textureAtlasSprite.allocateFrameTextureData(textureAtlasSprite.intValue5);
        }
    }

    public void method3192(int a) {
        TextureAtlasSprite a2;
        a2.originX = a;
        if (a2.textureAtlasSprite != null) {
            TextureAtlasSprite textureAtlasSprite = a2;
            textureAtlasSprite.textureAtlasSprite.method3192(textureAtlasSprite.originX);
        }
    }

    public static TextureAtlasSprite makeAtlasSprite(ResourceLocation a) {
        TextureAtlasSprite textureAtlasSprite;
        String a2 = a.getResourcePath();
        if (iconName.equals(a2)) {
            return new TextureClock(a2);
        }
        if (locationNameClock.equals(a2)) {
            return new TextureCompass(a2);
        }
        textureAtlasSprite.setLocationNameCompass(a2);
        return textureAtlasSprite;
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

    public int getIconHeight() {
        TextureAtlasSprite a;
        return a.originX;
    }

    public void setFramesTextureData(List a) {
        TextureAtlasSprite a2;
        a2.framesTextureData = a;
        if (a2.textureAtlasSprite != null) {
            a2.textureAtlasSprite.setFramesTextureData(a);
        }
    }

    public void method3193() {
        TextureAtlasSprite a;
        if (a.intValue4 >= 0) {
            TextureUtil.deleteTexture(a.intValue4);
            a.intValue4 = -1;
        }
    }

    public void initSprite(int a, int a2, int a3, int a4, boolean a5) {
        TextureAtlasSprite a6;
        TextureAtlasSprite textureAtlasSprite = a6;
        TextureAtlasSprite textureAtlasSprite2 = a6;
        TextureAtlasSprite textureAtlasSprite3 = a6;
        textureAtlasSprite3.intValue3 = a3;
        textureAtlasSprite3.frameCounter = a4;
        textureAtlasSprite2.flag = a5;
        float a7 = (float)((double)0.01f / (double)a);
        float a8 = (float)((double)0.01f / (double)a2);
        textureAtlasSprite2.maxU = (float)a3 / (float)((double)a) + a7;
        textureAtlasSprite.maxV = (float)(a3 + a6.originX) / (float)((double)a) - a7;
        a6.floatValue = (float)a4 / (float)a2 + a8;
        textureAtlasSprite.minU = (float)(a4 + a6.intValue5) / (float)a2 - a8;
        textureAtlasSprite.minV = Math.min(textureAtlasSprite.maxU, a6.maxV);
        textureAtlasSprite.floatValue2 = Math.min(textureAtlasSprite.floatValue, a6.minU);
        if (textureAtlasSprite.textureAtlasSprite != null) {
            TextureAtlasSprite textureAtlasSprite4 = a6;
            textureAtlasSprite4.textureAtlasSprite.initSprite(textureAtlasSprite4.originX, a6.intValue5, 0, 0, false);
        }
    }

    public int getFrameCount() {
        TextureAtlasSprite a;
        return a.intValue5;
    }

    public static void setLocationNameClock(String a) {
        locationNameClock = a;
    }

    /*
     * WARNING - void declaration
     */
    public void method3194(TextureAtlasSprite textureAtlasSprite) {
        TextureAtlasSprite a;
        void a2;
        void v0 = a2;
        TextureAtlasSprite textureAtlasSprite2 = a;
        void v2 = a2;
        TextureAtlasSprite textureAtlasSprite3 = a;
        void v4 = a2;
        a.intValue3 = v4.intValue3;
        textureAtlasSprite3.frameCounter = v4.frameCounter;
        textureAtlasSprite3.originX = a2.originX;
        a.intValue5 = v2.intValue5;
        textureAtlasSprite2.flag = v2.flag;
        textureAtlasSprite2.maxU = a2.maxU;
        a.maxV = v0.maxV;
        a.floatValue = v0.floatValue;
        a.minU = textureAtlasSprite.minU;
        if (a.textureAtlasSprite != null) {
            TextureAtlasSprite textureAtlasSprite4 = a;
            textureAtlasSprite4.textureAtlasSprite.initSprite(textureAtlasSprite4.originX, a.intValue5, 0, 0, false);
        }
    }

    public int method3195() {
        TextureAtlasSprite a;
        return a.framesTextureData.size();
    }

    public float method3196(float a) {
        TextureAtlasSprite a2;
        a -= a2.floatValue2;
        float a3 = (float)a2.originY / (float)a2.intValue5;
        return a *= a3;
    }

    public String toString() {
        TextureAtlasSprite a;
        return new StringBuilder().insert(0, "TextureAtlasSprite{name='").append(a.locationNameCompass).append('\'').append(", frameCount=").append(a.framesTextureData.size()).append(", rotated=").append(a.flag).append(", x=").append(a.intValue3).append(", y=").append(a.frameCounter).append(", height=").append(a.intValue5).append(", width=").append(a.originX).append(", u0=").append(a.maxU).append(", u1=").append(a.maxV).append(", v0=").append(a.floatValue).append(", v1=").append(a.minU).append('}').toString();
    }

    public void setLocationNameCompass(String string) {
        TextureAtlasSprite a;
        TextureAtlasSprite textureAtlasSprite = a;
        TextureAtlasSprite textureAtlasSprite2 = a;
        TextureAtlasSprite textureAtlasSprite3 = a;
        a();
        a.framesTextureData = Lists.newArrayList();
        textureAtlasSprite3.tickCounter = -1;
        textureAtlasSprite3.intValue4 = -1;
        textureAtlasSprite2.textureAtlasSprite = null;
        textureAtlasSprite2.rotated = false;
        textureAtlasSprite.height = 0;
        textureAtlasSprite.locationNameCompass = string;
        if (SystemInfo.method2601()) {
            TextureAtlasSprite textureAtlasSprite4;
            TextureAtlasSprite textureAtlasSprite5 = a;
            textureAtlasSprite4.copyFrom(a);
            a.textureAtlasSprite = textureAtlasSprite4;
        }
    }

    public int[][] getFrameTextureData(int a) {
        TextureAtlasSprite a2;
        return (int[][])a2.framesTextureData.get(a);
    }

    static {
        iconName = "builtin/clock";
        locationNameClock = "builtin/compass";
    }

    public double method3197(float a) {
        TextureAtlasSprite a2;
        TextureAtlasSprite textureAtlasSprite = a2;
        float a3 = textureAtlasSprite.maxV - textureAtlasSprite.maxU;
        return (a - a2.maxU) / a3 * 16.0f;
    }
}

