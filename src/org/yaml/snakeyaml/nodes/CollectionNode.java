/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;

public abstract class CollectionNode
extends Node {
    private Boolean flowStyle;

    public Boolean getFlowStyle() {
        CollectionNode a;
        return a.flowStyle;
    }

    /*
     * WARNING - void declaration
     */
    public CollectionNode(Tag tag, Mark mark, Mark mark2, Boolean bl) {
        super((Tag)a3, (Mark)a2, (Mark)a);
        void a;
        void a2;
        void a3;
        CollectionNode a4;
        a4.flowStyle = bl;
    }

    public void setEndMark(Mark a) {
        a.flowStyle = a;
    }

    public void setFlowStyle(Boolean a) {
        a.flowStyle = a;
    }
}

