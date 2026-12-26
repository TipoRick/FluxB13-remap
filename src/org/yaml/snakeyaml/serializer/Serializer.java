/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.serializer;

import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.texture.IIconCreator;
import net.minecraft.client.renderer.vertex.VertexFormat$1;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.DumperOptions$Version;
import org.yaml.snakeyaml.emitter.EmitterException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.DocumentEndEvent;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.ImplicitTuple;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.events.SequenceStartEvent;
import org.yaml.snakeyaml.events.StreamEndEvent;
import org.yaml.snakeyaml.events.StreamStartEvent;
import org.yaml.snakeyaml.nodes.CollectionNode;
import org.yaml.snakeyaml.nodes.MappingNode;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.NodeTuple;
import org.yaml.snakeyaml.nodes.ScalarNode;
import org.yaml.snakeyaml.nodes.SequenceNode;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.resolver.Resolver;
import today.flux.misc.Class1538;
import today.flux.misc.Class521;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class Serializer {
    private final Resolver resolver;
    private Class521 class521;
    private Boolean boolean;
    private Map map;
    private boolean flag;
    private boolean flag2;
    private final IIconCreator iIconCreator;
    private Tag tag;
    private DumperOptions$Version dumperOptions$Version;
    private Set set;
    private Map map2;

    /*
     * WARNING - void declaration
     */
    private void method1030(Node a) {
        Serializer a2;
        if (a.getNodeId() == NodeId.sequence) {
            a = ((Class1538)a).getNode();
        }
        if (a2.map2.containsKey(a)) {
            String a3 = (String)a2.map2.get(a);
            if (null == a3) {
                Serializer serializer = a2;
                a3 = serializer.class521.method2164(a);
                serializer.map2.put(a, a3);
                return;
            }
        } else {
            a2.map2.put(a, null);
            switch (VertexFormat$1.field_177382_a[a.getNodeId().ordinal()]) {
                case 1: {
                    Iterator a4;
                    while (false) {
                    }
                    SequenceNode a5 = (SequenceNode)a;
                    Iterator iterator = a4 = a5.getValue().iterator();
                    while (iterator.hasNext()) {
                        void a6;
                        Node node = (Node)a4.next();
                        iterator = a4;
                        a2.method1030((Node)a6);
                    }
                    break;
                }
                case 2: {
                    Iterator a7;
                    MappingNode a8 = (MappingNode)a;
                    List a9 = a8.getValue();
                    Iterator iterator = a7 = a9.iterator();
                    while (iterator.hasNext()) {
                        void a10;
                        NodeTuple nodeTuple = (NodeTuple)a7.next();
                        Node a11 = nodeTuple.getValueNode();
                        Node node = nodeTuple.getKeyNode();
                        iterator = a7;
                        Serializer serializer = a2;
                        serializer.method1030(a11);
                        serializer.method1030((Node)a10);
                    }
                    break;
                }
            }
        }
    }

    public Serializer(IIconCreator a, Resolver a2, DumperOptions a3, Tag a4) {
        Serializer a5;
        DumperOptions dumperOptions = a3;
        Serializer serializer = a5;
        a5.iIconCreator = a;
        serializer.resolver = a2;
        serializer.flag = a3.isFlag3();
        a5.flag2 = dumperOptions.isFlag2();
        if (dumperOptions.getDumperOptions$Version() != null) {
            a5.dumperOptions$Version = a3.getDumperOptions$Version();
        }
        Serializer serializer2 = a5;
        Serializer serializer3 = a5;
        DumperOptions dumperOptions2 = a3;
        serializer3.map = dumperOptions2.getMap();
        Serializer serializer4 = a5;
        serializer3.set = new HashSet();
        Serializer serializer5 = a5;
        serializer4.map2 = new HashMap();
        serializer2.class521 = dumperOptions2.getClass521();
        serializer2.boolean = null;
        a5.tag = a4;
    }

    public static String method1031(String string) {
        String a;
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = 5 << 4 ^ 1;
        int n4 = n2;
        int n5 = 1;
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

    public void method1032(Node a) throws IOException {
        Serializer a2;
        if (a2.boolean == null) {
            throw new EmitterException("serializer is not opened");
        }
        if (a2.boolean.booleanValue()) {
            throw new EmitterException("serializer is closed");
        }
        Serializer serializer = a2;
        Serializer serializer2 = a2;
        serializer.iIconCreator.method397(new DocumentStartEvent(null, null, serializer2.flag, serializer2.dumperOptions$Version, a2.map));
        serializer.method1030(a);
        if (a2.tag != null) {
            a.setTag(a2.tag);
        }
        Serializer serializer3 = a2;
        serializer3.method1034(a, null);
        serializer3.iIconCreator.method397(new DocumentEndEvent(null, null, a2.flag2));
        serializer3.set.clear();
        serializer3.map2.clear();
    }

    public void method1033() throws IOException {
        Serializer a;
        if (a.boolean == null) {
            a.iIconCreator.method397(new StreamEndEvent(null, null));
            a.boolean = Boolean.FALSE;
            return;
        }
        if (Boolean.TRUE.equals(a.boolean)) {
            throw new EmitterException("serializer is closed");
        }
        throw new EmitterException("serializer is already opened");
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private void method1034(Node a, Node a2) throws IOException {
        Iterator a3;
        Serializer a4;
        if (a.getNodeId() == NodeId.sequence) {
            a = ((Class1538)a).getNode();
        }
        String a5 = (String)a4.map2.get(a);
        if (a4.set.contains(a)) {
            a4.iIconCreator.method397(new AliasEvent(a5, null, null));
            return;
        }
        a4.set.add(a);
        switch (VertexFormat$1.field_177382_a[a.getNodeId().ordinal()]) {
            case 3: {
                ScalarNode a6 = (ScalarNode)a;
                Serializer serializer = a4;
                Tag a7 = serializer.resolver.resolve(NodeId.anchor, a6.getValue(), true);
                Tag a8 = serializer.resolver.resolve(NodeId.anchor, a6.getValue(), false);
                ImplicitTuple a9 = new ImplicitTuple(a.getTag().method1196(a7), a.getTag().method1196(a8));
                ScalarEvent a10 = new ScalarEvent(a5, a.getTag().getText2(), a9, a6.getValue(), null, null, a6.getStyle());
                serializer.iIconCreator.method397(a10);
                return;
            }
            case 1: {
                Iterator a11;
                SequenceNode a12 = (SequenceNode)a;
                Serializer serializer = a4;
                boolean a13 = a.getTag().method1196(serializer.resolver.resolve(NodeId.mapping, null, true));
                serializer.iIconCreator.method397(new SequenceStartEvent(a5, a.getTag().getText2(), a13, null, null, a12.getFlowStyle()));
                Iterator iterator = a11 = a12.getValue().iterator();
                while (true) {
                    void a14;
                    if (!iterator.hasNext()) {
                        a4.iIconCreator.method397(new MappingEndEvent(null, null));
                        return;
                    }
                    Node node = (Node)a11.next();
                    iterator = a11;
                    a4.method1034((Node)a14, a);
                }
            }
        }
        Serializer serializer = a4;
        Tag a15 = serializer.resolver.resolve(NodeId.scalar, null, true);
        boolean a16 = a.getTag().method1196(a15);
        serializer.iIconCreator.method397(new MappingStartEvent(a5, a.getTag().getText2(), a16, null, null, ((CollectionNode)a).getFlowStyle()));
        MappingNode a17 = (MappingNode)a;
        Iterator iterator = a3 = a17.getValue().iterator();
        while (true) {
            if (!iterator.hasNext()) {
                a4.iIconCreator.method397(new SequenceEndEvent(null, null));
                return;
            }
            NodeTuple nodeTuple = (NodeTuple)a3.next();
            Node a18 = nodeTuple.getValueNode();
            Node node = nodeTuple.getKeyNode();
            iterator = a3;
            Serializer serializer2 = a4;
            serializer2.method1034(a18, a17);
            serializer2.method1034(node, a17);
        }
    }

    public void method1035() throws IOException {
        Serializer a;
        if (a.boolean == null) {
            throw new EmitterException("serializer is not opened");
        }
        if (!Boolean.TRUE.equals(a.boolean)) {
            a.iIconCreator.method397(new StreamStartEvent(null, null));
            a.boolean = Boolean.TRUE;
        }
    }
}

