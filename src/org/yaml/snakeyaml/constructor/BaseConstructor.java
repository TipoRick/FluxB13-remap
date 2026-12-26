/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.util.Tuple;
import org.yaml.snakeyaml.composer.Composer;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.PropertyUtils;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.scanner.ScannerException;

public abstract class BaseConstructor {
    private final Map yamlClassConstructors;
    public final Map yamlConstructors;
    public final Map yamlMultiConstructors;
    private PropertyUtils propertyUtils;
    private final ArrayList maps2fill;
    public final Map constructedObjects;
    private boolean explicitPropertyUtils;
    private final Set recursiveObjects;
    public Tag rootTag;
    public Composer composer;
    private final ArrayList sets2fill;

    public Set createDefaultSet(int a) {
        return new LinkedHashSet(a);
    }

    public List constructSequence(SequenceNode a) {
        BaseConstructor baseConstructor;
        BaseConstructor a2;
        List a3;
        if (List.class.isAssignableFrom(a.getType()) && !a.getType().isInterface()) {
            try {
                a3 = (List)a.getType().newInstance();
                baseConstructor = a2;
            }
            catch (Exception a4) {
                throw new YAMLException(a4);
            }
        } else {
            BaseConstructor baseConstructor2 = a2;
            baseConstructor = baseConstructor2;
            a3 = baseConstructor2.createDefaultList(a.getValue().size());
        }
        baseConstructor.constructSequenceStep2(a, a3);
        return a3;
    }

    public final boolean checkData() {
        BaseConstructor a;
        return a.explicitPropertyUtils;
    }

    public Object getData() {
        BaseConstructor a;
        BaseConstructor baseConstructor = a;
        this.composer.checkNode();
        Node a2 = baseConstructor.composer.composeDocument();
        if (baseConstructor.rootTag != null) {
            a2.setTag(a.rootTag);
        }
        return a.constructDocument(a2);
    }

    /*
     * WARNING - void declaration
     */
    public void constructSequenceStep2(SequenceNode a, Collection a2) {
        Iterator a3;
        Iterator iterator = a3 = a.getValue().iterator();
        while (iterator.hasNext()) {
            void a4;
            BaseConstructor a5;
            Node node = (Node)a3.next();
            iterator = a3;
            a2.add(a5.constructObject((Node)a4));
        }
    }

    public boolean isExplicitPropertyUtils() {
        BaseConstructor a;
        return a.composer.checkNode();
    }

    public Map constructMapping(MappingNode a) {
        BaseConstructor a2;
        BaseConstructor baseConstructor = a2;
        Map a3 = baseConstructor.createDefaultMap();
        baseConstructor.constructMapping2ndStep(a, a3);
        return a3;
    }

    public Set createDefaultSet() {
        return new LinkedHashSet();
    }

    /*
     * WARNING - void declaration
     */
    public Object constructArray(SequenceNode sequenceNode) {
        void a;
        BaseConstructor a2;
        BaseConstructor baseConstructor = a2;
        return baseConstructor.constructArrayStep2(sequenceNode, baseConstructor.createArray(a.getType(), a.getValue().size()));
    }

    public final Object constructDocument(Node a) {
        BaseConstructor a2;
        BaseConstructor baseConstructor = a2;
        Object a3 = baseConstructor.constructObject(a);
        baseConstructor.fillRecursive();
        baseConstructor.yamlClassConstructors.clear();
        baseConstructor.recursiveObjects.clear();
        return a3;
    }

    public void setComposer(Composer a) {
        a.composer = a;
    }

    public Object constructScalar(ScalarNode a) {
        return a.getValue();
    }

    public final PropertyUtils getPropertyUtils() {
        BaseConstructor a;
        if (a.propertyUtils == null) {
            BaseConstructor baseConstructor = a;
            baseConstructor.propertyUtils = new PropertyUtils();
        }
        return a.propertyUtils;
    }

    public BaseConstructor() {
        BaseConstructor a;
        BaseConstructor baseConstructor = a;
        BaseConstructor baseConstructor2 = a;
        a.yamlMultiConstructors = new EnumMap(NodeId.class);
        BaseConstructor baseConstructor3 = a;
        baseConstructor2.constructedObjects = new HashMap();
        BaseConstructor baseConstructor4 = a;
        a.yamlConstructors = new HashMap();
        BaseConstructor baseConstructor5 = a;
        a.yamlClassConstructors = new HashMap();
        BaseConstructor baseConstructor6 = a;
        a.recursiveObjects = new HashSet();
        BaseConstructor baseConstructor7 = a;
        a.sets2fill = new ArrayList();
        BaseConstructor baseConstructor8 = a;
        a.maps2fill = new ArrayList();
        baseConstructor.rootTag = null;
        baseConstructor.explicitPropertyUtils = false;
    }

    public Object getSingleData(Class a) {
        BaseConstructor a2;
        Node a3 = a2.composer.getSingleNode();
        if (a3 != null) {
            BaseConstructor baseConstructor;
            if (Object.class != a) {
                baseConstructor = a2;
                a3.setTag(new Tag(a));
            } else {
                if (a2.rootTag != null) {
                    a3.setTag(a2.rootTag);
                }
                baseConstructor = a2;
            }
            return baseConstructor.constructDocument(a3);
        }
        return null;
    }

    private void fillRecursive() {
        Tuple a;
        Iterator a2;
        BaseConstructor a3;
        if (!a3.sets2fill.isEmpty()) {
            Iterator iterator = a2 = a3.sets2fill.iterator();
            while (iterator.hasNext()) {
                a = (Tuple)a2.next();
                Tuple a4 = (Tuple)a.getFirst();
                ((Map)a.getSecond()).put(a4.getSecond(), a4.getFirst());
                iterator = a2;
            }
            a3.sets2fill.clear();
        }
        if (!a3.maps2fill.isEmpty()) {
            a2 = a3.maps2fill.iterator();
            Iterator iterator = a2;
            while (iterator.hasNext()) {
                a = (Tuple)a2.next();
                ((Set)a.getSecond()).add(a.getFirst());
                iterator = a2;
            }
            a3.maps2fill.clear();
        }
    }

    public void constructMapping2ndStep(MappingNode a, Map a2) {
        for (NodeTuple a3 : a.getValue()) {
            BaseConstructor baseConstructor;
            BaseConstructor a4;
            Node a5 = a3.getValueNode();
            Node a6 = a3.getKeyNode();
            Object a7 = a4.constructObject(a5);
            if (a7 != null) {
                try {
                    a7.hashCode();
                    baseConstructor = a4;
                }
                catch (Exception a8) {
                    throw new ScannerException("while constructing a mapping", a.getEndMark(), new StringBuilder().insert(0, "found unacceptable key ").append(a7).toString(), a3.getValueNode().getEndMark(), a8);
                }
            } else {
                baseConstructor = a4;
            }
            Object a9 = baseConstructor.constructObject(a6);
            if (a5.isTwoStepsConstruction()) {
                a4.sets2fill.add(0, new Tuple(a2, new Tuple(a7, a9)));
                continue;
            }
            a2.put(a7, a9);
        }
    }

    public void constructSet2ndStep(MappingNode a, Set a2) {
        for (NodeTuple a3 : a.getValue()) {
            Node node;
            BaseConstructor a4;
            Node a5 = a3.getValueNode();
            Object a6 = a4.constructObject(a5);
            if (a6 != null) {
                try {
                    a6.hashCode();
                    node = a5;
                }
                catch (Exception a7) {
                    throw new ScannerException("while constructing a Set", a.getEndMark(), new StringBuilder().insert(0, "found unacceptable key ").append(a6).toString(), a3.getValueNode().getEndMark(), a7);
                }
            } else {
                node = a5;
            }
            if (node.isTwoStepsConstruction()) {
                a4.maps2fill.add(0, new Tuple(a2, a6));
                continue;
            }
            a2.add(a6);
        }
    }

    public List createDefaultList(int a) {
        return new ArrayList(a);
    }

    public Object createArray(Class a, int a2) {
        return Array.newInstance(a.getComponentType(), a2);
    }

    public Map createDefaultMap() {
        return new LinkedHashMap();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public Object constructArrayStep2(SequenceNode a, Object a2) {
        Iterator a3;
        SequenceNode sequenceNode = a;
        Class<?> a4 = sequenceNode.getType().getComponentType();
        int a5 = 0;
        Iterator iterator = a3 = sequenceNode.getValue().iterator();
        while (iterator.hasNext()) {
            BaseConstructor a6;
            Node a7 = (Node)a3.next();
            if (a7.getType() == Object.class) {
                a7.setType(a4);
            }
            Object a8 = a6.constructObject(a7);
            if (a4.isPrimitive()) {
                if (a8 == null) {
                    throw new NullPointerException(new StringBuilder().insert(0, "Unable to construct element value for ").append(a7).toString());
                }
                if (Byte.TYPE.equals(a4)) {
                    Array.setByte(a2, a5, ((Number)a8).byteValue());
                } else if (Short.TYPE.equals(a4)) {
                    Array.setShort(a2, a5, ((Number)a8).shortValue());
                } else if (Integer.TYPE.equals(a4)) {
                    Array.setInt(a2, a5, ((Number)a8).intValue());
                } else if (Long.TYPE.equals(a4)) {
                    Array.setLong(a2, a5, ((Number)a8).longValue());
                } else if (Float.TYPE.equals(a4)) {
                    Array.setFloat(a2, a5, ((Number)a8).floatValue());
                } else if (Double.TYPE.equals(a4)) {
                    Array.setDouble(a2, a5, ((Number)a8).doubleValue());
                } else if (Character.TYPE.equals(a4)) {
                    Array.setChar(a2, a5, ((Character)a8).charValue());
                } else {
                    if (!Boolean.TYPE.equals(a4)) throw new YAMLException("unexpected primitive type");
                    Array.setBoolean(a2, a5, (Boolean)a8);
                }
            } else {
                Array.set(a2, a5, a8);
            }
            ++a5;
            iterator = a3;
        }
        return a2;
    }

    public Object constructObject(Node a) {
        BaseConstructor a2;
        if (a2.yamlClassConstructors.containsKey(a)) {
            return a2.yamlClassConstructors.get(a);
        }
        if (a2.recursiveObjects.contains(a)) {
            throw new ScannerException(null, null, "found unconstructable recursive node", a.getEndMark());
        }
        a2.recursiveObjects.add(a);
        BaseConstructor baseConstructor = a2;
        Construct a3 = baseConstructor.getConstructor(a);
        Object a4 = a3.construct(a);
        baseConstructor.yamlClassConstructors.put(a, a4);
        a2.recursiveObjects.remove(a);
        if (a.isTwoStepsConstruction()) {
            a3.construct2ndStep(a, a4);
        }
        return a4;
    }

    public Set constructSet(MappingNode a) {
        BaseConstructor a2;
        BaseConstructor baseConstructor = a2;
        Set a3 = baseConstructor.createDefaultSet();
        baseConstructor.constructSet2ndStep(a, a3);
        return a3;
    }

    public Set constructSet(SequenceNode a) {
        BaseConstructor baseConstructor;
        BaseConstructor a2;
        Set a3;
        if (!a.getType().isInterface()) {
            try {
                a3 = (Set)a.getType().newInstance();
                baseConstructor = a2;
            }
            catch (Exception a4) {
                throw new YAMLException(a4);
            }
        } else {
            BaseConstructor baseConstructor2 = a2;
            baseConstructor = baseConstructor2;
            a3 = baseConstructor2.createDefaultSet(a.getValue().size());
        }
        baseConstructor.constructSequenceStep2(a, a3);
        return a3;
    }

    /*
     * WARNING - void declaration
     */
    public void setPropertyUtils(PropertyUtils propertyUtils) {
        void a;
        BaseConstructor a2;
        BaseConstructor baseConstructor = a2;
        baseConstructor.propertyUtils = a;
        baseConstructor.explicitPropertyUtils = true;
    }

    public static String method748(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 1);
        int n5 = 3 ^ 5;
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

    public Construct getConstructor(Node a) {
        BaseConstructor a2;
        if (a.isResolved()) {
            return (Construct)a2.yamlMultiConstructors.get((Object)a.getNodeId());
        }
        Construct a3 = (Construct)a2.constructedObjects.get(a.getTag());
        if (a3 == null) {
            for (String a4 : a2.yamlConstructors.keySet()) {
                if (!a.getTag().method1189(a4)) continue;
                return (Construct)a2.yamlConstructors.get(a4);
            }
            return (Construct)a2.constructedObjects.get(null);
        }
        return a3;
    }
}

