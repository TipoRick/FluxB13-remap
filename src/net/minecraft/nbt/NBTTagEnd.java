/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTSizeTracker;

public class NBTTagEnd
extends NBTBase {
    @Override
    public void write(DataOutput a) throws IOException {
    }

    @Override
    public byte getId() {
        return 0;
    }

    public NBTTagEnd() {
        NBTTagEnd a;
    }

    @Override
    public String toString() {
        return "END";
    }

    @Override
    public NBTBase copy() {
        return new NBTTagEnd();
    }

    @Override
    public void read(DataInput a, int a2, NBTSizeTracker a3) throws IOException {
        a3(64L);
    }
}

