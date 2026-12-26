/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.Constructor;

public class CustomClassLoaderConstructor
extends Constructor {
    private ClassLoader loader = CustomClassLoaderConstructor.class.getClassLoader();

    /*
     * WARNING - void declaration
     */
    public CustomClassLoaderConstructor(Class clazz, ClassLoader classLoader) {
        super((Class)a2);
        void a;
        void a2;
        CustomClassLoaderConstructor a3;
        if (classLoader == null) {
            throw new NullPointerException("Loader must be provided.");
        }
        a3.loader = a;
    }

    public CustomClassLoaderConstructor(ClassLoader a) {
        a2(Object.class, a);
        CustomClassLoaderConstructor a2;
    }

    public Class getClassForName(String a) throws ClassNotFoundException {
        CustomClassLoaderConstructor a2;
        return Class.forName(a, true, a2.loader);
    }
}

