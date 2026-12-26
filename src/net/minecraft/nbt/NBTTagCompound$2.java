/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class NBTTagCompound$2
implements Callable {
    public final int field_82588_a;
    public final NBTTagCompound field_82587_b;

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound$2(NBTTagCompound nBTTagCompound, int n) {
        NBTTagCompound$2 a;
        void a2;
        a.field_82587_b = a2;
        a.field_82588_a = n;
    }

    public String call() throws Exception {
        NBTTagCompound$2 a;
        return NBTBase.NBT_TYPES[a.field_82588_a];
    }
}

