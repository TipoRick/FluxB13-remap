/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.resolver;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.nodes.NodeId;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.resolver.ResolverTuple;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class Resolver {
    public static final Pattern BOOL;
    public static final Pattern FLOAT;
    public Map yamlImplicitResolvers = new HashMap();
    public static final Pattern INT;
    public static final Pattern MERGE;
    public static final Pattern NULL;
    public static final Pattern EMPTY;
    public static final Pattern TIMESTAMP;
    public static final Pattern VALUE;
    public static final Pattern YAML;

    public Tag resolve(NodeId a, String a2, boolean a3) {
        if (a == NodeId.anchor && a3) {
            Pattern a4;
            Tag a5;
            Resolver a6;
            List a7 = null;
            if ((a2.length() == 0 ? (a7 = (List)a6.yamlImplicitResolvers.get(Character.valueOf('\u0000'))) : (a7 = (List)a6.yamlImplicitResolvers.get(Character.valueOf(a2.charAt(0))))) != null) {
                for (ResolverTuple a8 : a7) {
                    a5 = a8.getTag();
                    a4 = a8.getRegexp();
                    if (!a4.matcher(a2).matches()) continue;
                    return a5;
                }
            }
            if (a6.yamlImplicitResolvers.containsKey(null)) {
                for (ResolverTuple a8 : (List)a6.yamlImplicitResolvers.get(null)) {
                    a5 = a8.getTag();
                    a4 = a8.getRegexp();
                    if (!a4.matcher(a2).matches()) continue;
                    return a5;
                }
            }
        }
        switch (a) {
            case anchor: {
                while (false) {
                }
                return Tag.tag9;
            }
            case mapping: {
                return Tag.tag12;
            }
        }
        return Tag.tag3;
    }

    public Resolver() {
        Resolver a;
        a.<clinit>2();
    }

    public void addImplicitResolver(Tag a, Pattern a2, String a3) {
        Resolver a4;
        if (a3 == null) {
            ArrayList<ResolverTuple> a5 = (ArrayList<ResolverTuple>)a4.yamlImplicitResolvers.get(null);
            if (a5 == null) {
                a5 = new ArrayList<ResolverTuple>();
                a4.yamlImplicitResolvers.put(null, a5);
            }
            a5.add(new ResolverTuple(a, a2));
            return;
        }
        char[] a6 = a3.toCharArray();
        int a7 = 0;
        int a8 = a6.length;
        int n = a7;
        while (n < a8) {
            ArrayList<ResolverTuple> a9;
            Character a10 = Character.valueOf(a6[a7]);
            if (a10.charValue() == '\u0000') {
                a10 = null;
            }
            if ((a9 = (ArrayList<ResolverTuple>)a4.yamlImplicitResolvers.get(a10)) == null) {
                a9 = new ArrayList<ResolverTuple>();
                a4.yamlImplicitResolvers.put(a10, a9);
            }
            a9.add(new ResolverTuple(a, a2));
            n = ++a7;
        }
    }

    static {
        TIMESTAMP = Pattern.compile("^(?:yes|Yes|YES|no|No|NO|true|True|TRUE|false|False|FALSE|on|On|ON|off|Off|OFF)$");
        MERGE = Pattern.compile("^([-+]?(\\.[0-9]+|[0-9_]+(\\.[0-9_]*)?)([eE][-+]?[0-9]+)?|[-+]?[0-9][0-9_]*(?::[0-5]?[0-9])+\\.[0-9_]*|[-+]?\\.(?:inf|Inf|INF)|\\.(?:nan|NaN|NAN))$");
        BOOL = Pattern.compile("^(?:[-+]?0b[0-1_]+|[-+]?0[0-7_]+|[-+]?(?:0|[1-9][0-9_]*)|[-+]?0x[0-9a-fA-F_]+|[-+]?[1-9][0-9_]*(?::[0-5]?[0-9])+)$");
        YAML = Pattern.compile("^(?:<<)$");
        VALUE = Pattern.compile("^(?:~|null|Null|NULL| )$");
        INT = Pattern.compile("^$");
        EMPTY = Pattern.compile("^(?:[0-9][0-9][0-9][0-9]-[0-9][0-9]-[0-9][0-9]|[0-9][0-9][0-9][0-9]-[0-9][0-9]?-[0-9][0-9]?(?:[Tt]|[ \t]+)[0-9][0-9]?:[0-9][0-9]:[0-9][0-9](?:\\.[0-9]*)?(?:[ \t]*(?:Z|[-+][0-9][0-9]?(?::[0-9][0-9])?))?)$");
        FLOAT = Pattern.compile("^(?:=)$");
        NULL = Pattern.compile("^(?:!|&|\\*)$");
    }

    public void <clinit>2() {
        Resolver a;
        Resolver resolver = a;
        resolver.addImplicitResolver(Tag.tag7, TIMESTAMP, "yYnNtTfFoO");
        resolver.addImplicitResolver(Tag.tag13, BOOL, "-+0123456789");
        resolver.addImplicitResolver(Tag.tag6, MERGE, "-+0123456789.");
        resolver.addImplicitResolver(Tag.tag, YAML, "<");
        resolver.addImplicitResolver(Tag.tag10, VALUE, "~nN\u0000");
        resolver.addImplicitResolver(Tag.tag10, INT, null);
        resolver.addImplicitResolver(Tag.tag11, EMPTY, "0123456789");
        resolver.addImplicitResolver(Tag.tag8, NULL, "!&*");
    }
}

