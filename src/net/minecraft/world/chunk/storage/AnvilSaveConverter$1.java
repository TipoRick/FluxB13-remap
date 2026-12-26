/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import java.io.File;
import java.io.FilenameFilter;
import net.minecraft.world.chunk.storage.AnvilSaveConverter;

public class AnvilSaveConverter$1
implements FilenameFilter {
    public final AnvilSaveConverter field_76172_a;

    @Override
    public boolean accept(File a, String a2) {
        return a2.endsWith(".mcr");
    }

    public AnvilSaveConverter$1(AnvilSaveConverter a) {
        AnvilSaveConverter$1 a2;
        a2.field_76172_a = a;
    }
}

