/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

public final class S3CPacketUpdateScore$Action
extends Enum {
    public static final /* enum */ S3CPacketUpdateScore$Action CHANGE = new S3CPacketUpdateScore$Action("CHANGE", 0);
    public static final /* enum */ S3CPacketUpdateScore$Action REMOVE = new S3CPacketUpdateScore$Action("REMOVE", 1);
    private static final S3CPacketUpdateScore$Action[] $VALUES;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S3CPacketUpdateScore$Action() {
        void var2_-1;
        void var1_-1;
        S3CPacketUpdateScore$Action a;
    }

    public static S3CPacketUpdateScore$Action[] values() {
        return (S3CPacketUpdateScore$Action[])$VALUES.clone();
    }

    public static S3CPacketUpdateScore$Action valueOf(String a) {
        return Enum.valueOf(S3CPacketUpdateScore$Action.class, a);
    }

    static {
        S3CPacketUpdateScore$Action[] s3CPacketUpdateScore$ActionArray = new S3CPacketUpdateScore$Action[2];
        s3CPacketUpdateScore$ActionArray[0] = CHANGE;
        s3CPacketUpdateScore$ActionArray[1] = REMOVE;
        $VALUES = s3CPacketUpdateScore$ActionArray;
    }
}

