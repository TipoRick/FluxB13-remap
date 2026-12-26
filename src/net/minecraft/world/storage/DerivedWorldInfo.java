/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.storage;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameRules;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.WorldType;
import net.minecraft.world.storage.WorldInfo;

public class DerivedWorldInfo
extends WorldInfo {
    private final WorldInfo theWorldInfo;

    @Override
    public boolean isThundering() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isMapFeaturesEnabled();
    }

    @Override
    public void setSpawn(BlockPos a) {
    }

    @Override
    public WorldSettings$GameType getGameType() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getGameType();
    }

    @Override
    public boolean isRaining() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isThundering();
    }

    @Override
    public boolean isMapFeaturesEnabled() {
        DerivedWorldInfo a;
        return a.theWorldInfo.areCommandsAllowed();
    }

    @Override
    public void setSpawnX(int a) {
    }

    @Override
    public void setWorldTotalTime(long a) {
    }

    @Override
    public int getSpawnX() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getSpawnY();
    }

    @Override
    public int getSpawnY() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getBorderWarningTime();
    }

    @Override
    public boolean isHardcoreModeEnabled() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isInitialized();
    }

    @Override
    public void setThundering(boolean a) {
    }

    @Override
    public void setSpawnY(int a) {
    }

    @Override
    public NBTTagCompound getNBTTagCompound() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getNBTTagCompound();
    }

    @Override
    public void setDifficulty(EnumDifficulty a) {
    }

    @Override
    public void setSpawnZ(int a) {
    }

    @Override
    public boolean areCommandsAllowed() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isRaining();
    }

    @Override
    public void setWorldTime(long a) {
    }

    @Override
    public long getSeed() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getSizeOnDisk();
    }

    @Override
    public void setRaining(boolean a) {
    }

    @Override
    public void setAllowCommands(boolean a) {
    }

    @Override
    public EnumDifficulty getDifficulty() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getDifficulty();
    }

    @Override
    public void setSaveVersion(int a) {
    }

    @Override
    public String getWorldName() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getGeneratorOptions();
    }

    @Override
    public int getSpawnZ() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getBorderWarningDistance();
    }

    @Override
    public int getSaveVersion() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getSaveVersion();
    }

    @Override
    public void setWorldName(String a) {
    }

    public DerivedWorldInfo(WorldInfo worldInfo) {
        DerivedWorldInfo a;
        a.theWorldInfo = worldInfo;
    }

    @Override
    public void setServerInitialized(boolean a) {
    }

    @Override
    public long getWorldTotalTime() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getLastTimePlayed();
    }

    @Override
    public void setTerrainType(WorldType a) {
    }

    @Override
    public long getWorldTime() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getWorldTime();
    }

    @Override
    public void setThunderTime(int a) {
    }

    @Override
    public int getThunderTime() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getSpawnX();
    }

    @Override
    public void setDifficultyLocked(boolean a) {
    }

    @Override
    public boolean isInitialized() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isDifficultyLocked();
    }

    @Override
    public GameRules getGameRulesInstance() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getGameRulesInstance();
    }

    @Override
    public long getSizeOnDisk() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getBorderLerpTime();
    }

    @Override
    public NBTTagCompound cloneNBTCompound(NBTTagCompound a) {
        DerivedWorldInfo a2;
        return a2.theWorldInfo.cloneNBTCompound(a);
    }

    @Override
    public NBTTagCompound getPlayerNBTTagCompound() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getPlayerNBTTagCompound();
    }

    @Override
    public void setRainTime(int a) {
    }

    @Override
    public int getRainTime() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getRainTime();
    }

    @Override
    public long getLastTimePlayed() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getSeed();
    }

    @Override
    public boolean isDifficultyLocked() {
        DerivedWorldInfo a;
        return a.theWorldInfo.isHardcoreModeEnabled();
    }

    @Override
    public WorldType getTerrainType() {
        DerivedWorldInfo a;
        return a.theWorldInfo.getTerrainType();
    }
}

