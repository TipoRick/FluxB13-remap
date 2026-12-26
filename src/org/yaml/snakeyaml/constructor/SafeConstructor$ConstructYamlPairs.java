/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.ArrayList;
import java.util.Iterator;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.scanner.ScannerException;

public class SafeConstructor$ConstructYamlPairs
extends AbstractConstruct {
    public final SafeConstructor this$0;

    public Object construct(Node a) {
        Iterator a2;
        if (!(a instanceof SequenceNode)) {
            throw new ScannerException("while constructing pairs", a.getEndMark(), new StringBuilder().insert(0, "expected a sequence, but found ").append((Object)a.getNodeId()).toString(), a.getEndMark());
        }
        SequenceNode a3 = (SequenceNode)a;
        ArrayList<Object[]> a4 = new ArrayList<Object[]>(a3.getValue().size());
        Iterator iterator = a2 = a3.getValue().iterator();
        while (iterator.hasNext()) {
            SafeConstructor$ConstructYamlPairs a5;
            Node a6 = (Node)a2.next();
            if (!(a6 instanceof MappingNode)) {
                throw new ScannerException("while constructingpairs", a.getEndMark(), new StringBuilder().insert(0, "expected a mapping of length 1, but found ").append((Object)a6.getNodeId()).toString(), a6.getEndMark());
            }
            MappingNode a7 = (MappingNode)a6;
            if (a7.getValue().size() != 1) {
                throw new ScannerException("while constructing pairs", a.getEndMark(), new StringBuilder().insert(0, "expected a single mapping item, but found ").append(a7.getValue().size()).append(" items").toString(), a7.getEndMark());
            }
            Node a8 = ((NodeTuple)a7.getValue().get(0)).getValueNode();
            Node a9 = ((NodeTuple)a7.getValue().get(0)).getKeyNode();
            SafeConstructor$ConstructYamlPairs safeConstructor$ConstructYamlPairs = a5;
            Object a10 = safeConstructor$ConstructYamlPairs.this$0.constructObject(a8);
            Object a11 = safeConstructor$ConstructYamlPairs.this$0.constructObject(a9);
            Object[] objectArray = new Object[2];
            objectArray[0] = a10;
            objectArray[1] = a11;
            a4.add(objectArray);
            iterator = a2;
        }
        return a4;
    }

    public SafeConstructor$ConstructYamlPairs(SafeConstructor safeConstructor) {
        SafeConstructor$ConstructYamlPairs a;
        a.this$0 = safeConstructor;
    }
}

