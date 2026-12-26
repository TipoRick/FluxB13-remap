/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlInt
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlInt(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlInt a;
        a.this$0 = safeConstructor;
    }

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlInt safeConstructor$ConstructYamlInt;
        SafeConstructor$ConstructYamlInt a2;
        String a3 = a2.this$0.constructScalar((ScalarNode)a).toString().replaceAll("_", "");
        int a4 = 1;
        char a5 = a3.charAt(0);
        if (a5 == '-') {
            a4 = -1;
            a3 = a3.substring(1);
        } else if (a5 == '+') {
            a3 = a3.substring(1);
        }
        int a6 = 10;
        if ("0".equals(a3)) {
            return 0;
        }
        String string = a3;
        if (a3.startsWith("0b")) {
            a3 = string.substring(2);
            a6 = 2;
            safeConstructor$ConstructYamlInt = a2;
        } else {
            String string2 = a3;
            if (string.startsWith("0x")) {
                a3 = string2.substring(2);
                a6 = 16;
                safeConstructor$ConstructYamlInt = a2;
            } else {
                String string3 = a3;
                if (string2.startsWith("0")) {
                    a3 = string3.substring(1);
                    a6 = 8;
                    safeConstructor$ConstructYamlInt = a2;
                } else {
                    if (string3.indexOf(58) != -1) {
                        String[] a7 = a3.split(":");
                        int a8 = 1;
                        int a9 = 0;
                        int a10 = 0;
                        int a11 = a7.length;
                        int n = a10;
                        while (n < a11) {
                            a9 = (int)((long)a9 + Long.parseLong(a7[a11 - a10 - 1]) * (long)a8);
                            a8 *= 60;
                            n = ++a10;
                        }
                        return SafeConstructor.access$100(a2.this$0, a4, String.valueOf(a9), 10);
                    }
                    return SafeConstructor.access$100(a2.this$0, a4, a3, 10);
                }
            }
        }
        return SafeConstructor.access$100(safeConstructor$ConstructYamlInt.this$0, a4, a3, a6);
    }
}

