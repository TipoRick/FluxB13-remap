/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
package net.minecraft.util;

import com.google.common.base.Objects;
import net.minecraft.util.MathHelper;

public class Vec3i
implements Comparable {
    private final int x;
    private final int y;
    public static final Vec3i NULL_VECTOR = new Vec3i(0, 0, 0);
    private final int z;

    public int getX() {
        Vec3i a;
        return a.x;
    }

    public int getY() {
        Vec3i a;
        return a.z;
    }

    /*
     * WARNING - void declaration
     */
    public Vec3i(int n, int n2, int n3) {
        void a;
        void a2;
        Vec3i a3;
        Vec3i vec3i = a3;
        a3.z = a2;
        vec3i.x = a;
        vec3i.y = n3;
    }

    public Vec3i crossProduct(Vec3i a) {
        Vec3i a2;
        return new Vec3i(a2.getX() * a.getZ() - a2.getZ() * a.getX(), a2.getZ() * a.getY() - a2.getY() * a.getZ(), a2.getY() * a.getX() - a2.getX() * a.getY());
    }

    public double distanceSq(Vec3i a) {
        Vec3i a2;
        return a2.distanceSq(a.getY(), a.getX(), a.getZ());
    }

    public String toString() {
        Vec3i a;
        return Objects.toStringHelper((Object)a).add("x", a.getY()).add("y", a.getX()).add("z", a.getZ()).toString();
    }

    public double distanceSq(double a, double a2, double a3) {
        Vec3i a4;
        Vec3i vec3i = a4;
        double a5 = (double)vec3i.getY() - a;
        double a6 = (double)vec3i.getX() - a2;
        double a7 = (double)vec3i.getZ() - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return d * d + d2 * d2 + d3 * d3;
    }

    public int compareTo(Vec3i a) {
        Vec3i a2;
        if (a2.getX() == a.getX()) {
            if (a2.getZ() == a.getZ()) {
                return a2.getY() - a.getY();
            }
            return a2.getZ() - a.getZ();
        }
        return a2.getX() - a.getX();
    }

    public int getZ() {
        Vec3i a;
        return a.y;
    }

    public int hashCode() {
        Vec3i a;
        return (a.getX() + a.getZ() * 31) * 31 + a.getY();
    }

    public double distanceSqToCenter(double a, double a2, double a3) {
        Vec3i a4;
        Vec3i vec3i = a4;
        double a5 = (double)vec3i.getY() + 0.5 - a;
        double a6 = (double)vec3i.getX() + 0.5 - a2;
        double a7 = (double)vec3i.getZ() + 0.5 - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return d * d + d2 * d2 + d3 * d3;
    }

    public Vec3i(double a, double a2, double a3) {
        a4(MathHelper.floor_double(a), MathHelper.floor_double(a2), MathHelper.floor_double(a3));
        Vec3i a4;
    }

    public boolean equals(Object a) {
        Vec3i a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof Vec3i)) {
            return false;
        }
        Vec3i a3 = (Vec3i)a;
        if (a2.getY() != a3.getY()) {
            return false;
        }
        if (a2.getX() != a3.getX()) {
            return false;
        }
        if (a2.getZ() == a3.getZ()) {
            return true;
        }
        return false;
    }
}

