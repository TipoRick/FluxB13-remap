/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.extensions.compactnotation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CompactData {
    private Map properties;
    private List arguments;
    private String prefix;

    public static String method701(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 1;
        int cfr_ignored_0 = 2 << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 2 << 1;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public List getArguments() {
        CompactData a;
        return a.arguments;
    }

    public Map getProperties() {
        CompactData a;
        return a.properties;
    }

    public String getPrefix() {
        CompactData a;
        return new StringBuilder().insert(0, "CompactData: ").append(a.prefix).append(" ").append(a.properties).toString();
    }

    public CompactData(String string) {
        CompactData a;
        CompactData compactData = a;
        CompactData compactData2 = a;
        compactData.arguments = new ArrayList();
        CompactData compactData3 = a;
        compactData.properties = new HashMap();
        compactData.prefix = string;
    }

    public String toString() {
        CompactData a;
        return a.prefix;
    }
}

