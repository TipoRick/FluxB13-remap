/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.serializer;

import java.text.NumberFormat;
import org.yaml.snakeyaml.nodes.Node;
import today.flux.misc.Class521;

public class NumberAnchorGenerator
implements Class521 {
    private int lastAnchorId;

    public String nextAnchor(Node a) {
        NumberFormat a2;
        NumberAnchorGenerator a3;
        ++a3.lastAnchorId;
        NumberFormat numberFormat = a2 = NumberFormat.getNumberInstance();
        NumberFormat numberFormat2 = a2;
        numberFormat2.setMinimumIntegerDigits(3);
        numberFormat2.setMaximumFractionDigits(0);
        numberFormat.setGroupingUsed(false);
        String a4 = numberFormat.format(a3.lastAnchorId);
        return new StringBuilder().insert(0, "id").append(a4).toString();
    }

    public NumberAnchorGenerator(int n) {
        NumberAnchorGenerator a;
        NumberAnchorGenerator numberAnchorGenerator = a;
        numberAnchorGenerator.lastAnchorId = 0;
        numberAnchorGenerator.lastAnchorId = n;
    }
}

