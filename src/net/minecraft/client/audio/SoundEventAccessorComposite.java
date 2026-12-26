/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.audio;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.util.ResourceLocation;

public class SoundEventAccessorComposite
implements ISoundEventAccessor {
    private final List soundPool;
    private final SoundCategory category;
    private final ResourceLocation soundLocation;
    private double eventPitch;
    private double eventVolume;
    private final Random rnd;

    /*
     * WARNING - void declaration
     */
    public SoundEventAccessorComposite(ResourceLocation resourceLocation, double d, double d2, SoundCategory soundCategory) {
        void a;
        void a2;
        void a3;
        SoundEventAccessorComposite a4;
        SoundEventAccessorComposite soundEventAccessorComposite = a4;
        SoundEventAccessorComposite soundEventAccessorComposite2 = a4;
        a4.soundPool = Lists.newArrayList();
        SoundEventAccessorComposite soundEventAccessorComposite3 = a4;
        soundEventAccessorComposite3.rnd = new Random();
        soundEventAccessorComposite2.soundLocation = a3;
        soundEventAccessorComposite2.eventVolume = a2;
        soundEventAccessorComposite.eventPitch = a;
        soundEventAccessorComposite.category = soundCategory;
    }

    @Override
    public SoundPoolEntry cloneEntry() {
        SoundEventAccessorComposite a;
        SoundEventAccessorComposite soundEventAccessorComposite = a;
        int a2 = soundEventAccessorComposite.getWeight();
        if (!soundEventAccessorComposite.soundPool.isEmpty() && a2 != 0) {
            SoundEventAccessorComposite soundEventAccessorComposite2 = a;
            int a3 = soundEventAccessorComposite2.rnd.nextInt(a2);
            for (ISoundEventAccessor a4 : soundEventAccessorComposite2.soundPool) {
                if ((a3 -= a4.getWeight()) >= 0) continue;
                SoundPoolEntry soundPoolEntry = (SoundPoolEntry)a4.cloneEntry();
                soundPoolEntry.setPitch(soundPoolEntry.getPitch() * a.eventPitch);
                soundPoolEntry.setVolume(soundPoolEntry.getVolume() * a.eventVolume);
                return soundPoolEntry;
            }
            return SoundHandler.missing_sound;
        }
        return SoundHandler.missing_sound;
    }

    public void addSoundToEventPool(ISoundEventAccessor a) {
        SoundEventAccessorComposite a2;
        a2.soundPool.add(a);
    }

    @Override
    public int getWeight() {
        SoundEventAccessorComposite a;
        Iterator iterator;
        int a2 = 0;
        Iterator iterator2 = iterator = a.soundPool.iterator();
        while (iterator2.hasNext()) {
            ISoundEventAccessor a3 = (ISoundEventAccessor)iterator.next();
            a2 += a3.getWeight();
            iterator2 = iterator;
        }
        return a2;
    }

    public ResourceLocation getSoundEventLocation() {
        SoundEventAccessorComposite a;
        return a.soundLocation;
    }

    public SoundCategory getSoundCategory() {
        SoundEventAccessorComposite a;
        return a.category;
    }
}

