/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlBool
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlBool a2;
        String a3 = (String)a2.this$0.constructScalar((ScalarNode)a);
        return SafeConstructor.access$000().get(a3.toLowerCase());
    }

    public SafeConstructor$ConstructYamlBool(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlBool a;
        a.this$0 = safeConstructor;
    }
}

