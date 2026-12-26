/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.List;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class Class1377
implements AnchorGenerator {
    public final SafeRepresenter safeRepresenter;

    public Class1377(SafeRepresenter safeRepresenter) {
        Class1377 a;
        a.safeRepresenter = safeRepresenter;
    }

    public Node method854(Object a) {
        Class1377 a2;
        Class1377 class1377 = a2;
        return class1377.safeRepresenter.method1646(class1377.safeRepresenter.addClassTag(a.getClass(), Tag.tag12), (List)a, null);
    }
}

