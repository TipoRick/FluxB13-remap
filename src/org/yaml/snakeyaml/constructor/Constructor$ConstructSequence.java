/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.SequenceNode;

public class Constructor$ConstructSequence
implements Construct {
    public final Constructor this$0;

    public Constructor$ConstructSequence(Constructor constructor) {
        Constructor$ConstructSequence a;
        a.this$0 = constructor;
    }

    private final Class wrapIfPrimitive(Class a) {
        if (!a.isPrimitive()) {
            return a;
        }
        if (a == Integer.TYPE) {
            return Integer.class;
        }
        if (a == Float.TYPE) {
            return Float.class;
        }
        if (a == Double.TYPE) {
            return Double.class;
        }
        if (a == Boolean.TYPE) {
            return Boolean.class;
        }
        if (a == Long.TYPE) {
            return Long.class;
        }
        if (a == Character.TYPE) {
            return Character.class;
        }
        if (a == Short.TYPE) {
            return Short.class;
        }
        if (a == Byte.TYPE) {
            return Byte.class;
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected primitive ").append(a).toString());
    }

    public void construct2ndStep(Node a, Object a2) {
        Constructor$ConstructSequence a3;
        SequenceNode a4 = (SequenceNode)a;
        if (List.class.isAssignableFrom(a.getType())) {
            List a5 = (List)a2;
            a3.this$0.constructSequenceStep2(a4, a5);
            return;
        }
        if (a.getType().isArray()) {
            a3.this$0.constructArrayStep2(a4, a2);
            return;
        }
        throw new YAMLException("Immutable objects cannot be recursive.");
    }

    /*
     * WARNING - void declaration
     */
    public Object construct(Node a) {
        int a3;
        Constructor$ConstructSequence a4;
        SequenceNode a5 = (SequenceNode)a;
        if (Set.class.isAssignableFrom(a.getType())) {
            if (a.isTwoStepsConstruction()) {
                throw new YAMLException("Set cannot be recursive.");
            }
            return a4.this$0.constructSet(a5);
        }
        if (Collection.class.isAssignableFrom(a.getType())) {
            if (a.isTwoStepsConstruction()) {
                return a4.this$0.createDefaultList(a5.getValue().size());
            }
            return a4.this$0.constructSequence(a5);
        }
        if (a.getType().isArray()) {
            if (a.isTwoStepsConstruction()) {
                return a4.this$0.createArray(a.getType(), a5.getValue().size());
            }
            return a4.this$0.constructArray(a5);
        }
        ArrayList a6 = new ArrayList(a5.getValue().size());
        java.lang.reflect.Constructor<?>[] a7 = a.getType().getDeclaredConstructors();
        int a8 = a7.length;
        int n = a3 = 0;
        while (n < a8) {
            java.lang.reflect.Constructor<?> a2 = a7[a3];
            if (a5.getValue().size() == a2.getParameterTypes().length) {
                a6.add(a2);
            }
            n = ++a3;
        }
        if (!a6.isEmpty()) {
            Iterator a2;
            int a9;
            Object[] a10;
            if (a6.size() == 1) {
                a10 = new Object[a5.getValue().size()];
                java.lang.reflect.Constructor a92 = (java.lang.reflect.Constructor)a6.get(0);
                a9 = 0;
                a2 = a5.getValue().iterator();
                Iterator iterator = a2;
                while (iterator.hasNext()) {
                    void a102;
                    Node node = (Node)a2.next();
                    Class<?> clazz = a92.getParameterTypes()[a9];
                    iterator = a2;
                    int n2 = a9++;
                    node.setType((Class)a102);
                    a10[n2] = a4.this$0.constructObject(node);
                }
                try {
                    a92.setAccessible(true);
                    return a92.newInstance(a10);
                }
                catch (Exception a22) {
                    throw new YAMLException(a22);
                }
            }
            a10 = a4.this$0.constructSequence(a5);
            Class[] a12 = new Class[a10.size()];
            a9 = 0;
            Iterator iterator = a2 = a10.iterator();
            while (iterator.hasNext()) {
                Iterator iterator2 = a2;
                iterator = iterator2;
                Object e = iterator2.next();
                a12[a9++] = e.getClass();
            }
            for (java.lang.reflect.Constructor constructor : a6) {
                boolean bl;
                block19: {
                    int a14;
                    Class<?>[] a15 = constructor.getParameterTypes();
                    boolean a16 = true;
                    int n3 = a14 = 0;
                    while (n3 < a15.length) {
                        if (!a4.wrapIfPrimitive(a15[a14]).isAssignableFrom(a12[a14])) {
                            bl = a16 = false;
                            break block19;
                        }
                        n3 = ++a14;
                    }
                    bl = a16;
                }
                if (!bl) continue;
                try {
                    constructor.setAccessible(true);
                    return constructor.newInstance(a10.toArray());
                }
                catch (Exception a17) {
                    throw new YAMLException(a17);
                }
            }
        }
        throw new YAMLException(new StringBuilder().insert(0, "No suitable constructor with ").append(String.valueOf(a5.getValue().size())).append(" arguments found for ").append(a.getType()).toString());
    }
}

