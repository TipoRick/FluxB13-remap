/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class Class1576 {
    private List list;
    private String text;
    private List list2;
    private HashMap map;
    private List list3;

    public void setMap(HashMap a) {
        a.map = a;
    }

    public boolean method1429(Object a) {
        Class1576 a2;
        if (a == a2) {
            return true;
        }
        if (!(a instanceof Class1576)) {
            return false;
        }
        Class1576 a3 = (Class1576)a;
        if (!a3.method1436(a2)) {
            return false;
        }
        String a4 = a2.getText();
        String a5 = a3.getText();
        if (a4 == null ? a5 != null : !a4.equals(a5)) {
            return false;
        }
        List a6 = a2.getList();
        List a7 = a3.getList();
        if (a6 == null ? a7 != null : !((Object)a6).equals(a7)) {
            return false;
        }
        List a8 = a2.getList3();
        List a9 = a3.getList3();
        if (a8 == null ? a9 != null : !((Object)a8).equals(a9)) {
            return false;
        }
        HashMap a10 = a2.getMap();
        HashMap a11 = a3.getMap();
        if (a10 == null ? a11 != null : !((Object)a10).equals(a11)) {
            return false;
        }
        List a12 = a2.getList2();
        List a13 = a3.getList2();
        if (a12 == null ? a13 != null : !((Object)a12).equals(a13)) {
            return false;
        }
        return true;
    }

    public List getList3() {
        Class1576 a;
        return a.list3;
    }

    public List getList2() {
        Class1576 a;
        return a.list2;
    }

    public HashMap getMap() {
        Class1576 a;
        return a.map;
    }

    public Class1576(String string) {
        Class1576 a;
        Class1576 class1576 = a;
        Class1576 class15762 = a;
        a.list = new ArrayList();
        Class1576 class15763 = a;
        class15762.list3 = new ArrayList();
        Class1576 class15764 = a;
        class1576.map = new HashMap();
        Class1576 class15765 = a;
        class1576.list2 = new ArrayList();
        class1576.text = string;
    }

    public String method1433() {
        Class1576 a;
        return new StringBuilder().insert(0, "Preset(name=").append(a.getText()).append(", activatedModules=").append(a.getList()).append(", banModules=").append(a.getList3()).append(", bindMap=").append(a.getMap()).append(", settings=").append(a.getList2()).append(")").toString();
    }

    public String getText() {
        Class1576 a;
        return a.text;
    }

    public static String method1435(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << 1;
        int cfr_ignored_0 = 4 << 3 ^ 1;
        int n4 = n2;
        int n5 = 5 << 3 ^ 2;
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

    public boolean method1436(Object a) {
        return a instanceof Class1576;
    }

    public void setList3(List a) {
        a.list3 = a;
    }

    public void setList(List a) {
        a.list = a;
    }

    public void setText(String a) {
        a.text = a;
    }

    public List getList() {
        Class1576 a;
        return a.list;
    }

    public void setList2(List a) {
        a.list2 = a;
    }

    public int method1442() {
        Class1576 a;
        int a2 = 59;
        int a3 = 1;
        String a4 = a.getText();
        a3 = a3 * 59 + (a4 == null ? 0 : a4.hashCode());
        List a5 = a.getList();
        a3 = a3 * 59 + (a5 == null ? 0 : ((Object)a5).hashCode());
        List a6 = a.getList3();
        a3 = a3 * 59 + (a6 == null ? 0 : ((Object)a6).hashCode());
        HashMap a7 = a.getMap();
        a3 = a3 * 59 + (a7 == null ? 0 : ((Object)a7).hashCode());
        List a8 = a.getList2();
        a3 = a3 * 59 + (a8 == null ? 0 : ((Object)a8).hashCode());
        return a3;
    }
}

