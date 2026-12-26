/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.renderer.EnumFaceDirection$1;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import today.flux.module.implement.World.scaffold.Legit;

public class Class1571 {
    public final Legit legit;
    public EnumFacing enumFacing;
    public BlockPos blockPos;

    public Class1571(Legit a, BlockPos a2, EnumFacing a3, EnumFaceDirection$1 a4) {
        a5(a, a2, a3);
        Class1571 a5;
    }

    /*
     * WARNING - void declaration
     */
    private Class1571(Legit legit, BlockPos blockPos, EnumFacing enumFacing) {
        void a;
        Class1571 a2;
        Class1571 class1571 = a2;
        a2.legit = legit;
        class1571.blockPos = a;
        class1571.enumFacing = enumFacing;
    }
}

