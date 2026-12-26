/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.statemap.DefaultStateMapper;
import net.minecraft.client.renderer.block.statemap.IStateMapper;

public class BlockStateMapper {
    private Set setBuiltInBlocks;
    private Map blockStateMap = Maps.newIdentityHashMap();

    public void registerBuiltInBlocks(Block ... a) {
        BlockStateMapper a2;
        Collections.addAll(a2.setBuiltInBlocks, a);
    }

    public BlockStateMapper() {
        BlockStateMapper a;
        a.setBuiltInBlocks = Sets.newIdentityHashSet();
    }

    public static String method1780(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1;
        int cfr_ignored_0 = 5 << 3 ^ 5;
        int n5 = 5 << 4 ^ 5;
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

    public Map putAllStateModelLocations() {
        IdentityHashMap a = Maps.newIdentityHashMap();
        for (Block a2 : Block.blockRegistry) {
            BlockStateMapper a3;
            if (a3.setBuiltInBlocks.contains(a2)) continue;
            a.putAll(((IStateMapper)Objects.firstNonNull(a3.blockStateMap.get(a2), (Object)new DefaultStateMapper())).putStateModelLocations(a2));
        }
        return a;
    }

    public void registerBlockStateMapper(Block a, IStateMapper a2) {
        BlockStateMapper a3;
        a3.blockStateMap.put(a, a2);
    }
}

