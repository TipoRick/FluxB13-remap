/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.NodeEvent;

public abstract class CollectionStartEvent
extends NodeEvent {
    private final String tag;
    private final boolean implicit;
    private final Boolean flowStyle;

    public String getTag() {
        CollectionStartEvent a;
        return a.tag;
    }

    /*
     * WARNING - void declaration
     */
    public CollectionStartEvent(String string, String string2, boolean bl, Mark mark, Mark mark2, Boolean bl2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        CollectionStartEvent a6;
        CollectionStartEvent collectionStartEvent = a6;
        super((String)a5, (Mark)a4, (Mark)a3);
        a6.tag = a2;
        collectionStartEvent.implicit = a;
        collectionStartEvent.flowStyle = bl2;
    }

    public boolean getImplicit() {
        CollectionStartEvent a;
        return a.implicit;
    }

    public String getArguments() {
        CollectionStartEvent a;
        return new StringBuilder().insert(0, super.getAnchor()).append(", tag=").append(a.tag).append(", implicit=").append(a.implicit).toString();
    }

    public Boolean getFlowStyle() {
        CollectionStartEvent a;
        return a.flowStyle;
    }
}

