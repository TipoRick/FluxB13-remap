/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import net.minecraft.enchantment.EnchantmentHelper$1;
import today.flux.misc.Class1475;

public class MoveEvent
implements EnchantmentHelper$1 {
    private boolean flag;
    private boolean flag2;
    public double doubleValue;
    public double doubleValue2;
    private Class1475 class1475;
    public double doubleValue3;

    public Class1475 getClass1475() {
        MoveEvent a;
        return a.class1475;
    }

    public double getDoubleValue2() {
        MoveEvent a;
        return a.doubleValue2;
    }

    /*
     * WARNING - void declaration
     */
    public MoveEvent(Class1475 class1475, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        MoveEvent a4;
        MoveEvent moveEvent = a4;
        MoveEvent moveEvent2 = a4;
        moveEvent2.doubleValue = a3;
        moveEvent2.doubleValue3 = a2;
        moveEvent.doubleValue2 = a;
        moveEvent.class1475 = class1475;
    }

    public void setDoubleValue(double a) {
        a.doubleValue = a;
    }

    public void setDoubleValue3(double a) {
        a.doubleValue3 = a;
    }

    public void setFlag(boolean a) {
        a.flag = a;
    }

    public boolean isFlag() {
        MoveEvent a;
        return a.flag;
    }

    public double getDoubleValue3() {
        MoveEvent a;
        return a.doubleValue3;
    }

    public void setDoubleValue2(double a) {
        a.doubleValue2 = a;
    }

    public void setClass1475(Class1475 a) {
        a.class1475 = a;
    }

    public double getDoubleValue() {
        MoveEvent a;
        return a.doubleValue;
    }

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public boolean isFlag2() {
        MoveEvent a;
        return a.flag2;
    }
}

