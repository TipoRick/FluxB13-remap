/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;

public class StateMap$Builder {
    private String suffix;
    private final List ignored = Lists.newArrayList();
    private IProperty name;

    public StateMap$Builder withName(IProperty a) {
        StateMap$Builder a2;
        a2.name = a;
        return a2;
    }

    public StateMap$Builder ignore(IProperty ... a) {
        StateMap$Builder a2;
        StateMap$Builder stateMap$Builder = a2;
        Collections.addAll(stateMap$Builder.ignored, a);
        return stateMap$Builder;
    }

    public StateMap build() {
        StateMap$Builder a;
        StateMap$Builder stateMap$Builder = a;
        return new StateMap(stateMap$Builder.name, stateMap$Builder.suffix, a.ignored, null);
    }

    public StateMap$Builder withSuffix(String a) {
        StateMap$Builder a2;
        a2.suffix = a;
        return a2;
    }

    public StateMap$Builder() {
        StateMap$Builder a;
    }
}

