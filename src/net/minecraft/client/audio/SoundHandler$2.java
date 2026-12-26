/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.SoundEventAccessorComposite;
import net.minecraft.client.audio.SoundHandler;
import net.minecraft.client.audio.SoundList$SoundEntry;
import net.minecraft.client.audio.SoundPoolEntry;
import net.minecraft.util.ResourceLocation;

public class SoundHandler$2
implements ISoundEventAccessor {
    public final SoundList$SoundEntry field_148725_c;
    public final ResourceLocation field_148726_a;
    public final String field_148724_b;
    public final SoundHandler field_148723_d;

    @Override
    public SoundPoolEntry cloneEntry() {
        SoundHandler$2 a;
        SoundEventAccessorComposite a2 = (SoundEventAccessorComposite)SoundHandler.access$000(a.field_148723_d).getObject(a.field_148726_a);
        if (a2 == null) {
            return SoundHandler.missing_sound;
        }
        return a2.cloneEntry();
    }

    @Override
    public int getWeight() {
        SoundHandler$2 a;
        SoundEventAccessorComposite a2 = (SoundEventAccessorComposite)SoundHandler.access$000(a.field_148723_d).getObject(a.field_148726_a);
        if (a2 == null) {
            return 0;
        }
        return a2.getWeight();
    }

    public SoundHandler$2(SoundHandler soundHandler, String string, SoundList$SoundEntry soundList$SoundEntry) {
        SoundHandler$2 a;
        this.field_148723_d = soundHandler;
        this.field_148724_b = string;
        this.field_148725_c = soundList$SoundEntry;
        SoundHandler$2 soundHandler$2 = this;
        a.field_148726_a = new ResourceLocation(a.field_148724_b, a.field_148725_c.getSoundEntryName());
    }
}

