/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;

public interface Parser {
    public Event peekEvent();

    public boolean checkEvent(Event.ID var1);

    public Event getEvent();
}

