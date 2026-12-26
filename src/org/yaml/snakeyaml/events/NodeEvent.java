/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;

public abstract class NodeEvent
extends Event {
    private final String anchor;

    public String getAnchor() {
        NodeEvent a;
        return new StringBuilder().insert(0, "anchor=").append(a.anchor).toString();
    }

    /*
     * WARNING - void declaration
     */
    public NodeEvent(String string, Mark mark, Mark mark2) {
        super((Mark)a2, (Mark)a);
        void a;
        void a2;
        NodeEvent a3;
        a3.anchor = string;
    }

    public String getArguments() {
        NodeEvent a;
        return a.anchor;
    }
}

