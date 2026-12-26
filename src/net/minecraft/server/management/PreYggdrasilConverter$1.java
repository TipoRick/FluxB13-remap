/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.server.management;

import com.google.common.base.Predicate;
import net.minecraft.util.StringUtils;

public final class PreYggdrasilConverter$1
implements Predicate {
    public PreYggdrasilConverter$1() {
        PreYggdrasilConverter$1 a;
    }

    public boolean apply(String a) {
        if (!StringUtils.isNullOrEmpty(a)) {
            return true;
        }
        return false;
    }
}

