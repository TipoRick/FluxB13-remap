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
import net.minecraft.util.MathHelper;

public class NBTTagDouble
extends NBTBase$NBTPrimitive {
    private double data;

    @Override
    public int hashCode() {
        long a;
        NBTTagDouble a2;
        NBTTagDouble nBTTagDouble = a2;
        long l = a = Double.doubleToLongBits(nBTTagDouble.data);
        return super.hashCode() ^ (int)(l ^ l >>> 32);
    }

    @Override
    public float getFloat() {
        NBTTagDouble a;
        return (float)a.data;
    }

    @Override
    public long getLong() {
        NBTTagDouble a;
        return (long)Math.floor(a.data);
    }

    @Override
    public int getInt() {
        NBTTagDouble a;
        return MathHelper.floor_double(a.data);
    }

    @Override
    public String toString() {
        NBTTagDouble a;
        return new StringBuilder().insert(0, "").append(a.data).append("d").toString();
    }

    public NBTTagDouble() {
        NBTTagDouble a;
    }

    @Override
    public boolean equals(Object a) {
        NBTTagDouble a2;
        if (super.equals(a)) {
            NBTTagDouble a3 = (NBTTagDouble)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public byte getId() {
        NBTTagDouble a;
        return (byte)(MathHelper.floor_double(a.data) & 0xFF);
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagDouble a2;
        a.writeDouble(a2.data);
    }

    @Override
    public short getShort() {
        NBTTagDouble a;
        return (short)(MathHelper.floor_double(a.data) & 0xFFFF);
    }

    @Override
    public double getDouble() {
        NBTTagDouble a;
        return a.data;
    }

    @Override
    public NBTBase copy() {
        NBTTagDouble a;
        return new NBTTagDouble(a.data);
    }

    public NBTTagDouble(double d) {
        NBTTagDouble a;
        a.data = d;
    }

    @Override
    public byte getByte() {
        return 6;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(128L);
        this.data = a.readDouble();
    }
}

