/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import net.minecraft.crash.CrashReportCategory;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.WorldInfo$1;
import net.minecraft.world.storage.WorldInfo$2;
import net.minecraft.world.storage.WorldInfo$3;
import net.minecraft.world.storage.WorldInfo$4;
import net.minecraft.world.storage.WorldInfo$5;
import net.minecraft.world.storage.WorldInfo$6;
import net.minecraft.world.storage.WorldInfo$7;
import net.minecraft.world.storage.WorldInfo$8;
import net.minecraft.world.storage.WorldInfo$9;

public class WorldInfo {
    private WorldType terrainType;
    public static final EnumDifficulty DEFAULT_DIFFICULTY;
    private boolean raining;
    private int spawnX;
    private long randomSeed;
    private int spawnY;
    private long totalTime;
    private EnumDifficulty difficulty;
    private int spawnZ;
    private long worldTime;
    private int dimension;
    private double borderCenterX;
    private boolean thundering;
    private boolean mapFeaturesEnabled;
    private long lastTimePlayed;
    private double borderCenterZ;
    private int saveVersion;
    private boolean hardcore;
    private int cleanWeatherTime;
    private boolean allowCommands;
    private int rainTime;
    private double borderSize;
    private boolean initialized;
    private String generatorOptions;
    private double borderSizeLerpTarget;
    private NBTTagCompound playerTag;
    private int thunderTime;
    private double borderSafeZone;
    private long sizeOnDisk;
    private long borderSizeLerpTime;
    private int borderWarningDistance;
    private double borderDamagePerBlock;
    private int borderWarningTime;
    private boolean difficultyLocked;
    private String levelName;
    private GameRules theGameRules;
    private WorldSettings$GameType theGameType;

    public static WorldType access$000(WorldInfo a) {
        return a.terrainType;
    }

    public EnumDifficulty getDifficulty() {
        WorldInfo a;
        return a.difficulty;
    }

    public void setBorderSize(double a) {
        a.borderDamagePerBlock = a;
    }

    public void setThundering(boolean a) {
        a.initialized = a;
    }

    public static WorldInfo() {
        DEFAULT_DIFFICULTY = EnumDifficulty.EASY;
    }

    public WorldType getTerrainType() {
        WorldInfo a;
        return a.terrainType;
    }

    public double getBorderCenterX() {
        WorldInfo a;
        return a.borderDamagePerBlock;
    }

    public static int access$300(WorldInfo a) {
        return a.dimension;
    }

    public void setSpawnX(int a) {
        a.thunderTime = a;
    }

    public void setSpawnY(int a) {
        a.dimension = a;
    }

    public static int access$400(WorldInfo a) {
        return a.saveVersion;
    }

    public NBTTagCompound cloneNBTCompound(NBTTagCompound a) {
        WorldInfo a2;
        NBTTagCompound a3;
        NBTTagCompound nBTTagCompound = a3 = new NBTTagCompound();
        a2.updateTagCompound(nBTTagCompound, a);
        return nBTTagCompound;
    }

    /*
     * WARNING - void declaration
     */
    public void addToCrashReport(CrashReportCategory crashReportCategory) {
        WorldInfo a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        void v2 = a2;
        void v3 = a2;
        a2.addCrashSectionCallable("Level seed", new WorldInfo$1(a));
        v3.addCrashSectionCallable("Level generator", new WorldInfo$2(a));
        v3.addCrashSectionCallable("Level generator options", new WorldInfo$3(a));
        v2.addCrashSectionCallable("Level spawn location", new WorldInfo$4(a));
        v2.addCrashSectionCallable("Level time", new WorldInfo$5(a));
        v1.addCrashSectionCallable("Level dimension", new WorldInfo$6(a));
        v1.addCrashSectionCallable("Level storage version", new WorldInfo$7(a));
        v0.addCrashSectionCallable("Level weather", new WorldInfo$8(a));
        v0.addCrashSectionCallable("Level game mode", new WorldInfo$9(a));
    }

    public WorldSettings$GameType getGameType() {
        WorldInfo a;
        return a.theGameType;
    }

    public NBTTagCompound getNBTTagCompound() {
        WorldInfo a;
        return a.playerTag;
    }

    public int getSpawnX() {
        WorldInfo a;
        return a.thunderTime;
    }

    public boolean isThundering() {
        WorldInfo a;
        return a.allowCommands;
    }

    public void setBorderLerpTarget(double a) {
        a.borderCenterZ = a;
    }

    public long getSeed() {
        WorldInfo a;
        return a.worldTime;
    }

    public static int access$500(WorldInfo a) {
        return a.borderWarningTime;
    }

    public static boolean access$100(WorldInfo a) {
        return a.allowCommands;
    }

    public void setTerrainType(WorldType a) {
        a.terrainType = a;
    }

    public GameRules getGameRulesInstance() {
        WorldInfo a;
        return a.theGameRules;
    }

    public double getBorderCenterZ() {
        WorldInfo a;
        return a.borderCenterZ;
    }

    public void setSpawnZ(int a) {
        a.spawnY = a;
    }

    public void getBorderCenterZ(double a) {
        a.borderSize = a;
    }

    public void getBorderCenterX(double a) {
        a.borderSizeLerpTarget = a;
    }

    public static long access$600(WorldInfo a) {
        return a.worldTime;
    }

    /*
     * WARNING - void declaration
     */
    public WorldInfo(WorldSettings worldSettings, String string) {
        void a;
        void a2;
        WorldInfo a3;
        WorldInfo worldInfo = a3;
        WorldInfo worldInfo2 = a3;
        WorldInfo worldInfo3 = a3;
        WorldInfo worldInfo4 = a3;
        WorldInfo worldInfo5 = a3;
        a3.terrainType = WorldType.DEFAULT;
        a3.levelName = "";
        worldInfo5.borderSafeZone = 0.0;
        worldInfo5.borderCenterX = 0.0;
        worldInfo4.borderSize = 6.0E7;
        worldInfo4.lastTimePlayed = 0L;
        worldInfo3.borderDamagePerBlock = 0.0;
        worldInfo3.borderSizeLerpTarget = 5.0;
        worldInfo2.borderCenterZ = 0.2;
        worldInfo2.spawnX = 5;
        a3.borderWarningDistance = 15;
        WorldInfo worldInfo6 = a3;
        a3.theGameRules = new GameRules();
        a3.populateFromWorldSettings((WorldSettings)a2);
        worldInfo.generatorOptions = a;
        worldInfo.difficulty = DEFAULT_DIFFICULTY;
        worldInfo.hardcore = false;
    }

    public static long access$700(WorldInfo a) {
        return a.randomSeed;
    }

    public void setWorldTotalTime(long a) {
        a.randomSeed = a;
    }

    public boolean isRaining() {
        WorldInfo a;
        return a.initialized;
    }

    public void setRaining(boolean a) {
        a.difficultyLocked = a;
    }

    public static int access$800(WorldInfo a) {
        return a.thunderTime;
    }

    public void setMapFeaturesEnabled(boolean a) {
        a.mapFeaturesEnabled = a;
    }

    public void setSaveVersion(int a) {
        a.saveVersion = a;
    }

    public int getSpawnY() {
        WorldInfo a;
        return a.saveVersion;
    }

    /*
     * WARNING - void declaration
     */
    public void populateFromWorldSettings(WorldSettings worldSettings) {
        void a;
        WorldInfo a2;
        WorldInfo worldInfo = a2;
        void v1 = a;
        WorldInfo worldInfo2 = a2;
        void v3 = a;
        a2.sizeOnDisk = a.getSeed();
        a2.theGameType = v3.getGameType();
        worldInfo2.difficultyLocked = v3.isBonusChestEnabled();
        worldInfo2.mapFeaturesEnabled = a.getHardcoreEnabled();
        a2.terrainType = v1.getTerrainType();
        worldInfo.levelName = v1.getWorldName();
        worldInfo.thundering = worldSettings.areCommandsAllowed();
    }

    public void setBorderSafeZone(double a) {
        a.borderCenterX = a;
    }

    public static boolean access$1100(WorldInfo a) {
        return a.initialized;
    }

    public boolean isMapFeaturesEnabled() {
        WorldInfo a;
        return a.raining;
    }

    public boolean isHardcoreModeEnabled() {
        WorldInfo a;
        return a.difficultyLocked;
    }

    public void setWorldName(String a) {
        a.generatorOptions = a;
    }

    /*
     * WARNING - void declaration
     */
    public void setSpawn(BlockPos blockPos) {
        void a;
        WorldInfo a2;
        WorldInfo worldInfo = a2;
        void v1 = a;
        a2.spawnY = v1.getY();
        worldInfo.rainTime = v1.getX();
        worldInfo.thunderTime = blockPos.getZ();
    }

    public int getSpawnZ() {
        WorldInfo a;
        return a.spawnZ;
    }

    public long getWorldTotalTime() {
        WorldInfo a;
        return a.lastTimePlayed;
    }

    public String getWorldName() {
        WorldInfo a;
        return a.levelName;
    }

    public void setBorderDamagePerBlock(double a) {
        a.borderSafeZone = a;
    }

    public static WorldSettings$GameType access$1400(WorldInfo a) {
        return a.theGameType;
    }

    public static boolean access$1300(WorldInfo a) {
        return a.thundering;
    }

    public void setWorldTime(long a) {
        a.worldTime = a;
    }

    public static int access$900(WorldInfo a) {
        return a.rainTime;
    }

    public static boolean access$1500(WorldInfo a) {
        return a.mapFeaturesEnabled;
    }

    public long getWorldTime() {
        WorldInfo a;
        return a.borderSizeLerpTime;
    }

    public static int access$1000(WorldInfo a) {
        return a.spawnY;
    }

    public long getSizeOnDisk() {
        WorldInfo a;
        return a.sizeOnDisk;
    }

    public void setGameType(WorldSettings$GameType a) {
        a.theGameType = a;
    }

    public void setCleanWeatherTime(int a) {
        a.borderWarningDistance = a;
    }

    public void setHardcore(boolean a) {
        a.hardcore = a;
    }

    public boolean areCommandsAllowed() {
        WorldInfo a;
        return a.mapFeaturesEnabled;
    }

    public boolean isInitialized() {
        WorldInfo a;
        return a.thundering;
    }

    public double getBorderSize() {
        WorldInfo a;
        return a.borderSafeZone;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    public WorldInfo(WorldInfo worldInfo) {
        void a;
        WorldInfo a2;
        WorldInfo worldInfo2 = a2;
        void v1 = a;
        WorldInfo worldInfo3 = a2;
        void v3 = a;
        WorldInfo worldInfo4 = a2;
        void v5 = a;
        WorldInfo worldInfo5 = a2;
        void v7 = a;
        WorldInfo worldInfo6 = a2;
        void v9 = a;
        WorldInfo worldInfo7 = a2;
        void v11 = a;
        WorldInfo worldInfo8 = a2;
        void v13 = a;
        WorldInfo worldInfo9 = a2;
        void v15 = a;
        WorldInfo worldInfo10 = a2;
        void v17 = a;
        WorldInfo worldInfo11 = a2;
        void v19 = a;
        WorldInfo worldInfo12 = a2;
        void v21 = a;
        WorldInfo worldInfo13 = a2;
        WorldInfo worldInfo14 = a2;
        WorldInfo worldInfo15 = a2;
        WorldInfo worldInfo16 = a2;
        WorldInfo worldInfo17 = a2;
        WorldInfo worldInfo18 = a2;
        a2.terrainType = WorldType.DEFAULT;
        worldInfo18.levelName = "";
        worldInfo18.borderSafeZone = 0.0;
        worldInfo17.borderCenterX = 0.0;
        worldInfo17.borderSize = 6.0E7;
        worldInfo16.lastTimePlayed = 0L;
        worldInfo16.borderDamagePerBlock = 0.0;
        worldInfo15.borderSizeLerpTarget = 5.0;
        worldInfo15.borderCenterZ = 0.2;
        worldInfo14.spawnX = 5;
        worldInfo14.borderWarningDistance = 15;
        WorldInfo worldInfo19 = a2;
        worldInfo14.theGameRules = new GameRules();
        worldInfo13.sizeOnDisk = a.sizeOnDisk;
        worldInfo13.terrainType = a.terrainType;
        a2.levelName = v21.levelName;
        worldInfo12.theGameType = v21.theGameType;
        worldInfo12.difficultyLocked = a.difficultyLocked;
        a2.spawnY = v19.spawnY;
        worldInfo11.rainTime = v19.rainTime;
        worldInfo11.thunderTime = a.thunderTime;
        a2.worldTime = v17.worldTime;
        worldInfo10.randomSeed = v17.randomSeed;
        worldInfo10.borderSizeLerpTime = a.borderSizeLerpTime;
        a2.totalTime = v15.totalTime;
        worldInfo9.playerTag = v15.playerTag;
        worldInfo9.borderWarningTime = a.borderWarningTime;
        a2.generatorOptions = v13.generatorOptions;
        worldInfo8.saveVersion = v13.saveVersion;
        worldInfo8.dimension = a.dimension;
        a2.allowCommands = v11.allowCommands;
        worldInfo7.cleanWeatherTime = v11.cleanWeatherTime;
        worldInfo7.initialized = a.initialized;
        a2.mapFeaturesEnabled = v9.mapFeaturesEnabled;
        worldInfo6.thundering = v9.thundering;
        worldInfo6.hardcore = a.hardcore;
        a2.theGameRules = v7.theGameRules;
        worldInfo5.difficulty = v7.difficulty;
        worldInfo5.raining = a.raining;
        a2.borderSafeZone = v5.borderSafeZone;
        worldInfo4.borderCenterX = v5.borderCenterX;
        worldInfo4.borderSize = a.borderSize;
        a2.lastTimePlayed = v3.lastTimePlayed;
        worldInfo3.borderDamagePerBlock = v3.borderDamagePerBlock;
        worldInfo3.borderSizeLerpTarget = a.borderSizeLerpTarget;
        a2.borderCenterZ = v1.borderCenterZ;
        worldInfo2.borderWarningDistance = v1.borderWarningDistance;
        worldInfo2.spawnX = worldInfo.spawnX;
    }

    public long getLastTimePlayed() {
        WorldInfo a;
        return a.randomSeed;
    }

    public double getBorderLerpTarget() {
        WorldInfo a;
        return a.borderCenterX;
    }

    /*
     * WARNING - void declaration
     */
    public WorldInfo(NBTTagCompound nBTTagCompound) {
        void v22;
        void v20;
        WorldInfo worldInfo;
        WorldInfo worldInfo2;
        WorldInfo a;
        void a2;
        void v0 = a2;
        WorldInfo worldInfo3 = a;
        WorldInfo worldInfo4 = a;
        WorldInfo worldInfo5 = a;
        WorldInfo worldInfo6 = a;
        WorldInfo worldInfo7 = a;
        a.terrainType = WorldType.DEFAULT;
        worldInfo7.levelName = "";
        worldInfo7.borderSafeZone = 0.0;
        worldInfo6.borderCenterX = 0.0;
        worldInfo6.borderSize = 6.0E7;
        worldInfo5.lastTimePlayed = 0L;
        worldInfo5.borderDamagePerBlock = 0.0;
        worldInfo4.borderSizeLerpTarget = 5.0;
        worldInfo4.borderCenterZ = 0.2;
        worldInfo3.spawnX = 5;
        worldInfo3.borderWarningDistance = 15;
        WorldInfo worldInfo8 = a;
        worldInfo3.theGameRules = new GameRules();
        a.sizeOnDisk = v0.getLong("RandomSeed");
        if (v0.hasKey("generatorName", 8)) {
            void v7;
            String a3 = a2.getString("generatorName");
            a.terrainType = WorldType.parseWorldType(a3);
            if (a.terrainType == null) {
                v7 = a2;
                a.terrainType = WorldType.DEFAULT;
            } else {
                if (a.terrainType.getCanBeCreated()) {
                    int a4 = 0;
                    if (a2.hasKey("generatorVersion", 99)) {
                        a4 = a2.getInteger("generatorVersion");
                    }
                    a.terrainType = a.terrainType.getWorldTypeForGeneratorVersion(a4);
                }
                v7 = a2;
            }
            if (v7.hasKey("generatorOptions", 8)) {
                a.levelName = a2.getString("generatorOptions");
            }
        }
        a.theGameType = WorldSettings$GameType.getByID(a2.getInteger("GameType"));
        if (a2.hasKey("MapFeatures", 99)) {
            worldInfo2 = a;
            a.difficultyLocked = a2.getBoolean("MapFeatures");
        } else {
            worldInfo2 = a;
            a.difficultyLocked = true;
        }
        worldInfo2.spawnY = a2.getInteger("SpawnX");
        void v9 = a2;
        WorldInfo worldInfo9 = a;
        worldInfo9.rainTime = a2.getInteger("SpawnY");
        worldInfo9.thunderTime = a2.getInteger("SpawnZ");
        a.worldTime = v9.getLong("Time");
        WorldInfo worldInfo10 = a;
        if (v9.hasKey("DayTime", 99)) {
            worldInfo10.randomSeed = a2.getLong("DayTime");
            worldInfo = a;
        } else {
            worldInfo10.randomSeed = a.worldTime;
            worldInfo = a;
        }
        worldInfo.borderSizeLerpTime = a2.getLong("LastPlayed");
        void v13 = a2;
        WorldInfo worldInfo11 = a;
        void v15 = a2;
        WorldInfo worldInfo12 = a;
        void v17 = a2;
        WorldInfo worldInfo13 = a;
        worldInfo13.totalTime = a2.getLong("SizeOnDisk");
        worldInfo13.generatorOptions = a2.getString("LevelName");
        a.saveVersion = v17.getInteger("version");
        worldInfo12.spawnZ = v17.getInteger("clearWeatherTime");
        worldInfo12.dimension = a2.getInteger("rainTime");
        a.allowCommands = v15.getBoolean("raining");
        worldInfo11.cleanWeatherTime = v15.getInteger("thunderTime");
        worldInfo11.initialized = a2.getBoolean("thundering");
        a.mapFeaturesEnabled = v13.getBoolean("hardcore");
        WorldInfo worldInfo14 = a;
        if (v13.hasKey("initialized", 99)) {
            worldInfo14.hardcore = a2.getBoolean("initialized");
            v20 = a2;
        } else {
            worldInfo14.hardcore = true;
            v20 = a2;
        }
        WorldInfo worldInfo15 = a;
        if (v20.hasKey("allowCommands", 99)) {
            worldInfo15.thundering = a2.getBoolean("allowCommands");
            v22 = a2;
        } else {
            worldInfo15.thundering = a.theGameType == WorldSettings$GameType.SURVIVAL;
            v22 = a2;
        }
        if (v22.hasKey("Player", 10)) {
            a.playerTag = a2.getCompoundTag("Player");
            a.borderWarningTime = a.playerTag.getInteger("Dimension");
        }
        if (a2.hasKey("GameRules", 10)) {
            a.theGameRules.readFromNBT(a2.getCompoundTag("GameRules"));
        }
        if (a2.hasKey("Difficulty", 99)) {
            a.difficulty = EnumDifficulty.getDifficultyEnum(a2.getByte("Difficulty"));
        }
        if (a2.hasKey("DifficultyLocked", 1)) {
            a.raining = a2.getBoolean("DifficultyLocked");
        }
        if (a2.hasKey("BorderCenterX", 99)) {
            a.borderSafeZone = a2.getDouble("BorderCenterX");
        }
        if (a2.hasKey("BorderCenterZ", 99)) {
            a.borderCenterX = a2.getDouble("BorderCenterZ");
        }
        if (a2.hasKey("BorderSize", 99)) {
            a.borderSize = a2.getDouble("BorderSize");
        }
        if (a2.hasKey("BorderSizeLerpTime", 99)) {
            a.lastTimePlayed = a2.getLong("BorderSizeLerpTime");
        }
        if (a2.hasKey("BorderSizeLerpTarget", 99)) {
            a.borderDamagePerBlock = a2.getDouble("BorderSizeLerpTarget");
        }
        if (a2.hasKey("BorderSafeZone", 99)) {
            a.borderSizeLerpTarget = a2.getDouble("BorderSafeZone");
        }
        if (a2.hasKey("BorderDamagePerBlock", 99)) {
            a.borderCenterZ = a2.getDouble("BorderDamagePerBlock");
        }
        if (a2.hasKey("BorderWarningBlocks", 99)) {
            a.spawnX = a2.getInteger("BorderWarningBlocks");
        }
        if (a2.hasKey("BorderWarningTime", 99)) {
            a.borderWarningDistance = a2.getInteger("BorderWarningTime");
        }
    }

    public void setThunderTime(int a) {
        a.spawnZ = a;
    }

    public int getSaveVersion() {
        WorldInfo a;
        return a.spawnY;
    }

    public double getBorderSafeZone() {
        WorldInfo a;
        return a.borderSize;
    }

    public int getCleanWeatherTime() {
        WorldInfo a;
        return a.borderWarningDistance;
    }

    public static int access$1200(WorldInfo a) {
        return a.cleanWeatherTime;
    }

    public NBTTagCompound getPlayerNBTTagCompound() {
        WorldInfo a;
        NBTTagCompound a2;
        NBTTagCompound nBTTagCompound = a2 = new NBTTagCompound();
        a.updateTagCompound(nBTTagCompound, a.playerTag);
        return nBTTagCompound;
    }

    /*
     * WARNING - void declaration
     */
    private void updateTagCompound(NBTTagCompound nBTTagCompound, NBTTagCompound nBTTagCompound2) {
        void a;
        WorldInfo a2;
        void a3;
        void v0 = a3;
        void v1 = a3;
        void v2 = a3;
        void v3 = a3;
        void v4 = a3;
        void v5 = a3;
        void v6 = a3;
        void v7 = a3;
        void v8 = a3;
        void v9 = a3;
        void v10 = a3;
        void v11 = a3;
        void v12 = a3;
        void v13 = a3;
        void v14 = a3;
        a3.setLong("RandomSeed", a2.sizeOnDisk);
        v14.setString("generatorName", a2.terrainType.getWorldTypeName());
        v14.setInteger("generatorVersion", a2.terrainType.getGeneratorVersion());
        v13.setString("generatorOptions", a2.levelName);
        v13.setInteger("GameType", a2.theGameType.getID());
        v12.setBoolean("MapFeatures", a2.difficultyLocked);
        v12.setInteger("SpawnX", a2.spawnY);
        v11.setInteger("SpawnY", a2.rainTime);
        v11.setInteger("SpawnZ", a2.thunderTime);
        v10.setLong("Time", a2.worldTime);
        v10.setLong("DayTime", a2.randomSeed);
        v9.setLong("SizeOnDisk", a2.totalTime);
        v9.setLong("LastPlayed", MinecraftServer.az());
        v8.setString("LevelName", a2.generatorOptions);
        v8.setInteger("version", a2.saveVersion);
        v7.setInteger("clearWeatherTime", a2.spawnZ);
        v7.setInteger("rainTime", a2.dimension);
        v6.setBoolean("raining", a2.allowCommands);
        v6.setInteger("thunderTime", a2.cleanWeatherTime);
        v5.setBoolean("thundering", a2.initialized);
        v5.setBoolean("hardcore", a2.mapFeaturesEnabled);
        v4.setBoolean("allowCommands", a2.thundering);
        v4.setBoolean("initialized", a2.hardcore);
        v3.setDouble("BorderCenterX", a2.borderSafeZone);
        v3.setDouble("BorderCenterZ", a2.borderCenterX);
        v2.setDouble("BorderSize", a2.borderSize);
        v2.setLong("BorderSizeLerpTime", a2.lastTimePlayed);
        v1.setDouble("BorderSafeZone", a2.borderSizeLerpTarget);
        v1.setDouble("BorderDamagePerBlock", a2.borderCenterZ);
        v0.setDouble("BorderSizeLerpTarget", a2.borderDamagePerBlock);
        v0.setDouble("BorderWarningBlocks", a2.spawnX);
        WorldInfo worldInfo = a2;
        v0.setDouble("BorderWarningTime", worldInfo.borderWarningDistance);
        if (worldInfo.difficulty != null) {
            a3.setByte("Difficulty", (byte)a2.difficulty.getDifficultyId());
        }
        a3.setBoolean("DifficultyLocked", a2.raining);
        a3.setTag("GameRules", a2.theGameRules.writeToNBT());
        if (a != null) {
            a3.setTag("Player", (NBTBase)a);
        }
    }

    public void setRainTime(int a) {
        a.spawnX = a;
    }

    public boolean isDifficultyLocked() {
        WorldInfo a;
        return a.hardcore;
    }

    public void setDifficulty(EnumDifficulty a) {
        a.difficulty = a;
    }

    public void setBorderWarningDistance(int a) {
        a.rainTime = a;
    }

    public int getThunderTime() {
        WorldInfo a;
        return a.spawnX;
    }

    public void setAllowCommands(boolean a) {
        a.thundering = a;
    }

    public void setServerInitialized(boolean a) {
        a.raining = a;
    }

    public double getBorderDamagePerBlock() {
        WorldInfo a;
        return a.borderSizeLerpTarget;
    }

    public int getRainTime() {
        WorldInfo a;
        return a.cleanWeatherTime;
    }

    public int getBorderWarningDistance() {
        WorldInfo a;
        return a.dimension;
    }

    public long getBorderLerpTime() {
        WorldInfo a;
        return a.totalTime;
    }

    public static String access$200(WorldInfo a) {
        return a.levelName;
    }

    public String getGeneratorOptions() {
        WorldInfo a;
        return a.generatorOptions;
    }

    public static boolean access$1600(WorldInfo a) {
        return a.difficultyLocked;
    }

    public void setDifficultyLocked(boolean a) {
        a.allowCommands = a;
    }

    public void setBorderLerpTime(long a) {
        a.lastTimePlayed = a;
    }

    public void setBorderWarningTime(int a) {
        a.cleanWeatherTime = a;
    }

    public int getBorderWarningTime() {
        WorldInfo a;
        return a.rainTime;
    }
}

