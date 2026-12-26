/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.Iterator;
import org.yaml.snakeyaml.Yaml;

public class Yaml$1
implements Iterator {
    public final Yaml this$0;

    public void remove() {
        throw new UnsupportedOperationException();
    }

    public boolean hasNext() {
        Yaml$1 a;
        return a.this$0.constructor.isExplicitPropertyUtils();
    }

    public Object next() {
        Yaml$1 a;
        return a.this$0.constructor.getData();
    }

    public Yaml$1(Yaml yaml) {
        Yaml$1 a;
        a.this$0 = yaml;
    }
}

