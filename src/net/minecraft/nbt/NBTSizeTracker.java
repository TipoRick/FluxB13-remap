/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.nbt;

import net.minecraft.nbt.NBTSizeTracker$1;

public class NBTSizeTracker {
    private final long max;
    private long read;
    public static final NBTSizeTracker INFINITE = new NBTSizeTracker$1(0L);

    public NBTSizeTracker(long a) {
        NBTSizeTracker a2;
        NBTSizeTracker nBTSizeTracker = a2;
        nBTSizeTracker.read += a / 8L;
        if (nBTSizeTracker.read > a2.max) {
            throw new RuntimeException(new StringBuilder().insert(0, "Tried to read NBT tag that was too big; tried to allocate: ").append(a2.read).append("bytes where max allowed: ").append(a2.max).toString());
        }
    }

    public void read(long l) {
        NBTSizeTracker a;
        a();
        a.max = l;
    }
}

