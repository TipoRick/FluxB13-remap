/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.block.state;

import com.google.common.base.Function;
import java.util.Map;
import net.minecraft.block.properties.IProperty;

public final class BlockStateBase$1
implements Function {
    public Object apply(Object a) {
        BlockStateBase$1 a2;
        return a2.apply((Map.Entry)a);
    }

    public BlockStateBase$1() {
        BlockStateBase$1 a;
    }

    public String apply(Map.Entry a) {
        if (a == null) {
            return "<NULL>";
        }
        IProperty a2 = (IProperty)a.getKey();
        return new StringBuilder().insert(0, a2.getName()).append("=").append(a2.getName((Comparable)a.getValue())).toString();
    }
}

