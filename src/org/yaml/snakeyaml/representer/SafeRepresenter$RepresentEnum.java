/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import com.darkmagician6.eventapi.EventTarget;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.enchantment.EnchantmentHelper$1;
import today.flux.misc.Class1778;
import today.flux.misc.Class2152;
import today.flux.misc.Class2293;
import today.flux.misc.Class2944;

public final class SafeRepresenter$RepresentEnum {
    private static final Map map = new HashMap();

    private static boolean method231(Method a, Class a2) {
        block3: {
            block2: {
                if (SafeRepresenter$RepresentEnum.method232(a)) break block2;
                if (a.getParameterTypes()[0].equals(a2)) break block3;
            }
            return true;
        }
        return false;
    }

    private static boolean method232(Method a) {
        if (a.getParameterTypes().length != 1 || !a.isAnnotationPresent(EventTarget.class)) {
            return true;
        }
        return false;
    }

    private static void method233(Class a) {
        int n;
        CopyOnWriteArrayList<Class2944> a2 = new CopyOnWriteArrayList<Class2944>();
        byte[] byArray = Class2293.array;
        int n2 = Class2293.array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            byte a3 = byArray[n];
            for (Class2944 a4 : (List)map.get(a)) {
                if (a4.getByteValue() != a3) continue;
                a2.add(a4);
            }
            n3 = ++n;
        }
        map.put(a, a2);
    }

    public static void method234(Object a, Class a2) {
        if (map.containsKey(a2)) {
            for (Class2944 a3 : (List)map.get(a2)) {
                if (!a3.getObject().equals(a)) continue;
                ((List)map.get(a2)).remove(a3);
            }
            SafeRepresenter$RepresentEnum.method237(true);
        }
    }

    public static void method235(Object a) {
        for (List a2 : map.values()) {
            for (Class2944 a3 : a2) {
                if (!a3.getObject().equals(a)) continue;
                a2.remove(a3);
            }
        }
        SafeRepresenter$RepresentEnum.method237(true);
    }

    private static void method236(Class2944 a, EnchantmentHelper$1 a2) {
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = a2;
            a.getMethod().invoke(a.getObject(), objectArray);
            return;
        }
        catch (IllegalAccessException illegalAccessException) {
            return;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return;
        }
        catch (InvocationTargetException invocationTargetException) {
            return;
        }
    }

    public static void method237(boolean a) {
        Iterator a2 = map.entrySet().iterator();
        block0: while (true) {
            Iterator iterator = a2;
            while (iterator.hasNext()) {
                if (a && !((List)a2.next().getValue()).isEmpty()) continue block0;
                Iterator iterator2 = a2;
                iterator = iterator2;
                iterator2.remove();
            }
            break;
        }
    }

    public static final EnchantmentHelper$1 method238(EnchantmentHelper$1 a) {
        block4: {
            List a2 = (List)map.get(a.getClass());
            if (a2 == null) break block4;
            if (a instanceof Class1778) {
                Class1778 a3 = (Class1778)a;
                Iterator iterator = a2.iterator();
                while (iterator.hasNext()) {
                    SafeRepresenter$RepresentEnum.method236((Class2944)iterator.next(), a);
                    if (!a3.isFlag()) continue;
                    break;
                }
            } else {
                Iterator iterator;
                Iterator iterator2 = iterator = a2.iterator();
                while (iterator2.hasNext()) {
                    Class2944 a4 = (Class2944)iterator.next();
                    iterator2 = iterator;
                    SafeRepresenter$RepresentEnum.method236(a4, a);
                }
            }
        }
        return a;
    }

    private static void method239(Method a, Object a2) {
        Class<?> a3 = a.getParameterTypes()[0];
        Method method = a;
        Class2944 a4 = new Class2944(a2, method, method.getAnnotation(EventTarget.class).method456());
        if (!a4.getMethod().isAccessible()) {
            a4.getMethod().setAccessible(true);
        }
        if (map.containsKey(a3)) {
            if (!((List)map.get(a3)).contains(a4)) {
                ((List)map.get(a3)).add(a4);
                SafeRepresenter$RepresentEnum.method233(a3);
                return;
            }
        } else {
            map.put(a3, new Class2152(a4));
        }
    }

    public static void method240(Object a) {
        int n;
        Method[] methodArray = a.getClass().getDeclaredMethods();
        int n2 = methodArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Method a2 = methodArray[n];
            if (!SafeRepresenter$RepresentEnum.method232(a2)) {
                SafeRepresenter$RepresentEnum.method239(a2, a);
            }
            n3 = ++n;
        }
    }

    public static void method241(Object a, Class a2) {
        int n;
        Method[] methodArray = a.getClass().getDeclaredMethods();
        int n2 = methodArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Method a3 = methodArray[n];
            if (!SafeRepresenter$RepresentEnum.method231(a3, a2)) {
                SafeRepresenter$RepresentEnum.method239(a3, a);
            }
            n3 = ++n;
        }
    }

    private SafeRepresenter$RepresentEnum() {
        SafeRepresenter$RepresentEnum a;
    }

    public static void method242(Class a) {
        Iterator a2 = map.entrySet().iterator();
        while (a2.hasNext()) {
            if (!((Class)a2.next().getKey()).equals(a)) continue;
            a2.remove();
            return;
        }
    }
}

