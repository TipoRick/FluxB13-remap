/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.math.BigInteger;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentNumber
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    public SafeRepresenter$RepresentNumber(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentNumber a;
        a.this$0 = safeRepresenter;
    }

    public Node representData(Object a) {
        SafeRepresenter$RepresentNumber safeRepresenter$RepresentNumber;
        SafeRepresenter$RepresentNumber a2;
        String a3;
        Tag a4;
        if (a instanceof Byte || a instanceof Short || a instanceof Integer || a instanceof Long || a instanceof BigInteger) {
            a4 = Tag.tag13;
            a3 = a.toString();
            safeRepresenter$RepresentNumber = a2;
        } else {
            Number a5 = (Number)a;
            a4 = Tag.tag6;
            if (a5.equals(Double.NaN)) {
                a3 = ".NaN";
                safeRepresenter$RepresentNumber = a2;
            } else if (a5.equals(Double.POSITIVE_INFINITY)) {
                a3 = ".inf";
                safeRepresenter$RepresentNumber = a2;
            } else if (a5.equals(Double.NEGATIVE_INFINITY)) {
                a3 = "-.inf";
                safeRepresenter$RepresentNumber = a2;
            } else {
                a3 = a5.toString();
                safeRepresenter$RepresentNumber = a2;
            }
        }
        return safeRepresenter$RepresentNumber.this$0.method1642(a2.this$0.addClassTag(a.getClass(), a4), a3);
    }
}

