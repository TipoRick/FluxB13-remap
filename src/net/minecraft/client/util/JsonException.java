/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.util;

import com.google.common.collect.Lists;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.util.JsonException$Entry;

public class JsonException
extends IOException {
    private final String field_151382_b;
    private final List field_151383_a;

    public static JsonException func_151379_a(Exception a) {
        if (a instanceof JsonException) {
            return (JsonException)a;
        }
        Exception exception = a;
        String a2 = exception.getMessage();
        if (exception instanceof FileNotFoundException) {
            a2 = "File not found";
        }
        return new JsonException(a2, a);
    }

    public JsonException(String a) {
        JsonException a2;
        JsonException$Entry.access$202((JsonException$Entry)a2.field_151383_a.get(0), a);
        a2.field_151383_a.add(0, new JsonException$Entry(null));
    }

    public void func_151380_a(String a) {
        JsonException a2;
        JsonException jsonException = a2;
        jsonException();
        jsonException.field_151383_a = Lists.newArrayList();
        jsonException.field_151383_a.add(new JsonException$Entry(null));
        a2.field_151382_b = a;
    }

    public void func_151381_b(String a) {
        JsonException a2;
        JsonException$Entry.access$100((JsonException$Entry)a2.field_151383_a.get(0), a);
    }

    public JsonException(String a, Throwable a2) {
        JsonException a3;
        JsonException jsonException = a3;
        super(a2);
        jsonException.field_151383_a = Lists.newArrayList();
        jsonException.field_151383_a.add(new JsonException$Entry(null));
        a3.field_151382_b = a;
    }

    @Override
    public String getMessage() {
        JsonException a;
        JsonException jsonException = a;
        return new StringBuilder().insert(0, "Invalid ").append(((JsonException$Entry)jsonException.field_151383_a.get(jsonException.field_151383_a.size() - 1)).func_151372_b()).append(": ").append(a.field_151382_b).toString();
    }

    public static String method368(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 3 ^ 4;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n5 = 4 << 4 ^ (2 ^ 5);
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
}

