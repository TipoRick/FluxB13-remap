/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;

public final class StreamEndEvent
extends Event {
    public boolean is(Event$ID a) {
        if (Event$ID.DocumentStart == a) {
            return true;
        }
        return false;
    }

    public StreamEndEvent(Mark a, Mark a2) {
        super(a, a2);
        StreamEndEvent a3;
    }
}

