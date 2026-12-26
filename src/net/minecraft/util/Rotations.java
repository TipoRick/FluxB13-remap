/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;

public class Rotations {
    public final float x;
    public final float y;
    public final float z;

    /*
     * WARNING - void declaration
     */
    public Rotations(NBTTagList nBTTagList) {
        void a;
        Rotations a2;
        Rotations rotations = a2;
        void v1 = a;
        a2.y = v1.getFloatAt(0);
        rotations.z = v1.getFloatAt(1);
        rotations.x = nBTTagList.getFloatAt(2);
    }

    public static String method3012(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int n4 = n2;
        int n5 = 5 << 4;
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

    /*
     * WARNING - void declaration
     */
    public Rotations(float f, float f2, float f3) {
        void a;
        void a2;
        Rotations a3;
        Rotations rotations = a3;
        a3.y = a2;
        rotations.z = a;
        rotations.x = f3;
    }

    public float getX() {
        Rotations a;
        return a.x;
    }

    public NBTTagList writeToNBT() {
        Rotations a;
        NBTTagList a2 = new NBTTagList();
        a2.appendTag(new NBTTagFloat(a.y));
        a2.appendTag(new NBTTagFloat(a.z));
        NBTTagList nBTTagList = a2;
        a2.appendTag(new NBTTagFloat(a.x));
        return a2;
    }

    public float getY() {
        Rotations a;
        return a.y;
    }

    public boolean equals(Object a) {
        Rotations a2;
        if (!(a instanceof Rotations)) {
            return false;
        }
        Rotations a3 = (Rotations)a;
        if (a2.y == a3.y && a2.z == a3.z && a2.x == a3.x) {
            return true;
        }
        return false;
    }

    public float getZ() {
        Rotations a;
        return a.z;
    }
}

