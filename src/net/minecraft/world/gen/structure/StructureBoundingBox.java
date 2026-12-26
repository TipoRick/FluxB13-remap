/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
package net.minecraft.world.gen.structure;

import com.google.common.base.Objects;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3i;

public class StructureBoundingBox {
    public int minX;
    public int minY;
    public int minZ;
    public int maxX;
    public int maxY;
    public int maxZ;

    public static StructureBoundingBox getComponentToAddBoundingBox(int a, int a2, int a3, int a4, int a5, int a6, int a7, int a8, int a9, EnumFacing a10) {
        switch (a10) {
            case WEST: {
                return new StructureBoundingBox(a + a4, a2 + a5, a3 - a9 + 1 + a6, a + a7 - 1 + a4, a2 + a8 - 1 + a5, a3 + a6);
            }
            case NORTH: {
                return new StructureBoundingBox(a + a4, a2 + a5, a3 + a6, a + a7 - 1 + a4, a2 + a8 - 1 + a5, a3 + a9 - 1 + a6);
            }
            case UP: {
                return new StructureBoundingBox(a - a9 + 1 + a6, a2 + a5, a3 + a4, a + a6, a2 + a8 - 1 + a5, a3 + a7 - 1 + a4);
            }
            case EAST: {
                return new StructureBoundingBox(a + a6, a2 + a5, a3 + a4, a + a9 - 1 + a6, a2 + a8 - 1 + a5, a3 + a7 - 1 + a4);
            }
        }
        return new StructureBoundingBox(a + a4, a2 + a5, a3 + a6, a + a7 - 1 + a4, a2 + a8 - 1 + a5, a3 + a9 - 1 + a6);
    }

    /*
     * WARNING - void declaration
     */
    public StructureBoundingBox(Vec3i vec3i, Vec3i vec3i2) {
        void a;
        void a2;
        StructureBoundingBox a3;
        StructureBoundingBox structureBoundingBox = a3;
        void v1 = a2;
        StructureBoundingBox structureBoundingBox2 = a3;
        void v3 = a2;
        a3.maxY = Math.min(v3.getY(), a.getY());
        structureBoundingBox2.maxZ = Math.min(v3.getX(), a.getX());
        structureBoundingBox2.minZ = Math.min(a2.getZ(), a.getZ());
        a3.minX = Math.max(v1.getY(), a.getY());
        structureBoundingBox.minY = Math.max(v1.getX(), a.getX());
        structureBoundingBox.maxX = Math.max(vec3i.getZ(), a.getZ());
    }

    public String toString() {
        StructureBoundingBox a;
        return Objects.toStringHelper((Object)a).add("x0", a.maxY).add("y0", a.maxZ).add("z0", a.minZ).add("x1", a.minX).add("y1", a.minY).add("z1", a.maxX).toString();
    }

    public int getXSize() {
        StructureBoundingBox a;
        StructureBoundingBox structureBoundingBox = a;
        return structureBoundingBox.minY - structureBoundingBox.maxZ + 1;
    }

    public static StructureBoundingBox getNewBoundingBox() {
        return new StructureBoundingBox(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /*
     * WARNING - void declaration
     */
    public StructureBoundingBox(int[] nArray) {
        StructureBoundingBox a;
        if (nArray.length == 6) {
            void a2;
            StructureBoundingBox structureBoundingBox = a;
            void v1 = a2;
            StructureBoundingBox structureBoundingBox2 = a;
            void v3 = a2;
            a.maxY = v3[0];
            structureBoundingBox2.maxZ = v3[1];
            structureBoundingBox2.minZ = a2[2];
            a.minX = v1[3];
            structureBoundingBox.minY = v1[4];
            structureBoundingBox.maxX = a2[5];
        }
    }

    public static StructureBoundingBox func_175899_a(int a, int a2, int a3, int a4, int a5, int a6) {
        return new StructureBoundingBox(Math.min(a, a4), Math.min(a2, a5), Math.min(a3, a6), Math.max(a, a4), Math.max(a2, a5), Math.max(a3, a6));
    }

    public void offset(int a, int a2, int a3) {
        StructureBoundingBox a4;
        StructureBoundingBox structureBoundingBox = a4;
        structureBoundingBox.maxY += a;
        structureBoundingBox.maxZ += a2;
        structureBoundingBox.minZ += a3;
        structureBoundingBox.minX += a;
        structureBoundingBox.minY += a2;
        structureBoundingBox.maxX += a3;
    }

    /*
     * WARNING - void declaration
     */
    public StructureBoundingBox(StructureBoundingBox structureBoundingBox) {
        void a;
        StructureBoundingBox a2;
        StructureBoundingBox structureBoundingBox2 = a2;
        void v1 = a;
        StructureBoundingBox structureBoundingBox3 = a2;
        void v3 = a;
        a2.maxY = v3.maxY;
        structureBoundingBox3.maxZ = v3.maxZ;
        structureBoundingBox3.minZ = a.minZ;
        a2.minX = v1.minX;
        structureBoundingBox2.minY = v1.minY;
        structureBoundingBox2.maxX = structureBoundingBox.maxX;
    }

    public NBTTagIntArray toNBTTagIntArray() {
        StructureBoundingBox a;
        int[] nArray = new int[6];
        nArray[0] = a.maxY;
        nArray[1] = a.maxZ;
        nArray[2] = a.minZ;
        nArray[3] = a.minX;
        nArray[4] = a.minY;
        nArray[5] = a.maxX;
        return new NBTTagIntArray(nArray);
    }

    public Vec3i func_175896_b() {
        StructureBoundingBox a;
        StructureBoundingBox structureBoundingBox = a;
        StructureBoundingBox structureBoundingBox2 = a;
        StructureBoundingBox structureBoundingBox3 = a;
        return new Vec3i(structureBoundingBox.minX - structureBoundingBox.maxY, structureBoundingBox2.minY - structureBoundingBox2.maxZ, structureBoundingBox3.maxX - structureBoundingBox3.minZ);
    }

    /*
     * WARNING - void declaration
     */
    public StructureBoundingBox(int n, int n2, int n3, int n4, int n5, int n6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        StructureBoundingBox a6;
        StructureBoundingBox structureBoundingBox = a6;
        StructureBoundingBox structureBoundingBox2 = a6;
        StructureBoundingBox structureBoundingBox3 = a6;
        structureBoundingBox3.maxY = a5;
        structureBoundingBox3.maxZ = a4;
        structureBoundingBox2.minZ = a3;
        structureBoundingBox2.minX = a2;
        structureBoundingBox.minY = a;
        structureBoundingBox.maxX = n6;
    }

    public static String method528(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 3);
        int n5 = 3 << 3 ^ (2 ^ 5);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public StructureBoundingBox() {
        StructureBoundingBox a;
    }

    public int getYSize() {
        StructureBoundingBox a;
        StructureBoundingBox structureBoundingBox = a;
        return structureBoundingBox.maxX - structureBoundingBox.minZ + 1;
    }

    public boolean isVecInside(Vec3i a) {
        StructureBoundingBox a2;
        if (a.getY() >= a2.maxY && a.getY() <= a2.minX && a.getZ() >= a2.minZ && a.getZ() <= a2.maxX && a.getX() >= a2.maxZ && a.getX() <= a2.minY) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public StructureBoundingBox(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureBoundingBox a5;
        StructureBoundingBox structureBoundingBox = a5;
        StructureBoundingBox structureBoundingBox2 = a5;
        StructureBoundingBox structureBoundingBox3 = a5;
        structureBoundingBox3.maxY = a4;
        structureBoundingBox3.minZ = a3;
        structureBoundingBox2.minX = a2;
        structureBoundingBox2.maxX = a;
        structureBoundingBox.maxZ = 1;
        structureBoundingBox.minY = 512;
    }

    public boolean intersectsWith(int a, int a2, int a3, int a4) {
        StructureBoundingBox a5;
        if (a5.minX >= a && a5.maxY <= a3 && a5.maxX >= a2 && a5.minZ <= a4) {
            return true;
        }
        return false;
    }

    public int getZSize() {
        StructureBoundingBox a;
        StructureBoundingBox structureBoundingBox = a;
        return structureBoundingBox.minX - structureBoundingBox.maxY + 1;
    }

    public void expandTo(StructureBoundingBox a) {
        StructureBoundingBox a2;
        StructureBoundingBox structureBoundingBox = a2;
        structureBoundingBox.maxY = Math.min(structureBoundingBox.maxY, a.maxY);
        structureBoundingBox.maxZ = Math.min(structureBoundingBox.maxZ, a.maxZ);
        structureBoundingBox.minZ = Math.min(structureBoundingBox.minZ, a.minZ);
        structureBoundingBox.minX = Math.max(structureBoundingBox.minX, a.minX);
        structureBoundingBox.minY = Math.max(structureBoundingBox.minY, a.minY);
        structureBoundingBox.maxX = Math.max(structureBoundingBox.maxX, a.maxX);
    }

    public boolean intersectsWith(StructureBoundingBox a) {
        StructureBoundingBox a2;
        if (a2.minX >= a.maxY && a2.maxY <= a.minX && a2.maxX >= a.minZ && a2.minZ <= a.maxX && a2.minY >= a.maxZ && a2.maxZ <= a.minY) {
            return true;
        }
        return false;
    }

    public Vec3i getCenter() {
        StructureBoundingBox a;
        StructureBoundingBox structureBoundingBox = a;
        StructureBoundingBox structureBoundingBox2 = a;
        StructureBoundingBox structureBoundingBox3 = a;
        return new BlockPos(structureBoundingBox.maxY + (structureBoundingBox.minX - a.maxY + 1) / 2, structureBoundingBox2.maxZ + (structureBoundingBox2.minY - a.maxZ + 1) / 2, structureBoundingBox3.minZ + (structureBoundingBox3.maxX - a.minZ + 1) / 2);
    }
}

