/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.Map;
import java.util.TimeZone;
import org.yaml.snakeyaml.DumperOptions$FlowStyle;
import org.yaml.snakeyaml.DumperOptions$LineBreak;
import org.yaml.snakeyaml.DumperOptions$ScalarStyle;
import org.yaml.snakeyaml.DumperOptions$Version;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.serializer.NumberAnchorGenerator;
import today.flux.misc.Class521;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class DumperOptions {
    private DumperOptions$ScalarStyle dumperOptions$ScalarStyle;
    private Boolean boolean;
    private boolean flag;
    private DumperOptions$LineBreak dumperOptions$LineBreak;
    private boolean flag2;
    private int intValue;
    private Map map;
    private boolean flag3;
    private DumperOptions$Version dumperOptions$Version;
    private DumperOptions$FlowStyle dumperOptions$FlowStyle;
    private boolean flag4;
    private TimeZone timeZone;
    private Class521 class521;
    private int intValue2;
    private boolean flag5;
    private boolean flag6;
    private int intValue3;

    public void method1714(boolean a) {
        a.boolean = a;
    }

    public int getIntValue2() {
        DumperOptions a;
        return a.intValue2;
    }

    public void setFlag(boolean a) {
        a.flag = a;
    }

    public static String method1717(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 2 << 3;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5;
        int n5 = (3 ^ 5) << 4 ^ 4 << 1;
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

    public void setFlag3(boolean a) {
        a.flag3 = a;
    }

    public TimeZone getTimeZone() {
        DumperOptions a;
        return a.timeZone;
    }

    public DumperOptions() {
        DumperOptions a;
        DumperOptions dumperOptions = a;
        DumperOptions dumperOptions2 = a;
        DumperOptions dumperOptions3 = a;
        DumperOptions dumperOptions4 = a;
        DumperOptions dumperOptions5 = a;
        DumperOptions dumperOptions6 = a;
        DumperOptions dumperOptions7 = a;
        dumperOptions7.dumperOptions$ScalarStyle = DumperOptions$ScalarStyle.FOLDED;
        dumperOptions7.dumperOptions$FlowStyle = DumperOptions$FlowStyle.AUTO;
        dumperOptions7.flag6 = false;
        dumperOptions6.flag4 = true;
        dumperOptions6.flag = false;
        dumperOptions5.intValue2 = 2;
        dumperOptions5.intValue3 = 0;
        dumperOptions4.intValue = 80;
        dumperOptions4.flag5 = true;
        dumperOptions4.dumperOptions$LineBreak = DumperOptions$LineBreak.WIN;
        dumperOptions3.flag3 = false;
        dumperOptions3.flag2 = false;
        dumperOptions2.timeZone = null;
        dumperOptions2.dumperOptions$Version = null;
        dumperOptions.map = null;
        dumperOptions.boolean = false;
        DumperOptions dumperOptions8 = a;
        dumperOptions.class521 = new NumberAnchorGenerator(0);
    }

    public Map getMap() {
        DumperOptions a;
        return a.map;
    }

    public void method1721(int a) {
        if (a < 0) {
            throw new YAMLException("Indicator indent must be non-negative.");
        }
        if (a > 9) {
            throw new YAMLException("Indicator indent must be at most Emitter.MAX_INDENT-1: 9");
        }
        a.intValue3 = a;
    }

    public void method1722(int a) {
        if (a < 1) {
            throw new YAMLException("Indent must be at least 1");
        }
        if (a > 10) {
            throw new YAMLException("Indent must be at most 10");
        }
        a.intValue2 = a;
    }

    public boolean isFlag2() {
        DumperOptions a;
        return a.flag2;
    }

    public boolean isFlag5() {
        DumperOptions a;
        return a.flag5;
    }

    public void setFlag4(boolean a) {
        a.flag4 = a;
    }

    public DumperOptions$Version getDumperOptions$Version() {
        DumperOptions a;
        return a.dumperOptions$Version;
    }

    public DumperOptions$FlowStyle getDumperOptions$FlowStyle() {
        DumperOptions a;
        return a.dumperOptions$FlowStyle;
    }

    public void setFlag6(boolean a) {
        a.flag6 = a;
    }

    public boolean isFlag6() {
        DumperOptions a;
        return a.flag6;
    }

    public void setMap(Map a) {
        a.map = a;
    }

    public void method1731(DumperOptions$FlowStyle a) {
        if (a == null) {
            throw new NullPointerException("Use FlowStyle enum.");
        }
        a.dumperOptions$FlowStyle = a;
    }

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public void setTimeZone(TimeZone a) {
        a.timeZone = a;
    }

    public Class521 getClass521() {
        DumperOptions a;
        return a.class521;
    }

    public void setDumperOptions$Version(DumperOptions$Version a) {
        a.dumperOptions$Version = a;
    }

    public DumperOptions$ScalarStyle getDumperOptions$ScalarStyle() {
        DumperOptions a;
        return a.dumperOptions$ScalarStyle;
    }

    public int getIntValue3() {
        DumperOptions a;
        return a.intValue3;
    }

    public void setFlag5(boolean a) {
        a.flag5 = a;
    }

    public int getIntValue() {
        DumperOptions a;
        return a.intValue;
    }

    public boolean isFlag4() {
        DumperOptions a;
        return a.flag4;
    }

    public void method1741(DumperOptions$ScalarStyle a) {
        if (a == null) {
            throw new NullPointerException("Use ScalarStyle enum.");
        }
        a.dumperOptions$ScalarStyle = a;
    }

    public DumperOptions$LineBreak getDumperOptions$LineBreak() {
        DumperOptions a;
        return a.dumperOptions$LineBreak;
    }

    public void setClass521(Class521 a) {
        a.class521 = a;
    }

    public boolean isFlag() {
        DumperOptions a;
        return a.flag;
    }

    public void method1745(DumperOptions$LineBreak a) {
        if (a == null) {
            throw new NullPointerException("Specify line break.");
        }
        a.dumperOptions$LineBreak = a;
    }

    public boolean isFlag3() {
        DumperOptions a;
        return a.flag3;
    }

    public void setIntValue(int a) {
        a.intValue = a;
    }

    public boolean method1748() {
        DumperOptions a;
        return a.boolean;
    }
}

