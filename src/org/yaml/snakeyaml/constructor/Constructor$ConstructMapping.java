/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.beans.IntrospectionException;
import java.util.Collection;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import net.minecraft.network.play.server.S42PacketCombatEvent$1;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.scanner.ScannerException;

public class Constructor$ConstructMapping
implements Construct {
    public final Constructor this$0;

    public Object createEmptyJavaBean(MappingNode a) {
        try {
            java.lang.reflect.Constructor a2;
            java.lang.reflect.Constructor constructor = a2 = a.getType().getDeclaredConstructor(new Class[0]);
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        }
        catch (Exception a3) {
            throw new YAMLException(a3);
        }
    }

    public void construct2ndStep(Node a, Object a2) {
        Constructor$ConstructMapping a3;
        if (Map.class.isAssignableFrom(a.getType())) {
            a3.this$0.constructMapping2ndStep((MappingNode)a, (Map)a2);
            return;
        }
        if (Set.class.isAssignableFrom(a.getType())) {
            a3.this$0.constructSet2ndStep((MappingNode)a, (Set)a2);
            return;
        }
        a3.constructJavaBean2ndStep((MappingNode)a, a2);
    }

    public Constructor$ConstructMapping(Constructor constructor) {
        Constructor$ConstructMapping a;
        a.this$0 = constructor;
    }

    public Property getProperty(Class a, String a2) throws IntrospectionException {
        Constructor$ConstructMapping a3;
        return a3.this$0.getPropertyUtils().getProperty(a, a2);
    }

    public Object construct(Node a) {
        Constructor$ConstructMapping a2;
        MappingNode a3 = (MappingNode)a;
        if (Properties.class.isAssignableFrom(a.getType())) {
            Properties a4 = new Properties();
            if (!a.isTwoStepsConstruction()) {
                Properties properties = a4;
                a2.this$0.constructMapping2ndStep(a3, properties);
                return properties;
            }
            throw new YAMLException("Properties must not be recursive.");
        }
        if (SortedMap.class.isAssignableFrom(a.getType())) {
            TreeMap a5 = new TreeMap();
            if (!a.isTwoStepsConstruction()) {
                a2.this$0.constructMapping2ndStep(a3, a5);
            }
            return a5;
        }
        if (Map.class.isAssignableFrom(a.getType())) {
            if (a.isTwoStepsConstruction()) {
                return a2.this$0.createDefaultMap();
            }
            return a2.this$0.constructMapping(a3);
        }
        if (SortedSet.class.isAssignableFrom(a.getType())) {
            TreeSet a6;
            TreeSet treeSet = a6 = new TreeSet();
            a2.this$0.constructSet2ndStep(a3, treeSet);
            return treeSet;
        }
        if (Collection.class.isAssignableFrom(a.getType())) {
            if (a.isTwoStepsConstruction()) {
                return a2.this$0.createDefaultSet();
            }
            return a2.this$0.constructSet(a3);
        }
        if (a.isTwoStepsConstruction()) {
            return a2.createEmptyJavaBean(a3);
        }
        Constructor$ConstructMapping constructor$ConstructMapping = a2;
        MappingNode mappingNode = a3;
        return constructor$ConstructMapping.constructJavaBean2ndStep(mappingNode, constructor$ConstructMapping.createEmptyJavaBean(mappingNode));
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object constructJavaBean2ndStep(MappingNode a, Object a) {
        v0 = a;
        a.this$0.flattenMapping(v0);
        a = v0.getType();
        a = v0.getValue().iterator();
        while (true) {
            block19: {
                block20: {
                    if (!a.hasNext()) {
                        return a;
                    }
                    a = (NodeTuple)a.next();
                    if (!(a.getValueNode() instanceof ScalarNode)) {
                        throw new YAMLException(new StringBuilder().insert(0, "Keys must be scalars but found: ").append(a.getValueNode()).toString());
                    }
                    var7_6 = (ScalarNode)a.getValueNode();
                    var8_7 = a.getKeyNode();
                    a.setType(String.class);
                    a = (String)a.this$0.constructObject((Node)a);
                    v1 = a;
                    a = v1.getProperty(a, a);
                    a.setType(a.getType());
                    a = (TypeDescription)v1.this$0.typeTags.get(a);
                    a = false;
                    if (a == null) break block20;
                    switch (S42PacketCombatEvent$1.field_179944_a[a.getNodeId().ordinal()]) {
                        case 1: {
                            a = (SequenceNode)a;
                            a = a.method585(a);
                            if (a != null) {
                                a.setListType((Class)a);
                                v2 = a = true;
                                break block19;
                            } else {
                                if (!a.getType().isArray()) break;
                                a.setListType(a.getType().getComponentType());
                                v2 = a = true;
                            }
                            break block19;
                        }
                        case 2: {
                            a = (MappingNode)a;
                            a = a.method589(a);
                            if (a == null) break;
                            a.setTypes((Class)a, a.method593(a));
                            v2 = a = true;
                            break block19;
                        }
                    }
                }
                v2 = a;
            }
            if (v2 || a.getNodeId() == NodeId.anchor || (a = a.getActualTypeArguments()) == null || ((Class[])a).length <= 0) ** GOTO lbl87
            if (a.getNodeId() == NodeId.mapping) {
                a = a[0];
                a = (SequenceNode)a;
                v3 = a;
                a.setListType((Class)a);
            } else if (a.getTag().method1196(Tag.tag14)) {
                a = a[0];
                a = (MappingNode)a;
                v3 = a;
                v4 = a;
                v4.setOnlyKeyType((Class)a);
                v4.setUseClassConstructor(true);
            } else {
                if (a.getType().isAssignableFrom(Map.class)) {
                    v5 = a;
                    a = v5[0];
                    a = v5[1];
                    v6 = a = (MappingNode)a;
                    v6.setTypes((Class)a, (Class)a);
                    v6.setUseClassConstructor(true);
                }
lbl87:
                // 4 sources

                v3 = a;
            }
            a = v3.this$0.constructObject((Node)a);
            if ((a.getType() == Float.TYPE || a.getType() == Float.class) && a instanceof Double) {
                a = Float.valueOf(((Double)a).floatValue());
            }
            if (a.getType() == String.class && Tag.tag4.method1196(a.getTag()) && a instanceof byte[]) {
                a = new String((byte[])a);
            }
            a.set(a, a);
            continue;
            break;
        }
        catch (Exception a) {
            throw new ScannerException(new StringBuilder().insert(0, "Cannot create property=").append(a).append(" for JavaBean=").append(a).toString(), a.getEndMark(), a.getMessage(), a.getEndMark(), a);
        }
    }
}

