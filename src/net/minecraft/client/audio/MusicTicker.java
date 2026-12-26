/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.MusicTicker$MusicType;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.renderer.texture.ITickable;
import net.minecraft.util.MathHelper;

public class MusicTicker
implements ITickable {
    private final Minecraft mc;
    private ISound currentMusic;
    private final Random rand;
    private int timeUntilNextMusic;

    public void update() {
        MusicTicker a;
        MusicTicker musicTicker = a;
        MusicTicker$MusicType a2 = musicTicker.mc.getAmbientMusicType();
        if (musicTicker.currentMusic != null) {
            if (!a2.getMusicLocation().equals(a.currentMusic.getSoundLocation())) {
                MusicTicker musicTicker2 = a;
                musicTicker2.mc.getSoundHandler().playSound(a.currentMusic);
                a.timeUntilNextMusic = MathHelper.getRandomIntegerInRange(musicTicker2.rand, 0, a2.getMaxDelay() / 2);
            }
            if (!a.mc.getSoundHandler().isSoundPlaying(a.currentMusic)) {
                a.currentMusic = null;
                a.timeUntilNextMusic = Math.min(MathHelper.getRandomIntegerInRange(a.rand, a2.getMaxDelay(), a2.getMinDelay()), a.timeUntilNextMusic);
            }
        }
        if (a.currentMusic == null) {
            int n = a.timeUntilNextMusic;
            a.timeUntilNextMusic = n - 1;
            if (n <= 0) {
                a.func_181558_a(a2);
            }
        }
    }

    public MusicTicker(Minecraft minecraft) {
        MusicTicker a;
        MusicTicker musicTicker = a;
        MusicTicker musicTicker2 = a;
        musicTicker2.rand = new Random();
        musicTicker.timeUntilNextMusic = 100;
        musicTicker.mc = minecraft;
    }

    /*
     * WARNING - void declaration
     */
    public void func_181558_a(MusicTicker$MusicType musicTicker$MusicType) {
        MusicTicker a;
        void a2;
        a.currentMusic = PositionedSoundRecord.create(a2.getMusicLocation());
        a.mc.getSoundHandler().stopSound(a.currentMusic);
        a.timeUntilNextMusic = Integer.MAX_VALUE;
    }

    public void func_181557_a() {
        MusicTicker a;
        if (a.currentMusic != null) {
            MusicTicker musicTicker = a;
            a.mc.getSoundHandler().playSound(a.currentMusic);
            musicTicker.currentMusic = null;
            musicTicker.timeUntilNextMusic = 0;
        }
    }
}

