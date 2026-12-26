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

public class NBTTagInt
extends NBTBase$NBTPrimitive {
    private int data;

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(96L);
        this.data = a.readInt();
    }

    @Override
    public short getShort() {
        NBTTagInt a;
        return (short)(a.data & 0xFFFF);
    }

    @Override
    public NBTBase copy() {
        NBTTagInt a;
        return new NBTTagInt(a.data);
    }

    @Override
    public boolean equals(Object a) {
        NBTTagInt a2;
        if (super.equals(a)) {
            NBTTagInt a3 = (NBTTagInt)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public int hashCode() {
        NBTTagInt a;
        return super.hashCode() ^ a.data;
    }

    @Override
    public byte getId() {
        return 3;
    }

    @Override
    public int getInt() {
        NBTTagInt a;
        return a.data;
    }

    public NBTTagInt(int n) {
        NBTTagInt a;
        a.data = n;
    }

    public NBTTagInt() {
        NBTTagInt a;
    }

    @Override
    public double getDouble() {
        NBTTagInt a;
        return a.data;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagInt a2;
        a.writeInt(a2.data);
    }

    @Override
    public float getFloat() {
        NBTTagInt a;
        return a.data;
    }

    @Override
    public byte getByte() {
        NBTTagInt a;
        return (byte)(a.data & 0xFF);
    }

    @Override
    public long getLong() {
        NBTTagInt a;
        return a.data;
    }

    @Override
    public String toString() {
        NBTTagInt a;
        return new StringBuilder().insert(0, "").append(a.data).toString();
    }
}

