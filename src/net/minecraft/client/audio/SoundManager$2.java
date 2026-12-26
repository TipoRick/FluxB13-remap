/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import net.minecraft.client.audio.SoundManager$2$1;
import net.minecraft.util.ResourceLocation;

public final class SoundManager$2
extends URLStreamHandler {
    public final ResourceLocation field_148592_a;

    public SoundManager$2(ResourceLocation resourceLocation) {
        SoundManager$2 a;
        a.field_148592_a = resourceLocation;
    }

    @Override
    public URLConnection openConnection(URL a) {
        SoundManager$2 a2;
        return new SoundManager$2$1(a2, a);
    }
}

