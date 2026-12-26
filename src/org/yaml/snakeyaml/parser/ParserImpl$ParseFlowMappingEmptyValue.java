/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import java.util.ArrayList;
import java.util.List;
import today.flux.misc.Class529;
import today.flux.module.value.Value;

public class ParserImpl$ParseFlowMappingEmptyValue {
    private List list;
    private List list2;
    private String text;

    public String getText() {
        ParserImpl$ParseFlowMappingEmptyValue a;
        return a.text;
    }

    public void method2048(Class529 a) {
        ParserImpl$ParseFlowMappingEmptyValue a2;
        a2.list2.add(a);
    }

    public void method2049(Value a) {
        ParserImpl$ParseFlowMappingEmptyValue a2;
        a2.list2.forEach(arg_0 -> ParserImpl$ParseFlowMappingEmptyValue.method2051(a, arg_0));
    }

    public ParserImpl$ParseFlowMappingEmptyValue(String string) {
        ParserImpl$ParseFlowMappingEmptyValue a;
        ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue = a;
        ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue2 = a;
        parserImpl$ParseFlowMappingEmptyValue.list = new ArrayList();
        ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue3 = a;
        parserImpl$ParseFlowMappingEmptyValue.list2 = new ArrayList();
        parserImpl$ParseFlowMappingEmptyValue.text = string;
    }

    public boolean method2050(Class a) {
        ParserImpl$ParseFlowMappingEmptyValue a2;
        return a2.list.contains(a);
    }

    private static void method2051(Value a, Class529 a2) {
        a2.method2167(a);
    }

    public void method2052(Class a) {
        ParserImpl$ParseFlowMappingEmptyValue a2;
        a2.list.add(a);
    }

    public static String method2053(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 4 ^ (3 << 2 ^ 3);
        int n5 = 5 << 3 ^ 2;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

