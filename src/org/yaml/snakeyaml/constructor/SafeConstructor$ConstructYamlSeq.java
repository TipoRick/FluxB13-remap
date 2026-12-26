/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.List;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.SequenceNode;

public class SafeConstructor$ConstructYamlSeq
implements Construct {
    public final SafeConstructor this$0;

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlSeq a2;
        SequenceNode a3 = (SequenceNode)a;
        if (a.isTwoStepsConstruction()) {
            return a2.this$0.createDefaultList(a3.getValue().size());
        }
        return a2.this$0.constructSequence(a3);
    }

    public SafeConstructor$ConstructYamlSeq(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlSeq a;
        a.this$0 = safeConstructor;
    }

    public void construct2ndStep(Node a, Object a2) {
        if (a.isTwoStepsConstruction()) {
            SafeConstructor$ConstructYamlSeq a3;
            a3.this$0.constructSequenceStep2((SequenceNode)a, (List)a2);
            return;
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected recursive sequence structure. Node: ").append(a).toString());
    }
}

