/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event$ID;
import org.yaml.snakeyaml.events.ImplicitTuple;
import org.yaml.snakeyaml.events.NodeEvent;

public final class ScalarEvent
extends NodeEvent {
    private final String tag;
    private final ImplicitTuple implicit;
    private final String value;
    private final Character style;

    public String getTag() {
        ScalarEvent a;
        return new StringBuilder().insert(0, super.getAnchor()).append(", tag=").append(a.tag).append(", ").append(a.implicit).append(", value=").append(a.value).toString();
    }

    public String getValue() {
        ScalarEvent a;
        return a.tag;
    }

    public ImplicitTuple getImplicit() {
        ScalarEvent a;
        return a.implicit;
    }

    /*
     * WARNING - void declaration
     */
    public ScalarEvent(String string, String string2, ImplicitTuple implicitTuple, String string3, Mark mark, Mark mark2, Character c) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        ScalarEvent a7;
        ScalarEvent scalarEvent = a7;
        ScalarEvent scalarEvent2 = a7;
        super((String)a6, (Mark)a5, (Mark)a4);
        scalarEvent2.tag = a3;
        scalarEvent2.implicit = a2;
        scalarEvent.value = a;
        scalarEvent.style = c;
    }

    public boolean is(Event$ID a) {
        if (Event$ID.SequenceStart == a) {
            return true;
        }
        return false;
    }

    public Character getStyle() {
        ScalarEvent a;
        return a.style;
    }

    public String getArguments() {
        ScalarEvent a;
        return a.value;
    }
}

