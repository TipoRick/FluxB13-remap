/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.extensions.compactnotation;

import java.beans.IntrospectionException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor$ConstructCompactObject;
import org.yaml.snakeyaml.extensions.compactnotation.CompactData;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;

public class CompactConstructor
extends Constructor {
    private Construct compactConstruct;
    private static final Pattern GUESS_COMPACT;
    private static final Pattern FIRST_PATTERN;
    private static final Pattern PROPERTY_NAME_PATTERN;

    public CompactData getCompactData(String a) {
        if (!a.endsWith(")")) {
            return null;
        }
        if (a.indexOf(40) < 0) {
            return null;
        }
        Matcher a2 = PROPERTY_NAME_PATTERN.matcher(a);
        if (a2.matches()) {
            int a3;
            Matcher matcher = a2;
            String a4 = matcher.group(1).trim();
            String a5 = matcher.group(3);
            CompactData a6 = new CompactData(a4);
            if (a5.length() == 0) {
                return a6;
            }
            String[] a7 = a5.split("\\s*,\\s*");
            int n = a3 = 0;
            while (n < a7.length) {
                String a8 = a7[a3];
                if (a8.indexOf(61) < 0) {
                    a6.getArguments().add(a8);
                } else {
                    Matcher a9 = GUESS_COMPACT.matcher(a8);
                    if (a9.matches()) {
                        Matcher matcher2 = a9;
                        String a10 = matcher2.group(1);
                        String a11 = matcher2.group(2).trim();
                        a6.getProperties().put(a10, a11);
                    } else {
                        return null;
                    }
                }
                n = ++a3;
            }
            return a6;
        }
        return null;
    }

    public void setProperties(Object a, Map a2) throws Exception {
        if (a2 == null) {
            throw new NullPointerException("Data for Compact Object Notation cannot be null.");
        }
        for (Map.Entry a3 : a2.entrySet()) {
            CompactConstructor a4;
            String a5 = (String)a3.getKey();
            Property a6 = a4.getPropertyUtils().getProperty(a.getClass(), a5);
            try {
                a6.set(a, a3.getValue());
            }
            catch (IllegalArgumentException a7) {
                throw new YAMLException(new StringBuilder().insert(0, "Cannot set property='").append(a5).append("' with value='").append(a2.get(a5)).append("' (").append(a2.get(a5).getClass()).append(") in ").append(a).toString());
            }
        }
    }

    public static List access$000(CompactConstructor a, SequenceNode a2) {
        return a.constructSequence(a2);
    }

    public Construct getCompactConstruct() {
        CompactConstructor a;
        return new CompactConstructor$ConstructCompactObject(a);
    }

    public CompactConstructor() {
        CompactConstructor a;
    }

    public String getSequencePropertyName(Class a) throws IntrospectionException {
        CompactConstructor a2;
        Set a3 = a2.getPropertyUtils().getProperties(a);
        Iterator a4 = a3.iterator();
        while (a4.hasNext()) {
            Property a5 = (Property)a4.next();
            if (List.class.isAssignableFrom(a5.getType())) continue;
            a4.remove();
        }
        if (a3.size() == 0) {
            throw new YAMLException(new StringBuilder().insert(0, "No list property found in ").append(a).toString());
        }
        if (a3.size() > 1) {
            throw new YAMLException(new StringBuilder().insert(0, "Many list properties found in ").append(a).append("; Please override getSequencePropertyName() to specify which property to use.").toString());
        }
        return ((Property)a3.iterator().next()).getName();
    }

    static {
        FIRST_PATTERN = Pattern.compile("\\p{Alpha}.*\\s*\\((?:,?\\s*(?:(?:\\w*)|(?:\\p{Alpha}\\w*\\s*=.+))\\s*)+\\)");
        PROPERTY_NAME_PATTERN = Pattern.compile("(\\p{Alpha}.*)(\\s*)\\((.*?)\\)");
        GUESS_COMPACT = Pattern.compile("\\s*(\\p{Alpha}\\w*)\\s*=(.+)");
    }

    public static Object access$100(CompactConstructor a, ScalarNode a2) {
        return a.constructScalar(a2);
    }

    public void applySequence(Object a, List a2) {
        try {
            CompactConstructor a3;
            Property a4 = a3.getPropertyUtils().getProperty(a.getClass(), a3.getSequencePropertyName(a.getClass()));
            a4.set(a, a2);
            return;
        }
        catch (Exception a5) {
            throw new YAMLException(a5);
        }
    }

    public Object constructCompactFormat(ScalarNode a, CompactData a2) throws Exception {
        int a3;
        CompactConstructor a4;
        Class a5 = a4.getClassForName(a2.toString());
        Class[] a6 = new Class[a2.getArguments().size()];
        int n = a3 = 0;
        while (n < a6.length) {
            a6[a3++] = String.class;
            n = a3;
        }
        java.lang.reflect.Constructor constructor = a3 = a5.getDeclaredConstructor(a6);
        constructor.setAccessible(true);
        return constructor.newInstance(a2.getArguments().toArray());
    }

    private Construct createCompactConstruct() {
        CompactConstructor a;
        if (a.compactConstruct == null) {
            a.compactConstruct = a.getCompactConstruct();
        }
        return a.compactConstruct;
    }

    public Object createInstance(ScalarNode a, CompactData a2) {
        try {
            CompactConstructor a3;
            CompactConstructor compactConstructor = a3;
            Object a4 = compactConstructor.constructCompactFormat(a, a2);
            HashMap a5 = new HashMap(a2.getProperties());
            compactConstructor.setProperties(a4, a5);
            return a4;
        }
        catch (Exception a6) {
            throw new YAMLException(a6);
        }
    }

    public Construct getConstructor(Node a) {
        ScalarNode a2;
        CompactConstructor a3;
        if (a instanceof MappingNode) {
            MappingNode a4 = (MappingNode)a;
            List a5 = a4.getValue();
            if (a5.size() == 1) {
                ScalarNode a6;
                Node a7 = ((NodeTuple)a5.get(0)).getValueNode();
                if (a7 instanceof ScalarNode && FIRST_PATTERN.matcher((a6 = (ScalarNode)a7).getValue()).matches()) {
                    return a3.createCompactConstruct();
                }
            }
        } else if (a instanceof ScalarNode && FIRST_PATTERN.matcher((a2 = (ScalarNode)a).getValue()).matches()) {
            return a3.createCompactConstruct();
        }
        return super.getConstructor(a);
    }
}

