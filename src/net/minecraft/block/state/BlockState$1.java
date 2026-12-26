/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.block.state;

import com.google.common.base.Function;
import net.minecraft.block.properties.IProperty;

public final class BlockState$1
implements Function {
    public BlockState$1() {
        BlockState$1 a;
    }

    public String apply(IProperty a) {
        if (a == null) {
            return "<NULL>";
        }
        return a.getName();
    }
}

