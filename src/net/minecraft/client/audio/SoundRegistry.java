/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.audio;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.util.RegistrySimple;

public class SoundRegistry
extends RegistrySimple {
    private Map soundRegistry;

    public void registerSound(SoundEventAccessorComposite a) {
        SoundRegistry a2;
        a2.putObject(a.getSoundEventLocation(), a);
    }

    public SoundRegistry() {
        SoundRegistry a;
        a.soundRegistry.clear();
    }

    public void clearMap() {
        SoundRegistry a;
        super.<clinit>();
    }

    @Override
    public Map createUnderlyingMap() {
        SoundRegistry a;
        a.soundRegistry = Maps.newHashMap();
        return a.soundRegistry;
    }
}

