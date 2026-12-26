/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.concurrent.Callable;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;

public class TileEntity$3
implements Callable {
    public final TileEntity field_150834_a;

    public TileEntity$3(TileEntity a) {
        TileEntity$3 a2;
        a2.field_150834_a = a;
    }

    public String call() throws Exception {
        TileEntity$3 a;
        IBlockState a2 = a.field_150834_a.worldObj.getBlockState(a.field_150834_a.pos);
        int a3 = a2.getBlock().getStateId(a2);
        if (a3 < 0) {
            return new StringBuilder().insert(0, "Unknown? (Got ").append(a3).append(")").toString();
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = Integer.toBinaryString(a3);
        String a4 = String.format("%4s", objectArray).replace(" ", "0");
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = a3;
        objectArray2[1] = a4;
        return String.format("%1$d / 0x%1$X / 0b%2$s", objectArray2);
    }
}

