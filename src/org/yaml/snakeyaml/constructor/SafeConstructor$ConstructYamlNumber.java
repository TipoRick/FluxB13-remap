/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.text.NumberFormat;
import java.text.ParseException;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.Tag;

public class SafeConstructor$ConstructYamlNumber
extends AbstractConstruct {
    public final SafeConstructor this$0;
    private final NumberFormat nf;

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlNumber a2;
        ScalarNode a3 = (ScalarNode)a;
        try {
            return a2.nf.parse(a3.getValue());
        }
        catch (ParseException a4) {
            String a5 = a3.getValue().toLowerCase();
            if (a5.contains("inf") || a5.contains("nan")) {
                return (Number)((Construct)a2.this$0.constructedObjects.get(Tag.tag6)).construct(a);
            }
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Unable to parse as Number: ").append(a3.getValue()).toString());
        }
    }

    public SafeConstructor$ConstructYamlNumber(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlNumber a;
        a.this$0 = safeConstructor;
        a.nf = NumberFormat.getInstance();
    }
}

