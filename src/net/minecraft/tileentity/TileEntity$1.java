/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import java.util.concurrent.Callable;
import net.minecraft.tileentity.TileEntity;

public class TileEntity$1
implements Callable {
    public final TileEntity field_150830_a;

    public String call() throws Exception {
        TileEntity$1 a;
        return (String)TileEntity.access$000().get(a.field_150830_a.getClass()) + " // " + a.field_150830_a.getClass().getCanonicalName();
    }

    public TileEntity$1(TileEntity a) {
        TileEntity$1 a2;
        a2.field_150830_a = a;
    }
}

