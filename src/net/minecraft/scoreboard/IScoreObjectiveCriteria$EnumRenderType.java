/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.scoreboard;

import com.google.common.collect.Maps;
import java.util.Map;

public final class IScoreObjectiveCriteria$EnumRenderType
extends Enum {
    public static final /* enum */ IScoreObjectiveCriteria$EnumRenderType INTEGER;
    private final String field_178798_d;
    private static final Map field_178801_c;
    private static final IScoreObjectiveCriteria$EnumRenderType[] $VALUES;
    public static final /* enum */ IScoreObjectiveCriteria$EnumRenderType HEARTS;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private IScoreObjectiveCriteria$EnumRenderType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        IScoreObjectiveCriteria$EnumRenderType a;
        a.field_178798_d = var3_2;
    }

    static {
        int n;
        HEARTS = new IScoreObjectiveCriteria$EnumRenderType("INTEGER", 0, "integer");
        INTEGER = new IScoreObjectiveCriteria$EnumRenderType("HEARTS", 1, "hearts");
        IScoreObjectiveCriteria$EnumRenderType[] iScoreObjectiveCriteria$EnumRenderTypeArray = new IScoreObjectiveCriteria$EnumRenderType[2];
        iScoreObjectiveCriteria$EnumRenderTypeArray[0] = HEARTS;
        iScoreObjectiveCriteria$EnumRenderTypeArray[1] = INTEGER;
        $VALUES = iScoreObjectiveCriteria$EnumRenderTypeArray;
        field_178801_c = Maps.newHashMap();
        IScoreObjectiveCriteria$EnumRenderType[] iScoreObjectiveCriteria$EnumRenderTypeArray2 = IScoreObjectiveCriteria$EnumRenderType.values();
        int n2 = iScoreObjectiveCriteria$EnumRenderTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            IScoreObjectiveCriteria$EnumRenderType a = iScoreObjectiveCriteria$EnumRenderTypeArray2[n];
            field_178801_c.put(a.func_178796_a(), a);
            n3 = ++n;
        }
    }

    public static IScoreObjectiveCriteria$EnumRenderType func_178795_a(String a) {
        IScoreObjectiveCriteria$EnumRenderType a2 = (IScoreObjectiveCriteria$EnumRenderType)((Object)field_178801_c.get(a));
        if (a2 == null) {
            return HEARTS;
        }
        return a2;
    }

    public static IScoreObjectiveCriteria$EnumRenderType[] values() {
        return (IScoreObjectiveCriteria$EnumRenderType[])$VALUES.clone();
    }

    public static IScoreObjectiveCriteria$EnumRenderType valueOf(String a) {
        return Enum.valueOf(IScoreObjectiveCriteria$EnumRenderType.class, a);
    }

    public String func_178796_a() {
        IScoreObjectiveCriteria$EnumRenderType a;
        return a.field_178798_d;
    }
}

