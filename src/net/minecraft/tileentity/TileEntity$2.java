/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.concurrent.Callable;
import net.minecraft.block.Block;
import net.minecraft.tileentity.TileEntity;

public class TileEntity$2
implements Callable {
    public final TileEntity field_150832_a;

    public TileEntity$2(TileEntity a) {
        TileEntity$2 a2;
        a2.field_150832_a = a;
    }

    public String call() throws Exception {
        TileEntity$2 a;
        int a2 = Block.getIdFromBlock(a.field_150832_a.worldObj.getBlockState(a.field_150832_a.pos).getBlock());
        try {
            Object[] objectArray = new Object[3];
            objectArray[0] = a2;
            objectArray[1] = Block.getBlockById(a2).getLocalizedName();
            objectArray[2] = Block.getBlockById(a2).getClass().getCanonicalName();
            return String.format("ID #%d (%s // %s)", objectArray);
        }
        catch (Throwable a3) {
            return new StringBuilder().insert(0, "ID #").append(a2).toString();
        }
    }
}

