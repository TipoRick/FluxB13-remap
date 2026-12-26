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

public class NBTTagIntArray
extends NBTBase {
    private int[] intArray;

    public NBTTagIntArray(int[] nArray) {
        NBTTagIntArray a;
        a.intArray = nArray;
    }

    @Override
    public void write(DataOutput a) throws IOException {
        int a2;
        NBTTagIntArray a3;
        a.writeInt(a3.intArray.length);
        int n = a2 = 0;
        while (n < a3.intArray.length) {
            a.writeInt(a3.intArray[a2++]);
            n = a2;
        }
    }

    @Override
    public byte getId() {
        return 11;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void read(DataInput dataInput, int n, NBTSizeTracker nBTSizeTracker) throws IOException {
        int a;
        void a2;
        void a3;
        void v0 = a3;
        v0(192L);
        int a4 = a2.readInt();
        v0(32 * a4);
        this.intArray = new int[a4];
        int n2 = a = 0;
        while (n2 < a4) {
            a.intArray[a++] = a2.readInt();
            n2 = a;
        }
    }

    @Override
    public boolean equals(Object a) {
        NBTTagIntArray a2;
        if (super.equals(a)) {
            return Arrays.equals(a2.intArray, ((NBTTagIntArray)a).intArray);
        }
        return false;
    }

    public NBTTagIntArray() {
        NBTTagIntArray a;
    }

    @Override
    public String toString() {
        int n;
        NBTTagIntArray a;
        String a2 = "[";
        int[] nArray = a.intArray;
        int n2 = a.intArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int a3 = nArray[n];
            a2 = new StringBuilder().insert(0, a2).append(a3).append(",").toString();
            n3 = ++n;
        }
        return new StringBuilder().insert(0, a2).append("]").toString();
    }

    @Override
    public int hashCode() {
        NBTTagIntArray a;
        return super.hashCode() ^ Arrays.hashCode(a.intArray);
    }

    @Override
    public NBTBase copy() {
        NBTTagIntArray a;
        int[] a2 = new int[a.intArray.length];
        System.arraycopy(a.intArray, 0, a2, 0, a.intArray.length);
        return new NBTTagIntArray(a2);
    }

    public int[] getIntArray() {
        NBTTagIntArray a;
        return a.intArray;
    }
}

