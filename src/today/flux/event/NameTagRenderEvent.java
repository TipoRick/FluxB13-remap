/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import net.minecraft.entity.Entity;

public class NameTagRenderEvent
extends EventCancellable {
    private double doubleValue;
    private double doubleValue2;
    private double doubleValue3;
    private Entity entity;

    public double getDoubleValue() {
        NameTagRenderEvent a;
        return a.doubleValue;
    }

    /*
     * WARNING - void declaration
     */
    public NameTagRenderEvent(Entity entity, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        NameTagRenderEvent a4;
        NameTagRenderEvent nameTagRenderEvent = a4;
        NameTagRenderEvent nameTagRenderEvent2 = a4;
        nameTagRenderEvent2.entity = a3;
        nameTagRenderEvent2.doubleValue = a2;
        nameTagRenderEvent.doubleValue2 = a;
        nameTagRenderEvent.doubleValue3 = d3;
    }

    public double getDoubleValue2() {
        NameTagRenderEvent a;
        return a.doubleValue2;
    }

    public Entity getEntity() {
        NameTagRenderEvent a;
        return a.entity;
    }

    public double getDoubleValue3() {
        NameTagRenderEvent a;
        return a.doubleValue3;
    }
}

