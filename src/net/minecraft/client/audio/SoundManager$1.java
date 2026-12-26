/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.SoundSystemLogger
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundManager$1$1;
import net.minecraft.client.audio.SoundManager$SoundSystemStarterThread;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.SoundSystemLogger;

public class SoundManager$1
implements Runnable {
    public final SoundManager field_148631_a;

    @Override
    public void run() {
        SoundManager$1 a;
        SoundSystemConfig.setLogger((SoundSystemLogger)new SoundManager$1$1(a));
        SoundManager soundManager = a.field_148631_a;
        SoundManager soundManager2 = a.field_148631_a;
        soundManager2.getClass();
        SoundManager.access$102(soundManager, new SoundManager$SoundSystemStarterThread(soundManager2, null));
        SoundManager.access$302(a.field_148631_a, true);
        SoundManager.access$100(a.field_148631_a).setMasterVolume(SoundManager.access$400(a.field_148631_a).getSoundLevel(SoundCategory.MASTER));
        SoundManager.access$000().info(SoundManager.access$500(), "Sound engine started");
    }

    public SoundManager$1(SoundManager a) {
        SoundManager$1 a2;
        a2.field_148631_a = a;
    }
}

