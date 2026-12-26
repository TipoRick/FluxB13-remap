/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import today.flux.utility.SystemInfo;

public class Class609 {
    private static boolean flag;
    private static Field field;

    public static boolean method2191(Chunk a) {
        if (field == null) {
            if (flag) {
                return true;
            }
            field = Class609.method2192(a);
            if (field == null) {
                flag = true;
                return true;
            }
        }
        try {
            return field.getBoolean(a);
        }
        catch (Exception a2) {
            SystemInfo.method2481("Error calling Chunk.hasEntities");
            SystemInfo.method2481(new StringBuilder().insert(0, a2.getClass().getName()).append(" ").append(a2.getMessage()).toString());
            flag = true;
            return true;
        }
    }

    static {
        field = null;
        flag = false;
    }

    public Class609() {
        Class609 a;
    }

    private static Field method2192(Chunk a) {
        Object a2;
        Object a3;
        int a4;
        ArrayList<Field> a5 = new ArrayList<Field>();
        ArrayList<Object> a6 = new ArrayList<Object>();
        Field[] a7 = Chunk.class.getDeclaredFields();
        int n = a4 = 0;
        while (n < a7.length) {
            a3 = a7[a4];
            if (((Field)a3).getType() == Boolean.TYPE) {
                Field field = a3;
                field.setAccessible(true);
                a5.add(field);
                a6.add(((Field)a3).get(a));
            }
            n = ++a4;
        }
        a.setModified(false);
        ArrayList<Object> a22 = new ArrayList<Object>();
        ArrayList<Object> arrayList = a3 = a5.iterator();
        while (arrayList.hasNext()) {
            a2 = a3.next();
            a22.add(((Field)a2).get(a));
            arrayList = a3;
        }
        try {
            int a8;
            a.setModified(true);
            a3 = new ArrayList<Object>();
            a2 = a5.iterator();
            Iterator iterator = a2;
            while (iterator.hasNext()) {
                Object a9 = a2.next();
                a3.add(((Field)a9).get(a));
                iterator = a2;
            }
            a2 = new ArrayList();
            int n2 = a8 = 0;
            while (n2 < a5.size()) {
                Field a10 = (Field)a5.get(a8);
                Boolean a11 = (Boolean)a22.get(a8);
                Boolean a12 = (Boolean)a3.get(a8);
                if (!a11.booleanValue() && a12.booleanValue()) {
                    a2.add(a10);
                    Boolean a13 = (Boolean)a6.get(a8);
                    a10.set(a, a13);
                }
                n2 = ++a8;
            }
            if (a2.size() == 1) {
                Field a14 = (Field)a2.get(0);
                return a14;
            }
        }
        catch (Exception a32) {
            SystemInfo.method2481(new StringBuilder().insert(0, a32.getClass().getName()).append(" ").append(a32.getMessage()).toString());
        }
        SystemInfo.method2481("Error finding Chunk.hasEntities");
        return null;
    }
}

