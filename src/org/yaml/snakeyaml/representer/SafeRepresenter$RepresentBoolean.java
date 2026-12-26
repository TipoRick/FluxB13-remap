/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentBoolean
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public Node representData(Object a) {
        SafeRepresenter$RepresentBoolean safeRepresenter$RepresentBoolean;
        SafeRepresenter$RepresentBoolean a2;
        String a3;
        if (Boolean.TRUE.equals(a)) {
            a3 = "true";
            safeRepresenter$RepresentBoolean = a2;
        } else {
            a3 = "false";
            safeRepresenter$RepresentBoolean = a2;
        }
        return safeRepresenter$RepresentBoolean.this$0.method1642(Tag.tag7, a3);
    }

    public SafeRepresenter$RepresentBoolean(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentBoolean a;
        a.this$0 = safeRepresenter;
    }
}

