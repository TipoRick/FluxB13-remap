/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Map;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class Representer$RepresentJavaBean
implements AnchorGenerator {
    public final SafeRepresenter safeRepresenter;

    public Node method927(Object a) {
        Representer$RepresentJavaBean a2;
        Representer$RepresentJavaBean representer$RepresentJavaBean = a2;
        return representer$RepresentJavaBean.safeRepresenter.method1644(representer$RepresentJavaBean.safeRepresenter.addClassTag(a.getClass(), Tag.tag3), (Map)a, null);
    }

    public Representer$RepresentJavaBean(SafeRepresenter safeRepresenter) {
        Representer$RepresentJavaBean a;
        a.safeRepresenter = safeRepresenter;
    }
}

