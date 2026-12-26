/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentList
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public SafeRepresenter$RepresentList(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentList a;
        a.this$0 = safeRepresenter;
    }

    public Node representData(Object a) {
        SafeRepresenter$RepresentList a2;
        Iterator a3;
        LinkedHashMap a4 = new LinkedHashMap();
        Iterator iterator = a3 = ((Set)a).iterator();
        while (iterator.hasNext()) {
            Iterator iterator2 = a3;
            iterator = iterator2;
            Object a5 = iterator2.next();
            a4.put(a5, null);
        }
        SafeRepresenter$RepresentList safeRepresenter$RepresentList = a2;
        return safeRepresenter$RepresentList.this$0.method1644(safeRepresenter$RepresentList.this$0.addClassTag(a.getClass(), Tag.tag14), a4, null);
    }
}

