/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.scanner.ScannerException;

public final class SafeConstructor$ConstructUndefined
extends AbstractConstruct {
    public SafeConstructor$ConstructUndefined() {
        SafeConstructor$ConstructUndefined a;
    }

    public Object construct(Node a) {
        throw new ScannerException(null, null, "could not determine a constructor for the tag " + a.getTag(), a.getEndMark());
    }
}

