/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlNumber;
import org.yaml.snakeyaml.constructor.SafeConstructor$ConstructYamlTimestamp;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.scanner.ScannerException;

public class Constructor$ConstructScalar
extends AbstractConstruct {
    public final Constructor this$0;

    public Object construct(Node a) {
        java.lang.reflect.Constructor<?> constructor;
        int a2;
        Constructor$ConstructScalar a3;
        ScalarNode a4 = (ScalarNode)a;
        Class a5 = a4.getType();
        if (a5.isPrimitive() || a5 == String.class || Number.class.isAssignableFrom(a5) || a5 == Boolean.class || Date.class.isAssignableFrom(a5) || a5 == Character.class || a5 == BigInteger.class || a5 == BigDecimal.class || Enum.class.isAssignableFrom(a5) || Tag.tag4.method1196(a4.getTag()) || Calendar.class.isAssignableFrom(a5) || a5 == UUID.class) {
            Object a6 = a3.constructStandardJavaInstance(a5, a4);
            return a6;
        }
        java.lang.reflect.Constructor<?>[] a7 = a5.getDeclaredConstructors();
        int a8 = 0;
        java.lang.reflect.Constructor<Object> a9 = null;
        Object a10 = a7;
        int a11 = a7.length;
        int n = a2 = 0;
        while (n < a11) {
            java.lang.reflect.Constructor<?> a12 = a10[a2];
            if (a12.getParameterTypes().length == 1) {
                a9 = a12;
                ++a8;
            }
            n = ++a2;
        }
        if (a9 == null) {
            throw new YAMLException(new StringBuilder().insert(0, "No single argument constructor found for ").append(a5).toString());
        }
        if (a8 == 1) {
            a10 = a3.constructStandardJavaInstance(a9.getParameterTypes()[0], a4);
            constructor = a9;
        } else {
            a10 = a3.this$0.constructScalar(a4);
            try {
                Class[] classArray = new Class[1];
                classArray[0] = String.class;
                constructor = a9 = a5.getDeclaredConstructor(classArray);
            }
            catch (Exception a13) {
                throw new YAMLException(new StringBuilder().insert(0, "Can't construct a java object for scalar ").append(a4.getTag()).append("; No String constructor found. Exception=").append(a13.getMessage()).toString(), a13);
            }
        }
        try {
            constructor.setAccessible(true);
            Object[] objectArray = new Object[1];
            objectArray[0] = a10;
            Object a6 = a9.newInstance(objectArray);
            return a6;
        }
        catch (Exception a14) {
            throw new ScannerException(null, null, "Can't construct a java object for scalar " + a4.getTag() + "; exception=" + a14.getMessage(), a4.getEndMark(), a14);
        }
    }

    public Constructor$ConstructScalar(Constructor constructor) {
        Constructor$ConstructScalar a;
        a.this$0 = constructor;
    }

    private Object constructStandardJavaInstance(Class a, ScalarNode a2) {
        Object a3;
        Constructor$ConstructScalar a4;
        if (a == String.class) {
            Construct a5 = (Construct)a4.this$0.constructedObjects.get(Tag.tag9);
            Object a6 = a5.construct(a2);
            return a6;
        }
        if (a == Boolean.class || a == Boolean.TYPE) {
            Construct a7 = (Construct)a4.this$0.constructedObjects.get(Tag.tag7);
            Object a8 = a7.construct(a2);
            return a8;
        }
        if (a == Character.class || a == Character.TYPE) {
            Construct a9 = (Construct)a4.this$0.constructedObjects.get(Tag.tag9);
            String a10 = (String)a9.construct(a2);
            if (a10.length() == 0) {
                a3 = null;
            } else {
                if (a10.length() != 1) {
                    throw new YAMLException(new StringBuilder().insert(0, "Invalid node Character: '").append(a10).append("'; length: ").append(a10.length()).toString());
                }
                a3 = Character.valueOf(a10.charAt(0));
            }
        } else if (Date.class.isAssignableFrom(a)) {
            Construct a11 = (Construct)a4.this$0.constructedObjects.get(Tag.tag11);
            Date a12 = (Date)a11.construct(a2);
            if (a == Date.class) {
                a3 = a12;
            } else {
                try {
                    Class[] classArray = new Class[1];
                    classArray[0] = Long.TYPE;
                    java.lang.reflect.Constructor a13 = a.getConstructor(classArray);
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a12.getTime();
                    a3 = a13.newInstance(objectArray);
                }
                catch (RuntimeException a14) {
                    throw a14;
                }
                catch (Exception a15) {
                    throw new YAMLException(new StringBuilder().insert(0, "Cannot construct: '").append(a).append("'").toString());
                }
            }
        } else if (a == Float.class || a == Double.class || a == Float.TYPE || a == Double.TYPE || a == BigDecimal.class) {
            if (a == BigDecimal.class) {
                BigDecimal a16 = new BigDecimal(a2.getValue());
                return a16;
            }
            Construct a17 = (Construct)a4.this$0.constructedObjects.get(Tag.tag6);
            a3 = a17.construct(a2);
            if (a == Float.class || a == Float.TYPE) {
                a3 = new Float((Double)a3);
            }
        } else if (a == Byte.class || a == Short.class || a == Integer.class || a == Long.class || a == BigInteger.class || a == Byte.TYPE || a == Short.TYPE || a == Integer.TYPE || a == Long.TYPE) {
            Construct a18 = (Construct)a4.this$0.constructedObjects.get(Tag.tag13);
            a3 = a18.construct(a2);
            a3 = a == Byte.class || a == Byte.TYPE ? (Number)Byte.valueOf(a3.toString()) : (Number)(a == Short.class || a == Short.TYPE ? (Number)Short.valueOf(a3.toString()) : (Number)(a == Integer.class || a == Integer.TYPE ? (Number)Integer.parseInt(a3.toString()) : (Number)(a == Long.class || a == Long.TYPE ? Long.valueOf(a3.toString()) : new BigInteger(a3.toString()))));
        } else if (Enum.class.isAssignableFrom(a)) {
            String a19 = a2.getValue();
            try {
                a3 = Enum.valueOf(a, a19);
            }
            catch (Exception a20) {
                throw new YAMLException(new StringBuilder().insert(0, "Unable to find enum value '").append(a19).append("' for enum class: ").append(a.getName()).toString());
            }
        } else {
            if (Calendar.class.isAssignableFrom(a)) {
                SafeConstructor$ConstructYamlTimestamp a21 = new SafeConstructor$ConstructYamlTimestamp();
                a21.construct(a2);
                Calendar a22 = a21.getCalendar();
                return a22;
            }
            if (Number.class.isAssignableFrom(a)) {
                SafeConstructor$ConstructYamlNumber a23 = new SafeConstructor$ConstructYamlNumber(a4.this$0);
                Object a24 = a23.construct(a2);
                return a24;
            }
            if (UUID.class == a) {
                UUID a25 = UUID.fromString(a2.getValue());
                return a25;
            }
            if (a4.this$0.constructedObjects.containsKey(a2.getTag())) {
                Object a26 = ((Construct)a4.this$0.constructedObjects.get(a2.getTag())).construct(a2);
                return a26;
            }
            throw new YAMLException(new StringBuilder().insert(0, "Unsupported class: ").append(a).toString());
        }
        return a3;
    }
}

