/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.nodes;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.util.UriEncoder;

public final class Tag
implements Comparable {
    public static final Tag tag;
    public static final Tag tag2;
    public static final Tag tag3;
    public static final Tag tag4;
    public static final Tag tag5;
    public static final String text;
    public static final Tag tag6;
    public static final Tag tag7;
    public static final Tag tag8;
    public static final Tag tag9;
    public static final Tag tag10;
    public static final Tag tag11;
    public static final Tag tag12;
    public static final Map map;
    private boolean flag = false;
    public static final Tag tag13;
    public static final Tag tag14;
    private final String text2;

    public int method1185() {
        Tag a;
        return a.text2.hashCode();
    }

    /*
     * WARNING - void declaration
     */
    public Tag(Class clazz) {
        void a;
        Tag a2;
        if (clazz == null) {
            throw new NullPointerException("Class for tag must be provided.");
        }
        a2.text2 = new StringBuilder().insert(0, "tag:yaml.org,2002:").append(UriEncoder.method1598(a.getName())).toString();
    }

    /*
     * WARNING - void declaration
     */
    public Tag(String string) {
        void a;
        Tag a2;
        if (string == null) {
            throw new NullPointerException("Tag must be provided.");
        }
        if (a.length() == 0) {
            throw new IllegalArgumentException("Tag must not be empty.");
        }
        if (a.trim().length() != a.length()) {
            throw new IllegalArgumentException("Tag must not contain leading or trailing spaces.");
        }
        void v0 = a;
        a2.text2 = UriEncoder.method1598((String)v0);
        a2.flag = !v0.startsWith("tag:yaml.org,2002:");
    }

    /*
     * WARNING - void declaration
     */
    public Tag(URI uRI) {
        void a;
        Tag a2;
        if (uRI == null) {
            throw new NullPointerException("URI for tag must be provided.");
        }
        a2.text2 = a.toASCIIString();
    }

    public boolean isFlag() {
        Tag a;
        return a.flag;
    }

    public int method1188(Tag a) {
        Tag a2;
        return a2.text2.compareTo(a.getText2());
    }

    public boolean method1189(String a) {
        Tag a2;
        return a2.text2.startsWith(a);
    }

    public boolean method1190(Class a) {
        Tag a2;
        return a2.text2.equals(new StringBuilder().insert(0, "tag:yaml.org,2002:").append(a.getName()).toString());
    }

    static {
        text = "tag:yaml.org,2002:";
        tag8 = new Tag("tag:yaml.org,2002:yaml");
        tag = new Tag("tag:yaml.org,2002:merge");
        tag14 = new Tag("tag:yaml.org,2002:set");
        tag2 = new Tag("tag:yaml.org,2002:pairs");
        tag5 = new Tag("tag:yaml.org,2002:omap");
        tag4 = new Tag("tag:yaml.org,2002:binary");
        tag13 = new Tag("tag:yaml.org,2002:int");
        tag6 = new Tag("tag:yaml.org,2002:float");
        tag11 = new Tag("tag:yaml.org,2002:timestamp");
        tag7 = new Tag("tag:yaml.org,2002:bool");
        tag10 = new Tag("tag:yaml.org,2002:null");
        tag9 = new Tag("tag:yaml.org,2002:str");
        tag12 = new Tag("tag:yaml.org,2002:seq");
        tag3 = new Tag("tag:yaml.org,2002:map");
        map = new HashMap();
        HashSet<Class<BigDecimal>> a = new HashSet<Class<BigDecimal>>();
        a.add(Double.class);
        a.add(Float.class);
        a.add(BigDecimal.class);
        map.put(tag6, a);
        HashSet<Class<BigInteger>> a2 = new HashSet<Class<BigInteger>>();
        a2.add(Integer.class);
        a2.add(Long.class);
        a2.add(BigInteger.class);
        map.put(tag13, a2);
        HashSet<Class<Timestamp>> a3 = new HashSet<Class<Timestamp>>();
        a3.add(Date.class);
        a3.add(java.sql.Date.class);
        a3.add(Timestamp.class);
        map.put(tag11, a3);
    }

    public int method1191() {
        Tag a;
        return a.text2.length();
    }

    public String getText2() {
        Tag a;
        return a.text2;
    }

    public String getText22() {
        Tag a;
        return a.text2;
    }

    public boolean method1194(Class a) {
        Tag a2;
        Set a3 = (Set)map.get(a2);
        if (a3 != null) {
            return a3.contains(a);
        }
        return false;
    }

    public String method1195() {
        Tag a;
        if (!a.text2.startsWith("tag:yaml.org,2002:")) {
            throw new YAMLException(new StringBuilder().insert(0, "Invalid tag: ").append(a.text2).toString());
        }
        return UriEncoder.method1599(a.text2.substring("tag:yaml.org,2002:".length()));
    }

    public boolean method1196(Object a) {
        if (a instanceof Tag) {
            Tag a2;
            return a2.text2.equals(((Tag)a).getText2());
        }
        return false;
    }
}

