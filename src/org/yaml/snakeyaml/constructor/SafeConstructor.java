/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.minecraft.item.ItemHoe$1;
import org.yaml.snakeyaml.constructor.BaseConstructor;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructUndefined;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlBinary;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlBool;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlFloat;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlInt;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlMap;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlNull;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlOmap;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlPairs;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlSeq;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlSet;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlStr;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlTimestamp;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.scanner.ScannerException;

public class SafeConstructor
extends BaseConstructor {
    public static final SafeConstructor$ConstructUndefined undefinedConstructor = new SafeConstructor$ConstructUndefined();
    private static final Map BOOL_VALUES = new HashMap();
    private static final Pattern TIMESTAMP_REGEXP;
    private static final Pattern YMD_REGEXP;

    public static Map access$000() {
        return BOOL_VALUES;
    }

    public SafeConstructor() {
        SafeConstructor a;
        SafeConstructor safeConstructor = a;
        safeConstructor.constructedObjects.put(Tag.tag10, new SafeConstructor$ConstructYamlNull(a));
        a.constructedObjects.put(Tag.tag7, new SafeConstructor$ConstructYamlBool(a));
        a.constructedObjects.put(Tag.tag13, new SafeConstructor$ConstructYamlInt(a));
        a.constructedObjects.put(Tag.tag6, new SafeConstructor$ConstructYamlFloat(a));
        a.constructedObjects.put(Tag.tag4, new SafeConstructor$ConstructYamlBinary(a));
        a.constructedObjects.put(Tag.tag11, new SafeConstructor$ConstructYamlTimestamp());
        a.constructedObjects.put(Tag.tag5, new SafeConstructor$ConstructYamlOmap(a));
        a.constructedObjects.put(Tag.tag2, new SafeConstructor$ConstructYamlPairs(a));
        a.constructedObjects.put(Tag.tag14, new SafeConstructor$ConstructYamlSet(a));
        a.constructedObjects.put(Tag.tag9, new SafeConstructor$ConstructYamlStr(a));
        a.constructedObjects.put(Tag.tag12, new SafeConstructor$ConstructYamlSeq(a));
        a.constructedObjects.put(Tag.tag3, new SafeConstructor$ConstructYamlMap(a));
        a.constructedObjects.put(null, undefinedConstructor);
        a.yamlMultiConstructors.put(NodeId.anchor, undefinedConstructor);
        a.yamlMultiConstructors.put(NodeId.mapping, undefinedConstructor);
        a.yamlMultiConstructors.put(NodeId.scalar, undefinedConstructor);
    }

    public static Pattern access$200() {
        return YMD_REGEXP;
    }

    static {
        BOOL_VALUES.put("yes", Boolean.TRUE);
        BOOL_VALUES.put("no", Boolean.FALSE);
        BOOL_VALUES.put("true", Boolean.TRUE);
        BOOL_VALUES.put("false", Boolean.FALSE);
        BOOL_VALUES.put("on", Boolean.TRUE);
        BOOL_VALUES.put("off", Boolean.FALSE);
        YMD_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)(?:(?:[Tt]|[ \t]+)([0-9][0-9]?):([0-9][0-9]):([0-9][0-9])(?:\\.([0-9]*))?(?:[ \t]*(?:Z|([-+][0-9][0-9]?)(?::([0-9][0-9])?)?))?)?$");
        TIMESTAMP_REGEXP = Pattern.compile("^([0-9][0-9][0-9][0-9])-([0-9][0-9]?)-([0-9][0-9]?)$");
    }

    public static Pattern access$300() {
        return TIMESTAMP_REGEXP;
    }

    /*
     * WARNING - void declaration
     */
    public void constructSet2ndStep(MappingNode mappingNode, Set set) {
        void a;
        void a2;
        SafeConstructor a3;
        SafeConstructor safeConstructor = a3;
        safeConstructor.flattenMapping((MappingNode)a2);
        super.constructSet2ndStep(mappingNode, (Set)a);
    }

    public static Number access$100(SafeConstructor a, int a2, String a3, int a4) {
        return a.createNumber(a2, a3, a4);
    }

    public void flattenMapping(MappingNode a) {
        if (a.isMerged()) {
            SafeConstructor a2;
            MappingNode mappingNode = a;
            mappingNode.setValue(a2.mergeNode(mappingNode, true, new HashMap(), new ArrayList()));
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private List mergeNode(MappingNode a, boolean a2, Map a3, List a4) {
        List list = a.getValue();
        Collections.reverse(list);
        Iterator a5 = list.iterator();
        block4: while (a5.hasNext()) {
            SafeConstructor a6;
            Object a7;
            NodeTuple a8 = (NodeTuple)a5.next();
            Node a9 = a8.getValueNode();
            Node a10 = a8.getKeyNode();
            if (a9.getTag().method1196(Tag.tag)) {
                a5.remove();
                switch (ItemHoe$1.field_179590_a[a10.getNodeId().ordinal()]) {
                    case 1: {
                        a7 = (MappingNode)a10;
                        a6.mergeNode((MappingNode)a7, false, a3, a4);
                        continue block4;
                    }
                    case 2: {
                        Iterator iterator = ((SequenceNode)a10).getValue().iterator();
                        while (true) {
                            void a11;
                            Iterator a12;
                            if (!iterator.hasNext()) continue block4;
                            Node a13 = (Node)a12.next();
                            if (!(a13 instanceof MappingNode)) {
                                throw new ScannerException("while constructing a mapping", a.getEndMark(), new StringBuilder().insert(0, "expected a mapping for merging, but found ").append((Object)a13.getNodeId()).toString(), a13.getEndMark());
                            }
                            MappingNode mappingNode = (MappingNode)a13;
                            iterator = a12;
                            a6.mergeNode((MappingNode)a11, false, a3, a4);
                        }
                    }
                }
                throw new ScannerException("while constructing a mapping", a.getEndMark(), new StringBuilder().insert(0, "expected a mapping or list of mappings for merging, but found ").append((Object)a10.getNodeId()).toString(), a10.getEndMark());
            }
            a7 = a6.constructObject(a9);
            if (!a3.containsKey(a7)) {
                a4.add(a8);
                a3.put(a7, a4.size() - 1);
                continue;
            }
            if (!a2) continue;
            a4.set((Integer)a3.get(a7), a8);
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    private Number createNumber(int a, String a2, int a3) {
        if (a < 0) {
            a2 = new StringBuilder().insert(0, "-").append(a2).toString();
        }
        try {
            void a4;
            Integer n = Integer.valueOf(a2, a3);
            return a4;
        }
        catch (NumberFormatException a5) {
            try {
                Long a4 = Long.valueOf(a2, a3);
                return a4;
            }
            catch (NumberFormatException a6) {
                BigInteger a4 = new BigInteger(a2, a3);
                return a4;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void constructMapping2ndStep(MappingNode mappingNode, Map map) {
        void a;
        void a2;
        SafeConstructor a3;
        SafeConstructor safeConstructor = a3;
        safeConstructor.flattenMapping((MappingNode)a2);
        super.constructMapping2ndStep(mappingNode, (Map)a);
    }
}

