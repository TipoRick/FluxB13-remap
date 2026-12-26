/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.utility.Wrapper;

public class Class1452 {
    private ArrayList list;

    public static boolean method1086(EntityPlayer a) {
        if (RenderUtil.method605(a) == RenderUtil.method605(Wrapper.mc.thePlayer)) {
            return true;
        }
        return false;
    }

    public boolean method1087(String a) {
        Class1452 a2;
        Iterator iterator = a2.getList().iterator();
        while (iterator.hasNext()) {
            if (!((String)iterator.next()).contains(a.toLowerCase())) continue;
            return true;
        }
        return false;
    }

    public void method1088(String a) {
        Class1452 a2;
        if (a2.getList().contains(a.toLowerCase())) {
            a2.getList().remove(a.toLowerCase());
        }
    }

    public Class1452() {
        Class1452 a;
        Class1452 class1452 = a;
        class1452.list = new ArrayList();
    }

    public ArrayList getList() {
        Class1452 a;
        return a.list;
    }

    public void method1090(String a) {
        Class1452 a2;
        if (!a2.getList().contains(a.toLowerCase())) {
            a2.getList().add(a.toLowerCase());
        }
    }

    public static String method1091(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 3 ^ 2;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 4;
        int n5 = 2;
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

