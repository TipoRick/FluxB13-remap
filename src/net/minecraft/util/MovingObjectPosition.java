/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.Vec3;

public class MovingObjectPosition {
    public Vec3 hitVec;
    public EnumFacing sideHit;
    private BlockPos blockPos;
    public Entity entityHit;
    public MovingObjectPosition$MovingObjectType typeOfHit;

    public static String method3213(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5;
        int cfr_ignored_0 = 3 << 3 ^ 5;
        int n4 = n2;
        int n5 = 3 << 3 ^ 1;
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

    public MovingObjectPosition(Vec3 a, EnumFacing a2, BlockPos a3) {
        a4(MovingObjectPosition$MovingObjectType.ENTITY, a, a2, a3);
        MovingObjectPosition a4;
    }

    public String toString() {
        MovingObjectPosition a;
        return new StringBuilder().insert(0, "HitResult{type=").append((Object)a.typeOfHit).append(", blockpos=").append(a.blockPos).append(", f=").append(a.sideHit).append(", pos=").append(a.hitVec).append(", entity=").append(a.entityHit).append('}').toString();
    }

    /*
     * WARNING - void declaration
     */
    public MovingObjectPosition(Entity entity, Vec3 vec3) {
        void a;
        MovingObjectPosition a2;
        MovingObjectPosition movingObjectPosition = a2;
        a2.typeOfHit = MovingObjectPosition$MovingObjectType.MISS;
        movingObjectPosition.entityHit = a;
        movingObjectPosition.hitVec = vec3;
    }

    public MovingObjectPosition(Vec3 a, EnumFacing a2) {
        a3(MovingObjectPosition$MovingObjectType.ENTITY, a, a2, BlockPos.ORIGIN);
        MovingObjectPosition a3;
    }

    /*
     * WARNING - void declaration
     */
    public MovingObjectPosition(MovingObjectPosition$MovingObjectType movingObjectPosition$MovingObjectType, Vec3 vec3, EnumFacing enumFacing, BlockPos blockPos) {
        void a;
        void a2;
        void a3;
        MovingObjectPosition a4;
        MovingObjectPosition movingObjectPosition = a4;
        a4.typeOfHit = a3;
        movingObjectPosition.blockPos = a2;
        movingObjectPosition.sideHit = enumFacing;
        MovingObjectPosition movingObjectPosition2 = a4;
        movingObjectPosition.hitVec = new Vec3(a.zCoord, a.yCoord, a.xCoord);
    }

    public BlockPos getBlockPos() {
        MovingObjectPosition a;
        return a.blockPos;
    }

    public MovingObjectPosition(Entity a) {
        MovingObjectPosition a2;
        Entity entity = a;
        Entity entity2 = a;
        a2(entity2, new Vec3(entity2.lastTickPosX, a.motionY, a.posZ));
    }
}

