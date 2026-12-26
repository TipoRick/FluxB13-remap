/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

public final class S44PacketWorldBorder$Action
extends Enum {
    public static final /* enum */ S44PacketWorldBorder$Action SET_SIZE;
    public static final /* enum */ S44PacketWorldBorder$Action LERP_SIZE;
    public static final /* enum */ S44PacketWorldBorder$Action SET_CENTER;
    public static final /* enum */ S44PacketWorldBorder$Action INITIALIZE;
    public static final /* enum */ S44PacketWorldBorder$Action SET_WARNING_TIME;
    public static final /* enum */ S44PacketWorldBorder$Action SET_WARNING_BLOCKS;
    private static final S44PacketWorldBorder$Action[] $VALUES;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S44PacketWorldBorder$Action() {
        void var2_-1;
        void var1_-1;
        S44PacketWorldBorder$Action a;
    }

    public static S44PacketWorldBorder$Action valueOf(String a) {
        return Enum.valueOf(S44PacketWorldBorder$Action.class, a);
    }

    public static S44PacketWorldBorder$Action[] values() {
        return (S44PacketWorldBorder$Action[])$VALUES.clone();
    }

    static {
        SET_WARNING_TIME = new S44PacketWorldBorder$Action("SET_SIZE", 0);
        LERP_SIZE = new S44PacketWorldBorder$Action("LERP_SIZE", 1);
        SET_SIZE = new S44PacketWorldBorder$Action("SET_CENTER", 2);
        INITIALIZE = new S44PacketWorldBorder$Action("INITIALIZE", 3);
        SET_CENTER = new S44PacketWorldBorder$Action("SET_WARNING_TIME", 4);
        SET_WARNING_BLOCKS = new S44PacketWorldBorder$Action("SET_WARNING_BLOCKS", 5);
        S44PacketWorldBorder$Action[] s44PacketWorldBorder$ActionArray = new S44PacketWorldBorder$Action[6];
        s44PacketWorldBorder$ActionArray[0] = SET_WARNING_TIME;
        s44PacketWorldBorder$ActionArray[1] = LERP_SIZE;
        s44PacketWorldBorder$ActionArray[2] = SET_SIZE;
        s44PacketWorldBorder$ActionArray[3] = INITIALIZE;
        s44PacketWorldBorder$ActionArray[4] = SET_CENTER;
        s44PacketWorldBorder$ActionArray[5] = SET_WARNING_BLOCKS;
        $VALUES = s44PacketWorldBorder$ActionArray;
    }
}

