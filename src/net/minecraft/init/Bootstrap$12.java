/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.init.Bootstrap$12$1;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;

public final class Bootstrap$12
implements IBehaviorDispenseItem {
    private final BehaviorDefaultDispenseItem field_150843_b;

    @Override
    public ItemStack dispense(IBlockSource a, ItemStack a2) {
        Bootstrap$12 a3;
        if (ItemPotion.isEffectInstant(a2.getMetadata())) {
            return new Bootstrap$12$1(a3, a2).dispenseStack(a, a2);
        }
        return a3.field_150843_b.dispenseStack(a, a2);
    }

    public Bootstrap$12() {
        Bootstrap$12 a;
        Bootstrap$12 bootstrap$12 = a;
        bootstrap$12.field_150843_b = new BehaviorDefaultDispenseItem();
    }
}

