/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

import java.beans.PropertyDescriptor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.GenericProperty;

public class MethodProperty
extends GenericProperty {
    private final PropertyDescriptor property;
    private final boolean readable;
    private final boolean writable;

    public MethodProperty(PropertyDescriptor a) {
        super(a.getName(), a.getPropertyType(), a.getReadMethod() == null ? null : a.getReadMethod().getGenericReturnType());
        MethodProperty a2;
        MethodProperty methodProperty = a2;
        methodProperty.property = a;
        methodProperty.readable = a.getReadMethod() != null;
        a2.writable = a.getWriteMethod() != null;
    }

    public void set(Object a, Object a2) throws Exception {
        MethodProperty a3;
        Object[] objectArray = new Object[1];
        objectArray[0] = a2;
        a3.property.getWriteMethod().invoke(a, objectArray);
    }

    public boolean isWritable() {
        MethodProperty a;
        return a.writable;
    }

    public boolean isReadable() {
        MethodProperty a;
        return a.readable;
    }

    public Object get(Object a) {
        MethodProperty a2;
        try {
            MethodProperty methodProperty = a2;
            methodProperty.property.getReadMethod().setAccessible(true);
            return methodProperty.property.getReadMethod().invoke(a, new Object[0]);
        }
        catch (Exception a3) {
            throw new YAMLException(new StringBuilder().insert(0, "Unable to find getter for property '").append(a2.property.getName()).append("' on object ").append(a).append(":").append(a3).toString());
        }
    }
}

