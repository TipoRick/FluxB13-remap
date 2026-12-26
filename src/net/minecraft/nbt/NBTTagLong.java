/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTBase$NBTPrimitive;
import net.minecraft.nbt.NBTSizeTracker;

public class NBTTagLong
extends NBTBase$NBTPrimitive {
    private long data;

    @Override
    public double getDouble() {
        NBTTagLong a;
        return a.data;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagLong a2;
        a.writeLong(a2.data);
    }

    public NBTTagLong(long l) {
        NBTTagLong a;
        a.data = l;
    }

    @Override
    public NBTBase copy() {
        NBTTagLong a;
        return new NBTTagLong(a.data);
    }

    @Override
    public int getInt() {
        NBTTagLong a;
        return (int)(a.data & 0xFFFFFFFFFFFFFFFFL);
    }

    @Override
    public boolean equals(Object a) {
        NBTTagLong a2;
        if (super.equals(a)) {
            NBTTagLong a3 = (NBTTagLong)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    public NBTTagLong() {
        NBTTagLong a;
    }

    @Override
    public long getLong() {
        NBTTagLong a;
        return a.data;
    }

    @Override
    public int hashCode() {
        NBTTagLong a;
        return super.hashCode() ^ (int)(a.data ^ a.data >>> 32);
    }

    @Override
    public String toString() {
        NBTTagLong a;
        return new StringBuilder().insert(0, "").append(a.data).append("L").toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(128L);
        this.data = a.readLong();
    }

    @Override
    public byte getId() {
        NBTTagLong a;
        return (byte)(a.data & 0xFFL);
    }

    @Override
    public byte getByte() {
        return 4;
    }

    @Override
    public float getFloat() {
        NBTTagLong a;
        return a.data;
    }

    @Override
    public short getShort() {
        NBTTagLong a;
        return (short)(a.data & 0xFFFFL);
    }
}

