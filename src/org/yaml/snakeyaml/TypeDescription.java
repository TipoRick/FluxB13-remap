/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.util.MovementInput;
import org.yaml.snakeyaml.nodes.Tag;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class TypeDescription {
    private Map map;
    private Tag tag;
    private final Class class;
    private Map map2;
    private Map map3;

    /*
     * WARNING - void declaration
     */
    public void method584(String string) {
        void a;
        TypeDescription a2;
        a2.setTag(new Tag((String)a));
    }

    public Class method585(String a) {
        TypeDescription a2;
        return (Class)a2.map3.get(a);
    }

    public Class getClass() {
        TypeDescription a;
        return a.class;
    }

    public String method587() {
        TypeDescription a;
        return new StringBuilder().insert(0, MovementInput.method163("5\u007f\u0011c%c\u0012e\u0013o\u0011r\bi\u000f&\u0007i\u0013&")).append(a.getClass()).append(" (tag='").append(a.getTag()).append(MovementInput.method163("F/")).toString();
    }

    public void method588(String a, Class a2, Class a3) {
        TypeDescription a4;
        a4.map.put(a, a2);
        a4.map2.put(a, a3);
    }

    public Class method589(String a) {
        TypeDescription a2;
        return (Class)a2.map.get(a);
    }

    public TypeDescription(Class a, String a2) {
        a3(a, new Tag(a2));
        TypeDescription a3;
    }

    public TypeDescription(Class a, Tag a2) {
        TypeDescription a3;
        TypeDescription typeDescription = a3;
        TypeDescription typeDescription2 = a3;
        typeDescription2.class = a;
        typeDescription2.tag = a2;
        TypeDescription typeDescription3 = a3;
        typeDescription.map3 = new HashMap();
        TypeDescription typeDescription4 = a3;
        typeDescription3.map = new HashMap();
        TypeDescription typeDescription5 = a3;
        typeDescription.map2 = new HashMap();
    }

    public static String method590(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 4 << 3 ^ 1;
        int n5 = 5 << 4 ^ 1;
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

    public void method591(String a, Class a2) {
        TypeDescription a3;
        a3.map3.put(a, a2);
    }

    public void setTag(Tag a) {
        a.tag = a;
    }

    public Class method593(String a) {
        TypeDescription a2;
        return (Class)a2.map2.get(a);
    }

    public TypeDescription(Class a) {
        a2(a, (Tag)null);
        TypeDescription a2;
    }

    public Tag getTag() {
        TypeDescription a;
        return a.tag;
    }
}

