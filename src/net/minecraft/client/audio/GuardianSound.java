/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISound$AttenuationType;
import net.minecraft.client.audio.MovingSound;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.util.ResourceLocation;

public class GuardianSound
extends MovingSound {
    private final EntityGuardian guardian;

    public void update() {
        GuardianSound a;
        if (!a.guardian.biomeGenBase && a.guardian.isElder()) {
            GuardianSound guardianSound = a;
            guardianSound.volume = (float)guardianSound.guardian.bodyHelper;
            guardianSound.pitch = (float)guardianSound.guardian.entityLivingToAttack;
            guardianSound.xPosF = (float)guardianSound.guardian.limbSwingAmount;
            float a2 = guardianSound.guardian.func_175477_p(0.0f);
            guardianSound.yPosF = 0.0f + 1.0f * a2 * a2;
            guardianSound.guardian = (EntityGuardian)(0.7f + 0.5f * a2);
            return;
        }
        a.guardian = (EntityGuardian)true;
    }

    /*
     * WARNING - void declaration
     */
    public GuardianSound(EntityGuardian entityGuardian) {
        void a;
        GuardianSound a2;
        GuardianSound guardianSound = a2;
        GuardianSound guardianSound2 = a2;
        super(new ResourceLocation("minecraft:mob.guardian.attack"));
        a2.guardian = a;
        a2.attenuationType = ISound$AttenuationType.NONE;
        guardianSound.repeat = true;
        guardianSound.repeatDelay = 0;
    }
}

