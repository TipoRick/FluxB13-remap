/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

public class WorldType {
    private final int worldTypeId;
    private final int generatorVersion;
    public static final WorldType DEFAULT;
    public static final WorldType FLAT;
    public static final WorldType LARGE_BIOMES;
    public static final WorldType AMPLIFIED;
    public static final WorldType CUSTOMIZED;
    private boolean canBeCreated;
    private boolean isWorldTypeVersioned;
    private final String worldType;
    public static final WorldType DEBUG_WORLD;
    public static final WorldType[] worldTypes;
    private boolean hasNotificationData;
    public static final WorldType DEFAULT_1_1;

    public int getGeneratorVersion() {
        WorldType a;
        return a.generatorVersion;
    }

    public String getWorldTypeName() {
        WorldType a;
        return a.worldType;
    }

    public String getTranslateName() {
        WorldType a;
        return new StringBuilder().insert(0, a.func_151359_c()).append(".info").toString();
    }

    public int getWorldTypeID() {
        WorldType a;
        return a.worldTypeId;
    }

    static {
        worldTypes = new WorldType[16];
        DEFAULT = new WorldType(0, "default", 1).setVersioned();
        CUSTOMIZED = new WorldType(1, "flat");
        AMPLIFIED = new WorldType(2, "largeBiomes");
        DEBUG_WORLD = new WorldType(3, "amplified").setNotificationData();
        DEFAULT_1_1 = new WorldType(4, "customized");
        LARGE_BIOMES = new WorldType(5, "debug_all_block_states");
        FLAT = new WorldType(8, "default_1_1", 0).setCanBeCreated(false);
    }

    private WorldType setVersioned() {
        WorldType a;
        a.hasNotificationData = true;
        return a;
    }

    public WorldType getWorldTypeForGeneratorVersion(int a) {
        WorldType a2;
        if (a2 == DEFAULT && a == 0) {
            return FLAT;
        }
        return a2;
    }

    private WorldType setNotificationData() {
        WorldType a;
        a.canBeCreated = true;
        return a;
    }

    public boolean getCanBeCreated() {
        WorldType a;
        return a.hasNotificationData;
    }

    public static WorldType parseWorldType(String a) {
        int a2;
        int n = a2 = 0;
        while (n < worldTypes.length) {
            if (worldTypes[a2] != null && WorldType.worldTypes[a2].worldType.equalsIgnoreCase(a)) {
                return worldTypes[a2];
            }
            n = ++a2;
        }
        return null;
    }

    private WorldType(int a, String a2) {
        a3(a, a2, 0);
        WorldType a3;
    }

    public String func_151359_c() {
        WorldType a;
        return new StringBuilder().insert(0, "generator.").append(a.worldType).toString();
    }

    public boolean isVersioned() {
        WorldType a;
        return a.isWorldTypeVersioned;
    }

    public boolean showWorldInfoNotice() {
        WorldType a;
        return a.canBeCreated;
    }

    private WorldType setCanBeCreated(boolean a) {
        WorldType a2;
        a2.isWorldTypeVersioned = a;
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    private WorldType(int n, String string, int n2) {
        void a;
        void a2;
        WorldType a3;
        WorldType worldType = a3;
        WorldType worldType2 = a3;
        worldType2.worldType = a2;
        worldType2.generatorVersion = a;
        worldType.isWorldTypeVersioned = true;
        worldType.worldTypeId = n;
        WorldType.worldTypes[a] = a3;
    }
}

