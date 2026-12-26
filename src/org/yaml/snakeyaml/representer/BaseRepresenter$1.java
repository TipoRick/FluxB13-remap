/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.IdentityHashMap;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentSet;
import today.flux.misc.Class1538;

public class BaseRepresenter$1
extends IdentityHashMap {
    private static final long longValue = -5576159264232131854L;
    public final SafeRepresenter$RepresentSet safeRepresenter$RepresentSet;

    public BaseRepresenter$1(SafeRepresenter$RepresentSet safeRepresenter$RepresentSet) {
        BaseRepresenter$1 a;
        a.safeRepresenter$RepresentSet = safeRepresenter$RepresentSet;
    }

    public Node method1654(Object a, Node a2) {
        BaseRepresenter$1 a3;
        return super.put(a, new Class1538(a2));
    }
}

