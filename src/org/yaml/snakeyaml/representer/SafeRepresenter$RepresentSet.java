/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.yaml.snakeyaml.DumperOptions$FlowStyle;
import org.yaml.snakeyaml.DumperOptions$ScalarStyle;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.BaseRepresenter$1;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public abstract class SafeRepresenter$RepresentSet {
    public Character character;
    private PropertyUtils propertyUtils;
    public final Map map;
    private boolean flag;
    public AnchorGenerator anchorGenerator;
    public Object object;
    public DumperOptions$FlowStyle dumperOptions$FlowStyle;
    public final Map map2;
    public final Map map3;

    public void method1640(DumperOptions$ScalarStyle a) {
        a.character = a.getChar();
    }

    public Node method1641(Tag a, String a2, Character a3) {
        if (a3 == null) {
            SafeRepresenter$RepresentSet a4;
            a3 = a4.character;
        }
        return new ScalarNode(a, a2, null, null, a3);
    }

    public Node method1642(Tag a, String a2) {
        SafeRepresenter$RepresentSet a3;
        return a3.method1641(a, a2, null);
    }

    public void setDumperOptions$FlowStyle(DumperOptions$FlowStyle a) {
        a.dumperOptions$FlowStyle = a;
    }

    public SafeRepresenter$RepresentSet() {
        SafeRepresenter$RepresentSet a;
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a;
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet2 = a;
        a.map2 = new HashMap();
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet3 = a;
        safeRepresenter$RepresentSet2.map = new LinkedHashMap();
        safeRepresenter$RepresentSet.dumperOptions$FlowStyle = DumperOptions$FlowStyle.AUTO;
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet4 = a;
        safeRepresenter$RepresentSet.map3 = new BaseRepresenter$1(a);
        safeRepresenter$RepresentSet.flag = false;
    }

    /*
     * WARNING - void declaration
     */
    public Node method1644(Tag a, Map a2, Boolean a3) {
        void a4;
        SafeRepresenter$RepresentSet a5;
        ArrayList<NodeTuple> a6 = new ArrayList<NodeTuple>(a2.size());
        MappingNode a7 = new MappingNode(a, a6, a3);
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a5;
        safeRepresenter$RepresentSet.map3.put(safeRepresenter$RepresentSet.object, a7);
        boolean a8 = true;
        Iterator iterator = a2.entrySet().iterator();
        void v1 = a4;
        while (v1.hasNext()) {
            Map.Entry a9 = (Map.Entry)a4.next();
            SafeRepresenter$RepresentSet safeRepresenter$RepresentSet2 = a5;
            Node a10 = safeRepresenter$RepresentSet2.method1649(a9.getKey());
            Node a11 = safeRepresenter$RepresentSet2.method1649(a9.getValue());
            if (!(a10 instanceof ScalarNode) || ((ScalarNode)a10).getStyle() != null) {
                a8 = false;
            }
            if (!(a11 instanceof ScalarNode) || ((ScalarNode)a11).getStyle() != null) {
                a8 = false;
            }
            a6.add(new NodeTuple(a10, a11));
            v1 = a4;
        }
        if (a3 == null) {
            if (a5.dumperOptions$FlowStyle != DumperOptions$FlowStyle.AUTO) {
                MappingNode mappingNode = a7;
                mappingNode.setFlowStyle(a5.dumperOptions$FlowStyle.getStyleBoolean());
                return mappingNode;
            }
            a7.setFlowStyle(a8);
        }
        return a7;
    }

    /*
     * WARNING - void declaration
     */
    public void method1645(PropertyUtils propertyUtils) {
        void a;
        SafeRepresenter$RepresentSet a2;
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a2;
        safeRepresenter$RepresentSet.propertyUtils = a;
        safeRepresenter$RepresentSet.flag = true;
    }

    /*
     * WARNING - void declaration
     */
    public Node method1646(Tag a, Iterable a2, Boolean a3) {
        void a4;
        SafeRepresenter$RepresentSet a5;
        int a6 = 10;
        if (a2 instanceof List) {
            a6 = ((List)a2).size();
        }
        ArrayList<Node> a7 = new ArrayList<Node>(a6);
        SequenceNode a8 = new SequenceNode(a, a7, a3);
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a5;
        safeRepresenter$RepresentSet.map3.put(safeRepresenter$RepresentSet.object, a8);
        boolean a9 = true;
        Iterator iterator = a2.iterator();
        void v1 = a4;
        while (v1.hasNext()) {
            Object a10 = a4.next();
            Node a11 = a5.method1649(a10);
            if (!(a11 instanceof ScalarNode) || ((ScalarNode)a11).getStyle() != null) {
                a9 = false;
            }
            a7.add(a11);
            v1 = a4;
        }
        if (a3 == null) {
            if (a5.dumperOptions$FlowStyle != DumperOptions$FlowStyle.AUTO) {
                SequenceNode sequenceNode = a8;
                sequenceNode.setFlowStyle(a5.dumperOptions$FlowStyle.getStyleBoolean());
                return sequenceNode;
            }
            a8.setFlowStyle(a9);
        }
        return a8;
    }

    public Node method1647(Object a) {
        SafeRepresenter$RepresentSet a2;
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a2;
        Node a3 = safeRepresenter$RepresentSet.method1649(a);
        safeRepresenter$RepresentSet.map3.clear();
        safeRepresenter$RepresentSet.object = null;
        return a3;
    }

    public final boolean isFlag() {
        SafeRepresenter$RepresentSet a;
        return a.flag;
    }

    public final Node method1649(Object a) {
        Object a2;
        SafeRepresenter$RepresentSet a3;
        a3.object = a;
        if (a3.map3.containsKey(a3.object)) {
            SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a3;
            Node a4 = (Node)safeRepresenter$RepresentSet.map3.get(safeRepresenter$RepresentSet.object);
            return a4;
        }
        if (a == null) {
            Node a5 = a3.anchorGenerator.method2166(null);
            return a5;
        }
        Class<?> a6 = a.getClass();
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a3;
        if (a3.map2.containsKey(a6)) {
            AnchorGenerator a7 = (AnchorGenerator)safeRepresenter$RepresentSet.map2.get(a6);
            Node a8 = a7.method2166(a);
            return a8;
        }
        for (Class a9 : safeRepresenter$RepresentSet.map.keySet()) {
            if (!a9.isInstance(a)) continue;
            Node a10 = ((AnchorGenerator)a3.map.get(a9)).method2166(a);
            return a10;
        }
        SafeRepresenter$RepresentSet safeRepresenter$RepresentSet2 = a3;
        if (a3.map.containsKey(null)) {
            a2 = (AnchorGenerator)safeRepresenter$RepresentSet2.map.get(null);
            Node a11 = a2.method2166(a);
            return a11;
        }
        a2 = (AnchorGenerator)safeRepresenter$RepresentSet2.map2.get(null);
        Node a12 = a2.method2166(a);
        return a12;
    }

    public final PropertyUtils method1650() {
        SafeRepresenter$RepresentSet a;
        if (a.propertyUtils == null) {
            SafeRepresenter$RepresentSet safeRepresenter$RepresentSet = a;
            safeRepresenter$RepresentSet.propertyUtils = new PropertyUtils();
        }
        return a.propertyUtils;
    }

    public static String method1651(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 4 << 1;
        int cfr_ignored_0 = 1 << 3;
        int n5 = 3 << 3 ^ 4;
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

    public DumperOptions$FlowStyle getDumperOptions$FlowStyle() {
        SafeRepresenter$RepresentSet a;
        return a.dumperOptions$FlowStyle;
    }
}

