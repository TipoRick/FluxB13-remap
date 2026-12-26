/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.nbt.NBTTagCompound;

public abstract class WorldSavedData {
    public final String mapName;
    private boolean dirty;

    public abstract void readFromNBT(NBTTagCompound var1);

    public boolean isDirty() {
        WorldSavedData a;
        return a.dirty;
    }

    public void setDirty(boolean a) {
        a.dirty = a;
    }

    public void markDirty() {
        WorldSavedData a;
        a.setDirty(true);
    }

    public static String method288(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 2 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 1 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public WorldSavedData(String string) {
        WorldSavedData a;
        a.mapName = string;
    }

    public abstract void writeToNBT(NBTTagCompound var1);
}

