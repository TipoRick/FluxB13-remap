/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import org.yaml.snakeyaml.nodes.Node;

public final class NodeTuple {
    private Node keyNode;
    private Node valueNode;

    public static String method1321(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 3;
        int n5 = 4 << 4 ^ (2 << 2 ^ 3);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public Node getKeyNode() {
        NodeTuple a;
        return a.valueNode;
    }

    public Node getValueNode() {
        NodeTuple a;
        return a.keyNode;
    }

    public String toString() {
        NodeTuple a;
        return new StringBuilder().insert(0, "<NodeTuple keyNode=").append(a.keyNode.toString()).append("; valueNode=").append(a.valueNode.toString()).append(">").toString();
    }

    /*
     * WARNING - void declaration
     */
    public NodeTuple(Node node, Node node2) {
        void a;
        void a2;
        NodeTuple a3;
        if (node == null || a2 == null) {
            throw new NullPointerException("Nodes must be provided.");
        }
        a3.keyNode = a;
        a3.valueNode = a2;
    }
}

