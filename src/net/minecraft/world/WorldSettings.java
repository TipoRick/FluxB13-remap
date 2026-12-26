/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.WorldInfo;

public final class WorldSettings {
    private final WorldSettings$GameType theGameType;
    private final long seed;
    private final WorldType terrainType;
    private String worldName;
    private boolean mapFeaturesEnabled;
    private boolean hardcoreEnabled;
    private final boolean commandsAllowed;
    private final boolean bonusChestEnabled;

    /*
     * WARNING - void declaration
     */
    public WorldSettings(long l, WorldSettings$GameType worldSettings$GameType, boolean bl, boolean bl2, WorldType worldType) {
        void a;
        void a2;
        void a3;
        void a4;
        WorldSettings a5;
        WorldSettings worldSettings = a5;
        WorldSettings worldSettings2 = a5;
        WorldSettings worldSettings3 = a5;
        worldSettings3.worldName = "";
        worldSettings3.seed = a4;
        worldSettings2.theGameType = a3;
        worldSettings2.bonusChestEnabled = a2;
        worldSettings.commandsAllowed = a;
        worldSettings.terrainType = worldType;
    }

    public WorldSettings(WorldInfo a) {
        a2(a.getSizeOnDisk(), a.getGameType(), a.isHardcoreModeEnabled(), a.areCommandsAllowed(), a.getTerrainType());
        WorldSettings a2;
    }

    public boolean isBonusChestEnabled() {
        WorldSettings a;
        return a.bonusChestEnabled;
    }

    public boolean getHardcoreEnabled() {
        WorldSettings a;
        return a.commandsAllowed;
    }

    public WorldSettings enableBonusChest() {
        WorldSettings a;
        a.hardcoreEnabled = true;
        return a;
    }

    public static String method2013(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 2 << 1;
        int cfr_ignored_0 = 4 << 3 ^ (2 ^ 5);
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public boolean isMapFeaturesEnabled() {
        WorldSettings a;
        return a.hardcoreEnabled;
    }

    public WorldType getTerrainType() {
        WorldSettings a;
        return a.terrainType;
    }

    public boolean areCommandsAllowed() {
        WorldSettings a;
        return a.mapFeaturesEnabled;
    }

    public long getSeed() {
        WorldSettings a;
        return a.seed;
    }

    public WorldSettings setWorldName(String a) {
        WorldSettings a2;
        a2.worldName = a;
        return a2;
    }

    public static WorldSettings$GameType getGameTypeById(int a) {
        return WorldSettings$GameType.getByID(a);
    }

    public WorldSettings$GameType getGameType() {
        WorldSettings a;
        return a.theGameType;
    }

    public WorldSettings enableCommands() {
        WorldSettings a;
        a.mapFeaturesEnabled = true;
        return a;
    }

    public String getWorldName() {
        WorldSettings a;
        return a.worldName;
    }
}

