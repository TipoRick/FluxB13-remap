/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

public final class SoundList$SoundEntry$Type
extends Enum {
    private final String field_148583_c;
    private static final SoundList$SoundEntry$Type[] $VALUES;
    public static final /* enum */ SoundList$SoundEntry$Type FILE;
    public static final /* enum */ SoundList$SoundEntry$Type SOUND_EVENT;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SoundList$SoundEntry$Type() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        SoundList$SoundEntry$Type a;
        a.field_148583_c = var3_2;
    }

    public static SoundList$SoundEntry$Type valueOf(String a) {
        return Enum.valueOf(SoundList$SoundEntry$Type.class, a);
    }

    static {
        SOUND_EVENT = new SoundList$SoundEntry$Type("FILE", 0, "file");
        FILE = new SoundList$SoundEntry$Type("SOUND_EVENT", 1, "event");
        SoundList$SoundEntry$Type[] soundList$SoundEntry$TypeArray = new SoundList$SoundEntry$Type[2];
        soundList$SoundEntry$TypeArray[0] = SOUND_EVENT;
        soundList$SoundEntry$TypeArray[1] = FILE;
        $VALUES = soundList$SoundEntry$TypeArray;
    }

    public static SoundList$SoundEntry$Type[] values() {
        return (SoundList$SoundEntry$Type[])$VALUES.clone();
    }

    public static SoundList$SoundEntry$Type getType(String a) {
        int n;
        SoundList$SoundEntry$Type[] soundList$SoundEntry$TypeArray = SoundList$SoundEntry$Type.values();
        int n2 = soundList$SoundEntry$TypeArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            SoundList$SoundEntry$Type a2 = soundList$SoundEntry$TypeArray[n];
            if (a2.field_148583_c.equals(a)) {
                return a2;
            }
            n3 = ++n;
        }
        return null;
    }
}

