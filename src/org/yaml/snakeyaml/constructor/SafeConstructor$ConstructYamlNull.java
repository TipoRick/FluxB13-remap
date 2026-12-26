/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlNull
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlNull(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlNull a;
        a.this$0 = safeConstructor;
    }

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlNull a2;
        a2.this$0.constructScalar((ScalarNode)a);
        return null;
    }
}

