/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;

public abstract class AbstractConstruct
implements Construct {
    public void construct2ndStep(Node a, Object a2) {
        if (a.isTwoStepsConstruction()) {
            AbstractConstruct a3;
            throw new IllegalStateException(new StringBuilder().insert(0, "Not Implemented in ").append(a3.getClass().getName()).toString());
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected recursive structure for Node: ").append(a).toString());
    }

    public AbstractConstruct() {
        AbstractConstruct a;
    }
}

