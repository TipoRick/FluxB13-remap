/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.io.Files
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 *  org.apache.commons.io.IOUtils
 */
package net.minecraft.server.management;

import com.google.common.base.Charsets;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.ParameterizedType;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerProfileCache$1;
import net.minecraft.server.management.PlayerProfileCache$2;
import net.minecraft.server.management.PlayerProfileCache$ProfileEntry;
import net.minecraft.server.management.PlayerProfileCache$Serializer;
import org.apache.commons.io.IOUtils;

public class PlayerProfileCache {
    private final Map usernameToProfileEntryMap;
    private final LinkedList gameProfiles;
    private final Map uuidToProfileEntryMap;
    public static final SimpleDateFormat dateFormat;
    private static final ParameterizedType TYPE;
    public final Gson gson;
    private final MinecraftServer mcServer;
    private final File usercacheFile;

    /*
     * WARNING - void declaration
     */
    public PlayerProfileCache(MinecraftServer minecraftServer, File file) {
        void a;
        PlayerProfileCache a2;
        PlayerProfileCache playerProfileCache = a2;
        a2.usernameToProfileEntryMap = Maps.newHashMap();
        a2.uuidToProfileEntryMap = Maps.newHashMap();
        a2.gameProfiles = Lists.newLinkedList();
        playerProfileCache.mcServer = a;
        playerProfileCache.usercacheFile = file;
        GsonBuilder a3 = new GsonBuilder();
        a3.registerTypeHierarchyAdapter(PlayerProfileCache$ProfileEntry.class, (Object)new PlayerProfileCache$Serializer(a2, null));
        a2.gson = a3.create();
        a2.<clinit>();
    }

    private static GameProfile getGameProfile(MinecraftServer a, String a2) {
        GameProfile[] a3 = new GameProfile[1];
        PlayerProfileCache$1 a4 = new PlayerProfileCache$1(a3);
        String[] stringArray = new String[1];
        stringArray[0] = a2;
        a.aE().findProfilesByNames(stringArray, Agent.MINECRAFT, (ProfileLookupCallback)a4);
        if (!a.aJ()) {
            if (a3[0] == null) {
                UUID a5 = EntityPlayer.getUUID(new GameProfile((UUID)null, a2));
                GameProfile a6 = new GameProfile(a5, a2);
                a4.onProfileLookupSucceeded(a6);
            }
        }
        return a3[0];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void load() {
        PlayerProfileCache a;
        String a2 = a.gson.toJson((Object)a.getEntriesWithLimit(1000));
        BufferedWriter a3 = null;
        try {
            a3 = Files.newWriter((File)a.usercacheFile, (Charset)Charsets.UTF_8);
            a3.write(a2);
        }
        catch (FileNotFoundException fileNotFoundException) {
            IOUtils.closeQuietly(a3);
            return;
        }
        catch (IOException a4) {
            IOUtils.closeQuietly(a3);
            return;
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly(a3);
            throw throwable;
        }
        IOUtils.closeQuietly((Writer)a3);
        return;
    }

    /*
     * WARNING - void declaration
     */
    public GameProfile getGameProfileForUsername(String a) {
        PlayerProfileCache playerProfileCache;
        PlayerProfileCache a2;
        String a3 = a.toLowerCase(Locale.ROOT);
        PlayerProfileCache$ProfileEntry a4 = (PlayerProfileCache$ProfileEntry)a2.usernameToProfileEntryMap.get(a3);
        if (a4 != null && new Date().getTime() >= PlayerProfileCache$ProfileEntry.access$200(a4).getTime()) {
            a2.uuidToProfileEntryMap.remove(a4.getGameProfile().getId());
            a2.usernameToProfileEntryMap.remove(a4.getGameProfile().getName().toLowerCase(Locale.ROOT));
            a2.gameProfiles.remove(a4.getGameProfile());
            a4 = null;
        }
        if (a4 != null) {
            void a5;
            GameProfile gameProfile = a4.getGameProfile();
            PlayerProfileCache playerProfileCache2 = a2;
            a2.gameProfiles.remove(gameProfile);
            playerProfileCache = playerProfileCache2;
            playerProfileCache2.gameProfiles.addFirst(a5);
        } else {
            GameProfile a6 = PlayerProfileCache.getGameProfile(a2.mcServer, a3);
            if (a6 != null) {
                PlayerProfileCache playerProfileCache3 = a2;
                playerProfileCache3.addEntry(a6);
                a4 = (PlayerProfileCache$ProfileEntry)playerProfileCache3.usernameToProfileEntryMap.get(a3);
            }
            playerProfileCache = a2;
        }
        playerProfileCache.load();
        if (a4 == null) {
            return null;
        }
        return a4.getGameProfile();
    }

    private void addEntry(GameProfile a, Date a2) {
        PlayerProfileCache a3;
        String a4;
        UUID a5 = a.getId();
        if (a2 == null) {
            Calendar calendar = Calendar.getInstance();
            void v0 = a4;
            String string = a4;
            v0.setTime(new Date());
            v0.add(2, 1);
            a2 = v0.getTime();
        }
        a4 = a.getName().toLowerCase(Locale.ROOT);
        PlayerProfileCache$ProfileEntry a6 = new PlayerProfileCache$ProfileEntry(a3, a, a2, null);
        if (a3.uuidToProfileEntryMap.containsKey(a5)) {
            PlayerProfileCache$ProfileEntry a7 = (PlayerProfileCache$ProfileEntry)a3.uuidToProfileEntryMap.get(a5);
            a3.usernameToProfileEntryMap.remove(a7.getGameProfile().getName().toLowerCase(Locale.ROOT));
            a3.gameProfiles.remove(a);
        }
        a3.usernameToProfileEntryMap.put(a.getName().toLowerCase(Locale.ROOT), a6);
        a3.uuidToProfileEntryMap.put(a5, a6);
        PlayerProfileCache playerProfileCache = a3;
        playerProfileCache.gameProfiles.addFirst(a);
        playerProfileCache.load();
    }

    public static void save() {
        dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
        TYPE = new PlayerProfileCache$2();
    }

    private List getEntriesWithLimit(int a) {
        PlayerProfileCache a2;
        ArrayList a3 = Lists.newArrayList();
        for (GameProfile a4 : Lists.newArrayList((Iterator)Iterators.limit(a2.gameProfiles.iterator(), (int)a))) {
            PlayerProfileCache$ProfileEntry a5 = a2.getByUUID(a4.getId());
            if (a5 == null) continue;
            a3.add(a5);
        }
        return a3;
    }

    public void addEntry(GameProfile a) {
        PlayerProfileCache a2;
        a2.addEntry(a, null);
    }

    public GameProfile getProfileByUUID(UUID a) {
        PlayerProfileCache a2;
        PlayerProfileCache$ProfileEntry a3 = (PlayerProfileCache$ProfileEntry)a2.uuidToProfileEntryMap.get(a);
        if (a3 == null) {
            return null;
        }
        return a3.getGameProfile();
    }

    public String[] getUsernames() {
        PlayerProfileCache a;
        ArrayList arrayList = Lists.newArrayList(a.usernameToProfileEntryMap.keySet());
        return arrayList.toArray(new String[arrayList.size()]);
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

    private PlayerProfileCache$ProfileEntry getByUUID(UUID a) {
        PlayerProfileCache a2;
        PlayerProfileCache$ProfileEntry a3 = (PlayerProfileCache$ProfileEntry)a2.uuidToProfileEntryMap.get(a);
        if (a3 != null) {
            GameProfile a4 = a3.getGameProfile();
            a2.gameProfiles.remove(a4);
            a2.gameProfiles.addFirst(a4);
        }
        return a3;
    }
}

