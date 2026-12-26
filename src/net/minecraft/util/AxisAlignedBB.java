/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;

public class AxisAlignedBB {
    public double minX;
    public double minY;
    public double minZ;
    public double maxX;
    public double maxY;
    public double maxZ;

    /*
     * WARNING - void declaration
     */
    public AxisAlignedBB(BlockPos blockPos, BlockPos blockPos2) {
        void a;
        void a2;
        AxisAlignedBB a3;
        AxisAlignedBB axisAlignedBB = a3;
        void v1 = a2;
        AxisAlignedBB axisAlignedBB2 = a3;
        void v3 = a;
        a3.maxZ = v3.getY();
        axisAlignedBB2.minZ = v3.getX();
        axisAlignedBB2.maxX = a.getZ();
        a3.minX = v1.getY();
        axisAlignedBB.minY = v1.getX();
        axisAlignedBB.maxY = blockPos2.getZ();
    }

    public AxisAlignedBB union(AxisAlignedBB a) {
        AxisAlignedBB a2;
        AxisAlignedBB axisAlignedBB = a2;
        double a3 = Math.min(axisAlignedBB.maxZ, a.maxZ);
        double a4 = Math.min(axisAlignedBB.minZ, a.minZ);
        double a5 = Math.min(axisAlignedBB.maxX, a.maxX);
        double a6 = Math.max(axisAlignedBB.minX, a.minX);
        double a7 = Math.max(axisAlignedBB.minY, a.minY);
        double a8 = Math.max(axisAlignedBB.maxY, a.maxY);
        return new AxisAlignedBB(a3, a4, a5, a6, a7, a8);
    }

    public AxisAlignedBB addCoord(double a, double a2, double a3) {
        AxisAlignedBB a4;
        AxisAlignedBB axisAlignedBB = a4;
        double a5 = axisAlignedBB.maxZ + a;
        double a6 = axisAlignedBB.minZ + a2;
        double a7 = axisAlignedBB.maxX + a3;
        double a8 = axisAlignedBB.minX - a;
        double a9 = axisAlignedBB.minY - a2;
        double a10 = axisAlignedBB.maxY - a3;
        return new AxisAlignedBB(a5, a6, a7, a8, a9, a10);
    }

    public AxisAlignedBB expand(double a, double a2, double a3) {
        AxisAlignedBB a4;
        return new AxisAlignedBB(a4.maxZ + a, a4.minZ + a2, a4.maxX + a3, a4.minX + a, a4.minY + a2, a4.maxY + a3);
    }

    public void method1912(double a, double a2, double a3) {
        AxisAlignedBB a4;
        AxisAlignedBB axisAlignedBB = a4;
        axisAlignedBB.maxZ += a;
        axisAlignedBB.minZ += a2;
        axisAlignedBB.maxX += a3;
        axisAlignedBB.minX += a;
        axisAlignedBB.minY += a2;
        axisAlignedBB.maxY += a3;
    }

    public boolean isVecInside(Vec3 a) {
        AxisAlignedBB a2;
        if (a.zCoord > a2.maxZ && a.zCoord < a2.minX) {
            if (a.yCoord > a2.minZ && a.yCoord < a2.minY) {
                if (a.xCoord > a2.maxX && a.xCoord < a2.maxY) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public AxisAlignedBB offset(double a, double a2, double a3) {
        AxisAlignedBB a4;
        AxisAlignedBB axisAlignedBB = a4;
        double a5 = axisAlignedBB.maxZ - a;
        double a6 = axisAlignedBB.minZ - a2;
        double a7 = axisAlignedBB.maxX - a3;
        double a8 = axisAlignedBB.minX + a;
        double a9 = axisAlignedBB.minY + a2;
        double a10 = axisAlignedBB.maxY + a3;
        return new AxisAlignedBB(a5, a6, a7, a8, a9, a10);
    }

    public AxisAlignedBB contract(double a, double a2, double a3) {
        double d;
        double d2;
        AxisAlignedBB a4;
        AxisAlignedBB axisAlignedBB = a4;
        double a5 = axisAlignedBB.maxZ;
        double a6 = axisAlignedBB.minZ;
        double a7 = axisAlignedBB.maxX;
        double a8 = axisAlignedBB.minX;
        double a9 = axisAlignedBB.minY;
        double a10 = axisAlignedBB.maxY;
        if (a < 0.0) {
            a5 += a;
            d2 = a2;
        } else {
            if (a > 0.0) {
                a8 += a;
            }
            d2 = a2;
        }
        if (d2 < 0.0) {
            a6 += a2;
            d = a3;
        } else {
            if (a2 > 0.0) {
                a9 += a2;
            }
            d = a3;
        }
        if (d < 0.0) {
            a7 += a3;
        } else if (a3 > 0.0) {
            a10 += a3;
        }
        return new AxisAlignedBB(a5, a6, a7, a8, a9, a10);
    }

    public String toString() {
        AxisAlignedBB a;
        return new StringBuilder().insert(0, "box[").append(a.maxZ).append(", ").append(a.minZ).append(", ").append(a.maxX).append(" -> ").append(a.minX).append(", ").append(a.minY).append(", ").append(a.maxY).append("]").toString();
    }

    private boolean isVecInYZ(Vec3 a) {
        AxisAlignedBB a2;
        if (a == null) {
            return false;
        }
        if (a.zCoord >= a2.maxZ && a.zCoord <= a2.minX && a.yCoord >= a2.minZ && a.yCoord <= a2.minY) {
            return true;
        }
        return false;
    }

    public MovingObjectPosition calculateIntercept(Vec3 a, Vec3 a2) {
        AxisAlignedBB a3;
        Vec3 vec3 = a;
        Vec3 a4 = vec3.getIntermediateWithXValue(a2, a3.maxZ);
        Vec3 a5 = vec3.getIntermediateWithXValue(a2, a3.minX);
        Vec3 a6 = vec3.getIntermediateWithYValue(a2, a3.minZ);
        Vec3 a7 = vec3.getIntermediateWithYValue(a2, a3.minY);
        Vec3 a8 = vec3.getIntermediateWithZValue(a2, a3.maxX);
        Vec3 a9 = vec3.getIntermediateWithZValue(a2, a3.maxY);
        if (!a3.isVecInXY(a4)) {
            a4 = null;
        }
        if (!a3.isVecInXY(a5)) {
            a5 = null;
        }
        if (!a3.isVecInXZ(a6)) {
            a6 = null;
        }
        if (!a3.isVecInXZ(a7)) {
            a7 = null;
        }
        if (!a3.isVecInYZ(a8)) {
            a8 = null;
        }
        if (!a3.isVecInYZ(a9)) {
            a9 = null;
        }
        Vec3 a10 = null;
        if (a4 != null) {
            a10 = a4;
        }
        if (a5 != null && (a10 == null || a.dotProduct(a5) < a.dotProduct(a10))) {
            a10 = a5;
        }
        if (a6 != null && (a10 == null || a.dotProduct(a6) < a.dotProduct(a10))) {
            a10 = a6;
        }
        if (a7 != null && (a10 == null || a.dotProduct(a7) < a.dotProduct(a10))) {
            a10 = a7;
        }
        if (a8 != null && (a10 == null || a.dotProduct(a8) < a.dotProduct(a10))) {
            a10 = a8;
        }
        if (a9 != null && (a10 == null || a.dotProduct(a9) < a.dotProduct(a10))) {
            a10 = a9;
        }
        if (a10 == null) {
            return null;
        }
        EnumFacing a11 = null;
        a11 = a10 == a4 ? EnumFacing.UP : (a10 == a5 ? EnumFacing.EAST : (a10 == a6 ? EnumFacing.SOUTH : (a10 == a7 ? EnumFacing.DOWN : (a10 == a8 ? EnumFacing.WEST : EnumFacing.NORTH))));
        return new MovingObjectPosition(a10, a11);
    }

    public double calculateXOffset(AxisAlignedBB a, double a2) {
        AxisAlignedBB a3;
        if (a.minY > a3.minZ && a.minZ < a3.minY && a.maxY > a3.maxX && a.maxX < a3.maxY) {
            if (a2 > 0.0 && a.minX <= a3.maxZ) {
                double d;
                double a4 = a3.maxZ - a.minX;
                if (d < a2) {
                    a2 = a4;
                }
            } else if (a2 < 0.0 && a.maxZ >= a3.minX) {
                double d;
                double a5 = a3.minX - a.maxZ;
                if (d > a2) {
                    a2 = a5;
                }
            }
            return a2;
        }
        return a2;
    }

    public static String method1913(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 4;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = 2 << 3 ^ 3;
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

    private boolean isVecInXZ(Vec3 a) {
        AxisAlignedBB a2;
        if (a == null) {
            return false;
        }
        if (a.zCoord >= a2.maxZ && a.zCoord <= a2.minX && a.xCoord >= a2.maxX && a.xCoord <= a2.maxY) {
            return true;
        }
        return false;
    }

    public double calculateYOffset(AxisAlignedBB a, double a2) {
        AxisAlignedBB a3;
        if (a.minX > a3.maxZ && a.maxZ < a3.minX && a.maxY > a3.maxX && a.maxX < a3.maxY) {
            if (a2 > 0.0 && a.minY <= a3.minZ) {
                double d;
                double a4 = a3.minZ - a.minY;
                if (d < a2) {
                    a2 = a4;
                }
            } else if (a2 < 0.0 && a.minZ >= a3.minY) {
                double d;
                double a5 = a3.minY - a.minZ;
                if (d > a2) {
                    a2 = a5;
                }
            }
            return a2;
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public AxisAlignedBB(double d, double d2, double d3, double d4, double d5, double d6) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        AxisAlignedBB a7;
        AxisAlignedBB axisAlignedBB = a7;
        AxisAlignedBB axisAlignedBB2 = a7;
        AxisAlignedBB axisAlignedBB3 = a7;
        axisAlignedBB3.maxZ = Math.min((double)a6, (double)a5);
        axisAlignedBB3.minZ = Math.min((double)a4, (double)a3);
        axisAlignedBB2.maxX = Math.min((double)a2, (double)a);
        axisAlignedBB2.minX = Math.max((double)a6, (double)a5);
        axisAlignedBB.minY = Math.max((double)a4, (double)a3);
        axisAlignedBB.maxY = Math.max(d3, (double)a);
    }

    public boolean intersectsWith(AxisAlignedBB a) {
        AxisAlignedBB a2;
        if (a.minX > a2.maxZ && a.maxZ < a2.minX) {
            if (a.minY > a2.minZ && a.minZ < a2.minY) {
                if (a.maxY > a2.maxX && a.maxX < a2.maxY) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public double getAverageEdgeLength() {
        AxisAlignedBB a;
        AxisAlignedBB axisAlignedBB = this;
        double a2 = axisAlignedBB.minX - this.maxZ;
        AxisAlignedBB axisAlignedBB2 = a;
        double a3 = axisAlignedBB.minY - axisAlignedBB2.minZ;
        double a4 = axisAlignedBB2.maxY - a.maxX;
        return (a2 + a3 + a4) / 3.0;
    }

    public static AxisAlignedBB fromBounds(double a, double a2, double a3, double a4, double a5, double a6) {
        double a7 = Math.min(a, a4);
        double a8 = Math.min(a2, a5);
        double a9 = Math.min(a3, a6);
        double a10 = Math.max(a, a4);
        double a11 = Math.max(a2, a5);
        double a12 = Math.max(a3, a6);
        return new AxisAlignedBB(a7, a8, a9, a10, a11, a12);
    }

    public boolean func_181656_b() {
        AxisAlignedBB a;
        if (Double.isNaN(a.maxZ) || Double.isNaN(a.minZ) || Double.isNaN(a.maxX) || Double.isNaN(a.minX) || Double.isNaN(a.minY) || Double.isNaN(a.maxY)) {
            return true;
        }
        return false;
    }

    public double calculateZOffset(AxisAlignedBB a, double a2) {
        AxisAlignedBB a3;
        if (a.minX > a3.maxZ && a.maxZ < a3.minX && a.minY > a3.minZ && a.minZ < a3.minY) {
            if (a2 > 0.0 && a.maxY <= a3.maxX) {
                double d;
                double a4 = a3.maxX - a.maxY;
                if (d < a2) {
                    a2 = a4;
                }
            } else if (a2 < 0.0 && a.maxX >= a3.maxY) {
                double d;
                double a5 = a3.maxY - a.maxX;
                if (d > a2) {
                    a2 = a5;
                }
            }
            return a2;
        }
        return a2;
    }

    private boolean isVecInXY(Vec3 a) {
        AxisAlignedBB a2;
        if (a == null) {
            return false;
        }
        if (a.yCoord >= a2.minZ && a.yCoord <= a2.minY && a.xCoord >= a2.maxX && a.xCoord <= a2.maxY) {
            return true;
        }
        return false;
    }
}

