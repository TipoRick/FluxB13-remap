/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingEmptyValue;
import today.flux.misc.Class1658;
import today.flux.misc.Class2215;
import today.flux.misc.Class373;
import today.flux.module.implement.Combat.Criticals;
import today.flux.module.value.Value;

public class Class430 {
    private ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue;
    private List list = new ArrayList();

    private void method2124() {
        Class430 a;
        Class1658.list.forEach(a::method2126);
    }

    /*
     * WARNING - void declaration
     */
    public Class430() {
        void a;
        ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue;
        Class430 a2;
        a2.parserImpl$ParseFlowMappingEmptyValue = new ParserImpl$ParseFlowMappingEmptyValue("None");
        a2.list.add(a2.parserImpl$ParseFlowMappingEmptyValue);
        ParserImpl$ParseFlowMappingEmptyValue parserImpl$ParseFlowMappingEmptyValue2 = parserImpl$ParseFlowMappingEmptyValue = new ParserImpl$ParseFlowMappingEmptyValue("Hypixel");
        parserImpl$ParseFlowMappingEmptyValue2.method2052(Criticals.class);
        parserImpl$ParseFlowMappingEmptyValue2.method2048(new Class373("KillAura-APS", 0.0f, 15.0f));
        void v1 = a;
        a.method2048(new Class2215("BetterSword-Auto Set", false));
        a2.list.add(a);
    }

    public static String method2125(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ 3;
        int cfr_ignored_0 = 4 << 4 ^ (3 << 2 ^ 1);
        int n4 = n2;
        int n5 = 5 << 3 ^ 3;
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

    public void method2126(Value a) {
        Class430 a2;
        a2.parserImpl$ParseFlowMappingEmptyValue.method2049(a);
    }

    private void setParserImpl$ParseFlowMappingEmptyValue(ParserImpl$ParseFlowMappingEmptyValue a) {
        a.parserImpl$ParseFlowMappingEmptyValue = a;
    }

    public boolean method2128(Class a) {
        Class430 a2;
        return a2.parserImpl$ParseFlowMappingEmptyValue.method2050(a);
    }

    private static boolean method2129(String a, ParserImpl$ParseFlowMappingEmptyValue a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    public void method2130(String a) {
        Class430 a2;
        a2.list.stream().filter(arg_0 -> Class430.method2129(a, arg_0)).findFirst().ifPresent(a2::setParserImpl$ParseFlowMappingEmptyValue);
        a2.method2124();
    }

    public ParserImpl$ParseFlowMappingEmptyValue getParserImpl$ParseFlowMappingEmptyValue() {
        Class430 a;
        return a.parserImpl$ParseFlowMappingEmptyValue;
    }
}

