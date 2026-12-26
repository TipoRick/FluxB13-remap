/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.commons.lang3.Validate
 */
package today.flux.misc;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.commons.lang3.Validate;

@Deprecated
public final class Class1467
extends Enum {
    public static final /* enum */ Class1467 class1467;
    private final int intValue;
    private final boolean flag;
    public static final /* enum */ Class1467 class14672;
    private static final Pattern pattern;
    private final char charValue;
    public static final /* enum */ Class1467 class14673;
    public static final char charValue2 = '\u00a7';
    public static final /* enum */ Class1467 class14674;
    public static final /* enum */ Class1467 class14675;
    public static final /* enum */ Class1467 class14676;
    public static final /* enum */ Class1467 class14677;
    public static final /* enum */ Class1467 class14678;
    public static final /* enum */ Class1467 class14679;
    private static final Class1467[] array;
    public static final /* enum */ Class1467 class146710;
    public static final /* enum */ Class1467 class146711;
    public static final /* enum */ Class1467 class146712;
    public static final /* enum */ Class1467 class146713;
    public static final /* enum */ Class1467 class146714;
    private static final Map map;
    public static final /* enum */ Class1467 class146715;
    public static final /* enum */ Class1467 class146716;
    public static final /* enum */ Class1467 class146717;
    public static final /* enum */ Class1467 class146718;
    public static final /* enum */ Class1467 class146719;
    public static final /* enum */ Class1467 class146720;
    private static final Map map2;
    private final String text;
    public static final /* enum */ Class1467 class146721;
    public static final /* enum */ Class1467 class146722;

    public String getText() {
        Class1467 a;
        return a.text;
    }

    public boolean method1128() {
        Class1467 a;
        if (!a.flag && a != class14672) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Class1467(boolean bl) {
        void var5_3;
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        Class1467 a3;
        Class1467 class1467 = a3;
        a3.charValue = a2;
        class1467.intValue = a;
        class1467.flag = var5_3;
        Class1467 class14672 = a3;
        char[] cArray = new char[2];
        cArray[0] = 167;
        cArray[1] = a2;
        class1467.text = new String(cArray);
    }

    public static String method1129(String a) {
        int a2;
        String a3 = "";
        int a4 = a.length();
        int n = a2 = a4 - 1;
        while (true) {
            if (n <= -1) break;
            if (a.charAt(a2) == '\u00a7') {
                if (a2 < a4 - 1) {
                    char a5 = a.charAt(a2 + 1);
                    Class1467 a6 = Class1467.method1130(a5);
                    if (a6 != null) {
                        a3 = new StringBuilder().insert(0, a6.getText()).append(a3).toString();
                        if (a6.method1128()) break;
                        if (a6.equals((Object)class14672)) {
                            return a3;
                        }
                    }
                }
            }
            n = --a2;
        }
        return a3;
    }

    static {
        int n;
        class146715 = new Class1467("BLACK", 0, '0', 0);
        class146716 = new Class1467("DARK_BLUE", 1, '1', 1);
        class146712 = new Class1467("DARK_GREEN", 2, '2', 2);
        class1467 = new Class1467("DARK_AQUA", 3, '3', 3);
        class146720 = new Class1467("DARK_RED", 4, '4', 4);
        class14674 = new Class1467("DARK_PURPLE", 5, '5', 5);
        class146719 = new Class1467("GOLD", 6, '6', 6);
        class14676 = new Class1467("GRAY", 7, '7', 7);
        class14673 = new Class1467("DARK_GRAY", 8, '8', 8);
        class146713 = new Class1467("BLUE", 9, '9', 9);
        class146717 = new Class1467("GREEN", 10, 'a', 10);
        class14679 = new Class1467("AQUA", 11, 'b', 11);
        class146721 = new Class1467("RED", 12, 'c', 12);
        class14677 = new Class1467("LIGHT_PURPLE", 13, 'd', 13);
        class146710 = new Class1467("YELLOW", 14, 'e', 14);
        class14678 = new Class1467("WHITE", 15, 'f', 15);
        class146722 = new Class1467("MAGIC", 16, 'k', 16, true);
        class146718 = new Class1467("BOLD", 17, 'l', 17, true);
        class146714 = new Class1467("STRIKETHROUGH", 18, 'm', 18, true);
        class14675 = new Class1467("UNDERLINE", 19, 'n', 19, true);
        class146711 = new Class1467("ITALIC", 20, 'o', 20, true);
        class14672 = new Class1467("RESET", 21, 'r', 21);
        Class1467[] class1467Array = new Class1467[22];
        class1467Array[0] = class146715;
        class1467Array[1] = class146716;
        class1467Array[2] = class146712;
        class1467Array[3] = class1467;
        class1467Array[4] = class146720;
        class1467Array[5] = class14674;
        class1467Array[6] = class146719;
        class1467Array[7] = class14676;
        class1467Array[8] = class14673;
        class1467Array[9] = class146713;
        class1467Array[10] = class146717;
        class1467Array[11] = class14679;
        class1467Array[12] = class146721;
        class1467Array[13] = class14677;
        class1467Array[14] = class146710;
        class1467Array[15] = class14678;
        class1467Array[16] = class146722;
        class1467Array[17] = class146718;
        class1467Array[18] = class146714;
        class1467Array[19] = class14675;
        class1467Array[20] = class146711;
        class1467Array[21] = class14672;
        array = class1467Array;
        pattern = Pattern.compile(new StringBuilder().insert(0, "(?i)").append(String.valueOf('\u00a7')).append("[0-9A-FK-OR]").toString());
        map2 = Maps.newHashMap();
        map = Maps.newHashMap();
        Class1467[] class1467Array2 = Class1467.method1137();
        int n2 = class1467Array2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Class1467 a = class1467Array2[n];
            map2.put(a.intValue, a);
            map.put(Character.valueOf(a.charValue), a);
            n3 = ++n;
        }
    }

    public static Class1467 method1130(char a) {
        return (Class1467)((Object)map.get(Character.valueOf(a)));
    }

    public boolean isFlag() {
        Class1467 a;
        return a.flag;
    }

    public static Class1467 method1132(String a) {
        return Enum.valueOf(Class1467.class, a);
    }

    public static Class1467 method1133(String a) {
        Validate.notNull((Object)a, (String)"Code cannot be null", (Object[])new Object[0]);
        Validate.isTrue((a.length() > 0 ? 1 : 0) != 0, (String)"Code must have at least one char", (Object[])new Object[0]);
        return (Class1467)((Object)map.get(Character.valueOf(a.charAt(0))));
    }

    public static String method1134(char a, String a2) {
        int a3;
        char[] a4 = a2.toCharArray();
        int n = a3 = 0;
        while (true) {
            if (n >= a4.length - 1) break;
            if (a4[a3] == a) {
                if ("0123456789AaBbCcDdEeFfKkLlMmNnOoRr".indexOf(a4[a3 + 1]) > -1) {
                    int n2 = a3;
                    a4[n2] = 167;
                    a4[n2 + 1] = Character.toLowerCase(a4[a3 + 1]);
                }
            }
            n = ++a3;
        }
        return new String(a4);
    }

    public static String method1135(String a) {
        if (a == null) {
            return null;
        }
        return pattern.matcher(a).replaceAll("");
    }

    /*
     * WARNING - void declaration
     */
    private Class1467() {
        a3((String)var1_-1, (int)var2_-1, (char)a2, (int)a, false);
        void a;
        void a2;
        void var2_-1;
        void var1_-1;
        Class1467 a3;
    }

    public char getCharValue() {
        Class1467 a;
        return a.charValue;
    }

    public static Class1467[] method1137() {
        return (Class1467[])array.clone();
    }
}

