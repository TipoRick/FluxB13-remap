/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  paulscode.sound.SoundSystem
 *  paulscode.sound.SoundSystemConfig
 *  paulscode.sound.Source
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundManager$1;
import paulscode.sound.SoundSystem;
import paulscode.sound.SoundSystemConfig;
import paulscode.sound.Source;

public class SoundManager$SoundSystemStarterThread
extends SoundSystem {
    public final SoundManager field_148591_a;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean playing(String a) {
        Object object = SoundSystemConfig.THREAD_SYNC;
        synchronized (object) {
            Object object2;
            boolean bl;
            SoundManager$SoundSystemStarterThread a2;
            if (a2.soundLibrary == null) {
                return false;
            }
            Source a3 = (Source)a2.soundLibrary.getSources().get(a);
            if (a3 == null) {
                bl = false;
                object2 = object;
            } else if (a3.playing() || a3.paused() || a3.preLoad) {
                bl = true;
                object2 = object;
            } else {
                bl = false;
                object2 = object;
            }
            // ** MonitorExit[v1] (shouldn't be in output)
            return bl;
        }
    }

    private SoundManager$SoundSystemStarterThread(SoundManager a) {
        SoundManager$SoundSystemStarterThread a2;
        a2.field_148591_a = a;
    }

    public SoundManager$SoundSystemStarterThread(SoundManager a, SoundManager$1 a2) {
        a3(a);
        SoundManager$SoundSystemStarterThread a3;
    }
}

