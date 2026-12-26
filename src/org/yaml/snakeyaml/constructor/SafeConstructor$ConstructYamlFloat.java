/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlFloat
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlFloat(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlFloat a;
        a.this$0 = safeConstructor;
    }

    public Object construct(Node a) {
        String string;
        SafeConstructor$ConstructYamlFloat a2;
        String a3 = a2.this$0.constructScalar((ScalarNode)a).toString().replaceAll("_", "");
        int a4 = 1;
        char a5 = a3.charAt(0);
        if (a5 == '-') {
            a4 = -1;
            string = a3 = a3.substring(1);
        } else {
            if (a5 == '+') {
                a3 = a3.substring(1);
            }
            string = a3;
        }
        String a6 = string.toLowerCase();
        if (".inf".equals(a6)) {
            return new Double(a4 == -1 ? Double.NEGATIVE_INFINITY : Double.POSITIVE_INFINITY);
        }
        if (".nan".equals(a6)) {
            return new Double(Double.NaN);
        }
        if (a3.indexOf(58) != -1) {
            String[] a7 = a3.split(":");
            int a8 = 1;
            double a9 = 0.0;
            int a10 = 0;
            int a11 = a7.length;
            int n = a10;
            while (n < a11) {
                a9 += Double.parseDouble(a7[a11 - a10 - 1]) * (double)a8;
                a8 *= 60;
                n = ++a10;
            }
            return new Double((double)a4 * a9);
        }
        Double a12 = Double.valueOf(a3);
        return new Double(a12 * (double)a4);
    }
}

