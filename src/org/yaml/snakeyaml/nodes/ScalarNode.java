/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;

public class ScalarNode
extends Node {
    private Character style;
    private String value;

    /*
     * WARNING - void declaration
     */
    public ScalarNode(Tag tag, boolean bl, String string, Mark mark, Mark mark2, Character c) {
        super((Tag)a6, (Mark)a5, (Mark)a4);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        ScalarNode a7;
        if (string == null) {
            throw new NullPointerException("value in a Node is required.");
        }
        ScalarNode scalarNode = a7;
        scalarNode.value = a3;
        scalarNode.style = a2;
        a7.twoStepsConstruction = a;
    }

    public String getValue() {
        ScalarNode a;
        return a.value;
    }

    public NodeId getNodeId() {
        return NodeId.anchor;
    }

    public ScalarNode(Tag a, String a2, Mark a3, Mark a4, Character a5) {
        a6(a, true, a2, a3, a4, a5);
        ScalarNode a6;
    }

    public Character getStyle() {
        ScalarNode a;
        return a.style;
    }

    public String toString() {
        ScalarNode a;
        return new StringBuilder().insert(0, "<").append(a.getClass().getName()).append(" (tag=").append(a.getTag()).append(", value=").append(a.getValue()).append(")>").toString();
    }
}

