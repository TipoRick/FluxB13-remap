/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.lang.reflect.Array;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ThreadSafeBoundList {
    private int field_152762_d;
    private final Object[] field_152759_a;
    private int field_152763_e;
    private final ReadWriteLock field_152761_c;
    private final Class field_152760_b;

    public Object func_152757_a(Object a) {
        ThreadSafeBoundList a2;
        ThreadSafeBoundList threadSafeBoundList = a2;
        threadSafeBoundList.field_152761_c.writeLock().lock();
        ThreadSafeBoundList threadSafeBoundList2 = a2;
        threadSafeBoundList.field_152759_a[threadSafeBoundList2.field_152762_d] = a;
        threadSafeBoundList.field_152762_d = (threadSafeBoundList2.field_152762_d + 1) % a2.func_152758_b();
        if (threadSafeBoundList.field_152763_e < a2.func_152758_b()) {
            ++a2.field_152763_e;
        }
        a2.field_152761_c.writeLock().unlock();
        return a;
    }

    /*
     * WARNING - void declaration
     */
    public ThreadSafeBoundList(Class clazz, int n) {
        void a;
        void a2;
        ThreadSafeBoundList a3;
        ThreadSafeBoundList threadSafeBoundList = a3;
        ThreadSafeBoundList threadSafeBoundList2 = a3;
        threadSafeBoundList2.field_152761_c = new ReentrantReadWriteLock();
        threadSafeBoundList.field_152760_b = a2;
        threadSafeBoundList.field_152759_a = (Object[])Array.newInstance(clazz, (int)a);
    }

    public int func_152758_b() {
        ThreadSafeBoundList a;
        ThreadSafeBoundList threadSafeBoundList = a;
        threadSafeBoundList.field_152761_c.readLock().lock();
        int n = threadSafeBoundList.field_152759_a.length;
        a.field_152761_c.readLock().unlock();
        return n;
    }

    public Object[] func_152756_c() {
        int a;
        ThreadSafeBoundList a2;
        ThreadSafeBoundList threadSafeBoundList = a2;
        Object[] a3 = (Object[])Array.newInstance(threadSafeBoundList.field_152760_b, threadSafeBoundList.field_152763_e);
        a2.field_152761_c.readLock().lock();
        int n = a = 0;
        while (n < a2.field_152763_e) {
            ThreadSafeBoundList threadSafeBoundList2 = a2;
            int a4 = (threadSafeBoundList2.field_152762_d - threadSafeBoundList2.field_152763_e + a) % a2.func_152758_b();
            if (a4 < 0) {
                a4 += a2.func_152758_b();
            }
            a3[a++] = a2.field_152759_a[a4];
            n = a;
        }
        a2.field_152761_c.readLock().unlock();
        return a3;
    }

    public static String method2349(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3;
        int cfr_ignored_0 = 4 << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 4 << 1;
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
}

