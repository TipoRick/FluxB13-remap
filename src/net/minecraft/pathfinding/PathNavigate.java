/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.ChunkCache;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class PathNavigate {
    public EntityLiving theEntity;
    private final PathFinder pathFinder;
    private float heightRequirement;
    public double speed;
    public PathEntity currentPath;
    private int totalTicks;
    private int ticksAtLastPos;
    public World worldObj;
    private final IAttributeInstance pathSearchRange;
    private Vec3 lastPosCheck;

    public PathEntity getPath() {
        PathNavigate a;
        return a.currentPath;
    }

    public abstract boolean noPath();

    public float getPathSearchRange() {
        PathNavigate a;
        return (float)a.pathSearchRange.getAttributeValue();
    }

    public boolean canNavigate() {
        PathNavigate a;
        if (a.currentPath == null || a.currentPath.isFinished()) {
            return true;
        }
        return false;
    }

    public boolean tryMoveToXYZ(double a, double a2, double a3, double a4) {
        PathNavigate a5;
        PathNavigate pathNavigate = a5;
        return pathNavigate.setPath(pathNavigate.getPathToXYZ(MathHelper.floor_double(a), (int)a2, MathHelper.floor_double(a3)), a4);
    }

    public boolean setPath(PathEntity a, double a2) {
        PathNavigate a3;
        if (a == null) {
            a3.currentPath = null;
            return false;
        }
        if (!a.isSamePath(a3.currentPath)) {
            a3.currentPath = a;
        }
        PathNavigate pathNavigate = a3;
        pathNavigate.clearPathEntity();
        if (pathNavigate.currentPath.getCurrentPathIndex() == 0) {
            return false;
        }
        PathNavigate pathNavigate2 = a3;
        pathNavigate2.speed = a2;
        Vec3 a4 = pathNavigate2.getEntityPosition();
        pathNavigate2.totalTicks = pathNavigate2.ticksAtLastPos;
        pathNavigate2.lastPosCheck = a4;
        return true;
    }

    public static String method3260(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 3 ^ 3;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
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

    public void onUpdateNavigation() {
        a.currentPath = null;
    }

    public void checkForStuck(Vec3 a) {
        PathNavigate a2;
        PathNavigate pathNavigate = a2;
        if (pathNavigate.ticksAtLastPos - pathNavigate.totalTicks > 100) {
            if (a.dotProduct(a2.lastPosCheck) < 2.25) {
                a2.onUpdateNavigation();
            }
            a2.totalTicks = a2.ticksAtLastPos;
            a2.lastPosCheck = a;
        }
    }

    public abstract Vec3 getEntityPosition();

    /*
     * WARNING - void declaration
     */
    public void pathFollow() {
        PathNavigate pathNavigate;
        Vec3 a;
        block7: {
            int a2;
            int a3;
            PathNavigate pathNavigate2;
            int a4;
            PathNavigate a5;
            block6: {
                int n;
                PathNavigate pathNavigate3 = a5;
                a = pathNavigate3.getEntityPosition();
                a4 = pathNavigate3.currentPath.getCurrentPathIndex();
                int n2 = n = pathNavigate3.currentPath.getCurrentPathLength();
                while (n2 < a5.currentPath.getCurrentPathIndex()) {
                    void var3_4;
                    if (a5.currentPath.getPathPointFromIndex((int)var3_4).hash != (int)a.yCoord) {
                        a4 = var3_4;
                        pathNavigate2 = a5;
                        break block6;
                    }
                    n2 = ++var3_4;
                }
                pathNavigate2 = a5;
            }
            reference var3_5 = pathNavigate2.theEntity.senses * a5.theEntity.senses * a5.heightRequirement;
            int n = a3 = a5.currentPath.getCurrentPathLength();
            while (n < a4) {
                PathNavigate pathNavigate4 = a5;
                Vec3 a8 = pathNavigate4.currentPath.getVectorFromIndex(pathNavigate4.theEntity, a3);
                if (a.dotProduct(a8) < (double)var3_5) {
                    a5.currentPath.setCurrentPathLength(a3 + 1);
                }
                n = ++a3;
            }
            PathNavigate pathNavigate5 = a5;
            int a6 = MathHelper.ceiling_float_int((float)pathNavigate5.theEntity.senses);
            int a9 = (int)pathNavigate5.theEntity.width + 1;
            int a10 = a6;
            int n3 = a2 = a4 - 1;
            while (n3 >= a5.currentPath.getCurrentPathLength()) {
                PathNavigate pathNavigate6 = a5;
                if (pathNavigate6.isDirectPathBetweenPoints(a, a5.currentPath.getVectorFromIndex(pathNavigate6.theEntity, a2), a6, a9, a10)) {
                    PathNavigate pathNavigate7 = a5;
                    pathNavigate = pathNavigate7;
                    pathNavigate7.currentPath.setCurrentPathLength(a2);
                    break block7;
                }
                n3 = --a2;
            }
            pathNavigate = a5;
        }
        pathNavigate.checkForStuck(a);
    }

    public void clearPathEntity() {
    }

    public abstract PathFinder getPathFinder();

    /*
     * WARNING - void declaration
     */
    public PathEntity getPathToPos(BlockPos a) {
        void a2;
        int a3;
        PathNavigate a4;
        if (!a4.noPath()) {
            return null;
        }
        PathNavigate pathNavigate = a4;
        float f = pathNavigate.getPathSearchRange();
        pathNavigate.worldObj.theProfiler.endStartSection("pathfind");
        PathNavigate pathNavigate2 = a4;
        BlockPos a5 = new BlockPos(pathNavigate2.theEntity);
        int n = a3 = (int)(a2 + 8.0f);
        ChunkCache a6 = new ChunkCache(a4.worldObj, a5.add(-a3, -a3, -a3), a5.add(n, n, n), 0);
        PathEntity a7 = pathNavigate2.pathFinder.createEntityPathTo((IBlockAccess)a6, (Entity)a4.theEntity, a, (float)a2);
        pathNavigate.worldObj.theProfiler.<clinit>();
        return a7;
    }

    public PathNavigate(EntityLiving a, World a2) {
        PathNavigate a3;
        PathNavigate pathNavigate = a3;
        PathNavigate pathNavigate2 = a3;
        PathNavigate pathNavigate3 = a3;
        pathNavigate3.lastPosCheck = new Vec3(0.0, 0.0, 0.0);
        pathNavigate2.heightRequirement = 1.0f;
        pathNavigate2.theEntity = a;
        a3.worldObj = a2;
        pathNavigate.pathSearchRange = a.getEntityAttribute(SharedMonsterAttributes.maxHealth);
        pathNavigate.pathFinder = a3.getPathFinder();
    }

    public boolean isInLiquid() {
        PathNavigate a;
        if (a.theEntity.canBeCollidedWith() || a.theEntity.canBePushed()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public PathEntity getPathToEntityLiving(Entity a) {
        void a2;
        int a3;
        PathNavigate a4;
        if (!a4.noPath()) {
            return null;
        }
        PathNavigate pathNavigate = a4;
        float f = pathNavigate.getPathSearchRange();
        pathNavigate.worldObj.theProfiler.endStartSection("pathfind");
        PathNavigate pathNavigate2 = a4;
        BlockPos a5 = new BlockPos(pathNavigate2.theEntity).east();
        int n = a3 = (int)(a2 + 16.0f);
        ChunkCache a6 = new ChunkCache(a4.worldObj, a5.add(-a3, -a3, -a3), a5.add(n, n, n), 0);
        PathEntity a7 = pathNavigate2.pathFinder.createEntityPathTo((IBlockAccess)a6, (Entity)a4.theEntity, a, (float)a2);
        pathNavigate.worldObj.theProfiler.<clinit>();
        return a7;
    }

    public abstract boolean isDirectPathBetweenPoints(Vec3 var1, Vec3 var2, int var3, int var4, int var5);

    public boolean tryMoveToEntityLiving(Entity a, double a2) {
        PathNavigate a3;
        PathEntity a4 = a3.getPathToEntityLiving(a);
        if (a4 != null) {
            return a3.setPath(a4, a2);
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public final PathEntity getPathToXYZ(double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        PathNavigate a4;
        return a4.getPathToPos(new BlockPos(MathHelper.floor_double((double)a3), (int)a2, MathHelper.floor_double((double)a)));
    }

    public void setSpeed(double a) {
        a.speed = a;
    }

    public void removeSunnyPath() {
        PathNavigate a;
        PathNavigate pathNavigate = a;
        ++pathNavigate.ticksAtLastPos;
        if (!pathNavigate.canNavigate()) {
            Object a2;
            Vec3 a3;
            PathNavigate pathNavigate2;
            if (a.noPath()) {
                PathNavigate pathNavigate3 = a;
                pathNavigate2 = pathNavigate3;
                pathNavigate3.pathFollow();
            } else {
                if (a.currentPath != null && a.currentPath.getCurrentPathLength() < a.currentPath.getCurrentPathIndex()) {
                    PathNavigate pathNavigate4 = a;
                    a3 = pathNavigate4.getEntityPosition();
                    PathNavigate pathNavigate5 = a;
                    a2 = pathNavigate4.currentPath.getVectorFromIndex(pathNavigate5.theEntity, pathNavigate5.currentPath.getCurrentPathLength());
                    if (a3.yCoord > ((Vec3)a2).yCoord && !a.theEntity.prevLimbSwingAmount && MathHelper.floor_double(a3.zCoord) == MathHelper.floor_double(((Vec3)a2).zCoord) && MathHelper.floor_double(a3.xCoord) == MathHelper.floor_double(((Vec3)a2).xCoord)) {
                        PathNavigate pathNavigate6 = a;
                        pathNavigate6.currentPath.setCurrentPathLength(pathNavigate6.currentPath.getCurrentPathLength() + 1);
                    }
                }
                pathNavigate2 = a;
            }
            if (!pathNavigate2.canNavigate()) {
                PathNavigate pathNavigate7 = a;
                a3 = pathNavigate7.currentPath.getPosition(pathNavigate7.theEntity);
                if (a3 != null) {
                    Iterator iterator;
                    a2 = new AxisAlignedBB(a3.zCoord, a3.yCoord, a3.xCoord, a3.zCoord, a3.yCoord, a3.xCoord).offset(0.5, 0.5, 0.5);
                    PathNavigate pathNavigate8 = a;
                    List a4 = pathNavigate8.worldObj.getEntitiesWithinAABBExcludingEntity(pathNavigate8.theEntity, ((AxisAlignedBB)a2).contract(0.0, -1.0, 0.0));
                    double a5 = -1.0;
                    a2 = ((AxisAlignedBB)a2).expand(0.0, 1.0, 0.0);
                    Iterator iterator2 = iterator = a4.iterator();
                    while (iterator2.hasNext()) {
                        a5 = ((AxisAlignedBB)iterator.next()).calculateYOffset((AxisAlignedBB)a2, a5);
                        iterator2 = iterator;
                    }
                    a.theEntity.getMoveHelper().setMoveTo(a3.zCoord, a3.yCoord + a5, a3.xCoord, a.speed);
                }
            }
        }
    }

    public void setHeightRequirement(float a) {
        a.heightRequirement = a;
    }
}

