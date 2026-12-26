/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import net.minecraft.block.BlockTorch$2;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.BeanAccess;
import org.yaml.snakeyaml.introspector.FieldProperty;
import org.yaml.snakeyaml.introspector.GenericProperty;
import org.yaml.snakeyaml.introspector.MethodProperty;
import org.yaml.snakeyaml.introspector.Property;
import org.yaml.snakeyaml.representer.Represent;

public class PropertyUtils {
    private BeanAccess beanAccess;
    private boolean allowReadOnlyProperties;
    private final Map propertiesCache;
    private boolean skipMissingProperties;
    private final Map readableProperties;

    public Set getProperties(Class a, BeanAccess a2) throws IntrospectionException {
        PropertyUtils a3;
        if (a3.readableProperties.containsKey(a)) {
            return (Set)a3.readableProperties.get(a);
        }
        PropertyUtils propertyUtils = a3;
        Set a4 = propertyUtils.createPropertySet(a, a2);
        propertyUtils.readableProperties.put(a, a4);
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public Property getProperty(Class clazz, String string) throws IntrospectionException {
        void a;
        PropertyUtils a2;
        PropertyUtils propertyUtils = a2;
        return propertyUtils.getProperty(clazz, (String)a, propertyUtils.beanAccess);
    }

    public void setAllowReadOnlyProperties(boolean a) {
        PropertyUtils a2;
        if (a2.skipMissingProperties != a) {
            a2.skipMissingProperties = a;
            a2.readableProperties.clear();
        }
    }

    public Property getProperty(Class a, String a2, BeanAccess a3) throws IntrospectionException {
        PropertyUtils a4;
        Property a5 = (Property)a4.getPropertiesMap(a, a3).get(a2);
        if (a5 == null && a4.allowReadOnlyProperties) {
            a5 = new Represent(a2);
        }
        if (a5 == null || !a5.isWritable()) {
            throw new YAMLException(new StringBuilder().insert(0, "Unable to find property '").append(a2).append("' on class: ").append(a.getName()).toString());
        }
        return a5;
    }

    public static String method1301(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 1;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 4;
        int n5 = (2 ^ 5) << 3 ^ (3 ^ 5);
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

    public PropertyUtils() {
        PropertyUtils a;
        PropertyUtils propertyUtils = a;
        PropertyUtils propertyUtils2 = a;
        a.propertiesCache = new HashMap();
        PropertyUtils propertyUtils3 = a;
        propertyUtils2.readableProperties = new HashMap();
        a.beanAccess = BeanAccess.DEFAULT;
        propertyUtils.skipMissingProperties = false;
        propertyUtils.allowReadOnlyProperties = false;
    }

    public void setBeanAccess(BeanAccess a) {
        PropertyUtils a2;
        if (a2.beanAccess != a) {
            PropertyUtils propertyUtils = a2;
            propertyUtils.beanAccess = a;
            propertyUtils.propertiesCache.clear();
            propertyUtils.readableProperties.clear();
        }
    }

    public void setSkipMissingProperties(boolean a) {
        PropertyUtils a2;
        if (a2.allowReadOnlyProperties != a) {
            a2.allowReadOnlyProperties = a;
            a2.readableProperties.clear();
        }
    }

    public Set getProperties(Class clazz) throws IntrospectionException {
        PropertyUtils a;
        PropertyUtils propertyUtils = a;
        return propertyUtils.getProperties(clazz, propertyUtils.beanAccess);
    }

    public Map getPropertiesMap(Class a, BeanAccess a2) throws IntrospectionException {
        PropertyUtils a3;
        if (a3.propertiesCache.containsKey(a)) {
            return (Map)a3.propertiesCache.get(a);
        }
        LinkedHashMap<String, GenericProperty> a4 = new LinkedHashMap<String, GenericProperty>();
        boolean a5 = false;
        switch (BlockTorch$2.field_176609_a[a2.ordinal()]) {
            case 1: {
                Class a6;
                while (false) {
                }
                Class clazz = a6 = a;
                while (clazz != null) {
                    int a7;
                    Field[] a8 = a6.getDeclaredFields();
                    int a9 = a8.length;
                    int n = a7 = 0;
                    while (n < a9) {
                        Field a10 = a8[a7];
                        int a11 = a10.getModifiers();
                        if (!(Modifier.isStatic(a11) || Modifier.isTransient(a11) || a4.containsKey(a10.getName()))) {
                            a4.put(a10.getName(), new FieldProperty(a10));
                        }
                        n = ++a7;
                    }
                    clazz = a6.getSuperclass();
                }
                break;
            }
            default: {
                AccessibleObject a12;
                int a13;
                Object a14 = Introspector.getBeanInfo(a).getPropertyDescriptors();
                int a15 = ((PropertyDescriptor[])a14).length;
                int n = a13 = 0;
                while (n < a15) {
                    PropertyDescriptor a16 = a14[a13];
                    a12 = a16.getReadMethod();
                    if (a12 == null || !((Method)a12).getName().equals("getClass")) {
                        a4.put(a16.getName(), new MethodProperty(a16));
                    }
                    n = ++a13;
                }
                Object object = a14 = a;
                while (object != null) {
                    int a17;
                    Field[] a18 = ((Class)a14).getDeclaredFields();
                    a13 = a18.length;
                    int n2 = a17 = 0;
                    while (n2 < a13) {
                        a12 = a18[a17];
                        int a19 = ((Field)a12).getModifiers();
                        if (!Modifier.isStatic(a19) && !Modifier.isTransient(a19)) {
                            if (Modifier.isPublic(a19)) {
                                a4.put(((Field)a12).getName(), new FieldProperty((Field)a12));
                            } else {
                                a5 = true;
                            }
                        }
                        n2 = ++a17;
                    }
                    object = ((Class)a14).getSuperclass();
                }
                break block0;
            }
        }
        if (a4.isEmpty() && a5) {
            throw new YAMLException(new StringBuilder().insert(0, "No JavaBean properties found in ").append(a.getName()).toString());
        }
        a3.propertiesCache.put(a, a4);
        return a4;
    }

    public Set createPropertySet(Class a, BeanAccess a2) throws IntrospectionException {
        PropertyUtils a3;
        TreeSet<Property> a4 = new TreeSet<Property>();
        for (Property a5 : a3.getPropertiesMap(a, a2).values()) {
            if (!a5.isReadable() || !a3.skipMissingProperties && !a5.isWritable()) continue;
            a4.add(a5);
        }
        return a4;
    }
}

