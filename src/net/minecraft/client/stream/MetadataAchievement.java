/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.stream;

import net.minecraft.client.stream.Metadata;
import net.minecraft.stats.Achievement;

public class MetadataAchievement
extends Metadata {
    /*
     * WARNING - void declaration
     */
    public MetadataAchievement(Achievement achievement) {
        void a;
        MetadataAchievement a2;
        MetadataAchievement metadataAchievement = a2;
        MetadataAchievement metadataAchievement2 = a2;
        super.func_152807_a("achievement");
        metadataAchievement2.func_152808_a("achievement_id", (String)a.isSpecial);
        metadataAchievement.func_152808_a("achievement_name", a.getStatName().getFormattedText());
        metadataAchievement.func_152808_a("achievement_description", a.getDescription());
        MetadataAchievement metadataAchievement3 = a2;
        metadataAchievement("Achievement '" + a.getStatName().getFormattedText() + "' obtained!");
    }
}

