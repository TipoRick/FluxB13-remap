/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.ArrayUtils
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.block.state.pattern;

import com.google.common.base.Joiner;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.minecraft.block.state.pattern.BlockPattern;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;

public class FactoryBlockPattern {
    private final Map symbolMap;
    private final List depth;
    private int aisleHeight;
    private int rowWidth;
    private static final Joiner COMMA_JOIN = Joiner.on((String)",");

    public BlockPattern build() {
        FactoryBlockPattern a;
        return new BlockPattern(a.makePredicateArray());
    }

    private FactoryBlockPattern() {
        FactoryBlockPattern a;
        FactoryBlockPattern factoryBlockPattern = a;
        factoryBlockPattern.depth = Lists.newArrayList();
        factoryBlockPattern.symbolMap = Maps.newHashMap();
        factoryBlockPattern.symbolMap.put(Character.valueOf(' '), Predicates.alwaysTrue());
    }

    public FactoryBlockPattern aisle(String ... a) {
        if (!ArrayUtils.isEmpty((Object[])a)) {
            if (!StringUtils.isEmpty((CharSequence)a[0])) {
                int n;
                FactoryBlockPattern a2;
                if (a2.depth.isEmpty()) {
                    a2.aisleHeight = a.length;
                    a2.rowWidth = a[0].length();
                }
                if (a.length != a2.aisleHeight) {
                    throw new IllegalArgumentException(new StringBuilder().insert(0, "Expected aisle with height of ").append(a2.aisleHeight).append(", but was given one with a height of ").append(a.length).append(")").toString());
                }
                String[] stringArray = a;
                int n2 = a.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    int n4;
                    String a3 = stringArray[n];
                    if (a3.length() != a2.rowWidth) {
                        throw new IllegalArgumentException(new StringBuilder().insert(0, "Not all rows in the given aisle are the correct width (expected ").append(a2.rowWidth).append(", found one with ").append(a3.length()).append(")").toString());
                    }
                    char[] cArray = a3.toCharArray();
                    int n5 = cArray.length;
                    int n6 = n4 = 0;
                    while (n6 < n5) {
                        char a4 = cArray[n4];
                        if (!a2.symbolMap.containsKey(Character.valueOf(a4))) {
                            a2.symbolMap.put(Character.valueOf(a4), null);
                        }
                        n6 = ++n4;
                    }
                    n3 = ++n;
                }
                FactoryBlockPattern factoryBlockPattern = a2;
                factoryBlockPattern.depth.add(a);
                return factoryBlockPattern;
            }
        }
        throw new IllegalArgumentException("Empty pattern for aisle");
    }

    private Predicate[][][] makePredicateArray() {
        int a;
        FactoryBlockPattern a2;
        a2.checkMissingPredicates();
        int[] nArray = new int[3];
        nArray[0] = a2.depth.size();
        nArray[1] = a2.aisleHeight;
        nArray[2] = a2.rowWidth;
        Predicate[][][] a3 = (Predicate[][][])Array.newInstance(Predicate.class, nArray);
        int n = a = 0;
        while (n < a2.depth.size()) {
            int a4;
            int n2 = a4 = 0;
            while (n2 < a2.aisleHeight) {
                int a5;
                int n3 = a5 = 0;
                while (n3 < a2.rowWidth) {
                    int n4 = a5;
                    FactoryBlockPattern factoryBlockPattern = a2;
                    Predicate predicate = (Predicate)factoryBlockPattern.symbolMap.get(Character.valueOf(((String[])factoryBlockPattern.depth.get(a))[a4].charAt(a5)));
                    a3[a][a4][n4] = predicate;
                    n3 = ++a5;
                }
                n2 = ++a4;
            }
            n = ++a;
        }
        return a3;
    }

    public FactoryBlockPattern where(char a, Predicate a2) {
        FactoryBlockPattern a3;
        FactoryBlockPattern factoryBlockPattern = a3;
        factoryBlockPattern.symbolMap.put(Character.valueOf(a), a2);
        return factoryBlockPattern;
    }

    public static FactoryBlockPattern start() {
        return new FactoryBlockPattern();
    }

    private void checkMissingPredicates() {
        FactoryBlockPattern a;
        ArrayList a2 = Lists.newArrayList();
        for (Map.Entry a3 : a.symbolMap.entrySet()) {
            if (a3.getValue() != null) continue;
            a2.add(a3.getKey());
        }
        if (!a2.isEmpty()) {
            throw new IllegalStateException(new StringBuilder().insert(0, "Predicates for character(s) ").append(COMMA_JOIN.join((Iterable)a2)).append(" are missing").toString());
        }
    }
}

