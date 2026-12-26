/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.commons.io.IOUtils
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessor;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler$2;
import net.minecraft.client.audio.SoundList;
import net.minecraft.client.audio.SoundList$SoundEntry;
import net.minecraft.client.audio.SoundListSerializer;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.client.audio.SoundRegistry;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.management.UserList$1;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.gen.structure.StructureVillagePieces$1;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SoundHandler
implements IResourceManagerReloadListener,
ITickable {
    private static final Logger logger;
    public static final SoundPoolEntry missing_sound;
    private static final ParameterizedType TYPE;
    private static final Gson GSON;
    private final SoundRegistry sndRegistry;
    private final SoundManager sndManager;
    private final IResourceManager mcResourceManager;

    public void playDelayedSound(ISound a, int a2) {
        SoundHandler a3;
        a3.sndManager.playDelayedSound(a, a2);
    }

    public SoundManager getSndManager() {
        SoundHandler a;
        return a.sndManager;
    }

    public static void pauseSounds() {
        logger = LogManager.getLogger();
        GSON = new GsonBuilder().registerTypeAdapter(SoundList.class, (Object)new SoundListSerializer()).create();
        TYPE = new UserList$1();
        missing_sound = new SoundPoolEntry(new ResourceLocation("meta:missing_sound"), 0.0, 0.0, false);
    }

    public Map getSoundMap(InputStream a) {
        try {
            Map a2 = (Map)GSON.fromJson((Reader)new InputStreamReader(a), (Type)TYPE);
            return a2;
        }
        finally {
            IOUtils.closeQuietly((InputStream)a);
        }
    }

    /*
     * WARNING - void declaration
     */
    public SoundHandler(IResourceManager iResourceManager, GameSettings gameSettings) {
        void a;
        SoundRegistry soundRegistry;
        SoundHandler a2;
        SoundHandler soundHandler = a2;
        SoundHandler soundHandler2 = a2;
        soundRegistry.clearMap();
        soundHandler.sndRegistry = soundRegistry;
        soundHandler.mcResourceManager = iResourceManager;
        SoundHandler soundHandler3 = a2;
        soundHandler.sndManager = new SoundManager(a2, (GameSettings)a);
    }

    public void setListener(EntityPlayer a, float a2) {
        SoundHandler a3;
        a3.sndManager.setListener(a, a2);
    }

    public boolean isSoundPlaying(ISound a) {
        SoundHandler a2;
        return a2.sndManager.isSoundPlaying(a);
    }

    public void playSound(ISound a) {
        SoundHandler a2;
        a2.sndManager.stopSound(a);
    }

    public static SoundRegistry access$000(SoundHandler a) {
        return a.sndRegistry;
    }

    public void stopSounds() {
        SoundHandler a;
        a.sndManager.reloadSoundSystem();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    private void loadSoundResource(ResourceLocation a, SoundList a2) {
        Iterator iterator;
        SoundEventAccessorComposite a32;
        SoundList soundList;
        SoundHandler a4;
        boolean a5 = !a4.sndRegistry.containsKey(a);
        if (!a5 && !a2.canReplaceExisting()) {
            SoundEventAccessorComposite soundEventAccessorComposite = (SoundEventAccessorComposite)a4.sndRegistry.getObject(a);
            soundList = a2;
        } else {
            if (!a5) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a;
                logger.debug("Replaced sound event location {}", objectArray);
            }
            a32 = new SoundEventAccessorComposite(a, 1.0, 1.0, a2.getSoundCategory());
            soundList = a2;
            a4.sndRegistry.registerSound(a32);
        }
        Iterator iterator2 = iterator = soundList.getSoundList().iterator();
        block10: while (iterator2.hasNext()) {
            SoundHandler$2 a62;
            SoundEventAccessorComposite soundEventAccessorComposite;
            SoundList$SoundEntry a7 = (SoundList$SoundEntry)iterator.next();
            String a8 = a7.getSoundEntryName();
            ResourceLocation a9 = new ResourceLocation(a8);
            String a10 = a8.contains(":") ? a9.toString() : a.toString();
            switch (StructureVillagePieces$1.field_176064_a[a7.getSoundEntryType().ordinal()]) {
                case 1: {
                    ResourceLocation a11 = new ResourceLocation(a10, "sounds/" + a9.getResourceDomain() + ".ogg");
                    InputStream a12 = null;
                    try {
                        a12 = a4.mcResourceManager.getResource(a11).getInputStream();
                    }
                    catch (FileNotFoundException a13) {
                        Object[] objectArray = new Object[2];
                        objectArray[0] = a11;
                        objectArray[1] = a;
                        logger.warn("File {} does not exist, cannot add it to event {}", objectArray);
                        iterator2 = iterator;
                        IOUtils.closeQuietly((InputStream)a12);
                        continue block10;
                    }
                    catch (IOException a14) {
                        logger.warn(new StringBuilder().insert(0, "Could not load sound file ").append(a11).append(", cannot add it to event ").append(a).toString(), (Throwable)a14);
                        iterator2 = iterator;
                        {
                            catch (Throwable throwable) {
                                IOUtils.closeQuietly(a12);
                                throw throwable;
                            }
                        }
                        IOUtils.closeQuietly((InputStream)a12);
                        continue block10;
                    }
                    IOUtils.closeQuietly((InputStream)a12);
                    SoundEventAccessor soundEventAccessor = new SoundEventAccessor(new SoundPoolEntry(a11, a7.getSoundEntryPitch(), a7.getSoundEntryVolume(), a7.isStreaming()), a7.getSoundEntryWeight());
                    soundEventAccessorComposite = a32;
                    break;
                }
                case 2: {
                    a62 = new SoundHandler$2(a4, a10, a7);
                    soundEventAccessorComposite = a32;
                    break;
                }
                default: {
                    throw new IllegalStateException("IN YOU FACE");
                }
            }
            soundEventAccessorComposite.addSoundToEventPool(a62);
            iterator2 = iterator;
        }
    }

    public SoundEventAccessorComposite getRandomSoundFromCategories(SoundCategory ... a) {
        SoundHandler a2;
        ArrayList a3 = Lists.newArrayList();
        for (ResourceLocation a4 : a2.sndRegistry.getKeys()) {
            SoundEventAccessorComposite a5 = (SoundEventAccessorComposite)a2.sndRegistry.getObject(a4);
            if (!ArrayUtils.contains((Object[])a, (Object)((Object)a5.getSoundCategory()))) continue;
            a3.add(a5);
        }
        if (a3.isEmpty()) {
            return null;
        }
        return (SoundEventAccessorComposite)a3.get(new Random().nextInt(a3.size()));
    }

    public void stopSound(ISound a) {
        SoundHandler a2;
        a2.sndManager.playSound(a);
    }

    public void unloadSounds() {
        SoundHandler a;
        a.sndManager.resumeAllSounds();
    }

    public SoundEventAccessorComposite getSound(ResourceLocation a) {
        SoundHandler a2;
        return (SoundEventAccessorComposite)a2.sndRegistry.getObject(a);
    }

    public void update() {
        SoundHandler a;
        a.sndManager.<clinit>();
    }

    public void setSoundLevel(SoundCategory a, float a2) {
        SoundHandler a3;
        if (a == SoundCategory.MASTER && a2 <= 0.0f) {
            a3.stopSounds();
        }
        a3.sndManager.setSoundCategoryVolume(a, a2);
    }

    public void resumeSounds() {
        SoundHandler a;
        a.sndManager.unloadSoundSystem();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        SoundHandler a;
        SoundHandler soundHandler = a;
        soundHandler.sndManager.updateAllSounds();
        soundHandler.sndRegistry();
        for (String a2 : iResourceManager.getResourceDomains()) {
            void a3;
            for (IResource a4 : a3.getAllResources(new ResourceLocation(a2, "sounds.json"))) {
                try {
                    Map a5 = a.getSoundMap(a4.getInputStream());
                    for (Map.Entry entry : a5.entrySet()) {
                        void a6;
                        a.loadSoundResource(new ResourceLocation(a2, (String)a6.getKey()), (SoundList)a6.getValue());
                    }
                }
                catch (RuntimeException a7) {
                    try {
                        logger.warn("Invalid sounds.json", (Throwable)a7);
                    }
                    catch (IOException iOException) {
                    }
                }
            }
            continue;
            {
                break;
            }
        }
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
}

