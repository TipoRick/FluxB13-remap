/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

import java.lang.reflect.Field;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.GenericProperty;

public class FieldProperty
extends GenericProperty {
    private final Field field;

    public void set(Object a, Object a2) throws Exception {
        FieldProperty a3;
        a3.field.set(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public FieldProperty(Field field) {
        super(a.getName(), a.getType(), a.getGenericType());
        void a;
        FieldProperty a2;
        a2.field = a;
        a2.field.setAccessible(true);
    }

    public Object get(Object a) {
        FieldProperty a2;
        try {
            return a2.field.get(a);
        }
        catch (Exception a3) {
            throw new YAMLException(new StringBuilder().insert(0, "Unable to access field ").append(a2.field.getName()).append(" on object ").append(a).append(" : ").append(a3).toString());
        }
    }
}

