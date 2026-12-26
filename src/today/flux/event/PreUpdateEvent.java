/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;

public class PreUpdateEvent
extends EventCancellable {
    public double doubleValue;
    public boolean flag;
    private float floatValue;
    private boolean flag2;
    public double doubleValue2;
    public double doubleValue3;
    private float floatValue2;

    /*
     * WARNING - void declaration
     */
    public PreUpdateEvent(double d, double d2, double d3, float f, float f2, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        PreUpdateEvent a6;
        PreUpdateEvent preUpdateEvent = a6;
        PreUpdateEvent preUpdateEvent2 = a6;
        PreUpdateEvent preUpdateEvent3 = a6;
        preUpdateEvent3.doubleValue3 = a5;
        preUpdateEvent3.doubleValue2 = a4;
        preUpdateEvent2.doubleValue = a3;
        preUpdateEvent2.floatValue = a2;
        preUpdateEvent.floatValue2 = a;
        preUpdateEvent.flag = bl;
    }

    /*
     * WARNING - void declaration
     */
    public void method1850(float f) {
        void a;
        PreUpdateEvent a2;
        PreUpdateEvent preUpdateEvent = a2;
        preUpdateEvent.floatValue2 = a;
        preUpdateEvent.flag2 = true;
    }

    public float getFloatValue() {
        PreUpdateEvent a;
        return a.floatValue;
    }

    /*
     * WARNING - void declaration
     */
    public void method1852(float f) {
        void a;
        PreUpdateEvent a2;
        PreUpdateEvent preUpdateEvent = a2;
        preUpdateEvent.floatValue = a;
        preUpdateEvent.flag2 = true;
    }

    public float getFloatValue2() {
        PreUpdateEvent a;
        return a.floatValue2;
    }

    /*
     * WARNING - void declaration
     */
    public void method1854(float[] fArray) {
        void a;
        PreUpdateEvent a2;
        PreUpdateEvent preUpdateEvent = a2;
        void v1 = a;
        a2.floatValue = v1[0];
        preUpdateEvent.floatValue2 = v1[1];
        preUpdateEvent.flag2 = true;
    }

    public boolean isFlag2() {
        PreUpdateEvent a;
        return a.flag2;
    }
}

