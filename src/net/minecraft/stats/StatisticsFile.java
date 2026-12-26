/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.FileUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.stats;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S37PacketStatistics;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IJsonSerializable;
import net.minecraft.util.TupleIntJsonSerializable;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class StatisticsFile
extends StatFileWriter {
    private int field_150885_f;
    private final MinecraftServer mcServer;
    private static final Logger logger;
    private boolean field_150886_g;
    private final Set field_150888_e;
    private final File statsFile;

    public void readStatFile() {
        StatisticsFile a;
        if (a.statsFile.isFile()) {
            try {
                StatisticsFile statisticsFile = a;
                statisticsFile.statsFile.clear();
                StatisticsFile statisticsFile2 = a;
                statisticsFile.statsFile.putAll(statisticsFile2.parseJson(FileUtils.readFileToString((File)statisticsFile2.statsFile)));
                return;
            }
            catch (IOException a2) {
                logger.error(new StringBuilder().insert(0, "Couldn't read statistics file ").append(a.statsFile).toString(), (Throwable)a2);
                return;
            }
            catch (JsonParseException a3) {
                logger.error(new StringBuilder().insert(0, "Couldn't parse statistics file ").append(a.statsFile).toString(), (Throwable)a3);
            }
        }
    }

    public static String dumpJson(Map a) {
        JsonObject a2 = new JsonObject();
        for (Map.Entry a3 : a.entrySet()) {
            if (((TupleIntJsonSerializable)a3.getValue()).getJsonSerializableValue() != null) {
                JsonObject jsonObject;
                JsonObject a4 = new JsonObject();
                a4.addProperty("value", (Number)((TupleIntJsonSerializable)a3.getValue()).getIntegerValue());
                try {
                    a4.add("progress", ((TupleIntJsonSerializable)a3.getValue()).getJsonSerializableValue().getSerializableElement());
                    jsonObject = a2;
                }
                catch (Throwable a5) {
                    logger.warn(new StringBuilder().insert(0, "Couldn't save statistic ").append(((StatBase)a3.getKey()).getStatName()).append(": error serializing progress").toString(), a5);
                    jsonObject = a2;
                }
                jsonObject.add(((StatBase)a3.getKey()).statId, (JsonElement)a4);
                continue;
            }
            a2.addProperty(((StatBase)a3.getKey()).statId, (Number)((TupleIntJsonSerializable)a3.getValue()).getIntegerValue());
        }
        return a2.toString();
    }

    /*
     * WARNING - void declaration
     */
    public void func_150876_a(EntityPlayerMP a) {
        HashMap a2;
        block4: {
            Iterator iterator;
            int a3;
            StatisticsFile a4;
            block3: {
                StatisticsFile statisticsFile = a4;
                a3 = statisticsFile.mcServer.aA();
                a2 = Maps.newHashMap();
                if (statisticsFile.field_150886_g) break block3;
                if (a3 - a4.field_150885_f <= 300) break block4;
            }
            a4.field_150885_f = a3;
            Iterator iterator2 = iterator = a4.func_150878_c().iterator();
            while (iterator2.hasNext()) {
                void a5;
                StatBase statBase = (StatBase)iterator.next();
                iterator2 = iterator;
                void v2 = a5;
                a2.put(v2, a4.readStat((StatBase)v2));
            }
        }
        a.playerNetServerHandler.sendPacket(new S37PacketStatistics(a2));
    }

    /*
     * WARNING - void declaration
     */
    public StatisticsFile(MinecraftServer minecraftServer, File file) {
        void a;
        StatisticsFile a2;
        StatisticsFile statisticsFile = a2;
        StatisticsFile statisticsFile2 = a2;
        a2.field_150888_e = Sets.newHashSet();
        statisticsFile2.field_150885_f = -300;
        statisticsFile2.field_150886_g = false;
        statisticsFile.mcServer = a;
        statisticsFile.statsFile = file;
    }

    public boolean func_150879_e() {
        StatisticsFile a;
        return a.field_150886_g;
    }

    public static void saveStatFile() {
        logger = LogManager.getLogger();
    }

    public void func_150877_d() {
        StatisticsFile a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.statsFile.keySet().iterator();
        while (iterator2.hasNext()) {
            StatBase a2 = (StatBase)iterator.next();
            iterator2 = iterator;
            a.field_150888_e.add(a2);
        }
    }

    public void sendAchievements(EntityPlayerMP a) {
        HashMap a2 = Maps.newHashMap();
        for (Achievement a3 : AchievementList.achievementList) {
            StatisticsFile a4;
            if (!a4.hasAchievementUnlocked(a3)) continue;
            Achievement achievement = a3;
            a2.put(achievement, a4.readStat(achievement));
            a4.field_150888_e.remove(a3);
        }
        a.playerNetServerHandler.sendPacket(new S37PacketStatistics(a2));
    }

    public Set func_150878_c() {
        StatisticsFile a;
        StatisticsFile statisticsFile = a;
        HashSet a2 = Sets.newHashSet((Iterable)statisticsFile.field_150888_e);
        statisticsFile.field_150888_e.clear();
        statisticsFile.field_150886_g = false;
        return a2;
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

    /*
     * WARNING - void declaration
     */
    public Map parseJson(String a) {
        JsonElement a2 = new JsonParser().parse(a);
        if (!a2.isJsonObject()) {
            return Maps.newHashMap();
        }
        JsonObject a3 = a2.getAsJsonObject();
        HashMap a4 = Maps.newHashMap();
        for (Map.Entry a5 : a3.entrySet()) {
            StatisticsFile a6;
            StatBase a7 = StatList.getOneShotStat((String)a5.getKey());
            if (a7 != null) {
                HashMap hashMap;
                TupleIntJsonSerializable a8;
                block10: {
                    a8 = new TupleIntJsonSerializable();
                    if (((JsonElement)a5.getValue()).isJsonPrimitive() && ((JsonElement)a5.getValue()).getAsJsonPrimitive().isNumber()) {
                        a8.setIntegerValue(((JsonElement)a5.getValue()).getAsInt());
                        hashMap = a4;
                    } else {
                        if (((JsonElement)a5.getValue()).isJsonObject()) {
                            JsonObject a9 = ((JsonElement)a5.getValue()).getAsJsonObject();
                            if (a9.has("value") && a9.get("value").isJsonPrimitive() && a9.get("value").getAsJsonPrimitive().isNumber()) {
                                a8.setIntegerValue(a9.getAsJsonPrimitive("value").getAsInt());
                            }
                            if (a9.has("progress") && a7.func_150954_l() != null) {
                                try {
                                    void a10;
                                    Constructor a11 = a7.func_150954_l().getConstructor(new Class[0]);
                                    IJsonSerializable iJsonSerializable = (IJsonSerializable)a11.newInstance(new Object[0]);
                                    void v1 = a10;
                                    v1.fromJson(a9.get("progress"));
                                    a8.setJsonSerializableValue((IJsonSerializable)v1);
                                    hashMap = a4;
                                    break block10;
                                }
                                catch (Throwable a12) {
                                    logger.warn(new StringBuilder().insert(0, "Invalid statistic progress in ").append(a6.statsFile).toString(), a12);
                                }
                            }
                        }
                        hashMap = a4;
                    }
                }
                hashMap.put(a7, a8);
                continue;
            }
            logger.warn(new StringBuilder().insert(0, "Invalid statistic in ").append(a6.statsFile).append(": Don't know what ").append((String)a5.getKey()).append(" is").toString());
        }
        return a4;
    }

    @Override
    public void unlockAchievement(EntityPlayer a, StatBase a2, int a3) {
        StatisticsFile a4;
        int a5 = a2.isAchievement() ? a4.readStat(a2) : 0;
        StatisticsFile statisticsFile = a4;
        super.unlockAchievement(a, a2, a3);
        StatBase statBase = a2;
        statisticsFile.field_150888_e.add(statBase);
        if (statBase.isAchievement() && a5 == 0 && a3 > 0) {
            a4.field_150886_g = true;
            if (a4.mcServer.X()) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a.getDisplayName();
                objectArray[1] = a2.func_150955_j();
                a4.mcServer.ap().sendChatMsg(new ChatComponentTranslation("chat.type.achievement", objectArray));
            }
        }
        if (a2.isAchievement() && a5 > 0 && a3 == 0) {
            a4.field_150886_g = true;
            if (a4.mcServer.X()) {
                Object[] objectArray = new Object[2];
                objectArray[0] = a.getDisplayName();
                objectArray[1] = a2.func_150955_j();
                a4.mcServer.ap().sendChatMsg(new ChatComponentTranslation("chat.type.achievement.taken", objectArray));
            }
        }
    }
}

