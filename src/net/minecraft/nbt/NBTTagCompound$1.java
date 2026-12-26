/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.util.concurrent.Callable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;

public class NBTTagCompound$1
implements Callable {
    public final NBTTagCompound field_82584_b;
    public final String field_82585_a;

    public String call() throws Exception {
        NBTTagCompound$1 a;
        return NBTBase.NBT_TYPES[((NBTBase)NBTTagCompound.access$000(a.field_82584_b).get(a.field_82585_a)).getId()];
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound$1(NBTTagCompound nBTTagCompound, String string) {
        NBTTagCompound$1 a;
        void a2;
        a.field_82584_b = a2;
        a.field_82585_a = string;
    }
}

