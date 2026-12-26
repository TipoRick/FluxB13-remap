/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.introspector;

public final class BeanAccess
extends Enum {
    public static final /* enum */ BeanAccess DEFAULT = new BeanAccess("DEFAULT", 0);
    public static final /* enum */ BeanAccess FIELD = new BeanAccess("FIELD", 1);
    public static final /* enum */ BeanAccess PROPERTY = new BeanAccess("PROPERTY", 2);
    private static final BeanAccess[] $VALUES;

    static {
        BeanAccess[] beanAccessArray = new BeanAccess[3];
        beanAccessArray[0] = DEFAULT;
        beanAccessArray[1] = FIELD;
        beanAccessArray[2] = PROPERTY;
        $VALUES = beanAccessArray;
    }

    public static BeanAccess[] values() {
        return (BeanAccess[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private BeanAccess() {
        void var2_-1;
        void var1_-1;
        BeanAccess a;
    }

    public static BeanAccess valueOf(String a) {
        return Enum.valueOf(BeanAccess.class, a);
    }
}

