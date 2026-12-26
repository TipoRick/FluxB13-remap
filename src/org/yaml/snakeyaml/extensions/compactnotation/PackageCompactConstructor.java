/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.extensions.compactnotation;

import org.yaml.snakeyaml.extensions.compactnotation.CompactConstructor;

public class PackageCompactConstructor
extends CompactConstructor {
    private String packageName;

    public Class getClassForName(String a) throws ClassNotFoundException {
        PackageCompactConstructor a2;
        if (a.indexOf(46) < 0) {
            try {
                Class<?> a3 = Class.forName(new StringBuilder().insert(0, a2.packageName).append(".").append(a).toString());
                return a3;
            }
            catch (ClassNotFoundException classNotFoundException) {
                // empty catch block
            }
        }
        return super.getClassForName(a);
    }

    public PackageCompactConstructor(String string) {
        PackageCompactConstructor a;
        a.packageName = string;
    }
}

