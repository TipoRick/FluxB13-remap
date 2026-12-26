/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.village;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Iterator;
import java.util.List;
import java.util.TreeMap;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.village.Village$VillageAggressor;
import net.minecraft.village.VillageDoorInfo;
import net.minecraft.world.World;

public class Village {
    private final List villageDoorInfoList;
    private int villageRadius;
    private int lastAddDoorTimestamp;
    private List villageAgressors;
    private BlockPos centerHelper;
    private int tickCounter;
    private int numVillagers;
    private int noBreedTicks;
    private TreeMap playerReputation;
    private BlockPos center;
    private int numIronGolems;
    private World worldObj;

    public VillageDoorInfo getNearestDoor(BlockPos a) {
        Village a2;
        Village village = a2;
        if (a2.center.distanceSq(a) > (double)(village.numIronGolems * village.numIronGolems)) {
            return null;
        }
        for (VillageDoorInfo a3 : a2.villageDoorInfoList) {
            if (a3.getDoorBlockPos().getY() != a.getY() || a3.getDoorBlockPos().getZ() != a.getZ()) continue;
            if (Math.abs(a3.getDoorBlockPos().getX() - a.getX()) > 1) continue;
            return a3;
        }
        return null;
    }

    public boolean func_179866_a(BlockPos a) {
        Village a2;
        Village village = a2;
        if (a2.center.distanceSq(a) < (double)(village.numIronGolems * village.numIronGolems)) {
            return true;
        }
        return false;
    }

    public boolean isAnnihilated() {
        block3: {
            block2: {
                Village a;
                if (a.tickCounter == 0) break block2;
                Village village = a;
                if (village.noBreedTicks - village.tickCounter < 3600) break block3;
            }
            return true;
        }
        return false;
    }

    public Village(World a) {
        a.worldObj = a;
    }

    public Village() {
        Village a;
        a.villageDoorInfoList = Lists.newArrayList();
        a.centerHelper = BlockPos.ORIGIN;
        a.center = BlockPos.ORIGIN;
        Village village = a;
        a.playerReputation = new TreeMap();
        a.villageAgressors = Lists.newArrayList();
    }

    public void setWorld(World world) {
        Village a;
        Village village = a;
        ((Object)a)();
        a.villageDoorInfoList = Lists.newArrayList();
        a.centerHelper = BlockPos.ORIGIN;
        a.center = BlockPos.ORIGIN;
        Village village2 = a;
        village.playerReputation = new TreeMap();
        village.villageAgressors = Lists.newArrayList();
        village.worldObj = world;
    }

    public void tick(int a) {
        Village a2;
        Iterator iterator;
        Iterator iterator2 = iterator = a2.playerReputation.keySet().iterator();
        while (iterator2.hasNext()) {
            String a3 = (String)iterator.next();
            iterator2 = iterator;
            a2.setReputationForPlayer(a3, a);
        }
    }

    public int getVillageRadius() {
        Village a;
        return a.numIronGolems;
    }

    private void updateNumIronGolems() {
        Village a;
        boolean a2 = false;
        boolean a3 = a.worldObj.rand.nextInt(50) == 0;
        Iterator a4 = a.villageDoorInfoList.iterator();
        while (a4.hasNext()) {
            VillageDoorInfo a5 = (VillageDoorInfo)a4.next();
            if (a3) {
                a5.incrementDoorOpeningRestrictionCounter();
            }
            if (a.isWoodDoor(a5.getDoorBlockPos())) {
                if (Math.abs(a.noBreedTicks - a5.getInsideOffsetZ()) <= 1200) continue;
            }
            a.centerHelper = a.centerHelper.add(a5.getDoorBlockPos());
            a2 = true;
            a5.setIsDetachedFromVillageFlag(true);
            a4.remove();
        }
        if (a2) {
            a.endMatingSeason();
        }
    }

    public boolean isPlayerReputationTooLow(String a) {
        Village a2;
        if (a2.getReputationForPlayer(a) <= -15) {
            return true;
        }
        return false;
    }

    public int getNumVillageDoors() {
        Village a;
        Village village = a;
        return village.noBreedTicks - village.lastAddDoorTimestamp;
    }

    public void addOrRenewAgressor(EntityLivingBase a) {
        Village a2;
        for (Village$VillageAggressor a3 : a2.villageAgressors) {
            if (a3.agressor != a) continue;
            a3.agressionTime = a2.noBreedTicks;
            return;
        }
        Village village = a2;
        a2.villageAgressors.add(new Village$VillageAggressor(village, a, village.noBreedTicks));
    }

    private void updateNumVillagers() {
        Village a;
        Village village = a;
        village.villageRadius = village.worldObj.getEntitiesWithinAABB(EntityVillager.class, new AxisAlignedBB(a.center.getY() - a.numIronGolems, a.center.getX() - 4, a.center.getZ() - a.numIronGolems, a.center.getY() + a.numIronGolems, a.center.getX() + 4, a.center.getZ() + a.numIronGolems)).size();
        if (village.villageRadius == 0) {
            a.playerReputation.clear();
        }
    }

    private void removeDeadAndOldAgressors() {
        Village a;
        a.numVillagers = a.worldObj.getEntitiesWithinAABB(EntityIronGolem.class, new AxisAlignedBB(a.center.getY() - a.numIronGolems, a.center.getX() - 4, a.center.getZ() - a.numIronGolems, a.center.getY() + a.numIronGolems, a.center.getX() + 4, a.center.getZ() + a.numIronGolems)).size();
    }

    public VillageDoorInfo getDoorInfo(BlockPos a) {
        Village a2;
        VillageDoorInfo a3 = null;
        int a4 = Integer.MAX_VALUE;
        for (VillageDoorInfo a5 : a2.villageDoorInfoList) {
            int a6 = a5.getDistanceToInsideBlockSq(a);
            if (a6 >= a4) continue;
            a3 = a5;
            a4 = a6;
        }
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public void readVillageDataFromNBT(NBTTagCompound nBTTagCompound) {
        int a;
        Object a2;
        int a3;
        void a4;
        Village a5;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        Village village = this;
        NBTTagCompound nBTTagCompound3 = nBTTagCompound;
        Village village2 = this;
        NBTTagCompound nBTTagCompound4 = nBTTagCompound;
        this.villageRadius = nBTTagCompound4.getInteger("PopSize");
        village2.numIronGolems = nBTTagCompound4.getInteger("Radius");
        village2.numVillagers = nBTTagCompound.getInteger("Golems");
        this.lastAddDoorTimestamp = nBTTagCompound3.getInteger("Stable");
        village.noBreedTicks = nBTTagCompound3.getInteger("Tick");
        village.tickCounter = nBTTagCompound2.getInteger("MTick");
        Village village3 = a5;
        this.center = new BlockPos(a4.getInteger("CX"), a4.getInteger("CY"), a4.getInteger("CZ"));
        Village village4 = a5;
        village3.centerHelper = new BlockPos(a4.getInteger("ACX"), a4.getInteger("ACY"), a4.getInteger("ACZ"));
        NBTTagList a6 = nBTTagCompound2.getTagList("Doors", 10);
        int n = a3 = 0;
        while (n < a6.getTagType()) {
            NBTTagCompound a7 = a6.getCompoundTagAt(a3);
            a2 = new VillageDoorInfo(new BlockPos(a7.getInteger("X"), a7.getInteger("Y"), a7.getInteger("Z")), a7.getInteger("IDX"), a7.getInteger("IDZ"), a7.getInteger("TS"));
            a5.villageDoorInfoList.add(a2);
            n = ++a3;
        }
        NBTTagList a22 = a4.getTagList("Players", 10);
        int n2 = a = 0;
        while (n2 < a22.getTagType()) {
            a2 = a22.getCompoundTagAt(a);
            if (((NBTTagCompound)a2).hasKey("UUID")) {
                GameProfile a8 = MinecraftServer.N().aF().getProfileByUUID(UUID.fromString(((NBTTagCompound)a2).getString("UUID")));
                if (a8 != null) {
                    a5.playerReputation.put(a8.getName(), ((NBTTagCompound)a2).getInteger("S"));
                }
            } else {
                a5.playerReputation.put(((NBTTagCompound)a2).getString("Name"), ((NBTTagCompound)a2).getInteger("S"));
            }
            n2 = ++a;
        }
    }

    public void addVillageDoorInfo(VillageDoorInfo a) {
        Village a2;
        a2.villageDoorInfoList.add(a);
        a2.centerHelper = a2.centerHelper.crossProduct(a.getDoorBlockPos());
        a2.endMatingSeason();
        a2.lastAddDoorTimestamp = a.getInsideOffsetZ();
    }

    public List getVillageDoorInfoList() {
        Village a;
        return a.villageDoorInfoList;
    }

    public EntityLivingBase findNearestVillageAggressor(EntityLivingBase a) {
        Village a2;
        int a3;
        double a4 = Double.MAX_VALUE;
        Village$VillageAggressor a5 = null;
        int n = a3 = 0;
        while (n < a2.villageAgressors.size()) {
            double d;
            Village$VillageAggressor a6 = (Village$VillageAggressor)a2.villageAgressors.get(a3);
            double a7 = a6.agressor.getDistanceSqToEntity(a);
            if (d <= a4) {
                a5 = a6;
                a4 = a7;
            }
            n = ++a3;
        }
        if (a5 != null) {
            return a5.agressor;
        }
        return null;
    }

    public int getTicksSinceLastDoorAdding() {
        Village a;
        return a.villageDoorInfoList.size();
    }

    public int setReputationForPlayer(String a, int a2) {
        Village a3;
        Village village = a3;
        int a4 = MathHelper.clamp_int(village.getReputationForPlayer(a) + a2, -30, 10);
        village.playerReputation.put(a, a4);
        return a4;
    }

    public static String method2264(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 1 << 1;
        int cfr_ignored_0 = 4 << 4 ^ 3;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public EntityPlayer getNearestTargetPlayer(EntityLivingBase a) {
        Village a2;
        double a3 = Double.MAX_VALUE;
        EntityPlayer a4 = null;
        for (String a5 : a2.playerReputation.keySet()) {
            double d;
            EntityPlayer a6;
            if (!a2.isPlayerReputationTooLow(a5) || (a6 = a2.worldObj.getPlayerEntityByName(a5)) == null) continue;
            double a7 = a6.getDistanceSqToEntity(a);
            if (!(d <= a3)) continue;
            a4 = a6;
            a3 = a7;
        }
        return a4;
    }

    public void removeDeadAndOutOfRangeDoors() {
        Village a;
        a.tickCounter = a.noBreedTicks;
    }

    public boolean isMatingSeason() {
        Village a;
        return a.villageDoorInfoList.isEmpty();
    }

    private boolean isWoodDoor(BlockPos a) {
        Village a2;
        Block a3 = a2.worldObj.getBlockState(a).getBlock();
        if (a3 instanceof BlockDoor) {
            if (a3.getMaterial() == Material.water) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void updateVillageRadiusAndCenter() {
        Village a;
        Iterator a2 = a.villageAgressors.iterator();
        while (a2.hasNext()) {
            Village$VillageAggressor a3 = (Village$VillageAggressor)a2.next();
            if (a3.agressor.isPlayerSleeping()) {
                if (Math.abs(a.noBreedTicks - a3.agressionTime) <= 300) continue;
            }
            a2.remove();
        }
    }

    public BlockPos getCenter() {
        Village a;
        return a.center;
    }

    public int getNumVillagers() {
        Village a;
        return a.villageRadius;
    }

    private Vec3 func_179862_a(BlockPos a, int a2, int a3, int a4) {
        int a5;
        int n = a5 = 0;
        while (true) {
            Village a6;
            if (n >= 10) break;
            BlockPos a7 = a.add(a6.worldObj.rand.nextInt(16) - 8, a6.worldObj.rand.nextInt(6) - 3, a6.worldObj.rand.nextInt(16) - 8);
            if (a6.func_179866_a(a7)) {
                if (a6.func_179861_a(new BlockPos(a2, a3, a4), a7)) {
                    return new Vec3(a7.getY(), a7.getX(), a7.getZ());
                }
            }
            n = ++a5;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public void setDefaultPlayerReputation(int n) {
        void a;
        Village a2;
        Village village = a2;
        village.noBreedTicks = a;
        village.updateNumIronGolems();
        village.updateVillageRadiusAndCenter();
        if (n % 20 == 0) {
            a2.updateNumVillagers();
        }
        if (a % 30 == false) {
            a2.removeDeadAndOldAgressors();
        }
        Village village2 = a2;
        int a3 = village2.villageRadius / 10;
        if (village2.numVillagers < a3) {
            if (a2.villageDoorInfoList.size() > 20) {
                if (a2.worldObj.rand.nextInt(7000) == 0) {
                    Village village3 = a2;
                    Vec3 a4 = village3.func_179862_a(village3.center, 2, 4, 2);
                    if (a4 != null) {
                        void a5;
                        EntityIronGolem entityIronGolem = new EntityIronGolem(a2.worldObj);
                        a5.setPosition(a4.zCoord, a4.yCoord, a4.xCoord);
                        a2.worldObj.spawnEntityInWorld((Entity)a5);
                        ++a2.numVillagers;
                    }
                }
            }
        }
    }

    public int getReputationForPlayer(String a) {
        Village a2;
        Integer a3 = (Integer)a2.playerReputation.get(a);
        if (a3 != null) {
            return a3;
        }
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public void writeVillageDataToNBT(NBTTagCompound nBTTagCompound) {
        Iterator iterator;
        Village a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        void v2 = a2;
        void v3 = a2;
        void v4 = a2;
        void v5 = a2;
        v5.setInteger("PopSize", a.villageRadius);
        v5.setInteger("Radius", a.numIronGolems);
        v4.setInteger("Golems", a.numVillagers);
        v4.setInteger("Stable", a.lastAddDoorTimestamp);
        v3.setInteger("Tick", a.noBreedTicks);
        v3.setInteger("MTick", a.tickCounter);
        v2.setInteger("CX", a.center.getY());
        v2.setInteger("CY", a.center.getX());
        v1.setInteger("CZ", a.center.getZ());
        v1.setInteger("ACX", a.centerHelper.getY());
        v0.setInteger("ACY", a.centerHelper.getX());
        v0.setInteger("ACZ", a.centerHelper.getZ());
        NBTTagList a3 = new NBTTagList();
        Iterator iterator2 = iterator = a.villageDoorInfoList.iterator();
        while (iterator2.hasNext()) {
            String a4;
            VillageDoorInfo a5 = (VillageDoorInfo)iterator.next();
            NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
            iterator2 = iterator;
            void v7 = a4;
            void v8 = a4;
            String string = a4;
            ((NBTTagCompound)((Object)string)).setInteger("X", a5.getDoorBlockPos().getY());
            ((NBTTagCompound)((Object)string)).setInteger("Y", a5.getDoorBlockPos().getX());
            v8.setInteger("Z", a5.getDoorBlockPos().getZ());
            v8.setInteger("IDX", a5.getDoorOpeningRestrictionCounter());
            v7.setInteger("IDZ", a5.getInsidePosY());
            v7.setInteger("TS", a5.getInsideOffsetZ());
            a3.appendTag((NBTBase)v7);
        }
        a2.setTag("Doors", a3);
        NBTTagList a6 = new NBTTagList();
        for (String a4 : a.playerReputation.keySet()) {
            NBTTagCompound a7 = new NBTTagCompound();
            GameProfile a8 = MinecraftServer.N().aF().getGameProfileForUsername(a4);
            if (a8 == null) continue;
            NBTTagCompound nBTTagCompound3 = a7;
            nBTTagCompound3.setString("UUID", a8.getId().toString());
            nBTTagCompound3.setInteger("S", (Integer)a.playerReputation.get(a4));
            a6.appendTag(a7);
        }
        a2.setTag("Players", a6);
    }

    private void endMatingSeason() {
        Iterator iterator;
        Village a;
        int a2 = a.villageDoorInfoList.size();
        if (a2 == 0) {
            Village village = a;
            Village village2 = a;
            village.center = new BlockPos(0, 0, 0);
            village.numIronGolems = 0;
            return;
        }
        a.center = new BlockPos(a.centerHelper.getY() / a2, a.centerHelper.getX() / a2, a.centerHelper.getZ() / a2);
        int a3 = 0;
        Iterator iterator2 = iterator = a.villageDoorInfoList.iterator();
        while (iterator2.hasNext()) {
            a3 = Math.max(((VillageDoorInfo)iterator.next()).getDistanceToInsideBlockSq(a.center), a3);
            iterator2 = iterator;
        }
        a.numIronGolems = Math.max(32, (int)Math.sqrt(a3) + 1);
    }

    private boolean func_179861_a(BlockPos a, BlockPos a2) {
        int a3;
        Village a4;
        if (!World.doesBlockHaveSolidTopSurface(a4.worldObj, a2.up())) {
            return false;
        }
        BlockPos blockPos = a2;
        int a5 = blockPos.getY() - a.getY() / 2;
        int a6 = blockPos.getZ() - a.getZ() / 2;
        int n = a3 = a5;
        while (n < a5 + a.getY()) {
            int n2 = a2.getX();
            while (n2 < a2.getX() + a.getX()) {
                int a7;
                int n3 = a6;
                while (n3 < a6 + a.getZ()) {
                    int a8;
                    if (a4.worldObj.getBlockState(new BlockPos(a3, a7, a8)).getBlock().func_181623_g()) {
                        return false;
                    }
                    n3 = ++a8;
                }
                n2 = ++a7;
            }
            n = ++a3;
        }
        return true;
    }

    public VillageDoorInfo getExistedDoor(BlockPos a) {
        Village a2;
        VillageDoorInfo a3 = null;
        int a4 = Integer.MAX_VALUE;
        for (VillageDoorInfo a5 : a2.villageDoorInfoList) {
            int a6 = a5.getDistanceToInsideBlockSq(a);
            if ((a6 > 256 ? (a6 = a6 * 1000) : (a6 = a5.getInsideOffsetX())) >= a4) continue;
            a3 = a5;
            a4 = a6;
        }
        return a3;
    }
}

