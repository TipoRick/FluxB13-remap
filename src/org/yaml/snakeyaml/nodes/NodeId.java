/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

public final class NodeId
extends Enum {
    public static final /* enum */ NodeId scalar;
    public static final /* enum */ NodeId sequence;
    public static final /* enum */ NodeId mapping;
    private static final NodeId[] $VALUES;
    public static final /* enum */ NodeId anchor;

    public static NodeId[] values() {
        return (NodeId[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NodeId() {
        void var2_-1;
        void var1_-1;
        NodeId a;
    }

    public static NodeId valueOf(String a) {
        return Enum.valueOf(NodeId.class, a);
    }

    static {
        anchor = new NodeId("scalar", 0);
        mapping = new NodeId("sequence", 1);
        scalar = new NodeId("mapping", 2);
        sequence = new NodeId("anchor", 3);
        NodeId[] nodeIdArray = new NodeId[4];
        nodeIdArray[0] = anchor;
        nodeIdArray[1] = mapping;
        nodeIdArray[2] = scalar;
        nodeIdArray[3] = sequence;
        $VALUES = nodeIdArray;
    }
}

