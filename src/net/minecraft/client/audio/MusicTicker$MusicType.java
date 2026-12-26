/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public final class MusicTicker$MusicType
extends Enum {
    public static final /* enum */ MusicTicker$MusicType MENU;
    public static final /* enum */ MusicTicker$MusicType GAME;
    public static final /* enum */ MusicTicker$MusicType CREATIVE;
    private final int minDelay;
    public static final /* enum */ MusicTicker$MusicType CREDITS;
    private final ResourceLocation musicLocation;
    private final int maxDelay;
    public static final /* enum */ MusicTicker$MusicType NETHER;
    public static final /* enum */ MusicTicker$MusicType END_BOSS;
    public static final /* enum */ MusicTicker$MusicType END;
    private static final MusicTicker$MusicType[] $VALUES;

    static {
        NETHER = new MusicTicker$MusicType("MENU", 0, new ResourceLocation("minecraft:music.menu"), 20, 600);
        END_BOSS = new MusicTicker$MusicType("GAME", 1, new ResourceLocation("minecraft:music.game"), 12000, 24000);
        GAME = new MusicTicker$MusicType("CREATIVE", 2, new ResourceLocation("minecraft:music.game.creative"), 1200, 3600);
        CREATIVE = new MusicTicker$MusicType("CREDITS", 3, new ResourceLocation("minecraft:music.game.end.credits"), Integer.MAX_VALUE, Integer.MAX_VALUE);
        END = new MusicTicker$MusicType("NETHER", 4, new ResourceLocation("minecraft:music.game.nether"), 1200, 3600);
        MENU = new MusicTicker$MusicType("END_BOSS", 5, new ResourceLocation("minecraft:music.game.end.dragon"), 0, 0);
        CREDITS = new MusicTicker$MusicType("END", 6, new ResourceLocation("minecraft:music.game.end"), 6000, 24000);
        MusicTicker$MusicType[] musicTicker$MusicTypeArray = new MusicTicker$MusicType[7];
        musicTicker$MusicTypeArray[0] = NETHER;
        musicTicker$MusicTypeArray[1] = END_BOSS;
        musicTicker$MusicTypeArray[2] = GAME;
        musicTicker$MusicTypeArray[3] = CREATIVE;
        musicTicker$MusicTypeArray[4] = END;
        musicTicker$MusicTypeArray[5] = MENU;
        musicTicker$MusicTypeArray[6] = CREDITS;
        $VALUES = musicTicker$MusicTypeArray;
    }

    public int getMinDelay() {
        MusicTicker$MusicType a;
        return a.minDelay;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MusicTicker$MusicType(int n) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        MusicTicker$MusicType a3;
        MusicTicker$MusicType musicTicker$MusicType = a3;
        a3.musicLocation = a2;
        musicTicker$MusicType.maxDelay = a;
        musicTicker$MusicType.minDelay = var5_3;
    }

    public static MusicTicker$MusicType valueOf(String a) {
        return Enum.valueOf(MusicTicker$MusicType.class, a);
    }

    public int getMaxDelay() {
        MusicTicker$MusicType a;
        return a.maxDelay;
    }

    public ResourceLocation getMusicLocation() {
        MusicTicker$MusicType a;
        return a.musicLocation;
    }

    public static MusicTicker$MusicType[] values() {
        return (MusicTicker$MusicType[])$VALUES.clone();
    }
}

