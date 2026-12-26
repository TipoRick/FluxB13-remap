/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.resources;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.ResourcePackFileNotFoundException;

public class FileResourcePack
extends AbstractResourcePack
implements Closeable {
    private ZipFile resourcePackZipFile;
    public static final Splitter entryNameSplitter = Splitter.on((char)'/').omitEmptyStrings().limit(3);

    public void finalize() throws Throwable {
        FileResourcePack a;
        FileResourcePack fileResourcePack = a;
        fileResourcePack.close();
        super.finalize();
    }

    @Override
    public boolean hasResourceName(String a) {
        block3: {
            try {
                FileResourcePack a2;
                if (a2.getResourcePackZipFile().getEntry(a) == null) break block3;
                return true;
            }
            catch (IOException a3) {
                return false;
            }
        }
        boolean bl = false;
        return bl;
    }

    @Override
    public InputStream getInputStreamByName(String a) throws IOException {
        FileResourcePack a2;
        ZipFile a3 = a2.getResourcePackZipFile();
        ZipEntry a4 = a3.getEntry(a);
        if (a4 == null) {
            throw new ResourcePackFileNotFoundException((File)a2.entryNameSplitter, a);
        }
        return a3.getInputStream(a4);
    }

    @Override
    public void close() throws IOException {
        FileResourcePack a;
        if (a.resourcePackZipFile != null) {
            a.resourcePackZipFile.close();
            a.resourcePackZipFile = null;
        }
    }

    public FileResourcePack(File a) {
        super(a);
        FileResourcePack a2;
    }

    @Override
    public Set getResourceDomains() {
        ZipFile a;
        FileResourcePack a2;
        try {
            a = a2.getResourcePackZipFile();
        }
        catch (IOException a3) {
            return Collections.emptySet();
        }
        Enumeration<? extends ZipEntry> a4 = a.entries();
        HashSet a5 = Sets.newHashSet();
        while (a4.hasMoreElements()) {
            String a6 = a4.nextElement().getName();
            if (!a6.startsWith("assets/")) continue;
            ArrayList a7 = Lists.newArrayList((Iterable)entryNameSplitter.split((CharSequence)a6));
            if (a7.size() <= 1) continue;
            String a8 = (String)a7.get(1);
            if (!a8.equals(a8.toLowerCase())) {
                a2.logNameNotLowercase(a8);
                continue;
            }
            a5.add(a8);
        }
        return a5;
    }

    private ZipFile getResourcePackZipFile() throws IOException {
        FileResourcePack a;
        if (a.resourcePackZipFile == null) {
            FileResourcePack fileResourcePack = a;
            a.resourcePackZipFile = new ZipFile((File)a.entryNameSplitter);
        }
        return a.resourcePackZipFile;
    }
}

