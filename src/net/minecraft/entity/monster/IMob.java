/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.monster;

import com.google.common.base.Predicate;
import net.minecraft.entity.monster.IMob$1;
import net.minecraft.entity.monster.IMob$2;
import net.minecraft.util.Cartesian$1;

public interface IMob
extends Cartesian$1 {
    public static final Predicate mobSelector = new IMob$1();
    public static final Predicate VISIBLE_MOB_SELECTOR = new IMob$2();
}

