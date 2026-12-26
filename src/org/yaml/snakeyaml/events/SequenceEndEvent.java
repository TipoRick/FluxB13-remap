/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.CollectionEndEvent;
import org.yaml.snakeyaml.events.Event$ID;

public final class SequenceEndEvent
extends CollectionEndEvent {
    public boolean is(Event$ID a) {
        if (Event$ID.SequenceEnd == a) {
            return true;
        }
        return false;
    }

    public SequenceEndEvent(Mark a, Mark a2) {
        super(a, a2);
        SequenceEndEvent a3;
    }
}

