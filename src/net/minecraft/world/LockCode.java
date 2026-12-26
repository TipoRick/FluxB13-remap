/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.nbt.NBTTagCompound;

public class LockCode {
    private final String lock;
    public static final LockCode EMPTY_CODE = new LockCode("");

    public static LockCode fromNBT(NBTTagCompound a) {
        if (a.hasKey("Lock", 8)) {
            String a2 = a.getString("Lock");
            return new LockCode(a2);
        }
        return EMPTY_CODE;
    }

    public boolean isEmpty() {
        LockCode a;
        if (a.lock == null || a.lock.isEmpty()) {
            return true;
        }
        return false;
    }

    public String getLock() {
        LockCode a;
        return a.lock;
    }

    public void toNBT(NBTTagCompound a) {
        LockCode a2;
        a.setString("Lock", a2.lock);
    }

    public LockCode(String string) {
        LockCode a;
        a.lock = string;
    }
}

