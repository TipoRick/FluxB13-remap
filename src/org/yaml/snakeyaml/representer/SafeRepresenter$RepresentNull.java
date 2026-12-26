/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentNull
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public Node representData(Object a) {
        SafeRepresenter$RepresentNull a2;
        return a2.this$0.method1642(Tag.tag10, "null");
    }

    public SafeRepresenter$RepresentNull(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentNull a;
        a.this$0 = safeRepresenter;
    }
}

