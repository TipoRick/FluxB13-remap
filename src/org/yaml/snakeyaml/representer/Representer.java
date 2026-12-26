/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.beans.IntrospectionException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.yaml.snakeyaml.DumperOptions$FlowStyle;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import today.flux.misc.Class1293;

public class Representer
extends SafeRepresenter {
    /*
     * WARNING - void declaration
     */
    public NodeTuple representJavaBeanProperty(Object a, Property a2, Object a3, Tag a4) {
        void a5;
        Representer a6;
        ScalarNode scalarNode = (ScalarNode)a6.method1649(a2.getName());
        Representer representer = a6;
        boolean a7 = representer.MULTILINE_PATTERN.containsKey(a3);
        Node a8 = representer.method1649(a3);
        if (a3 != null && !a7) {
            NodeId a9 = a8.getNodeId();
            if (a4 == null) {
                if (a9 == NodeId.anchor) {
                    if (a3 instanceof Enum) {
                        a8.setTag(Tag.tag9);
                    }
                } else {
                    if (a9 == NodeId.scalar && a2.getType() == a3.getClass() && !(a3 instanceof Map) && !a8.getTag().method1196(Tag.tag14)) {
                        a8.setTag(Tag.tag3);
                    }
                    a6.checkGlobalTag(a2, a8, a3);
                }
            }
        }
        return new NodeTuple((Node)a5, a8);
    }

    public Set getProperties(Class a) throws IntrospectionException {
        Representer a2;
        return a2.method1650().getProperties(a);
    }

    public Representer() {
        Representer a;
        Representer representer = a;
        representer.timeZone.put(null, new Class1293(a));
    }

    /*
     * WARNING - void declaration
     */
    public MappingNode representJavaBean(Set a, Object a2) {
        void a3;
        Representer a4;
        ArrayList<NodeTuple> a5 = new ArrayList<NodeTuple>(a.size());
        Tag a6 = (Tag)a4.classTags.get(a2.getClass());
        Tag a7 = a6 != null ? a6 : new Tag(a2.getClass());
        MappingNode a8 = new MappingNode(a7, a5, null);
        a4.MULTILINE_PATTERN.put(a2, a8);
        boolean a9 = true;
        Iterator iterator = a.iterator();
        void v0 = a3;
        while (v0.hasNext()) {
            Node a10;
            Property a11;
            Object a12;
            Tag a13 = (a12 = (a11 = (Property)a3.next()).get(a2)) == null ? null : (Tag)a4.classTags.get(a12.getClass());
            NodeTuple a14 = a4.representJavaBeanProperty(a2, a11, a12, a13);
            if (a14 == null) {
                v0 = a3;
                continue;
            }
            if (((ScalarNode)a14.getValueNode()).getStyle() != null) {
                a9 = false;
            }
            if (!((a10 = a14.getKeyNode()) instanceof ScalarNode) || ((ScalarNode)a10).getStyle() != null) {
                a9 = false;
            }
            a5.add(a14);
            v0 = a3;
        }
        if (a4.classTags != DumperOptions$FlowStyle.AUTO) {
            MappingNode mappingNode = a8;
            mappingNode.setFlowStyle(a4.classTags.getStyleBoolean());
            return mappingNode;
        }
        MappingNode mappingNode = a8;
        mappingNode.setFlowStyle(a9);
        return mappingNode;
    }

    public void checkGlobalTag(Property a, Node a2, Object a3) {
        block10: {
            Class[] a4;
            block11: {
                List<Object> list;
                if (a3.getClass().isArray() && a3.getClass().getComponentType().isPrimitive()) {
                    return;
                }
                a4 = a.getActualTypeArguments();
                if (a4 == null) break block10;
                if (a2.getNodeId() != NodeId.mapping) break block11;
                Class a5 = a4[0];
                SequenceNode a6 = (SequenceNode)a2;
                Iterable<Object> a7 = Collections.EMPTY_LIST;
                if (a3.getClass().isArray()) {
                    list = a7 = Arrays.asList((Object[])a3);
                } else {
                    if (a3 instanceof Iterable) {
                        a7 = (Iterable)a3;
                    }
                    list = a7;
                }
                Iterator a8 = list.iterator();
                if (!a8.hasNext()) break block10;
                for (Node a9 : a6.getValue()) {
                    Object a10 = a8.next();
                    if (a10 == null || !a5.equals(a10.getClass()) || a9.getNodeId() != NodeId.scalar) continue;
                    a9.setTag(Tag.tag3);
                }
                break block10;
            }
            if (a3 instanceof Set) {
                Class a11 = a4[0];
                MappingNode a12 = (MappingNode)a2;
                Iterator a13 = a12.getValue().iterator();
                Set a14 = (Set)a3;
                for (Object a15 : a14) {
                    NodeTuple a16 = (NodeTuple)a13.next();
                    Node a17 = a16.getValueNode();
                    if (!a11.equals(a15.getClass()) || a17.getNodeId() != NodeId.scalar) continue;
                    a17.setTag(Tag.tag3);
                }
            } else if (a3 instanceof Map) {
                Iterator a18;
                Class a19 = a4[0];
                Class a20 = a4[1];
                MappingNode a21 = (MappingNode)a2;
                Iterator iterator = a18 = a21.getValue().iterator();
                while (iterator.hasNext()) {
                    Representer a22;
                    NodeTuple a23 = (NodeTuple)a18.next();
                    iterator = a18;
                    Representer representer = a22;
                    representer.resetTag(a19, a23.getValueNode());
                    representer.resetTag(a20, a23.getKeyNode());
                }
            }
        }
    }

    private void resetTag(Class a, Node a2) {
        if (a2.getTag().method1190(a)) {
            if (Enum.class.isAssignableFrom(a)) {
                a2.setTag(Tag.tag9);
                return;
            }
            a2.setTag(Tag.tag3);
        }
    }
}

