/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.util.Arrays;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTSizeTracker;

public class NBTTagByteArray
extends NBTBase {
    private byte[] data;

    public NBTTagByteArray() {
        NBTTagByteArray a;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagByteArray a2;
        a.writeInt(a2.data.length);
        a.write(a2.data);
    }

    @Override
    public int hashCode() {
        NBTTagByteArray a;
        return super.hashCode() ^ Arrays.hashCode(a.data);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        NBTTagByteArray a;
        void a2;
        void a3;
        void v0 = a3;
        a2(192L);
        int a4 = v0.readInt();
        a2(8 * a4);
        this.data = new byte[a4];
        v0.readFully(a.data);
    }

    @Override
    public String toString() {
        NBTTagByteArray a;
        return new StringBuilder().insert(0, "[").append(a.data.length).append(" bytes]").toString();
    }

    public NBTTagByteArray(byte[] byArray) {
        NBTTagByteArray a;
        a.data = byArray;
    }

    @Override
    public NBTBase copy() {
        NBTTagByteArray a;
        byte[] a2 = new byte[a.data.length];
        System.arraycopy(a.data, 0, a2, 0, a.data.length);
        return new NBTTagByteArray(a2);
    }

    @Override
    public boolean equals(Object a) {
        NBTTagByteArray a2;
        if (super.equals(a)) {
            return Arrays.equals(a2.data, ((NBTTagByteArray)a).data);
        }
        return false;
    }

    public byte[] getByteArray() {
        NBTTagByteArray a;
        return a.data;
    }

    @Override
    public byte getId() {
        return 7;
    }
}

