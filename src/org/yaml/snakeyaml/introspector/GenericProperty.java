/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import org.yaml.snakeyaml.introspector.Property;

public abstract class GenericProperty
extends Property {
    private Class[] actualClasses;
    private Type genType;
    private boolean actualClassesChecked;

    /*
     * Enabled aggressive block sorting
     */
    public Class[] getActualTypeArguments() {
        GenericProperty a;
        block10: {
            block12: {
                int n;
                int a2;
                Type[] a3;
                block13: {
                    Class a4;
                    block14: {
                        block11: {
                            if (a.actualClassesChecked) break block10;
                            if (!(a.genType instanceof ParameterizedType)) break block11;
                            ParameterizedType a5 = (ParameterizedType)a.genType;
                            a3 = a5.getActualTypeArguments();
                            if (a3.length <= 0) break block12;
                            a.actualClasses = new Class[a3.length];
                            n = a2 = 0;
                            break block13;
                        }
                        if (!(a.genType instanceof GenericArrayType)) break block14;
                        Type a6 = ((GenericArrayType)a.genType).getGenericComponentType();
                        if (a6 instanceof Class) {
                            Class[] classArray = new Class[1];
                            classArray[0] = (Class)a6;
                            a.actualClasses = classArray;
                        }
                        break block12;
                    }
                    if (!(a.genType instanceof Class) || !(a4 = (Class)a.genType).isArray()) break block12;
                    a.actualClasses = new Class[1];
                    a.actualClasses[0] = a.getType().getComponentType();
                    break block12;
                }
                while (n < a3.length) {
                    block9: {
                        if (a3[a2] instanceof Class) {
                            int n2 = a2;
                            a.actualClasses[n2] = (Class)a3[n2];
                        } else if (a3[a2] instanceof ParameterizedType) {
                            int n3 = a2;
                            a.actualClasses[n3] = (Class)((ParameterizedType)a3[n3]).getRawType();
                        } else {
                            if (a3[a2] instanceof GenericArrayType) {
                                Type a7 = ((GenericArrayType)a3[a2]).getGenericComponentType();
                                if (a7 instanceof Class) {
                                    a.actualClasses[a2] = Array.newInstance((Class)a7, 0).getClass();
                                    break block9;
                                } else {
                                    a.actualClasses = null;
                                    break;
                                }
                            }
                            a.actualClasses = null;
                            break;
                        }
                    }
                    n = ++a2;
                }
            }
            a.actualClassesChecked = true;
        }
        return a.actualClasses;
    }

    /*
     * WARNING - void declaration
     */
    public GenericProperty(String string, Class clazz, Type type) {
        void a;
        void a2;
        void a3;
        GenericProperty a4;
        GenericProperty genericProperty = a4;
        super((String)a3, (Class)a2);
        genericProperty.genType = a;
        genericProperty.actualClassesChecked = type == null;
    }
}

