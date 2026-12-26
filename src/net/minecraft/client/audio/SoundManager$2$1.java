/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.SoundManager$2;

public class SoundManager$2$1
extends URLConnection {
    public final SoundManager$2 field_148593_a;

    @Override
    public void connect() throws IOException {
    }

    @Override
    public InputStream getInputStream() throws IOException {
        SoundManager$2$1 a;
        return Minecraft.getMinecraft().getResourceManager().getResource(a.field_148593_a.field_148592_a).getInputStream();
    }

    /*
     * WARNING - void declaration
     */
    public SoundManager$2$1(SoundManager$2 soundManager$2, URL uRL) {
        SoundManager$2$1 a;
        void a2;
        a.field_148593_a = a2;
        super(uRL);
    }
}

