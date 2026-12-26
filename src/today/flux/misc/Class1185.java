/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.util.JsonException$1;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.module.implement.World.scaffold.Normal;

public class Class1185 {
    public final Normal normal;
    public BlockPos blockPos;
    public EnumFacing enumFacing;

    /*
     * WARNING - void declaration
     */
    private Class1185(Normal normal, BlockPos blockPos, EnumFacing enumFacing) {
        void a;
        Class1185 a2;
        Class1185 class1185 = a2;
        a2.normal = normal;
        class1185.blockPos = a;
        class1185.enumFacing = enumFacing;
    }

    public Class1185(Normal a, BlockPos a2, EnumFacing a3, JsonException.1 a4) {
        a5(a, a2, a3);
        Class1185 a5;
    }
}

