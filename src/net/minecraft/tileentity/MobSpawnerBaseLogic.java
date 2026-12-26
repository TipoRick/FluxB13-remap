/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.tileentity;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.tileentity.MobSpawnerBaseLogic$WeightedRandomMinecart;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.StringUtils;
import net.minecraft.util.WeightedRandom;
import net.minecraft.world.World;

public abstract class MobSpawnerBaseLogic {
    private int spawnDelay;
    private int minSpawnDelay;
    private Entity cachedEntity;
    private MobSpawnerBaseLogic$WeightedRandomMinecart randomEntity;
    private int maxSpawnDelay;
    private int spawnCount;
    private final List minecartToSpawn;
    private int maxNearbyEntities;
    private double mobRotation;
    private int activatingRangeFromPlayer;
    private double prevMobRotation;
    private int spawnRange;
    private String mobID;

    private MobSpawnerBaseLogic$WeightedRandomMinecart getRandomEntity() {
        MobSpawnerBaseLogic a;
        return a.randomEntity;
    }

    public void setRandomEntity(MobSpawnerBaseLogic$WeightedRandomMinecart a) {
        a.randomEntity = a;
    }

    public MobSpawnerBaseLogic() {
        MobSpawnerBaseLogic a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic = a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic2 = a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic3 = a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic4 = a;
        mobSpawnerBaseLogic4.maxNearbyEntities = 20;
        mobSpawnerBaseLogic4.mobID = "Pig";
        mobSpawnerBaseLogic4.minecartToSpawn = Lists.newArrayList();
        mobSpawnerBaseLogic3.spawnRange = 200;
        mobSpawnerBaseLogic3.activatingRangeFromPlayer = 800;
        mobSpawnerBaseLogic2.spawnDelay = 4;
        mobSpawnerBaseLogic2.minSpawnDelay = 6;
        mobSpawnerBaseLogic.spawnCount = 16;
        mobSpawnerBaseLogic.maxSpawnDelay = 4;
    }

    /*
     * WARNING - void declaration
     */
    public void readFromNBT(NBTTagCompound a) {
        MobSpawnerBaseLogic a2;
        String a3 = a2.getEntityNameToSpawn();
        if (!StringUtils.isNullOrEmpty(a3)) {
            NBTTagCompound nBTTagCompound = a;
            NBTTagCompound nBTTagCompound2 = a;
            NBTTagCompound nBTTagCompound3 = a;
            a.setString("EntityId", a3);
            nBTTagCompound3.setShort("Delay", (short)a2.maxNearbyEntities);
            nBTTagCompound3.setShort("MinSpawnDelay", (short)a2.spawnRange);
            nBTTagCompound2.setShort("MaxSpawnDelay", (short)a2.activatingRangeFromPlayer);
            nBTTagCompound2.setShort("SpawnCount", (short)a2.spawnDelay);
            nBTTagCompound.setShort("MaxNearbyEntities", (short)a2.minSpawnDelay);
            nBTTagCompound.setShort("RequiredPlayerRange", (short)a2.spawnCount);
            MobSpawnerBaseLogic mobSpawnerBaseLogic = a2;
            nBTTagCompound.setShort("SpawnRange", (short)mobSpawnerBaseLogic.maxSpawnDelay);
            if (mobSpawnerBaseLogic.getRandomEntity() != null) {
                a.setTag("SpawnData", MobSpawnerBaseLogic$WeightedRandomMinecart.access$100(a2.getRandomEntity()).copy());
            }
            if (a2.getRandomEntity() != null || a2.minecartToSpawn.size() > 0) {
                NBTTagList a4 = new NBTTagList();
                if (a2.minecartToSpawn.size() > 0) {
                    Iterator iterator;
                    Iterator iterator2 = iterator = a2.minecartToSpawn.iterator();
                    while (iterator2.hasNext()) {
                        void a5;
                        MobSpawnerBaseLogic$WeightedRandomMinecart mobSpawnerBaseLogic$WeightedRandomMinecart = (MobSpawnerBaseLogic$WeightedRandomMinecart)iterator.next();
                        iterator2 = iterator;
                        a4.appendTag(a5.toNBT());
                    }
                } else {
                    a4.appendTag(a2.getRandomEntity().toNBT());
                }
                a.setTag("SpawnPotentials", a4);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void updateSpawner() {
        MobSpawnerBaseLogic a;
        if (a.isActivated()) {
            int a2;
            MobSpawnerBaseLogic mobSpawnerBaseLogic = a;
            BlockPos a3 = mobSpawnerBaseLogic.getSpawnerPosition();
            if (mobSpawnerBaseLogic.getSpawnerWorld().scheduledUpdatesAreImmediate) {
                BlockPos blockPos = a3;
                double a4 = (float)blockPos.getY() + a.getSpawnerWorld().rand.nextFloat();
                MobSpawnerBaseLogic mobSpawnerBaseLogic2 = a;
                double a5 = (float)blockPos.getX() + mobSpawnerBaseLogic2.getSpawnerWorld().rand.nextFloat();
                double a6 = (float)blockPos.getZ() + a.getSpawnerWorld().rand.nextFloat();
                MobSpawnerBaseLogic mobSpawnerBaseLogic3 = a;
                mobSpawnerBaseLogic3.getSpawnerWorld().spawnParticle(EnumParticleTypes.SLIME, a4, a5, a6, 0.0, 0.0, 0.0, new int[0]);
                mobSpawnerBaseLogic3.getSpawnerWorld().spawnParticle(EnumParticleTypes.BLOCK_DUST, a4, a5, a6, 0.0, 0.0, 0.0, new int[0]);
                if (mobSpawnerBaseLogic2.maxNearbyEntities > 0) {
                    --a.maxNearbyEntities;
                }
                MobSpawnerBaseLogic mobSpawnerBaseLogic4 = a;
                mobSpawnerBaseLogic4.prevMobRotation = mobSpawnerBaseLogic4.mobRotation;
                mobSpawnerBaseLogic4.mobRotation = (mobSpawnerBaseLogic4.mobRotation + (double)(1000.0f / ((float)a.maxNearbyEntities + 200.0f))) % 360.0;
                return;
            }
            if (a.maxNearbyEntities == -1) {
                a.resetTimer();
            }
            if (a.maxNearbyEntities > 0) {
                --a.maxNearbyEntities;
                return;
            }
            boolean a7 = false;
            int n = a2 = 0;
            while (n < a.spawnDelay) {
                void a8;
                Entity a9 = EntityList.createEntityByName(a.getEntityNameToSpawn(), a.getSpawnerWorld());
                if (a9 == null) {
                    return;
                }
                if (a.getSpawnerWorld().getEntitiesWithinAABB(a9.getClass(), new AxisAlignedBB(a3.getY(), a3.getX(), a3.getZ(), a3.getY() + 1, a3.getX() + 1, a3.getZ() + 1).offset(a.maxSpawnDelay, a.maxSpawnDelay, a.maxSpawnDelay)).size() >= a.minSpawnDelay) {
                    a.resetTimer();
                    return;
                }
                BlockPos blockPos = a3;
                double a10 = (double)blockPos.getY() + (a.getSpawnerWorld().rand.nextDouble() - a.getSpawnerWorld().rand.nextDouble()) * (double)a.maxSpawnDelay + 0.5;
                double a11 = blockPos.getX() + a.getSpawnerWorld().rand.nextInt(3) - 1;
                double a12 = (double)blockPos.getZ() + (a.getSpawnerWorld().rand.nextDouble() - a.getSpawnerWorld().rand.nextDouble()) * (double)a.maxSpawnDelay + 0.5;
                EntityLiving entityLiving = a9 instanceof EntityLiving ? (EntityLiving)a9 : null;
                a9.setLocationAndAngles(a10, a11, a12, a.getSpawnerWorld().rand.nextFloat() * 360.0f, 0.0f);
                if (a8 == null || a8.getLeashed() && a8.canDespawn()) {
                    a.spawnNewEntity(a9, true);
                    a.getSpawnerWorld().playAuxSFX(2004, a3, 0);
                    if (a8 != null) {
                        a8.method2867();
                    }
                    a7 = true;
                }
                n = ++a2;
            }
            if (a7) {
                a.resetTimer();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void writeToNBT(NBTTagCompound nBTTagCompound) {
        void v3;
        MobSpawnerBaseLogic a;
        void a2;
        void v0 = a2;
        MobSpawnerBaseLogic mobSpawnerBaseLogic = a;
        mobSpawnerBaseLogic.mobID = a2.getString("EntityId");
        mobSpawnerBaseLogic.maxNearbyEntities = v0.getShort("Delay");
        a.minecartToSpawn.clear();
        if (v0.hasKey("SpawnPotentials", 9)) {
            int a3;
            NBTTagList a4 = a2.getTagList("SpawnPotentials", 10);
            int n = a3 = 0;
            while (n < a4.getTagType()) {
                a.minecartToSpawn.add(new MobSpawnerBaseLogic$WeightedRandomMinecart(a, a4.getCompoundTagAt(a3++)));
                n = a3;
            }
        }
        if (a2.hasKey("SpawnData", 10)) {
            v3 = a2;
            MobSpawnerBaseLogic mobSpawnerBaseLogic2 = a;
            MobSpawnerBaseLogic mobSpawnerBaseLogic3 = a;
            mobSpawnerBaseLogic3.setRandomEntity(new MobSpawnerBaseLogic$WeightedRandomMinecart(mobSpawnerBaseLogic3, a2.getCompoundTag("SpawnData"), a.mobID));
        } else {
            a.setRandomEntity(null);
            v3 = a2;
        }
        if (v3.hasKey("MinSpawnDelay", 99)) {
            MobSpawnerBaseLogic mobSpawnerBaseLogic4 = a;
            void v7 = a2;
            a.spawnRange = v7.getShort("MinSpawnDelay");
            mobSpawnerBaseLogic4.activatingRangeFromPlayer = v7.getShort("MaxSpawnDelay");
            mobSpawnerBaseLogic4.spawnDelay = a2.getShort("SpawnCount");
        }
        if (a2.hasKey("MaxNearbyEntities", 99)) {
            MobSpawnerBaseLogic mobSpawnerBaseLogic5 = a;
            mobSpawnerBaseLogic5.minSpawnDelay = a2.getShort("MaxNearbyEntities");
            mobSpawnerBaseLogic5.spawnCount = a2.getShort("RequiredPlayerRange");
        }
        if (a2.hasKey("SpawnRange", 99)) {
            a.maxSpawnDelay = a2.getShort("SpawnRange");
        }
        if (a.getSpawnerWorld() != null) {
            a.cachedEntity = null;
        }
    }

    public double getMobRotation() {
        MobSpawnerBaseLogic a;
        return a.prevMobRotation;
    }

    public boolean setDelayToMin(int a) {
        MobSpawnerBaseLogic a2;
        if (a == 1 && a2.getSpawnerWorld().scheduledUpdatesAreImmediate) {
            a2.maxNearbyEntities = a2.spawnRange;
            return true;
        }
        return false;
    }

    private String getEntityNameToSpawn() {
        MobSpawnerBaseLogic a;
        if (a.getRandomEntity() == null) {
            if (a.mobID != null && a.mobID.equals("Minecart")) {
                a.mobID = "MinecartRideable";
            }
            return a.mobID;
        }
        return MobSpawnerBaseLogic$WeightedRandomMinecart.access$000(a.getRandomEntity());
    }

    public abstract World getSpawnerWorld();

    /*
     * WARNING - void declaration
     */
    private Entity spawnNewEntity(Entity a, boolean a2) {
        MobSpawnerBaseLogic a3;
        if (a3.getRandomEntity() != null) {
            Entity a4;
            Object a5;
            NBTTagCompound a6 = new NBTTagCompound();
            a.writeMountToNBT(a6);
            Iterator iterator = MobSpawnerBaseLogic$WeightedRandomMinecart.access$100(a3.getRandomEntity()).getKeySet().iterator();
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                a5 = (String)iterator.next();
                NBTBase nBTBase = MobSpawnerBaseLogic$WeightedRandomMinecart.access$100(a3.getRandomEntity()).getTag((String)a5);
                iterator2 = iterator;
                a6.setTag((String)a5, ((NBTBase)((Object)a4)).copy());
            }
            Entity entity = a;
            entity.writeEntityToNBT(a6);
            if (entity.worldObj != null && a2) {
                a.worldObj.spawnEntityInWorld(a);
            }
            a5 = a;
            NBTTagCompound nBTTagCompound = a6;
            while (true) {
                if (nBTTagCompound.hasKey("Riding", 10)) {
                    NBTTagCompound a7 = a6.getCompoundTag("Riding");
                    a4 = EntityList.createEntityByName(a7.getString("id"), a.worldObj);
                    if (a4 != null) {
                        NBTTagCompound a8 = new NBTTagCompound();
                        a4.writeMountToNBT(a8);
                        Iterator iterator3 = a7.getKeySet().iterator();
                        Iterator iterator4 = iterator3;
                        while (iterator4.hasNext()) {
                            void a9;
                            String a10 = (String)iterator3.next();
                            NBTBase nBTBase = a7.getTag(a10);
                            iterator4 = iterator3;
                            a8.setTag(a10, a9.copy());
                        }
                        a4.writeEntityToNBT(a8);
                        Object object = a5;
                        a4.setLocationAndAngles(((Entity)a5).lastTickPosX, ((Entity)a5).motionY, ((Entity)a5).posZ, ((Entity)object).prevDistanceWalkedModified, ((Entity)object).stepHeight);
                        if (a.worldObj != null && a2) {
                            a.worldObj.spawnEntityInWorld(a4);
                        }
                        ((Entity)a5).copyLocationAndAnglesFrom(a4);
                    }
                    a5 = a4;
                    nBTTagCompound = a7;
                    continue;
                }
                break;
            }
        } else if (a instanceof EntityLivingBase && a.worldObj != null && a2) {
            if (a instanceof EntityLiving) {
                ((EntityLiving)a).method2868(a.worldObj.getDifficultyForLocation(new BlockPos(a)), null);
            }
            a.worldObj.spawnEntityInWorld(a);
        }
        return a;
    }

    public abstract void func_98267_a(int var1);

    public Entity func_180612_a(World a) {
        Entity a2;
        MobSpawnerBaseLogic a3;
        if (a3.cachedEntity == null && (a2 = EntityList.createEntityByName(a3.getEntityNameToSpawn(), a)) != null) {
            a3.cachedEntity = a2 = a3.spawnNewEntity(a2, false);
        }
        return a3.cachedEntity;
    }

    public void setEntityName(String a) {
        a.mobID = a;
    }

    public static String method2686(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n5 = 5 << 4 ^ (2 ^ 5) << 1;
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

    public double getPrevMobRotation() {
        MobSpawnerBaseLogic a;
        return a.mobRotation;
    }

    private boolean isActivated() {
        MobSpawnerBaseLogic a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic = a;
        BlockPos a2 = mobSpawnerBaseLogic.getSpawnerPosition();
        return mobSpawnerBaseLogic.getSpawnerWorld().isAnyPlayerWithinRangeAt((double)a2.getY() + 0.5, (double)a2.getX() + 0.5, (double)a2.getZ() + 0.5, a.spawnCount);
    }

    private void resetTimer() {
        MobSpawnerBaseLogic mobSpawnerBaseLogic;
        MobSpawnerBaseLogic a;
        MobSpawnerBaseLogic mobSpawnerBaseLogic2 = a;
        if (mobSpawnerBaseLogic2.activatingRangeFromPlayer <= mobSpawnerBaseLogic2.spawnRange) {
            MobSpawnerBaseLogic mobSpawnerBaseLogic3 = a;
            mobSpawnerBaseLogic = mobSpawnerBaseLogic3;
            mobSpawnerBaseLogic3.maxNearbyEntities = mobSpawnerBaseLogic3.spawnRange;
        } else {
            MobSpawnerBaseLogic mobSpawnerBaseLogic4 = a;
            mobSpawnerBaseLogic = mobSpawnerBaseLogic4;
            int a2 = mobSpawnerBaseLogic4.activatingRangeFromPlayer - a.spawnRange;
            a.maxNearbyEntities = mobSpawnerBaseLogic4.spawnRange + a.getSpawnerWorld().rand.nextInt(a2);
        }
        if (mobSpawnerBaseLogic.minecartToSpawn.size() > 0) {
            MobSpawnerBaseLogic mobSpawnerBaseLogic5 = a;
            mobSpawnerBaseLogic5.setRandomEntity((MobSpawnerBaseLogic$WeightedRandomMinecart)WeightedRandom.getRandomItem(a.getSpawnerWorld().rand, mobSpawnerBaseLogic5.minecartToSpawn));
        }
        a.func_98267_a(1);
    }

    public abstract BlockPos getSpawnerPosition();
}

