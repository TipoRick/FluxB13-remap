/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlStr
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlStr(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlStr a;
        a.this$0 = safeConstructor;
    }

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlStr a2;
        return a2.this$0.constructScalar((ScalarNode)a);
    }
}

