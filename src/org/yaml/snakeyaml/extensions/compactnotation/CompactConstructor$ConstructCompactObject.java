/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.extensions.compactnotation;

import org.yaml.snakeyaml.constructor.Constructor$ConstructMapping;
import org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor;
import org.yaml.snakeyaml.extensions.compactnotation.CompactData;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;

public class CompactConstructor$ConstructCompactObject
extends Constructor$ConstructMapping {
    public final CompactConstructor this$0;

    public CompactConstructor$ConstructCompactObject(CompactConstructor compactConstructor) {
        CompactConstructor$ConstructCompactObject a;
        a.this$0 = compactConstructor;
        super(compactConstructor);
    }

    public void construct2ndStep(Node a, Object a2) {
        CompactConstructor$ConstructCompactObject a3;
        Node a4 = ((NodeTuple)((MappingNode)a).getValue().iterator().next()).getKeyNode();
        if (a4 instanceof MappingNode) {
            Node node = a4;
            node.setType(a2.getClass());
            a3.constructJavaBean2ndStep((MappingNode)node, a2);
            return;
        }
        a3.this$0.applySequence(a2, CompactConstructor.access$000(a3.this$0, (SequenceNode)a4));
    }

    public Object construct(Node a) {
        CompactConstructor$ConstructCompactObject compactConstructor$ConstructCompactObject;
        CompactConstructor$ConstructCompactObject a2;
        Object a3;
        ScalarNode a4 = null;
        if (a instanceof MappingNode) {
            a3 = (MappingNode)a;
            NodeTuple nodeTuple = (NodeTuple)((MappingNode)a3).getValue().iterator().next();
            a.setTwoStepsConstruction(true);
            a4 = (ScalarNode)nodeTuple.getValueNode();
            compactConstructor$ConstructCompactObject = a2;
        } else {
            a4 = (ScalarNode)a;
            compactConstructor$ConstructCompactObject = a2;
        }
        a3 = compactConstructor$ConstructCompactObject.this$0.getCompactData(a4.getValue());
        if (a3 == null) {
            return CompactConstructor.access$100(a2.this$0, a4);
        }
        return a2.this$0.createInstance(a4, (CompactData)a3);
    }
}

