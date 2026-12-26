/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.ArrayList;
import java.util.List;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentPrimitiveArray
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    private List asByteList(Object a) {
        int a2;
        boolean[] a3 = (boolean[])a;
        ArrayList<Boolean> a4 = new ArrayList<Boolean>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    private List asShortList(Object a) {
        int a2;
        byte[] a3 = (byte[])a;
        ArrayList<Byte> a4 = new ArrayList<Byte>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    private List asIntList(Object a) {
        int a2;
        int[] a3 = (int[])a;
        ArrayList<Integer> a4 = new ArrayList<Integer>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    private List asLongList(Object a) {
        int a2;
        long[] a3 = (long[])a;
        ArrayList<Long> a4 = new ArrayList<Long>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    private List asFloatList(Object a) {
        int a2;
        float[] a3 = (float[])a;
        ArrayList<Float> a4 = new ArrayList<Float>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(Float.valueOf(a3[a2++]));
            n = a2;
        }
        return a4;
    }

    private List asDoubleList(Object a) {
        int a2;
        short[] a3 = (short[])a;
        ArrayList<Short> a4 = new ArrayList<Short>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    public SafeRepresenter$RepresentPrimitiveArray(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentPrimitiveArray a;
        a.this$0 = safeRepresenter;
    }

    private List asCharList(Object a) {
        int a2;
        double[] a3 = (double[])a;
        ArrayList<Double> a4 = new ArrayList<Double>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(a3[a2++]);
            n = a2;
        }
        return a4;
    }

    private List asBooleanList(Object a) {
        int a2;
        char[] a3 = (char[])a;
        ArrayList<Character> a4 = new ArrayList<Character>(a3.length);
        int n = a2 = 0;
        while (n < a3.length) {
            a4.add(Character.valueOf(a3[a2++]));
            n = a2;
        }
        return a4;
    }

    public Node representData(Object a) {
        SafeRepresenter$RepresentPrimitiveArray a2;
        Class<?> a3 = a.getClass().getComponentType();
        if (Byte.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asShortList(a), null);
        }
        if (Short.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asDoubleList(a), null);
        }
        if (Integer.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asIntList(a), null);
        }
        if (Long.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asLongList(a), null);
        }
        if (Float.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asFloatList(a), null);
        }
        if (Double.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asCharList(a), null);
        }
        if (Character.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asBooleanList(a), null);
        }
        if (Boolean.TYPE == a3) {
            return a2.this$0.method1646(Tag.tag12, a2.asByteList(a), null);
        }
        throw new YAMLException(new StringBuilder().insert(0, "Unexpected primitive '").append(a3.getCanonicalName()).append("'").toString());
    }
}

