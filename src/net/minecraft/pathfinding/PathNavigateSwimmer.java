/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathFinder;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.pathfinder.SwimNodeProcessor;

public class PathNavigateSwimmer
extends PathNavigate {
    @Override
    public void pathFollow() {
        PathNavigateSwimmer pathNavigateSwimmer;
        Vec3 a;
        block4: {
            int a2;
            PathNavigateSwimmer a3;
            PathNavigateSwimmer pathNavigateSwimmer2 = a3;
            a = pathNavigateSwimmer2.getEntityPosition();
            reference var2_2 = pathNavigateSwimmer2.theEntity.senses * a3.theEntity.senses;
            int a5 = 6;
            PathNavigateSwimmer pathNavigateSwimmer3 = a3;
            if (a.dotProduct(pathNavigateSwimmer3.currentPath.getVectorFromIndex(pathNavigateSwimmer3.theEntity, a3.currentPath.getCurrentPathLength())) < (double)var2_2) {
                a3.currentPath.incrementPathIndex();
            }
            int n = a2 = Math.min(a3.currentPath.getCurrentPathLength() + a5, a3.currentPath.getCurrentPathIndex() - 1);
            while (n > a3.currentPath.getCurrentPathLength()) {
                Vec3 vec3;
                PathNavigateSwimmer pathNavigateSwimmer4 = a3;
                Vec3 a6 = pathNavigateSwimmer4.currentPath.getVectorFromIndex(pathNavigateSwimmer4.theEntity, a2);
                if (vec3.dotProduct(a) <= 36.0) {
                    if (a3.isDirectPathBetweenPoints(a, a6, 0, 0, 0)) {
                        PathNavigateSwimmer pathNavigateSwimmer5 = a3;
                        pathNavigateSwimmer = pathNavigateSwimmer5;
                        pathNavigateSwimmer5.currentPath.setCurrentPathLength(a2);
                        break block4;
                    }
                }
                n = --a2;
            }
            pathNavigateSwimmer = a3;
        }
        pathNavigateSwimmer.checkForStuck(a);
    }

    @Override
    public PathFinder getPathFinder() {
        return new PathFinder(new SwimNodeProcessor());
    }

    @Override
    public Vec3 getEntityPosition() {
        PathNavigateSwimmer a;
        return new Vec3((double)a.theEntity.bodyHelper, a.theEntity.entityLivingToAttack + (double)a.theEntity.width * 0.5, a.theEntity.limbSwingAmount);
    }

    public PathNavigateSwimmer(EntityLiving a, World a2) {
        super(a, a2);
        PathNavigateSwimmer a3;
    }

    @Override
    public boolean canNavigate() {
        PathNavigateSwimmer a;
        return a.isInLiquid();
    }

    @Override
    public boolean isDirectPathBetweenPoints(Vec3 a, Vec3 a2, int a3, int a4, int a5) {
        PathNavigateSwimmer a6;
        MovingObjectPosition a7 = a6.worldObj.rayTraceBlocks(a, new Vec3(a2.zCoord, a2.yCoord + (double)a6.theEntity.width * 0.5, a2.xCoord), false, true, false);
        if (a7 == null || a7.typeOfHit == MovingObjectPosition$MovingObjectType.BLOCK) {
            return true;
        }
        return false;
    }

    @Override
    public void removeSunnyPath() {
        PathNavigateSwimmer a;
        super.clearPathEntity();
    }
}

