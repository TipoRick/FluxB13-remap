/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

public final class DumperOptions$FlowStyle
extends Enum {
    private Boolean styleBoolean;
    public static final /* enum */ DumperOptions$FlowStyle FLOW = new DumperOptions$FlowStyle("FLOW", 0, Boolean.TRUE);
    private static final DumperOptions$FlowStyle[] $VALUES;
    public static final /* enum */ DumperOptions$FlowStyle BLOCK;
    public static final /* enum */ DumperOptions$FlowStyle AUTO;

    public Boolean getStyleBoolean() {
        DumperOptions$FlowStyle a;
        return a.styleBoolean;
    }

    public String toString() {
        DumperOptions$FlowStyle a;
        return new StringBuilder().insert(0, "Flow style: '").append(a.styleBoolean).append("'").toString();
    }

    public static DumperOptions$FlowStyle valueOf(String a) {
        return Enum.valueOf(DumperOptions$FlowStyle.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DumperOptions$FlowStyle() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        DumperOptions$FlowStyle a;
        a.styleBoolean = var3_2;
    }

    static {
        BLOCK = new DumperOptions$FlowStyle("BLOCK", 1, Boolean.FALSE);
        AUTO = new DumperOptions$FlowStyle("AUTO", 2, null);
        DumperOptions$FlowStyle[] dumperOptions$FlowStyleArray = new DumperOptions$FlowStyle[3];
        dumperOptions$FlowStyleArray[0] = FLOW;
        dumperOptions$FlowStyleArray[1] = BLOCK;
        dumperOptions$FlowStyleArray[2] = AUTO;
        $VALUES = dumperOptions$FlowStyleArray;
    }

    public static DumperOptions$FlowStyle[] values() {
        return (DumperOptions$FlowStyle[])$VALUES.clone();
    }
}

