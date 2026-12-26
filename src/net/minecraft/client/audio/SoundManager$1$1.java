/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  paulscode.sound.SoundSystemLogger
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.SoundManager;
import net.minecraft.client.audio.SoundManager$1;
import paulscode.sound.SoundSystemLogger;

public class SoundManager$1$1
extends SoundSystemLogger {
    public final SoundManager$1 field_177950_a;

    public void importantMessage(String a, int a2) {
        if (!a.isEmpty()) {
            SoundManager.access$000().warn(a);
        }
    }

    public SoundManager$1$1(SoundManager$1 a) {
        SoundManager$1$1 a2;
        a2.field_177950_a = a;
    }

    public void message(String a, int a2) {
        if (!a.isEmpty()) {
            SoundManager.access$000().info(a);
        }
    }

    public void errorMessage(String a, String a2, int a3) {
        if (!a2.isEmpty()) {
            SoundManager.access$000().error(new StringBuilder().insert(0, "Error in class '").append(a).append("'").toString());
            SoundManager.access$000().error(a2);
        }
    }
}

