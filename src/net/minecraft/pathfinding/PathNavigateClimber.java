/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class PathNavigateClimber
extends PathNavigateGround {
    private BlockPos targetPosition;

    @Override
    public void onUpdateNavigation() {
        block4: {
            block5: {
                PathNavigateClimber a;
                block6: {
                    if (!a.canNavigate()) {
                        super.removeSunnyPath();
                        return;
                    }
                    if (a.targetPosition == null) break block4;
                    PathNavigateClimber pathNavigateClimber = a;
                    double a2 = (double)(a.theEntity.senses * pathNavigateClimber.theEntity.senses);
                    if (!(pathNavigateClimber.theEntity.getDistanceSq(a.targetPosition) >= a2)) break block5;
                    if (a.theEntity.entityLivingToAttack <= (double)a.targetPosition.getX()) break block6;
                    BlockPos blockPos = new BlockPos(a.targetPosition.getY(), MathHelper.floor_double(a.theEntity.entityLivingToAttack), a.targetPosition.getZ());
                    if (!(a.theEntity.getDistanceSq(blockPos) >= a2)) break block5;
                }
                a.theEntity.getMoveHelper().setMoveTo(a.targetPosition.getY(), a.targetPosition.getX(), a.targetPosition.getZ(), a.speed);
                return;
            }
            a.targetPosition = null;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public PathEntity getPathToPos(BlockPos blockPos) {
        PathNavigateClimber a;
        void a2;
        a.targetPosition = a2;
        return super.getPathToPos(blockPos);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public PathEntity getPathToEntityLiving(Entity entity) {
        void a;
        PathNavigateClimber a2;
        PathNavigateClimber pathNavigateClimber = a2;
        a2.targetPosition = new BlockPos((Entity)a);
        return super.getPathToEntityLiving(entity);
    }

    public PathNavigateClimber(EntityLiving a, World a2) {
        super(a, a2);
        PathNavigateClimber a3;
    }

    @Override
    public boolean tryMoveToEntityLiving(Entity a, double a2) {
        PathNavigateClimber a3;
        PathEntity a4 = a3.getPathToEntityLiving(a);
        if (a4 != null) {
            return a3.setPath(a4, a2);
        }
        a3.targetPosition = new BlockPos(a);
        a3.speed = a2;
        return true;
    }
}

