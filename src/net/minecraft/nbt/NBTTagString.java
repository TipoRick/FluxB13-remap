/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTSizeTracker;

public class NBTTagString
extends NBTBase {
    private String data;

    @Override
    public boolean hasNoTags() {
        NBTTagString a;
        return a.data.isEmpty();
    }

    @Override
    public byte getId() {
        return 8;
    }

    public NBTTagString() {
        NBTTagString a;
        a.data = "";
    }

    @Override
    public void read(DataInput a, int a2, NBTSizeTracker a3) throws IOException {
        NBTTagString a4;
        a3(288L);
        a4.data = a.readUTF();
        a3(16 * a4.data.length());
    }

    @Override
    public NBTBase copy() {
        NBTTagString a;
        return new NBTTagString(a.data);
    }

    @Override
    public String getString() {
        NBTTagString a;
        return a.data;
    }

    public NBTTagString(String a) {
        NBTTagString a2;
        a2.data = a;
        if (a2.data == null) {
            throw new IllegalArgumentException("Empty string not allowed");
        }
    }

    @Override
    public void write(DataOutput a) throws IOException {
        NBTTagString a2;
        a.writeUTF(a2.data);
    }

    @Override
    public String toString() {
        NBTTagString a;
        return new StringBuilder().insert(0, "\"").append(a.data.replace("\"", "\\\"")).append("\"").toString();
    }

    @Override
    public int hashCode() {
        NBTTagString a;
        return super.hashCode() ^ a.data.hashCode();
    }

    @Override
    public boolean equals(Object a) {
        NBTTagString a2;
        if (!super.equals(a)) {
            return false;
        }
        NBTTagString a3 = (NBTTagString)a;
        if (a2.data == null && a3.data == null || a2.data != null && a2.data.equals(a3.data)) {
            return true;
        }
        return false;
    }
}

