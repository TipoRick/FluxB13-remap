/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.Set;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;

public class SafeConstructor$ConstructYamlSet
implements Construct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlSet(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlSet a;
        a.this$0 = safeConstructor;
    }

    public void construct2ndStep(Node a, Object a2) {
        if (a.isTwoStepsConstruction()) {
            SafeConstructor$ConstructYamlSet a3;
            a3.this$0.constructSet2ndStep((MappingNode)a, (Set)a2);
            return;
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected recursive set structure. Node: ").append(a).toString());
    }

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlSet a2;
        if (a.isTwoStepsConstruction()) {
            return a2.this$0.createDefaultSet();
        }
        return a2.this$0.constructSet((MappingNode)a);
    }
}

