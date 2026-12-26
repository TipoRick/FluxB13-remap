/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.Iterator;
import java.util.LinkedHashMap;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.scanner.ScannerException;

public class SafeConstructor$ConstructYamlOmap
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public SafeConstructor$ConstructYamlOmap(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlOmap a;
        a.this$0 = safeConstructor;
    }

    /*
     * WARNING - void declaration
     */
    public Object construct(Node a) {
        Iterator a2;
        LinkedHashMap<Object, void> a3 = new LinkedHashMap<Object, void>();
        if (!(a instanceof SequenceNode)) {
            throw new ScannerException("while constructing an ordered map", a.getEndMark(), new StringBuilder().insert(0, "expected a sequence, but found ").append((Object)a.getNodeId()).toString(), a.getEndMark());
        }
        Iterator iterator = a2 = ((SequenceNode)a).getValue().iterator();
        while (iterator.hasNext()) {
            void a4;
            SafeConstructor$ConstructYamlOmap a5;
            Node a6 = (Node)a2.next();
            if (!(a6 instanceof MappingNode)) {
                throw new ScannerException("while constructing an ordered map", a.getEndMark(), new StringBuilder().insert(0, "expected a mapping of length 1, but found ").append((Object)a6.getNodeId()).toString(), a6.getEndMark());
            }
            MappingNode a7 = (MappingNode)a6;
            if (a7.getValue().size() != 1) {
                throw new ScannerException("while constructing an ordered map", a.getEndMark(), new StringBuilder().insert(0, "expected a single mapping item, but found ").append(a7.getValue().size()).append(" items").toString(), a7.getEndMark());
            }
            Node a8 = ((NodeTuple)a7.getValue().get(0)).getValueNode();
            Node a9 = ((NodeTuple)a7.getValue().get(0)).getKeyNode();
            SafeConstructor$ConstructYamlOmap safeConstructor$ConstructYamlOmap = a5;
            Object a10 = safeConstructor$ConstructYamlOmap.this$0.constructObject(a8);
            Object object = safeConstructor$ConstructYamlOmap.this$0.constructObject(a9);
            iterator = a2;
            a3.put(a10, a4);
        }
        return a3;
    }
}

