/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.AbstractIterator
 */
package today.flux.misc;

import com.google.common.collect.AbstractIterator;
import net.minecraft.util.BlockPos$1;
import today.flux.misc.Class2573;

public class Class3097
extends AbstractIterator {
    private Class2573 class2573;
    public final BlockPos$1 blockPos$1;

    public Object method3298() {
        Class3097 a;
        return a.method3299();
    }

    /*
     * WARNING - void declaration
     */
    public Class3097(BlockPos$1 blockPos$1) {
        Class3097 a;
        void a2;
        a.blockPos$1 = a2;
        a.class2573 = null;
    }

    public Class2573 method3299() {
        Class3097 class3097;
        Class3097 a;
        if (a.class2573 == null) {
            a.class2573 = new Class2573(a.blockPos$1.field_179306_b.getY(), a.blockPos$1.field_179306_b.getX(), a.blockPos$1.field_179306_b.getZ(), 3);
            return a.class2573;
        }
        Class3097 class30972 = a;
        if (class30972.class2573.equals(class30972.blockPos$1.field_179307_a)) {
            return (Class2573)a.endOfData();
        }
        Class3097 class30973 = a;
        int a2 = class30973.class2573.getIntValue();
        int a3 = class30973.class2573.getIntValue3();
        int a4 = class30973.class2573.getIntValue2();
        if (a2 < a.blockPos$1.field_179307_a.getY()) {
            class3097 = a;
            ++a2;
        } else if (a3 < a.blockPos$1.field_179307_a.getX()) {
            Class3097 class30974 = a;
            class3097 = class30974;
            ++a3;
            a2 = class30974.blockPos$1.field_179306_b.getY();
        } else {
            if (a4 < a.blockPos$1.field_179307_a.getZ()) {
                Class3097 class30975 = a;
                a2 = class30975.blockPos$1.field_179306_b.getY();
                ++a4;
                a3 = class30975.blockPos$1.field_179306_b.getX();
            }
            class3097 = a;
        }
        class3097.class2573.method2947(a2, a3, a4);
        return a.class2573;
    }
}

