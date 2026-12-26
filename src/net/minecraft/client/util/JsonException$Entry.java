/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.yaml.snakeyaml.parser.ParserImpl$1;

public class JsonException$Entry {
    private final List field_151375_b = Lists.newArrayList();
    private String field_151376_a = null;

    private void func_151373_a(String a) {
        JsonException$Entry a2;
        a2.field_151375_b.add(0, a);
    }

    public JsonException$Entry(ParserImpl.1 a) {
        a2();
        JsonException$Entry a2;
    }

    public String func_151372_b() {
        JsonException$Entry a;
        if (a.field_151376_a != null) {
            if (!a.field_151375_b.isEmpty()) {
                return new StringBuilder().insert(0, a.field_151376_a).append(" ").append(a.toString()).toString();
            }
            return a.field_151376_a;
        }
        if (!a.field_151375_b.isEmpty()) {
            return new StringBuilder().insert(0, "(Unknown file) ").append(a.toString()).toString();
        }
        return "(Unknown file)";
    }

    public static void access$100(JsonException$Entry a, String a2) {
        a.func_151373_a(a2);
    }

    public static String access$202(JsonException$Entry a, String a2) {
        a.field_151376_a = a2;
        return a.field_151376_a;
    }

    public String toString() {
        JsonException$Entry a;
        return StringUtils.join((Iterable)a.field_151375_b, (String)"->");
    }

    private JsonException$Entry() {
        JsonException$Entry a;
    }
}

