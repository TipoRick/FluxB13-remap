/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import org.yaml.snakeyaml.constructor.Construct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.scanner.ScannerException;

public class Constructor$ConstructYamlObject
implements Construct {
    public final Constructor this$0;

    public void construct2ndStep(Node a, Object a2) {
        try {
            Constructor$ConstructYamlObject a3;
            a3.getConstructor(a).construct2ndStep(a, a2);
            return;
        }
        catch (Exception a4) {
            throw new ScannerException(null, null, "Can't construct a second step for a java object for " + a.getTag() + "; exception=" + a4.getMessage(), a.getEndMark(), a4);
        }
    }

    public Object construct(Node a) {
        Object a2 = null;
        try {
            Constructor$ConstructYamlObject a3;
            a2 = a3.getConstructor(a).construct(a);
            return a2;
        }
        catch (ScannerException a4) {
            throw a4;
        }
        catch (Exception a5) {
            throw new ScannerException(null, null, "Can't construct a java object for " + a.getTag() + "; exception=" + a5.getMessage(), a.getEndMark(), a5);
        }
    }

    public Constructor$ConstructYamlObject(Constructor constructor) {
        Constructor$ConstructYamlObject a;
        a.this$0 = constructor;
    }

    private Construct getConstructor(Node a) {
        Constructor$ConstructYamlObject a2;
        Constructor$ConstructYamlObject constructor$ConstructYamlObject = a2;
        Class a3 = constructor$ConstructYamlObject.this$0.getClassForNode(a);
        a.setType(a3);
        return (Construct)constructor$ConstructYamlObject.this$0.yamlMultiConstructors.get((Object)a.getNodeId());
    }
}

