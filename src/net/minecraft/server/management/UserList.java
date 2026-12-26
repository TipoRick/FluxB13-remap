/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Maps
 *  com.google.common.io.Files
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonObject
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.ParameterizedType;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Map;
import net.minecraft.client.audio.SoundHandler$1;
import net.minecraft.server.management.UserList$Serializer;
import net.minecraft.server.management.UserListEntry;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class UserList {
    private final File saveFile;
    public static final Logger logger;
    public final Gson gson;
    private boolean lanServer;
    private final Map values;
    private static final ParameterizedType saveFileFormat;

    public UserListEntry getEntry(Object a) {
        UserList a2;
        UserList userList = a2;
        userList.<clinit>();
        return (UserListEntry)userList.values.get(a2.getObjectKey(a));
    }

    public boolean isLanServer() {
        UserList a;
        return a.lanServer;
    }

    public String[] getKeys() {
        UserList a;
        return a.values.keySet().toArray(new String[a.values.size()]);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void removeExpired() throws IOException {
        UserList a;
        UserList userList = a;
        Collection a2 = userList.values.values();
        String a3 = userList.gson.toJson(a2);
        BufferedWriter a4 = null;
        try {
            a4 = Files.newWriter((File)a.saveFile, (Charset)Charsets.UTF_8);
            a4.write(a3);
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly(a4);
            throw throwable;
        }
        IOUtils.closeQuietly((Writer)a4);
    }

    public static void writeChanges() {
        logger = LogManager.getLogger();
        saveFileFormat = new SoundHandler$1();
    }

    public UserList(File file) {
        UserList a;
        UserList userList = a;
        a.values = Maps.newHashMap();
        userList.lanServer = true;
        userList.saveFile = file;
        GsonBuilder a2 = new GsonBuilder().setPrettyPrinting();
        a2.registerTypeHierarchyAdapter(UserListEntry.class, (Object)new UserList$Serializer(a, null));
        a.gson = a2.create();
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public UserListEntry createEntry(JsonObject a) {
        return new UserListEntry(null, a);
    }

    public void addEntry(UserListEntry a) {
        UserList a2;
        a2.values.put(a2.getObjectKey(a.getValue()), a);
        try {
            a2.removeExpired();
            return;
        }
        catch (IOException a3) {
            logger.warn("Could not save the list after adding a user.", (Throwable)a3);
            return;
        }
    }

    public void removeEntry(Object a) {
        UserList a2;
        a2.values.remove(a2.getObjectKey(a));
        try {
            a2.removeExpired();
            return;
        }
        catch (IOException a3) {
            logger.warn("Could not save the list after removing a user.", (Throwable)a3);
            return;
        }
    }

    public String getObjectKey(Object a) {
        return a.toString();
    }

    public boolean hasEntry(Object a) {
        UserList a2;
        return a2.values.containsKey(a2.getObjectKey(a));
    }

    public Map getValues() {
        UserList a;
        return a.values;
    }

    public void setLanServer(boolean a) {
        a.lanServer = a;
    }
}

