/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.events;

import java.util.Map;
import org.yaml.snakeyaml.DumperOptions$Version;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;

public final class DocumentStartEvent
extends Event {
    private final boolean explicit;
    private final DumperOptions.Version version;
    private final Map tags;

    public boolean getExplicit() {
        DocumentStartEvent a;
        return a.explicit;
    }

    /*
     * WARNING - void declaration
     */
    public DocumentStartEvent(Mark mark, Mark mark2, boolean bl, DumperOptions.Version version, Map map) {
        void a;
        void a2;
        void a3;
        void a4;
        DocumentStartEvent a5;
        DocumentStartEvent documentStartEvent = a5;
        super((Mark)a4, (Mark)a3);
        a5.explicit = a2;
        documentStartEvent.version = a;
        documentStartEvent.tags = map;
    }

    public DumperOptions.Version getVersion() {
        DocumentStartEvent a;
        return a.version;
    }

    public Map getTags() {
        DocumentStartEvent a;
        return a.tags;
    }

    public boolean is(Event$ID a) {
        if (Event$ID.StreamEnd == a) {
            return true;
        }
        return false;
    }
}

