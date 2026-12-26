/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;

public class StepEvent
extends EventCancellable {
    private double doubleValue;

    public double getDoubleValue() {
        StepEvent a;
        return a.doubleValue;
    }

    public StepEvent(double d) {
        StepEvent a;
        a.doubleValue = d;
    }
}

