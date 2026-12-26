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

public class NBTTagByte
extends NBTBase$NBTPrimitive {
    private byte data;

    @Override
    public NBTBase copy() {
        NBTTagByte a;
        return new NBTTagByte(a.data);
    }

    public NBTTagByte() {
        NBTTagByte a;
    }

    @Override
    public float getFloat() {
        NBTTagByte a;
        return a.data;
    }

    @Override
    public byte getId() {
        return 1;
    }

    public NBTTagByte(byte by) {
        NBTTagByte a;
        a.data = by;
    }

    @Override
    public byte getByte() {
        NBTTagByte a;
        return a.data;
    }

    @Override
    public String toString() {
        NBTTagByte a;
        return new StringBuilder().insert(0, "").append(a.data).append("b").toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(72L);
        this.data = a.readByte();
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagByte a2;
        a.writeByte(a2.data);
    }

    @Override
    public int getInt() {
        NBTTagByte a;
        return a.data;
    }

    @Override
    public boolean equals(Object a) {
        NBTTagByte a2;
        if (super.equals(a)) {
            NBTTagByte a3 = (NBTTagByte)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public short getShort() {
        NBTTagByte a;
        return a.data;
    }

    @Override
    public int hashCode() {
        NBTTagByte a;
        return super.hashCode() ^ a.data;
    }

    @Override
    public long getLong() {
        NBTTagByte a;
        return a.data;
    }

    @Override
    public double getDouble() {
        NBTTagByte a;
        return a.data;
    }
}

