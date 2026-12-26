/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 *  io.netty.util.internal.ThreadLocalRandom
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.apache.logging.log4j.Marker
 *  org.apache.logging.log4j.MarkerManager
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.SoundSystemException
 *  paulscode.sound.codecs.CodecJOrbis
 *  paulscode.sound.libraries.LibraryLWJGLOpenAL
 */
package net.minecraft.client.audio;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import io.netty.util.internal.ThreadLocalRandom;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundManager$1;
import net.minecraft.client.audio.SoundManager$2;
import net.minecraft.client.audio.SoundManager$SoundSystemStarterThread;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemException;
import paulscode.sound.codecs.CodecJOrbis;
import paulscode.sound.libraries.LibraryLWJGLOpenAL;

public class SoundManager {
    private final Map playingSounds;
    private final List tickableSounds;
    private Map invPlayingSounds;
    private static final Logger logger;
    private final GameSettings options;
    private final Map playingSoundPoolEntries;
    private final Map delayedSounds;
    private static final Marker LOG_MARKER;
    private final SoundHandler sndHandler;
    private final Multimap categorySounds;
    private final Map playingSoundsStopTime = HashBiMap.create();
    private boolean loaded;
    private int playTime = 0;
    private SoundManager$SoundSystemStarterThread sndSystem;

    private static URL getURLForSoundResource(ResourceLocation a) {
        Object[] objectArray = new Object[3];
        objectArray[0] = "mcsounddomain";
        objectArray[1] = a.toString();
        objectArray[2] = a.getResourceDomain();
        String a2 = String.format("%s:%s:%s", objectArray);
        SoundManager$2 a3 = new SoundManager$2(a);
        try {
            return new URL((URL)null, a2, a3);
        }
        catch (MalformedURLException a4) {
            throw new Error("TODO: Sanely handle url exception! :D");
        }
    }

    public void reloadSoundSystem() {
        SoundManager a;
        if (a.loaded) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.playingSoundsStopTime.keySet().iterator();
            while (iterator2.hasNext()) {
                String a2 = (String)iterator.next();
                iterator2 = iterator;
                a.sndSystem.stop(a2);
            }
            SoundManager soundManager = a;
            soundManager.playingSoundsStopTime.clear();
            soundManager.playingSoundPoolEntries.clear();
            soundManager.tickableSounds.clear();
            soundManager.categorySounds.clear();
            soundManager.invPlayingSounds.clear();
            soundManager.delayedSounds.clear();
        }
    }

    public SoundManager(SoundHandler a, GameSettings a2) {
        SoundManager a3;
        a3.playingSounds = ((BiMap)a3.playingSoundsStopTime).inverse();
        SoundManager soundManager = a3;
        SoundManager soundManager2 = a3;
        soundManager2.invPlayingSounds = Maps.newHashMap();
        soundManager2.categorySounds = HashMultimap.create();
        soundManager2.tickableSounds = Lists.newArrayList();
        soundManager2.playingSoundPoolEntries = Maps.newHashMap();
        soundManager2.delayedSounds = Maps.newHashMap();
        soundManager.sndHandler = a;
        soundManager.options = a2;
        try {
            SoundSystemConfig.addLibrary(LibraryLWJGLOpenAL.class);
            SoundSystemConfig.setCodec((String)"ogg", CodecJOrbis.class);
            return;
        }
        catch (SoundSystemException a4) {
            logger.error(LOG_MARKER, "Error linking with the LibraryJavaSound plug-in", (Throwable)a4);
            return;
        }
    }

    public static SoundManager$SoundSystemStarterThread access$102(SoundManager a, SoundManager$SoundSystemStarterThread a2) {
        a.sndSystem = a2;
        return a.sndSystem;
    }

    public void setListener(EntityPlayer a, float a2) {
        SoundManager a3;
        if (a3.loaded && a != null) {
            EntityPlayer entityPlayer = a;
            EntityPlayer entityPlayer2 = a;
            float a4 = entityPlayer.newRotationPitch + (entityPlayer2.isJumping - a.newRotationPitch) * a2;
            EntityPlayer entityPlayer3 = a;
            float a5 = entityPlayer.newPosY + (entityPlayer3.experienceTotal - entityPlayer3.newPosY) * a2;
            reference var5_5 = entityPlayer2.inventoryContainer + (a.movedDistance - a.inventoryContainer) * (double)a2;
            double a7 = entityPlayer.moveForward + (a.renderOffsetY - a.moveForward) * (double)a2 + (double)a.getAbsorptionAmount();
            double a8 = entityPlayer.landMovementFactor + (a.limbSwingAmount - a.landMovementFactor) * (double)a2;
            float a9 = MathHelper.sqrt_float((a5 + 90.0f) * ((float)Math.PI / 180));
            float a10 = MathHelper.cos((a5 + 90.0f) * ((float)Math.PI / 180));
            float a11 = MathHelper.sqrt_float(-a4 * ((float)Math.PI / 180));
            float a12 = MathHelper.cos(-a4 * ((float)Math.PI / 180));
            float a13 = MathHelper.sqrt_float((-a4 + 90.0f) * ((float)Math.PI / 180));
            float a14 = MathHelper.cos((-a4 + 90.0f) * ((float)Math.PI / 180));
            float a15 = a9 * a11;
            float a16 = a10 * a11;
            float a17 = a9 * a13;
            float a18 = a10 * a13;
            a3.sndSystem.setListenerPosition((float)var5_5, (float)a7, (float)a8);
            a3.sndSystem.setListenerOrientation(a15, a12, a16, a17, a14, a18);
        }
    }

    public static GameSettings access$400(SoundManager a) {
        return a.options;
    }

    public void stopSound(ISound a) {
        String a2;
        SoundManager a3;
        if (a3.loaded && (a2 = (String)a3.playingSounds.get(a)) != null) {
            a3.sndSystem.stop(a2);
        }
    }

    public void playSound(ISound a) {
        SoundManager a2;
        if (a2.loaded) {
            if (a2.sndSystem.getMasterVolume() <= 0.0f) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a.getSoundLocation();
                logger.debug(LOG_MARKER, "Skipped playing soundEvent: {}, master volume was zero", objectArray);
                return;
            }
            SoundEventAccessorComposite a3 = a2.sndHandler.getSound(a.getSoundLocation());
            if (a3 == null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a.getSoundLocation();
                logger.warn(LOG_MARKER, "Unable to play unknown soundEvent: {}", objectArray);
                return;
            }
            SoundPoolEntry a4 = a3.cloneEntry();
            if (a4 == SoundHandler.missing_sound) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a3.getSoundEventLocation();
                logger.warn(LOG_MARKER, "Unable to play empty soundEvent: {}", objectArray);
                return;
            }
            float a5 = a.getXPosF();
            float a6 = 16.0f;
            if (a5 > 1.0f) {
                a6 *= a5;
            }
            SoundCategory a7 = a3.getSoundCategory();
            SoundManager soundManager = a2;
            ISound iSound = a;
            float a8 = soundManager.getNormalizedVolume(iSound, a4, a7);
            SoundPoolEntry soundPoolEntry = a4;
            double a9 = soundManager.getNormalizedPitch(iSound, soundPoolEntry);
            ResourceLocation a10 = soundPoolEntry.getSoundPoolEntryLocation();
            if (a8 == 0.0f) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a10;
                logger.debug(LOG_MARKER, "Skipped playing sound {}, volume was zero.", objectArray);
                return;
            }
            boolean a11 = a.canRepeat() && a.getRepeatDelay() == 0;
            String a12 = MathHelper.getRandomUuid((Random)ThreadLocalRandom.current()).toString();
            SoundManager soundManager2 = a2;
            if (a4.isStreamingSound()) {
                soundManager2.sndSystem.newStreamingSource(false, a12, SoundManager.getURLForSoundResource(a10), a10.getResourcePath(), a11, a.getYPosF(), a.getZPosF(), a.getVolume(), a.getAttenuationType().getTypeInt(), a6);
            } else {
                soundManager2.sndSystem.newSource(false, a12, SoundManager.getURLForSoundResource(a10), a10.getResourcePath(), a11, a.getYPosF(), a.getZPosF(), a.getVolume(), a.getAttenuationType().getTypeInt(), a6);
            }
            Object[] objectArray = new Object[3];
            objectArray[0] = a4.getSoundPoolEntryLocation();
            objectArray[1] = a3.getSoundEventLocation();
            objectArray[2] = a12;
            logger.debug(LOG_MARKER, "Playing sound {} for event {} as channel {}", objectArray);
            SoundManager soundManager3 = a2;
            soundManager3.sndSystem.setPitch(a12, (float)a9);
            soundManager3.sndSystem.setVolume(a12, a8);
            soundManager3.sndSystem.play(a12);
            soundManager3.delayedSounds.put(a12, a2.playTime + 20);
            a2.playingSoundsStopTime.put(a12, a);
            a2.invPlayingSounds.put(a, a4);
            if (a7 != SoundCategory.MASTER) {
                a2.categorySounds.put((Object)a7, (Object)a12);
            }
            if (a instanceof ITickableSound) {
                a2.tickableSounds.add((ITickableSound)a);
            }
        }
    }

    public void loadSoundSystem() {
        SoundManager a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.playingSoundsStopTime.keySet().iterator();
        while (iterator2.hasNext()) {
            String a2 = (String)iterator.next();
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            logger.debug(LOG_MARKER, "Resuming channel {}", objectArray);
            iterator2 = iterator;
            a.sndSystem.play(a2);
        }
    }

    public static SoundManager$SoundSystemStarterThread access$100(SoundManager a) {
        return a.sndSystem;
    }

    public boolean isSoundPlaying(ISound a) {
        SoundManager a2;
        if (!a2.loaded) {
            return false;
        }
        String a3 = (String)a2.playingSounds.get(a);
        if (a3 == null) {
            return false;
        }
        if (a2.sndSystem.playing(a3) || a2.delayedSounds.containsKey(a3) && (Integer)a2.delayedSounds.get(a3) <= a2.playTime) {
            return true;
        }
        return false;
    }

    private float getNormalizedVolume(ISound a, SoundPoolEntry a2, SoundCategory a3) {
        SoundManager a4;
        return (float)MathHelper.func_181160_c((double)a.getXPosF() * a2.getVolume(), 0.0, 1.0) * a4.getSoundCategoryVolume(a3);
    }

    private float getNormalizedPitch(ISound a, SoundPoolEntry a2) {
        return (float)MathHelper.func_181160_c((double)a.getPitch() * a2.getPitch(), 0.5, 2.0);
    }

    public static Logger access$000() {
        return logger;
    }

    public void unloadSoundSystem() {
        SoundManager a;
        if (a.loaded) {
            SoundManager soundManager = a;
            soundManager.reloadSoundSystem();
            soundManager.sndSystem.cleanup();
            soundManager.loaded = false;
        }
    }

    private synchronized void stopAllSounds() {
        SoundManager a;
        if (!a.loaded) {
            try {
                new Thread(new SoundManager$1(a), "Sound Library Loader").start();
                return;
            }
            catch (RuntimeException a2) {
                logger.error(LOG_MARKER, "Error starting SoundSystem. Turning off sounds & music", (Throwable)a2);
                SoundManager soundManager = a;
                soundManager.options.setSoundLevel(SoundCategory.MASTER, 0.0f);
                soundManager.options.loadOptions();
            }
        }
    }

    public void updateAllSounds() {
        SoundManager a;
        SoundManager soundManager = a;
        soundManager.unloadSoundSystem();
        soundManager.stopAllSounds();
    }

    public static void pauseAllSounds() {
        LOG_MARKER = MarkerManager.getMarker((String)"SOUNDS");
        logger = LogManager.getLogger();
    }

    public static boolean access$302(SoundManager a, boolean a2) {
        a.loaded = a2;
        return a.loaded;
    }

    public void playDelayedSound(ISound a, int a2) {
        SoundManager a3;
        a3.playingSoundPoolEntries.put(a, a3.playTime + a2);
    }

    public void resumeAllSounds() {
        SoundManager a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.playingSoundsStopTime.keySet().iterator();
        while (iterator2.hasNext()) {
            String a2 = (String)iterator.next();
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            logger.debug(LOG_MARKER, "Pausing channel {}", objectArray);
            iterator2 = iterator;
            a.sndSystem.pause(a2);
        }
    }

    public void setSoundCategoryVolume(SoundCategory a, float a2) {
        SoundManager a3;
        if (a3.loaded) {
            if (a == SoundCategory.MASTER) {
                a3.sndSystem.setMasterVolume(a2);
                return;
            }
            for (String a4 : a3.categorySounds.get((Object)a)) {
                float f;
                ISound a5 = (ISound)a3.playingSoundsStopTime.get(a4);
                SoundManager soundManager = a3;
                float a6 = soundManager.getNormalizedVolume(a5, (SoundPoolEntry)soundManager.invPlayingSounds.get(a5), a);
                if (f <= 0.0f) {
                    a3.stopSound(a5);
                    continue;
                }
                a3.sndSystem.setVolume(a4, a6);
            }
        }
    }

    public static Marker access$500() {
        return LOG_MARKER;
    }

    private float getSoundCategoryVolume(SoundCategory a) {
        if (a != null && a != SoundCategory.MASTER) {
            SoundManager a2;
            return a2.options.getSoundLevel(a);
        }
        return 1.0f;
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

