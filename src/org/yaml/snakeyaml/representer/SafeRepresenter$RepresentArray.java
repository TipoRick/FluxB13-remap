/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Arrays;
import java.util.List;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentArray
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public Node representData(Object a) {
        SafeRepresenter$RepresentArray a2;
        List<Object> a3 = Arrays.asList((Object[])a);
        return a2.this$0.method1646(Tag.tag12, a3, null);
    }

    public SafeRepresenter$RepresentArray(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentArray a;
        a.this$0 = safeRepresenter;
    }
}

