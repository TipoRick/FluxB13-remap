/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentByteArray
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public SafeRepresenter$RepresentByteArray(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentByteArray a;
        a.this$0 = safeRepresenter;
    }

    public Node representData(Object a) {
        SafeRepresenter$RepresentByteArray a2;
        char[] a3 = Base64Coder.encode((byte[])a);
        return a2.this$0.method1641(Tag.tag4, String.valueOf(a3), Character.valueOf('|'));
    }
}

