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
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.ITickableTextureObject;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager$1;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ITickable;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1893;
import today.flux.utility.SystemInfo;

public class TextureManager
implements ITickable,
IResourceManagerReloadListener {
    private final Map mapTextureObjects;
    private final List listTickables;
    private final Map mapTextureCounters;
    private IResourceManager theResourceManager;
    private static final Logger logger;

    public TextureManager(IResourceManager iResourceManager) {
        TextureManager a;
        TextureManager textureManager = a;
        a.mapTextureCounters = Maps.newHashMap();
        textureManager.listTickables = Lists.newArrayList();
        textureManager.mapTextureObjects = Maps.newHashMap();
        textureManager.theResourceManager = iResourceManager;
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        Iterator iterator;
        Object a2;
        TextureManager a3;
        SystemInfo.method2513("*** Reloading textures ***");
        SystemInfo.method2536(new StringBuilder().insert(0, "Resource packs: ").append(SystemInfo.method2489()).toString());
        Iterator a4 = a3.mapTextureCounters.keySet().iterator();
        while (a4.hasNext()) {
            ResourceLocation a5 = (ResourceLocation)a4.next();
            if (!a5.getResourceDomain().startsWith("mcpatcher/")) continue;
            a2 = (ITextureObject)a3.mapTextureCounters.get(a5);
            if (a2 instanceof AbstractTexture) {
                ((AbstractTexture)a2)();
            }
            a4.remove();
        }
        Iterator iterator2 = iterator = a3.mapTextureCounters.entrySet().iterator();
        while (iterator2.hasNext()) {
            a2 = iterator.next();
            a3.loadTexture((ResourceLocation)a2.getKey(), (ITextureObject)((Map.Entry)a2).getValue());
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean loadTexture(ResourceLocation a, ITextureObject a2) {
        TextureManager textureManager;
        TextureManager a3;
        boolean a4 = true;
        ITextureObject a5 = a2;
        try {
            a2.loadTexture(a3.theResourceManager);
            textureManager = a3;
        }
        catch (IOException a6) {
            logger.warn(new StringBuilder().insert(0, "Failed to load texture: ").append(a).toString(), (Throwable)a6);
            a5 = TextureUtil.missingTexture;
            TextureManager textureManager2 = a3;
            textureManager = textureManager2;
            textureManager2.mapTextureCounters.put(a, a5);
            a4 = false;
        }
        catch (Throwable a7) {
            void a8;
            CrashReport a9 = CrashReport.makeCrashReport(a7, "Registering texture");
            CrashReportCategory crashReportCategory = a9.makeCategory("Resource location being registered");
            void v2 = a8;
            v2.addCrashSection("Resource location", a);
            v2.addCrashSectionCallable("Texture object class", new TextureManager$1(a3, a2));
            throw new ReportedException(a9);
        }
        textureManager.mapTextureCounters.put(a, a5);
        return a4;
    }

    public static void tick() {
        logger = LogManager.getLogger();
    }

    public boolean loadTickableTexture(ResourceLocation a, ITickableTextureObject a2) {
        TextureManager a3;
        if (a3.loadTexture(a, a2)) {
            a3.listTickables.add(a2);
            return true;
        }
        return false;
    }

    public ResourceLocation getDynamicTextureLocation(String a, DynamicTexture a2) {
        ResourceLocation a3;
        TextureManager textureManager;
        TextureManager a4;
        Integer a5 = (Integer)a4.mapTextureObjects.get(a);
        if (a5 == null) {
            a5 = 1;
            textureManager = a4;
        } else {
            a5 = a5 + 1;
            textureManager = a4;
        }
        textureManager.mapTextureObjects.put(a, a5);
        Object[] objectArray = new Object[2];
        objectArray[0] = a;
        objectArray[1] = a5;
        ResourceLocation resourceLocation = a3 = new ResourceLocation(String.format("dynamic/%s_%d", objectArray));
        a4.loadTexture(resourceLocation, a2);
        return resourceLocation;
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

    public void bindTexture(ResourceLocation a) {
        TextureManager a2;
        ITextureObject a3 = a2.getTexture(a);
        if (a3 != null) {
            TextureUtil.deleteTexture(a3.getGlTextureId());
        }
    }

    public ITextureObject getTexture(ResourceLocation a) {
        TextureManager a2;
        return (ITextureObject)a2.mapTextureCounters.get(a);
    }

    public void deleteTexture(ResourceLocation a) {
        TextureManager a2;
        ITextureObject a3;
        if (SystemInfo.method2503()) {
            a = Class1893.method2453(a);
        }
        if ((a3 = (ITextureObject)a2.mapTextureCounters.get(a)) == null) {
            a3 = new SimpleTexture(a);
            a2.loadTexture(a, a3);
        }
        TextureUtil.bindTexture(a3.getGlTextureId());
    }
}

