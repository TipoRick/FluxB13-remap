/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.DumperOptions$FlowStyle;
import org.yaml.snakeyaml.Yaml$1;
import org.yaml.snakeyaml.Yaml$3;
import org.yaml.snakeyaml.Yaml$SilentEmitter;
import org.yaml.snakeyaml.composer.Composer;
import org.yaml.snakeyaml.constructor.BaseConstructor;
import org.yaml.snakeyaml.constructor.BaseConstructor$RecursiveTuple;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.introspector.BeanAccess;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.reader.UnicodeReader;
import org.yaml.snakeyaml.representer.Representer;
import org.yaml.snakeyaml.resolver.Resolver;
import org.yaml.snakeyaml.serializer.Serializer;
import today.flux.misc.Class1289;
import today.flux.misc.Class1353;
import today.flux.misc.Class1438;

public class Yaml {
    public Representer representer;
    public BaseConstructor constructor;
    private String name;
    public final Resolver resolver;
    public DumperOptions dumperOptions;

    /*
     * WARNING - void declaration
     */
    public Object load(Reader reader) {
        void a;
        Yaml a2;
        return a2.loadFromReader(new StreamReader((Reader)a), Object.class);
    }

    public Node represent(Object a) {
        Yaml a2;
        return a2.representer.method1647(a);
    }

    public void addImplicitResolver(Tag a, Pattern a2, String a3) {
        Yaml a4;
        a4.resolver.addImplicitResolver(a, a2, a3);
    }

    public String dumpAs(Object a, Tag a2, DumperOptions$FlowStyle a3) {
        Yaml a4;
        DumperOptions$FlowStyle a5 = a4.representer.getDumperOptions$FlowStyle();
        if (a3 != null) {
            a4.representer.setDumperOptions$FlowStyle(a3);
        }
        ArrayList<Object> a6 = new ArrayList<Object>(1);
        a6.add(a);
        StringWriter a7 = new StringWriter();
        Yaml yaml = a4;
        yaml.dumpAll(a6.iterator(), a7, a2);
        yaml.representer.setDumperOptions$FlowStyle(a5);
        return a7.toString();
    }

    public Yaml(BaseConstructor a) {
        a2(a, new Representer());
        Yaml a2;
    }

    public Yaml(BaseConstructor a, Representer a2) {
        a3(a, a2, new DumperOptions());
        Yaml a3;
    }

    public Iterable loadAll(Reader a) {
        Yaml a2;
        Composer a3 = new Composer(new ParserImpl(new StreamReader(a)), a2.resolver);
        a2.constructor.setComposer(a3);
        Yaml$1 a4 = new Yaml$1(a2);
        return new Class1438(a4);
    }

    public static String method1448(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 3;
        int n5 = 5 << 3 ^ 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public Iterable loadAll(InputStream inputStream) {
        void a;
        Yaml a2;
        return a2.loadAll(new UnicodeReader((InputStream)a));
    }

    /*
     * WARNING - void declaration
     */
    public Yaml(DumperOptions dumperOptions) {
        a2(new Constructor(), new Representer(), (DumperOptions)a);
        void a;
        Yaml a2;
    }

    public Iterable composeAll(Reader a) {
        Yaml a2;
        Composer a3 = new Composer(new ParserImpl(new StreamReader(a)), a2.resolver);
        a2.constructor.setComposer(a3);
        BaseConstructor$RecursiveTuple a4 = new BaseConstructor$RecursiveTuple(a2, a3);
        return new Class1289(a4);
    }

    public void dumpAll(Iterator a, Writer a2) {
        Yaml a3;
        a3.dumpAll(a, a2, null);
    }

    /*
     * WARNING - void declaration
     */
    public Object loadAs(InputStream inputStream, Class clazz) {
        void a;
        void a2;
        Yaml a3;
        return a3.loadFromReader(new StreamReader(new UnicodeReader((InputStream)a2)), (Class)a);
    }

    public Node compose(Reader a) {
        Yaml a2;
        Composer a3;
        Composer composer = a3 = new Composer(new ParserImpl(new StreamReader(a)), a2.resolver);
        a2.constructor.setComposer(composer);
        return composer.getSingleNode();
    }

    public String dump(Object a) {
        Yaml a2;
        ArrayList<Object> a3;
        ArrayList<Object> arrayList = a3 = new ArrayList<Object>(1);
        arrayList.add(a);
        return a2.dumpAll(arrayList.iterator());
    }

    public String dumpAsMap(Object a) {
        Yaml a2;
        return a2.dumpAs(a, Tag.tag3, DumperOptions$FlowStyle.BLOCK);
    }

    /*
     * WARNING - void declaration
     */
    public Object load(String string) {
        void a;
        Yaml a2;
        return a2.loadFromReader(new StreamReader((String)a), Object.class);
    }

    public String toString() {
        Yaml a;
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    public Iterable loadAll(String string) {
        void a;
        Yaml a2;
        return a2.loadAll(new StringReader((String)a));
    }

    /*
     * WARNING - void declaration
     */
    public Yaml(Representer representer) {
        a2(new Constructor(), (Representer)a);
        void a;
        Yaml a2;
    }

    /*
     * WARNING - void declaration
     */
    public Yaml(Representer representer, DumperOptions dumperOptions) {
        a3(new Constructor(), (Representer)a2, (DumperOptions)a, new Resolver());
        void a;
        void a2;
        Yaml a3;
    }

    public void setBeanAccess(BeanAccess a) {
        Yaml a2;
        Yaml yaml = a2;
        yaml.constructor.getPropertyUtils().setBeanAccess(a);
        yaml.representer.method1650().setBeanAccess(a);
    }

    /*
     * WARNING - void declaration
     */
    private void dumpAll(Iterator a, Writer a2, Tag a3) {
        Yaml a4;
        Yaml yaml = a4;
        Serializer a5 = new Serializer(new Emitter(a2, a4.dumperOptions), yaml.resolver, yaml.dumperOptions, a3);
        try {
            a5.method1033();
            Iterator iterator = a;
            while (iterator.hasNext()) {
                void a6;
                Node node = a4.representer.method1647(a.next());
                iterator = a;
                a5.method1032((Node)a6);
            }
        }
        catch (IOException a7) {
            throw new YAMLException(a7);
        }
        a5.method1035();
    }

    public void dump(Object a, Writer a2) {
        Yaml a3;
        ArrayList<Object> a4 = new ArrayList<Object>(1);
        a4.add(a);
        a3.dumpAll(a4.iterator(), a2, null);
    }

    public Yaml(BaseConstructor a, Representer a2, DumperOptions a3) {
        a4(a, a2, a3, new Resolver());
        Yaml a4;
    }

    public String dumpAll(Iterator a) {
        Yaml a2;
        StringWriter a3;
        StringWriter stringWriter = a3 = new StringWriter();
        a2.dumpAll(a, stringWriter, null);
        return stringWriter.toString();
    }

    public void setName(String a) {
        a.name = a;
    }

    /*
     * WARNING - void declaration
     */
    public Object loadAs(String string, Class clazz) {
        void a;
        void a2;
        Yaml a3;
        return a3.loadFromReader(new StreamReader((String)a2), (Class)a);
    }

    /*
     * WARNING - void declaration
     */
    public Object load(InputStream inputStream) {
        void a;
        Yaml a2;
        return a2.loadFromReader(new StreamReader(new UnicodeReader((InputStream)a)), Object.class);
    }

    private Object loadFromReader(StreamReader a, Class a2) {
        Yaml a3;
        Composer a4 = new Composer(new ParserImpl(a), a3.resolver);
        Yaml yaml = a3;
        yaml.constructor.setComposer(a4);
        return yaml.constructor.getSingleData(a2);
    }

    public Iterable parse(Reader a) {
        Yaml a2;
        ParserImpl a3 = new ParserImpl(new StreamReader(a));
        Yaml$3 a4 = new Yaml$3(a2, a3);
        return new Class1353(a4);
    }

    public Yaml() {
        a(new Constructor(), new Representer(), new DumperOptions(), new Resolver());
        Yaml a;
    }

    /*
     * WARNING - void declaration
     */
    public Object loadAs(Reader reader, Class clazz) {
        void a;
        void a2;
        Yaml a3;
        return a3.loadFromReader(new StreamReader((Reader)a2), (Class)a);
    }

    public String getName() {
        Yaml a;
        return a.name;
    }

    public List serialize(Node a) {
        Yaml a2;
        Yaml$SilentEmitter a3 = new Yaml$SilentEmitter(null);
        Yaml yaml = a2;
        Serializer a4 = new Serializer(a3, yaml.resolver, yaml.dumperOptions, null);
        try {
            Serializer serializer = a4;
            serializer.method1033();
            serializer.method1032(a);
            a4.method1035();
        }
        catch (IOException a5) {
            throw new YAMLException(a5);
        }
        return a3.getEvents();
    }

    /*
     * WARNING - void declaration
     */
    public Yaml(BaseConstructor baseConstructor, Representer representer, DumperOptions dumperOptions, Resolver resolver) {
        void a;
        void a2;
        void a3;
        void a4;
        Yaml yaml;
        Yaml a5;
        if (!baseConstructor.checkData()) {
            yaml = a5;
            a4.setPropertyUtils(a3.method1650());
        } else {
            if (!a3.isFlag()) {
                a3.method1645(a4.getPropertyUtils());
            }
            yaml = a5;
        }
        yaml.constructor = a4;
        void v1 = a3;
        void v2 = a2;
        a3.setDumperOptions$FlowStyle(v2.getDumperOptions$FlowStyle());
        v1.method1640(v2.getDumperOptions$ScalarStyle());
        v1.method1650().setAllowReadOnlyProperties(a2.isFlag());
        v1.setTimeZone(a2.getTimeZone());
        Yaml yaml2 = a5;
        a5.representer = a3;
        yaml2.dumperOptions = a2;
        a5.resolver = a;
        Yaml yaml3 = a5;
        yaml2.name = "Yaml:" + System.identityHashCode(a5);
    }
}

