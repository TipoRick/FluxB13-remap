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

public class NBTTagFloat
extends NBTBase$NBTPrimitive {
    private float data;

    @Override
    public long getLong() {
        NBTTagFloat a;
        return (long)a.data;
    }

    @Override
    public int hashCode() {
        NBTTagFloat a;
        return super.hashCode() ^ Float.floatToIntBits(a.data);
    }

    @Override
    public short getShort() {
        NBTTagFloat a;
        return (short)(MathHelper.floor_float(a.data) & 0xFFFF);
    }

    @Override
    public float getFloat() {
        NBTTagFloat a;
        return a.data;
    }

    @Override
    public boolean equals(Object a) {
        NBTTagFloat a2;
        if (super.equals(a)) {
            NBTTagFloat a3 = (NBTTagFloat)a;
            if (a2.data == a3.data) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public byte getId() {
        return 5;
    }

    @Override
    public String toString() {
        NBTTagFloat a;
        return new StringBuilder().insert(0, "").append(a.data).append("f").toString();
    }

    @Override
    public NBTBase copy() {
        NBTTagFloat a;
        return new NBTTagFloat(a.data);
    }

    @Override
    public int getInt() {
        NBTTagFloat a;
        return MathHelper.floor_float(a.data);
    }

    @Override
    public byte getByte() {
        NBTTagFloat a;
        return (byte)(MathHelper.floor_float(a.data) & 0xFF);
    }

    public NBTTagFloat() {
        NBTTagFloat a;
    }

    @Override
    public double getDouble() {
        NBTTagFloat a;
        return a.data;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagFloat a2;
        a.writeFloat(a2.data);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        void a;
        void a2;
        a2(96L);
        this.data = a.readFloat();
    }

    public NBTTagFloat(float f) {
        NBTTagFloat a;
        a.data = f;
    }
}

