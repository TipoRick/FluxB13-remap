/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1238;
import today.flux.misc.Class655;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class TextureMap
extends AbstractTexture
implements ITickableTextureObject {
    private final List listAnimatedSprites;
    private final TextureAtlasSprite missingImage;
    public static final ResourceLocation LOCATION_MISSING_TEXTURE;
    private final Map mapRegisteredSprites;
    public static final ResourceLocation locationBlocksTexture;
    private static final Logger logger;
    private final Map mapUploadedSprites;
    private final String basePath;
    private int mipmapLevels;
    private final Class1238 class1238;

    private int[] method1970(int a) {
        BufferedImage a2;
        BufferedImage bufferedImage = a2 = new BufferedImage(16, 16, 2);
        bufferedImage.setRGB(0, 0, 16, 16, TextureUtil.mipmapBuffer, 0, 16);
        BufferedImage a3 = Class655.method269(bufferedImage, a);
        int n = a;
        int[] a4 = new int[n * n];
        int n2 = a;
        a3.getRGB(0, 0, n2, n2, a4, 0, n2);
        return a4;
    }

    public int method1971() {
        TextureMap a;
        return a.mapUploadedSprites.size();
    }

    public boolean method1972(String a, TextureAtlasSprite a2) {
        TextureMap a3;
        if (!a3.mapUploadedSprites.containsKey(a)) {
            TextureAtlasSprite textureAtlasSprite = a2;
            a3.mapUploadedSprites.put(a, textureAtlasSprite);
            if (textureAtlasSprite.getOriginX() < 0) {
                a2.setIconHeight(a3.mapUploadedSprites.size());
            }
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void loadTexture(IResourceManager a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public TextureAtlasSprite getAtlasSprite(String a) {
        TextureMap a2;
        ResourceLocation a3 = new ResourceLocation(a);
        return (TextureAtlasSprite)a2.mapUploadedSprites.get(a3.getResourcePath());
    }

    public void loadTextureAtlas(IResourceManager a) throws IOException {
        TextureMap a2;
        if (a2.class1238 != null) {
            TextureMap textureMap = a2;
            textureMap.method1978(a, textureMap.class1238);
        }
    }

    private int method1973(Map a, IResourceManager a2) {
        TextureMap a3;
        int a4 = a3.method1975(a, a2, 20);
        if (a4 < 16) {
            a4 = 16;
        }
        a4 = MathHelper.calculateLogBaseTwoDeBruijn(a4);
        if (a4 > 16) {
            SystemInfo.method2536(new StringBuilder().insert(0, "Sprite size: ").append(a4).toString());
        }
        int a5 = MathHelper.calculateLogBaseTwo(a4);
        if (a5 < 4) {
            a5 = 4;
        }
        return a5;
    }

    private boolean method1974(TextureAtlasSprite a) {
        if (a != Class655.textureAtlasSprite2 && a != Class655.textureAtlasSprite) {
            if (a != Class655.textureAtlasSprite9 && a != Class655.textureAtlasSprite8) {
                if (a != Class655.textureAtlasSprite10 && a != Class655.textureAtlasSprite7) {
                    if (a == Class655.textureAtlasSprite11) {
                        return SystemInfo.method2611();
                    }
                    return SystemInfo.method2557();
                }
                return SystemInfo.method2594();
            }
            return SystemInfo.method2512();
        }
        return SystemInfo.method2487();
    }

    public TextureMap(String a) {
        a2(a, null);
        TextureMap a2;
    }

    /*
     * WARNING - void declaration
     */
    public TextureMap(String string, Class1238 class1238) {
        void a;
        TextureAtlasSprite textureAtlasSprite;
        TextureMap a2;
        TextureMap textureMap = a2;
        a2.listAnimatedSprites = Lists.newArrayList();
        a2.mapUploadedSprites = Maps.newHashMap();
        a2.mapRegisteredSprites = Maps.newHashMap();
        TextureMap textureMap2 = a2;
        textureAtlasSprite.setLocationNameCompass("missingno");
        a2.missingImage = textureAtlasSprite;
        textureMap.basePath = a;
        textureMap.class1238 = class1238;
    }

    private void initMissingImage() {
        TextureMap a;
        TextureMap textureMap = a;
        int a2 = textureMap.method1980();
        int[] a3 = textureMap.method1970(a2);
        textureMap.missingImage.method3192(a2);
        textureMap.missingImage.allocateFrameTextureData(a2);
        int[][] a4 = new int[textureMap.mipmapLevels + 1][];
        a4[0] = a3;
        int[][][] nArrayArray = new int[1][][];
        nArrayArray[0] = a4;
        a.missingImage.setFramesTextureData(Lists.newArrayList((Object[])nArrayArray));
        a.missingImage.setIconHeight(0);
    }

    private int method1975(Map a, IResourceManager a2, int a3) {
        Iterator a6;
        HashMap<Integer, Integer> a9 = new HashMap<Integer, Integer>();
        for (Map.Entry entry : a.entrySet()) {
            int a10;
            block7: {
                TextureMap a11;
                TextureAtlasSprite a7 = (TextureAtlasSprite)entry.getValue();
                ResourceLocation a12 = new ResourceLocation(a7.getIconName());
                ResourceLocation a4 = a11.completeResourceLocation(a12, 0);
                if (a7.method3191(a2, a12)) continue;
                try {
                    Dimension a13;
                    InputStream a5;
                    IResource a14 = a2.getResource(a4);
                    if (a14 == null || (a5 = a14.getInputStream()) == null || (a13 = Class655.method272(a5, "png")) == null) continue;
                    int a42 = a13.width;
                    a10 = MathHelper.calculateLogBaseTwoDeBruijn(a42);
                    if (a9.containsKey(a10)) break block7;
                    a9.put(a10, 1);
                }
                catch (Exception a14) {}
            }
            int a15 = (Integer)a9.get(a10);
            a9.put(a10, a15 + 1);
        }
        int a16 = 0;
        Set set = a9.keySet();
        TreeSet a5 = new TreeSet(set);
        Iterator iterator = a6 = a5.iterator();
        while (iterator.hasNext()) {
            int a17 = (Integer)a6.next();
            int a18 = (Integer)a9.get(a17);
            a16 += a18;
            iterator = a6;
        }
        int a22 = 16;
        int a19 = 0;
        int a20 = a16 * a3 / 100;
        Iterator a7 = a5.iterator();
        while (a7.hasNext()) {
            int a21 = (Integer)a7.next();
            int a8 = (Integer)a9.get(a21);
            a19 += a8;
            if (a21 > a22) {
                a22 = a21;
            }
            if (a19 <= a20) continue;
            return a22;
        }
        return a22;
    }

    public void setMipmapLevels(int a) {
        a.mipmapLevels = a;
    }

    private ResourceLocation completeResourceLocation(ResourceLocation a, int a2) {
        ResourceLocation resourceLocation;
        TextureMap a3;
        if (a3.method1976(a)) {
            if (a2 == 0) {
                return new ResourceLocation(a.toString(), new StringBuilder().insert(0, a.getResourceDomain()).append(".png").toString());
            }
            return new ResourceLocation(a.toString(), new StringBuilder().insert(0, a.getResourceDomain()).append("mipmap").append(a2).append(".png").toString());
        }
        if (a2 == 0) {
            Object[] objectArray = new Object[3];
            objectArray[0] = a3.basePath;
            objectArray[1] = a.getResourceDomain();
            objectArray[2] = ".png";
            resourceLocation = new ResourceLocation(a.toString(), String.format("%s/%s%s", objectArray));
            return resourceLocation;
        }
        Object[] objectArray = new Object[4];
        objectArray[0] = a3.basePath;
        objectArray[1] = a.getResourceDomain();
        objectArray[2] = a2;
        objectArray[3] = ".png";
        resourceLocation = new ResourceLocation(a.toString(), String.format("%s/mipmaps/%s.%d%s", objectArray));
        return resourceLocation;
    }

    private boolean method1976(ResourceLocation a) {
        TextureMap a2;
        String a3 = a.getResourceDomain();
        return a2.method1977(a3);
    }

    public void updateAnimations() {
        TextureMap a;
        a.<clinit>();
    }

    private boolean method1977(String a) {
        String a2 = a.toLowerCase();
        if (a2.startsWith("mcpatcher/") || a2.startsWith("optifine/")) {
            return true;
        }
        return false;
    }

    public TextureAtlasSprite registerSprite(ResourceLocation a) {
        TextureMap a2;
        if (a == null) {
            throw new IllegalArgumentException("Location cannot be null!");
        }
        TextureAtlasSprite a3 = (TextureAtlasSprite)a2.mapUploadedSprites.get(a.getResourcePath());
        if (a3 == null && ReflectionUtil.class70812.method311()) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            a3 = (TextureAtlasSprite)ReflectionUtil.method2655(ReflectionUtil.class70812, objectArray);
        }
        if (a3 == null) {
            TextureAtlasSprite textureAtlasSprite = a3 = TextureAtlasSprite.makeAtlasSprite(a);
            a2.mapUploadedSprites.put(a.getResourcePath(), textureAtlasSprite);
            if (textureAtlasSprite instanceof TextureAtlasSprite && a3.getOriginX() < 0) {
                a3.setIconHeight(a2.mapUploadedSprites.size());
            }
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public void method1978(IResourceManager iResourceManager, Class1238 class1238) {
        void a;
        TextureMap a2;
        TextureMap textureMap = a2;
        textureMap.mapUploadedSprites.clear();
        class1238.method557(textureMap);
        if (textureMap.mipmapLevels >= 4) {
            TextureMap textureMap2 = a2;
            textureMap2.mipmapLevels = textureMap2.method1973(textureMap2.mapUploadedSprites, (IResourceManager)a);
            SystemInfo.method2536(new StringBuilder().insert(0, "Mipmap levels: ").append(a2.mipmapLevels).toString());
        }
        TextureMap textureMap3 = a2;
        textureMap3.initMissingImage();
        textureMap3();
        a2.loadTexture((IResourceManager)a);
    }

    public TextureAtlasSprite method1979(String a) {
        TextureMap a2;
        ResourceLocation a3 = new ResourceLocation(a);
        return (TextureAtlasSprite)a2.mapUploadedSprites.get(a3.getResourcePath());
    }

    private int method1980() {
        TextureMap a;
        int a2 = 1 << a.mipmapLevels;
        if (a2 < 16) {
            a2 = 16;
        }
        return a2;
    }

    public static void tick() {
        logger = LogManager.getLogger();
        LOCATION_MISSING_TEXTURE = new ResourceLocation("missingno");
        locationBlocksTexture = new ResourceLocation("textures/atlas/blocks.png");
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

    public TextureAtlasSprite method1981(String a) {
        TextureMap a2;
        TextureAtlasSprite a3 = (TextureAtlasSprite)a2.mapRegisteredSprites.get(a);
        if (a3 == null) {
            a3 = a2.missingImage;
        }
        return a3;
    }

    public TextureAtlasSprite getMissingSprite() {
        TextureMap a;
        return a.missingImage;
    }
}

