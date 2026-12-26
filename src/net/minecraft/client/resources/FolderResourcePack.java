/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.apache.commons.io.filefilter.DirectoryFileFilter
 */
package net.minecraft.client.resources;

import com.google.common.collect.Sets;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.resources.AbstractResourcePack;
import org.apache.commons.io.filefilter.DirectoryFileFilter;

public class FolderResourcePack
extends AbstractResourcePack {
    public FolderResourcePack(File a) {
        super(a);
        FolderResourcePack a2;
    }

    @Override
    public InputStream getInputStreamByName(String a) throws IOException {
        FolderResourcePack a2;
        return new BufferedInputStream(new FileInputStream(new File(a2.resourcePackFile, a)));
    }

    @Override
    public Set getResourceDomains() {
        FolderResourcePack a;
        HashSet a2 = Sets.newHashSet();
        File a3 = new File(a.resourcePackFile, "assets/");
        if (a3.isDirectory()) {
            int n;
            File[] fileArray = a3.listFiles((FileFilter)DirectoryFileFilter.DIRECTORY);
            int n2 = fileArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                File a4 = fileArray[n];
                String a5 = FolderResourcePack.getRelativeName(a3, a4);
                if (!a5.equals(a5.toLowerCase())) {
                    a.logNameNotLowercase(a5);
                } else {
                    String string = a5;
                    a2.add(string.substring(0, string.length() - 1));
                }
                n3 = ++n;
            }
        }
        return a2;
    }

    @Override
    public boolean hasResourceName(String a) {
        FolderResourcePack a2;
        return new File(a2.resourcePackFile, a).isFile();
    }
}

