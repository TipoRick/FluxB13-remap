/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.UUID;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentUuid
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public Node representData(Object a) {
        SafeRepresenter$RepresentUuid a2;
        SafeRepresenter$RepresentUuid safeRepresenter$RepresentUuid = a2;
        return safeRepresenter$RepresentUuid.this$0.method1642(safeRepresenter$RepresentUuid.this$0.addClassTag(a.getClass(), new Tag(UUID.class)), a.toString());
    }

    public SafeRepresenter$RepresentUuid(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentUuid a;
        a.this$0 = safeRepresenter;
    }
}

