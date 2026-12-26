/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.scoreboard;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.scoreboard.ScoreDummyCriteria;
import net.minecraft.util.MathHelper;

public class ScoreHealthCriteria
extends ScoreDummyCriteria {
    @Override
    public IScoreObjectiveCriteria$EnumRenderType getRenderType() {
        return IScoreObjectiveCriteria$EnumRenderType.INTEGER;
    }

    @Override
    public boolean isReadOnly() {
        return true;
    }

    @Override
    public int func_96635_a(List a) {
        Iterator iterator;
        float a2 = 0.0f;
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            EntityPlayer a3 = (EntityPlayer)iterator.next();
            a2 += a3.getSoundPitch() + a3.getEyeHeight();
            iterator2 = iterator;
        }
        if (a.size() > 0) {
            a2 /= (float)a.size();
        }
        return MathHelper.ceiling_float_int(a2);
    }

    public ScoreHealthCriteria(String a) {
        super(a);
        ScoreHealthCriteria a2;
    }
}

