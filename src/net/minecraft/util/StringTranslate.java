/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Maps
 *  org.apache.commons.io.Charsets
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.util;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.IllegalFormatException;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class StringTranslate {
    private static final Splitter equalSignSplitter;
    private long lastUpdateTimeInMilliseconds;
    private static final Pattern numericVariablePattern;
    private final Map languageList = Maps.newHashMap();
    private static StringTranslate instance;

    public static StringTranslate getInstance() {
        return instance;
    }

    public long getLastUpdateTimeInMilliseconds() {
        StringTranslate a;
        return a.lastUpdateTimeInMilliseconds;
    }

    private String translateKey(String a) {
        StringTranslate a2;
        String a3 = (String)a2.languageList.get(a);
        if (a3 == null) {
            return a;
        }
        return a3;
    }

    public synchronized String translateKeyFormat(String a, Object ... a2) {
        StringTranslate a3;
        String a4 = a3.translateKey(a);
        try {
            return String.format(a4, a2);
        }
        catch (IllegalFormatException a5) {
            return new StringBuilder().insert(0, "Format error: ").append(a4).toString();
        }
    }

    public synchronized boolean isKeyTranslated(String a) {
        StringTranslate a2;
        return a2.languageList.containsKey(a);
    }

    public synchronized String tryTranslateKey(String a) {
        StringTranslate a2;
        return a2.translateKey(a);
    }

    public static synchronized void replaceWith(Map a) {
        StringTranslate.instance.languageList.clear();
        StringTranslate.instance.languageList.putAll(a);
        StringTranslate.instance.lastUpdateTimeInMilliseconds = System.currentTimeMillis();
    }

    public StringTranslate() {
        StringTranslate a;
        try {
            InputStream a2 = StringTranslate.class.getResourceAsStream("/assets/minecraft/lang/en_US.lang");
            for (String a3 : IOUtils.readLines((InputStream)a2, (Charset)Charsets.UTF_8)) {
                String[] a4;
                if (a3.isEmpty()) continue;
                if (a3.charAt(0) == '#' || (a4 = (String[])Iterables.toArray((Iterable)equalSignSplitter.split((CharSequence)a3), String.class)) == null) continue;
                if (a4.length != 2) continue;
                String a5 = a4[0];
                String a6 = numericVariablePattern.matcher(a4[1]).replaceAll("%$1s");
                a.languageList.put(a5, a6);
            }
        }
        catch (IOException a2) {
            return;
        }
        a.lastUpdateTimeInMilliseconds = System.currentTimeMillis();
    }

    static {
        numericVariablePattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");
        equalSignSplitter = Splitter.on((char)'=').limit(2);
        instance = new StringTranslate();
    }
}

