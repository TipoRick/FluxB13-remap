/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentMap
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public SafeRepresenter$RepresentMap(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentMap a;
        a.this$0 = safeRepresenter;
    }

    public Node representData(Object a) {
        SafeRepresenter$RepresentMap a2;
        Tag a3 = new Tag(a.getClass());
        SafeRepresenter$RepresentMap safeRepresenter$RepresentMap = a2;
        return safeRepresenter$RepresentMap.this$0.method1642(safeRepresenter$RepresentMap.this$0.addClassTag(a.getClass(), a3), ((Enum)a).name());
    }
}

