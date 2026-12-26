/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.composer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.yaml.snakeyaml.composer.ComposerException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.NodeEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.events.SequenceStartEvent;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.parser.Parser;
import org.yaml.snakeyaml.resolver.Resolver;

public class Composer {
    private final Map anchors;
    private final Resolver resolver;
    public final Parser parser;
    private final Set recursiveNodes;

    public boolean checkNode() {
        Composer a;
        if (a.parser.checkEvent(Event$ID.DocumentStart)) {
            a.parser.getEvent();
        }
        if (!a.parser.checkEvent(Event$ID.DocumentEnd)) {
            return true;
        }
        return false;
    }

    private Node composeNode(Node a) {
        Composer composer;
        Composer a2;
        Composer composer2 = a2;
        composer2.recursiveNodes.add(a);
        if (composer2.parser.checkEvent(Event$ID.Alias)) {
            AliasEvent a3 = (AliasEvent)a2.parser.getEvent();
            String a4 = a3.getArguments();
            if (!a2.anchors.containsKey(a4)) {
                throw new ComposerException(null, null, "found undefined alias " + a4, a3.getEndMark());
            }
            Node a5 = (Node)a2.anchors.get(a4);
            if (a2.recursiveNodes.remove(a5)) {
                a5.setTwoStepsConstruction(true);
            }
            return a5;
        }
        NodeEvent a6 = (NodeEvent)a2.parser.peekEvent();
        String a7 = null;
        a7 = a6.getArguments();
        Node a8 = null;
        if (a2.parser.checkEvent(Event$ID.SequenceStart)) {
            Composer composer3 = a2;
            composer = composer3;
            a8 = composer3.composeScalarNode(a7);
        } else {
            Composer composer4 = a2;
            if (a2.parser.checkEvent(Event$ID.MappingEnd)) {
                a8 = composer4.composeMappingNode(a7);
                composer = a2;
            } else {
                a8 = composer4.composeSequenceNode(a7);
                composer = a2;
            }
        }
        composer.recursiveNodes.remove(a);
        return a8;
    }

    public Node composeScalarNode(String a) {
        Tag a2;
        Composer a3;
        ScalarEvent a4 = (ScalarEvent)a3.parser.getEvent();
        String a5 = a4.getValue();
        boolean a6 = false;
        if (a5 == null || a5.equals("!")) {
            a2 = a3.resolver.resolve(NodeId.anchor, a4.getArguments(), a4.getImplicit().bothFalse());
            a6 = true;
        } else {
            a2 = new Tag(a5);
        }
        ScalarNode a7 = new ScalarNode(a2, a6, a4.getArguments(), a4.getEndMark(), a4.getStartMark(), a4.getStyle());
        if (a != null) {
            a3.anchors.put(a, a7);
        }
        return a7;
    }

    public static String method1662(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 1 << 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    private Node getNode() {
        Composer a;
        a.parser.getEvent();
        Composer composer = a;
        Node a2 = composer.composeNode(null);
        composer.parser.getEvent();
        Composer composer2 = a;
        composer2.anchors.clear();
        composer2.recursiveNodes.clear();
        return a2;
    }

    public Node composeSequenceNode(String a) {
        Tag a2;
        Composer a3;
        MappingStartEvent a4 = (MappingStartEvent)a3.parser.getEvent();
        String a5 = a4.getTag();
        boolean a6 = false;
        if (a5 == null || a5.equals("!")) {
            a2 = a3.resolver.resolve(NodeId.scalar, null, a4.getImplicit());
            a6 = true;
        } else {
            a2 = new Tag(a5);
        }
        ArrayList a7 = new ArrayList();
        MappingNode a8 = new MappingNode(a2, a6, a7, a4.getEndMark(), null, a4.getFlowStyle());
        if (a != null) {
            a3.anchors.put(a, a8);
        }
        Composer composer = a3;
        while (!composer.parser.checkEvent(Event$ID.SequenceEnd)) {
            Composer composer2 = a3;
            composer = composer2;
            composer2.composeMappingChildren(a7, a8);
        }
        Event a9 = a3.parser.getEvent();
        MappingNode mappingNode = a8;
        mappingNode.setEndMark(a9.getStartMark());
        return mappingNode;
    }

    public Node composeKeyNode(MappingNode a) {
        Composer a2;
        return a2.composeNode(a);
    }

    public Node getSingleNode() {
        Composer a;
        Composer composer = a;
        composer.parser.getEvent();
        Node a2 = null;
        if (!composer.parser.checkEvent(Event$ID.DocumentEnd)) {
            a2 = a.getNode();
        }
        if (!a.parser.checkEvent(Event$ID.DocumentEnd)) {
            Event a3 = a.parser.getEvent();
            throw new ComposerException("expected a single document in the stream", a2.getEndMark(), "but found another document", a3.getEndMark());
        }
        a.parser.getEvent();
        return a2;
    }

    public Node composeValueNode(MappingNode a) {
        Composer a2;
        return a2.composeNode(a);
    }

    public Node composeDocument() {
        Composer a;
        if (!a.parser.checkEvent(Event$ID.DocumentEnd)) {
            return a.getNode();
        }
        return null;
    }

    public Composer(Parser parser, Resolver resolver) {
        Composer a;
        Composer composer = this;
        composer.parser = parser;
        composer.resolver = resolver;
        Composer composer2 = a;
        composer.anchors = new HashMap();
        Composer composer3 = a;
        composer2.recursiveNodes = new HashSet();
    }

    /*
     * WARNING - void declaration
     */
    public void composeMappingChildren(List a, MappingNode a2) {
        void a3;
        Composer a4;
        Node a5 = a4.composeKeyNode(a2);
        if (a5.getTag().method1196(Tag.tag)) {
            a2.setMerged(true);
        }
        Node node = a4.composeValueNode(a2);
        a.add(new NodeTuple(a5, (Node)a3));
    }

    public Node composeMappingNode(String a) {
        Tag a2;
        Composer a3;
        SequenceStartEvent a4 = (SequenceStartEvent)a3.parser.getEvent();
        String a5 = a4.getTag();
        boolean a6 = false;
        if (a5 == null || a5.equals("!")) {
            a2 = a3.resolver.resolve(NodeId.mapping, null, a4.getImplicit());
            a6 = true;
        } else {
            a2 = new Tag(a5);
        }
        ArrayList<Node> a7 = new ArrayList<Node>();
        SequenceNode a8 = new SequenceNode(a2, a6, a7, a4.getEndMark(), null, a4.getFlowStyle());
        if (a != null) {
            a3.anchors.put(a, a8);
        }
        Composer composer = a3;
        while (!composer.parser.checkEvent(Event$ID.MappingStart)) {
            Composer composer2 = a3;
            composer = composer2;
            a7.add(composer2.composeNode(a8));
        }
        Event a9 = a3.parser.getEvent();
        SequenceNode sequenceNode = a8;
        sequenceNode.setEndMark(a9.getStartMark());
        return sequenceNode;
    }
}

