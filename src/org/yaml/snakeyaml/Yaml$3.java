/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.Iterator;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.Parser;

public class Yaml$3
implements Iterator {
    public final Parser val$parser;
    public final Yaml this$0;

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public Event next() {
        Yaml$3 a;
        return a.val$parser.getEvent();
    }

    public boolean hasNext() {
        Yaml$3 a;
        if (a.val$parser.peekEvent() != null) {
            return true;
        }
        return false;
    }

    public Yaml$3(Yaml yaml, Parser parser) {
        Yaml$3 a;
        a.this$0 = yaml;
        a.val$parser = parser;
    }
}

