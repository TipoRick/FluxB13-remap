/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.CollectionEndEvent;
import org.yaml.snakeyaml.events.Event$ID;

public final class MappingEndEvent
extends CollectionEndEvent {
    public MappingEndEvent(Mark a, Mark a2) {
        super(a, a2);
        MappingEndEvent a3;
    }

    public boolean is(Event$ID a) {
        if (Event$ID.MappingStart == a) {
            return true;
        }
        return false;
    }
}

