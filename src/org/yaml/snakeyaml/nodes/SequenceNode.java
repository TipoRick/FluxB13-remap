/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import java.util.Iterator;
import java.util.List;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.nodes.CollectionNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;

public class SequenceNode
extends CollectionNode {
    private final List value;

    /*
     * WARNING - void declaration
     */
    public SequenceNode(Tag tag, boolean bl, List list, Mark mark, Mark mark2, Boolean bl2) {
        super((Tag)a6, (Mark)a5, (Mark)a4, (Boolean)a3);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        SequenceNode a7;
        if (list == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        a7.value = a2;
        a7.twoStepsConstruction = a;
    }

    public void setListType(Class a) {
        SequenceNode a2;
        Iterator a3;
        Iterator iterator = a3 = a2.value.iterator();
        while (iterator.hasNext()) {
            ((Node)a3.next()).setType(a);
            iterator = a3;
        }
    }

    public NodeId getNodeId() {
        return NodeId.mapping;
    }

    public SequenceNode(Tag a, List a2, Boolean a3) {
        a4(a, true, a2, null, null, a3);
        SequenceNode a4;
    }

    public List getValue() {
        SequenceNode a;
        return a.value;
    }

    public String toString() {
        SequenceNode a;
        return new StringBuilder().insert(0, "<").append(a.getClass().getName()).append(" (tag=").append(a.getTag()).append(", value=").append(a.getValue()).append(")>").toString();
    }
}

