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

public class NBTTagShort
extends NBTBase$NBTPrimitive {
    private short data;

    @Override
    public int getInt() {
        NBTTagShort a;
        return a.data;
    }

    @Override
    public byte getId() {
        NBTTagShort a;
        return (byte)(a.data & 0xFF);
    }

    @Override
    public int hashCode() {
        NBTTagShort a;
        return super.hashCode() ^ a.data;
    }

    @Override
    public NBTBase copy() {
        NBTTagShort a;
        return new NBTTagShort(a.data);
    }

    public NBTTagShort() {
        NBTTagShort a;
    }

    @Override
    public float getFloat() {
        NBTTagShort a;
        return a.data;
    }

    @Override
    public String toString() {
        NBTTagShort a;
        return new StringBuilder().insert(0, "").append(a.data).append("s").toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(80L);
        this.data = a.readShort();
    }

    @Override
    public short getShort() {
        NBTTagShort a;
        return a.data;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagShort a2;
        a.writeShort(a2.data);
    }

    @Override
    public byte getByte() {
        return 2;
    }

    @Override
    public boolean equals(Object a) {
        NBTTagShort a2;
        if (super.equals(a)) {
            NBTTagShort a3 = (NBTTagShort)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public long getLong() {
        NBTTagShort a;
        return a.data;
    }

    public NBTTagShort(short s) {
        NBTTagShort a;
        a.data = s;
    }

    @Override
    public double getDouble() {
        NBTTagShort a;
        return a.data;
    }
}

