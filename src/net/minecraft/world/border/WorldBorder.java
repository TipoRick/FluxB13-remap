/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.border;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.border.EnumBorderStatus;
import net.minecraft.world.border.IBorderListener;

public class WorldBorder {
    private double centerX;
    private int worldSize;
    private double centerZ;
    private int warningTime;
    private double startDiameter;
    private double endDiameter;
    private double damageAmount;
    private long endTime;
    private int warningDistance;
    private long startTime;
    private final List listeners;
    private double damageBuffer;

    public void setTransition(double a) {
        WorldBorder a2;
        Iterator iterator;
        a2.startDiameter = a;
        Iterator iterator2 = iterator = a2.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onSizeChanged(a2, a);
            iterator2 = iterator;
        }
    }

    public void setDamageBuffer(double a) {
        WorldBorder a2;
        Iterator iterator;
        a2.centerZ = a;
        Iterator iterator2 = iterator = a2.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onDamageAmountChanged(a2, a);
            iterator2 = iterator;
        }
    }

    public double minX() {
        double d;
        WorldBorder a;
        double a2 = a.getDamageBuffer() - a.getCenterX() / 2.0;
        if (d < (double)(-a.worldSize)) {
            a2 = -a.worldSize;
        }
        return a2;
    }

    public int getSize() {
        WorldBorder a;
        return a.warningDistance;
    }

    public void setDamageAmount(double a) {
        Iterator iterator;
        WorldBorder a2;
        WorldBorder worldBorder = a2;
        worldBorder.damageBuffer = a;
        worldBorder.centerX = a;
        a2.endTime = a2.startTime = System.currentTimeMillis();
        Iterator iterator2 = iterator = a2.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onDamageBufferChanged(a2, a);
            iterator2 = iterator;
        }
    }

    public WorldBorder() {
        WorldBorder a;
        WorldBorder worldBorder = a;
        WorldBorder worldBorder2 = a;
        WorldBorder worldBorder3 = a;
        WorldBorder worldBorder4 = a;
        worldBorder4.listeners = Lists.newArrayList();
        worldBorder4.damageAmount = 0.0;
        worldBorder3.endDiameter = 0.0;
        worldBorder3.damageBuffer = 6.0E7;
        a.centerX = a.damageBuffer;
        a.worldSize = 29999984;
        worldBorder2.centerZ = 0.2;
        worldBorder2.startDiameter = 5.0;
        worldBorder.warningTime = 15;
        worldBorder.warningDistance = 5;
    }

    public double minZ() {
        double d;
        WorldBorder a;
        double a2 = a.getDamageBuffer() + a.getCenterX() / 2.0;
        if (d > (double)a.worldSize) {
            a2 = a.worldSize;
        }
        return a2;
    }

    public double maxX() {
        WorldBorder a;
        return a.centerX;
    }

    public double maxZ() {
        WorldBorder a;
        return a.centerZ;
    }

    public void setSize(int a) {
        a.worldSize = a;
    }

    public void setWarningTime(int a) {
        WorldBorder a2;
        Iterator iterator;
        a2.warningTime = a;
        Iterator iterator2 = iterator = a2.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onWarningDistanceChanged(a2, a);
            iterator2 = iterator;
        }
    }

    public double getCenterX() {
        WorldBorder a;
        if (a.getStatus() != EnumBorderStatus.GROWING) {
            double d;
            double a2 = (float)(System.currentTimeMillis() - a.endTime) / (float)(a.startTime - a.endTime);
            if (d < 1.0) {
                return a.damageBuffer + (a.centerX - a.damageBuffer) * a2;
            }
            WorldBorder worldBorder = a;
            worldBorder.setDamageAmount(worldBorder.centerX);
        }
        return a.damageBuffer;
    }

    public void addListener(IBorderListener a) {
        WorldBorder a2;
        a2.listeners.add(a);
    }

    public List getListeners() {
        WorldBorder a;
        return Lists.newArrayList((Iterable)a.listeners);
    }

    public double getClosestDistance(Entity a) {
        WorldBorder a2;
        return a2.getClosestDistance(a.lastTickPosX, a.posZ);
    }

    public boolean contains(BlockPos a) {
        WorldBorder a2;
        if ((double)(a.getY() + 1) > a2.getTargetSize() && (double)a.getY() < a2.getCenterZ()) {
            if ((double)(a.getZ() + 1) > a2.minX() && (double)a.getZ() < a2.minZ()) {
                return true;
            }
        }
        return false;
    }

    public static String method151(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5;
        int n5 = (3 ^ 5) << 3 ^ 3;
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

    public int getWarningTime() {
        WorldBorder a;
        return a.worldSize;
    }

    public void setTransition(double a, double a2, long a3) {
        Iterator iterator;
        WorldBorder a4;
        WorldBorder worldBorder = a4;
        WorldBorder worldBorder2 = a4;
        worldBorder2.damageBuffer = a;
        worldBorder2.centerX = a2;
        worldBorder.endTime = System.currentTimeMillis();
        worldBorder.startTime = worldBorder.endTime + a3;
        Iterator iterator2 = iterator = worldBorder.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onTransitionStarted(a4, a, a2, a3);
            iterator2 = iterator;
        }
    }

    public void setWarningDistance(int a) {
        WorldBorder a2;
        Iterator iterator;
        a2.warningDistance = a;
        Iterator iterator2 = iterator = a2.getListeners().iterator();
        while (iterator2.hasNext()) {
            ((IBorderListener)iterator.next()).onWarningTimeChanged(a2, a);
            iterator2 = iterator;
        }
    }

    public EnumBorderStatus getStatus() {
        WorldBorder a;
        if (a.centerX < a.damageBuffer) {
            return EnumBorderStatus.STATIONARY;
        }
        if (a.centerX > a.damageBuffer) {
            return EnumBorderStatus.SHRINKING;
        }
        return EnumBorderStatus.GROWING;
    }

    public double getCenterZ() {
        double d;
        WorldBorder a;
        double a2 = a.getResizeSpeed() + a.getCenterX() / 2.0;
        if (d > (double)a.worldSize) {
            a2 = a.worldSize;
        }
        return a2;
    }

    public boolean contains(ChunkCoordIntPair a) {
        WorldBorder a2;
        if ((double)a.getXStart() > a2.getTargetSize() && (double)a.getCenterXPos() < a2.getCenterZ() && (double)a.getCenterZPosition() > a2.minX() && (double)a.getXEnd() < a2.minZ()) {
            return true;
        }
        return false;
    }

    public double getDiameter() {
        WorldBorder a;
        if (a.startTime == a.endTime) {
            return 0.0;
        }
        return Math.abs(a.damageBuffer - a.centerX) / (double)(a.startTime - a.endTime);
    }

    public boolean contains(AxisAlignedBB a) {
        WorldBorder a2;
        if (a.minX > a2.getTargetSize() && a.maxZ < a2.getCenterZ() && a.maxY > a2.minX() && a.maxX < a2.minZ()) {
            return true;
        }
        return false;
    }

    public double getTargetSize() {
        double d;
        WorldBorder a;
        double a2 = a.getResizeSpeed() - a.getCenterX() / 2.0;
        if (d < (double)(-a.worldSize)) {
            a2 = -a.worldSize;
        }
        return a2;
    }

    public long getTimeUntilTarget() {
        WorldBorder a;
        if (a.getStatus() != EnumBorderStatus.GROWING) {
            return a.startTime - System.currentTimeMillis();
        }
        return 0L;
    }

    public double getDamageBuffer() {
        WorldBorder a;
        return a.endDiameter;
    }

    public int getWarningDistance() {
        WorldBorder a;
        return a.warningTime;
    }

    /*
     * WARNING - void declaration
     */
    public void setCenter(double d, double d2) {
        WorldBorder a;
        Iterator iterator;
        void a2;
        a.damageAmount = a2;
        a.endDiameter = d2;
        Iterator iterator2 = iterator = a.getListeners().iterator();
        while (iterator2.hasNext()) {
            void a3;
            ((IBorderListener)iterator.next()).onCenterChanged(a, (double)a2, (double)a3);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public double getClosestDistance(double a, double a2) {
        void a3;
        WorldBorder a4;
        double d = a2 - a4.minX();
        double a5 = a4.minZ() - a2;
        WorldBorder worldBorder = a4;
        double a6 = a - worldBorder.getTargetSize();
        double a7 = worldBorder.getCenterZ() - a;
        double a8 = Math.min(a6, a7);
        a8 = Math.min(a8, (double)a3);
        return Math.min(a8, a5);
    }

    public double getDamageAmount() {
        WorldBorder a;
        return a.startDiameter;
    }

    public double getResizeSpeed() {
        WorldBorder a;
        return a.damageAmount;
    }
}

