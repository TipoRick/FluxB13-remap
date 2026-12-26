/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;

public final class DocumentEndEvent
extends Event {
    private final boolean explicit;

    public boolean getExplicit() {
        DocumentEndEvent a;
        return a.explicit;
    }

    public boolean is(Event$ID a) {
        if (Event$ID.Scalar == a) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public DocumentEndEvent(Mark mark, Mark mark2, boolean bl) {
        super((Mark)a2, (Mark)a);
        void a;
        void a2;
        DocumentEndEvent a3;
        a3.explicit = bl;
    }
}

