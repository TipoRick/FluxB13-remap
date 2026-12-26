/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlBinary
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public Object construct(Node a) {
        SafeConstructor$ConstructYamlBinary a2;
        return Base64Coder.decode(a2.this$0.constructScalar((ScalarNode)a).toString().toCharArray());
    }

    public SafeConstructor$ConstructYamlBinary(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlBinary a;
        a.this$0 = safeConstructor;
    }
}

