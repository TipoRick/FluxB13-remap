/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.ProfileLookupCallback
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.server.management;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import com.mojang.authlib.Agent;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.ProfileLookupCallback;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PreYggdrasilConverter$1;
import net.minecraft.server.management.PreYggdrasilConverter$5;
import net.minecraft.util.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PreYggdrasilConverter {
    private static final Logger LOGGER = LogManager.getLogger();
    public static final File OLD_IPBAN_FILE;
    public static final File OLD_PLAYERBAN_FILE;
    public static final File OLD_OPS_FILE;
    public static final File OLD_WHITELIST_FILE;

    /*
     * WARNING - void declaration
     */
    private static void lookupNames(MinecraftServer a, Collection a2, ProfileLookupCallback a3) {
        int n;
        String[] a4 = (String[])Iterators.toArray((Iterator)Iterators.filter(a2.iterator(), (Predicate)new PreYggdrasilConverter$1()), String.class);
        if (a.aJ()) {
            a.aE().findProfilesByNames(a4, Agent.MINECRAFT, a3);
            return;
        }
        String[] stringArray = a4;
        int n2 = a4.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a5;
            String a6 = stringArray[n];
            UUID a7 = EntityPlayer.getUUID(new GameProfile((UUID)null, a6));
            GameProfile gameProfile = new GameProfile(a7, a6);
            a3.onProfileLookupSucceeded((GameProfile)a5);
            n3 = ++n;
        }
    }

    public static String getStringUUIDFromName(String a) {
        if (!StringUtils.isNullOrEmpty(a)) {
            if (a.length() <= 16) {
                MinecraftServer a2 = MinecraftServer.N();
                GameProfile a3 = a2.aF().getGameProfileForUsername(a);
                if (a3 != null && a3.getId() != null) {
                    return a3.getId().toString();
                }
                if (!a2.W() && a2.aJ()) {
                    ArrayList a4 = Lists.newArrayList();
                    PreYggdrasilConverter$5 a5 = new PreYggdrasilConverter$5(a2, a4);
                    Object[] objectArray = new String[1];
                    objectArray[0] = a;
                    PreYggdrasilConverter.lookupNames(a2, Lists.newArrayList((Object[])objectArray), a5);
                    if (a4.size() > 0) {
                        if (((GameProfile)a4.get(0)).getId() != null) {
                            return ((GameProfile)a4.get(0)).getId().toString();
                        }
                    }
                    return "";
                }
                return EntityPlayer.getUUID(new GameProfile((UUID)null, a)).toString();
            }
        }
        return a;
    }

    static {
        OLD_PLAYERBAN_FILE = new File("banned-ips.txt");
        OLD_IPBAN_FILE = new File("banned-players.txt");
        OLD_WHITELIST_FILE = new File("ops.txt");
        OLD_OPS_FILE = new File("white-list.txt");
    }

    public PreYggdrasilConverter() {
        PreYggdrasilConverter a;
    }

    public static Logger access$000() {
        return LOGGER;
    }
}

