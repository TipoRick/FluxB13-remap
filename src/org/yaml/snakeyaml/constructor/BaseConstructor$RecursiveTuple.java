/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.Iterator;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.composer.Composer;
import org.yaml.snakeyaml.nodes.Node;

public class BaseConstructor$RecursiveTuple
implements Iterator {
    public final Yaml yaml;
    public final Composer composer;

    public BaseConstructor$RecursiveTuple(Yaml yaml, Composer composer) {
        BaseConstructor$RecursiveTuple a;
        a.yaml = yaml;
        a.composer = composer;
    }

    public Node method1535() {
        BaseConstructor$RecursiveTuple a;
        return a.composer.composeDocument();
    }

    public boolean method1536() {
        BaseConstructor$RecursiveTuple a;
        return a.composer.checkNode();
    }

    public void method1537() {
        throw new UnsupportedOperationException();
    }
}

