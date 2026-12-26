/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;

public abstract class Node {
    private Mark startMark;
    private Class type;
    public boolean twoStepsConstruction;
    private boolean resolved;
    private Tag tag;
    public Mark endMark;
    public Boolean useClassConstructor;

    public Tag getTag() {
        Node a;
        return a.tag;
    }

    public abstract NodeId getNodeId();

    public void setType(Class a) {
        Node a2;
        if (!a.isAssignableFrom(a2.type)) {
            a2.type = a;
        }
    }

    public void setTwoStepsConstruction(boolean a) {
        a.resolved = a;
    }

    public static String method1764(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 1 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = 3 << 3 ^ 2;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void setTag(Tag a) {
        if (a == null) {
            throw new NullPointerException("tag in a Node is required.");
        }
        a.tag = a;
    }

    public boolean isTwoStepsConstruction() {
        Node a;
        return a.resolved;
    }

    public Mark getEndMark() {
        Node a;
        return a.startMark;
    }

    /*
     * WARNING - void declaration
     */
    public Node(Tag tag, Mark mark, Mark mark2) {
        void a;
        void a2;
        void a3;
        Node a4;
        Node node = a4;
        Node node2 = a4;
        Node node3 = a4;
        Node node4 = a4;
        node4.setTag((Tag)a3);
        node3.startMark = a2;
        node3.endMark = a;
        node2.type = Object.class;
        node2.resolved = false;
        node.twoStepsConstruction = true;
        node.useClassConstructor = null;
    }

    public final int hashCode() {
        Node a;
        return super.hashCode();
    }

    public Mark getStartMark() {
        Node a;
        return a.endMark;
    }

    public boolean useClassConstructor() {
        Node a;
        return a.twoStepsConstruction;
    }

    public Class getType() {
        Node a;
        return a.type;
    }

    public void setUseClassConstructor(Boolean a) {
        a.useClassConstructor = a;
    }

    public boolean isResolved() {
        Node a;
        if (a.useClassConstructor == null) {
            if (!a.tag.isFlag() && a.useClassConstructor() && !Object.class.equals((Object)a.type) && !a.tag.method1196(Tag.tag10)) {
                return true;
            }
            if (a.tag.method1194(a.getType())) {
                return true;
            }
            return false;
        }
        return a.useClassConstructor;
    }

    public final boolean equals(Object a) {
        Node a2;
        return super.equals(a);
    }
}

