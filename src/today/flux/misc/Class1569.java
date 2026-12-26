/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import today.flux.module.implement.World.scaffold.Hypixel;

public class Class1569 {
    public EnumFacing enumFacing;
    public final Hypixel hypixel;
    public Vec3 vec3;
    public BlockPos blockPos;

    public Class1569(Hypixel a, BlockPos a2, EnumFacing a3, Vec3 a4, IEntityLivingData a5) {
        a6(a, a2, a3, a4);
        Class1569 a6;
    }

    /*
     * WARNING - void declaration
     */
    private Class1569(Hypixel hypixel, BlockPos blockPos, EnumFacing enumFacing, Vec3 vec3) {
        void a;
        void a2;
        Class1569 a3;
        Class1569 class1569 = a3;
        a3.hypixel = hypixel;
        a3.blockPos = a2;
        class1569.enumFacing = a;
        class1569.vec3 = vec3;
    }
}

