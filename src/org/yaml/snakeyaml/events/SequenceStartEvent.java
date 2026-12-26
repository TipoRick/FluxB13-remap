/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.CollectionStartEvent;
import org.yaml.snakeyaml.events.Event$ID;

public final class SequenceStartEvent
extends CollectionStartEvent {
    public boolean is(Event$ID a) {
        if (Event$ID.MappingEnd == a) {
            return true;
        }
        return false;
    }

    public SequenceStartEvent(String a, String a2, boolean a3, Mark a4, Mark a5, Boolean a6) {
        super(a, a2, a3, a4, a5, a6);
        SequenceStartEvent a7;
    }
}

