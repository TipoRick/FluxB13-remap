/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.HashMap;
import java.util.Map;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.constructor.Constructor$ConstructMapping;
import org.yaml.snakeyaml.constructor.Constructor$ConstructScalar;
import org.yaml.snakeyaml.constructor.Constructor$ConstructSequence;
import org.yaml.snakeyaml.constructor.Constructor$ConstructYamlObject;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;

public class Constructor
extends SafeConstructor {
    public final Map typeTags;
    private final Map typeDefinitions;

    public Constructor() {
        a(Object.class);
        Constructor a;
    }

    public Constructor(String a) throws ClassNotFoundException {
        a2(Class.forName(Constructor.check(a)));
        Constructor a2;
    }

    /*
     * WARNING - void declaration
     */
    public Constructor(Class clazz) {
        a2(new TypeDescription(Constructor.checkRoot((Class)a)));
        void a;
        Constructor a2;
    }

    /*
     * WARNING - void declaration
     */
    public Class getClassForNode(Node a) {
        Constructor a2;
        Class a3 = (Class)a2.typeDefinitions.get(a.getTag());
        if (a3 == null) {
            void a4;
            String a5 = a.getTag().method1195();
            try {
                Class clazz = a2.getClassForName(a5);
            }
            catch (ClassNotFoundException a6) {
                throw new YAMLException(new StringBuilder().insert(0, "Class not found: ").append(a5).toString());
            }
            a2.typeDefinitions.put(a.getTag(), a4);
            return a4;
        }
        return a3;
    }

    private static final String check(String a) {
        if (a == null) {
            throw new NullPointerException("Root type must be provided.");
        }
        if (a.trim().length() == 0) {
            throw new YAMLException("Root type must be provided.");
        }
        return a;
    }

    public Class getClassForName(String a) throws ClassNotFoundException {
        try {
            return Class.forName(a, true, Thread.currentThread().getContextClassLoader());
        }
        catch (ClassNotFoundException a2) {
            return Class.forName(a);
        }
    }

    /*
     * WARNING - void declaration
     */
    public Constructor(TypeDescription typeDescription) {
        void a;
        Constructor a2;
        if (typeDescription == null) {
            throw new NullPointerException("Root type must be provided.");
        }
        a2.constructedObjects.put(null, new Constructor$ConstructYamlObject(a2));
        if (!Object.class.equals((Object)a.getClass())) {
            Constructor constructor = a2;
            constructor.BOOL_VALUES = new Tag(a.getClass());
        }
        a2.typeDefinitions = new HashMap();
        Constructor constructor = a2;
        constructor.typeTags = new HashMap();
        a2.yamlMultiConstructors.put(NodeId.anchor, new Constructor$ConstructScalar(a2));
        a2.yamlMultiConstructors.put(NodeId.scalar, new Constructor$ConstructMapping(a2));
        a2.yamlMultiConstructors.put(NodeId.mapping, new Constructor$ConstructSequence(a2));
        a2.addTypeDescription((TypeDescription)a);
    }

    private static Class checkRoot(Class a) {
        if (a == null) {
            throw new NullPointerException("Root class must be provided.");
        }
        return a;
    }

    public TypeDescription addTypeDescription(TypeDescription a) {
        Constructor a2;
        if (a == null) {
            throw new NullPointerException("TypeDescription is required.");
        }
        Tag a3 = a.getTag();
        Constructor constructor = a2;
        constructor.typeDefinitions.put(a3, a.getClass());
        return constructor.typeTags.put(a.getClass(), a);
    }
}

