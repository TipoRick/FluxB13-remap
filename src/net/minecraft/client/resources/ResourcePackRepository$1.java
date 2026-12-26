/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.io.File;
import java.io.FileFilter;

public final class ResourcePackRepository$1
implements FileFilter {
    public ResourcePackRepository$1() {
        ResourcePackRepository$1 a;
    }

    @Override
    public boolean accept(File a) {
        boolean a2 = a.isFile() && a.getName().endsWith(".zip");
        boolean a3 = a.isDirectory() && new File(a, "pack.mcmeta").isFile();
        if (a2 || a3) {
            return true;
        }
        return false;
    }
}

