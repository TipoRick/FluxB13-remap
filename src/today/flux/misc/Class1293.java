/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.beans.IntrospectionException;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class Class1293
implements AnchorGenerator {
    public final Representer representer;

    public Class1293(Representer representer) {
        Class1293 a;
        a.representer = representer;
    }

    public Node method707(Object a) {
        try {
            Class1293 a2;
            Class1293 class1293 = a2;
            return class1293.representer.representJavaBean(class1293.representer.getProperties(a.getClass()), a);
        }
        catch (IntrospectionException a3) {
            throw new YAMLException(a3);
        }
    }
}

