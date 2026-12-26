/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.Map;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;

public class SafeConstructor$ConstructYamlMap
implements Construct {
    public final SafeConstructor this$0;

    public void construct2ndStep(Node a, Object a2) {
        if (a.isTwoStepsConstruction()) {
            SafeConstructor$ConstructYamlMap a3;
            a3.this$0.constructMapping2ndStep((MappingNode)a, (Map)a2);
            return;
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected recursive mapping structure. Node: ").append(a).toString());
    }

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlMap a2;
        if (a.isTwoStepsConstruction()) {
            return a2.this$0.createDefaultMap();
        }
        return a2.this$0.constructMapping((MappingNode)a);
    }

    public SafeConstructor$ConstructYamlMap(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlMap a;
        a.this$0 = safeConstructor;
    }
}

