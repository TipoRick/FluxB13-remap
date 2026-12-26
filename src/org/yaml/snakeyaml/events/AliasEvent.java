/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event$ID;
import org.yaml.snakeyaml.events.NodeEvent;

public final class AliasEvent
extends NodeEvent {
    public AliasEvent(String a, Mark a2, Mark a3) {
        super(a, a2, a3);
        AliasEvent a4;
    }

    public boolean is(Event$ID a) {
        if (Event$ID.Alias == a) {
            return true;
        }
        return false;
    }
}

