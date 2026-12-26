/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Iterator;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;
import today.flux.misc.Class1458;

public class SafeRepresenter$RepresentIterator
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public Node representData(Object a) {
        SafeRepresenter$RepresentIterator a2;
        Iterator a3 = (Iterator)a;
        SafeRepresenter$RepresentIterator safeRepresenter$RepresentIterator = a2;
        return safeRepresenter$RepresentIterator.this$0.method1646(safeRepresenter$RepresentIterator.this$0.addClassTag(a.getClass(), Tag.tag12), new Class1458(a3), null);
    }

    public SafeRepresenter$RepresentIterator(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentIterator a;
        a.this$0 = safeRepresenter;
    }
}

