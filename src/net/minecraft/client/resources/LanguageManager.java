/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.Locale;
import net.minecraft.client.resources.data.IMetadataSerializer;
import net.minecraft.util.StringTranslate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class2557;

public class LanguageManager
implements IResourceManagerReloadListener {
    private static final Logger logger;
    private Map languageMap;
    public static final Locale currentLocale;
    private final IMetadataSerializer theMetadataSerializer;
    private String currentLanguage;

    public SortedSet getLanguages() {
        LanguageManager a;
        return Sets.newTreeSet(a.languageMap.values());
    }

    public void setCurrentLanguage(Language a) {
        a.currentLanguage = a.getLanguageCode();
    }

    public boolean isCurrentLocaleUnicode() {
        return currentLocale.isUnicode();
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        LanguageManager a2;
        Object[] objectArray = new String[1];
        objectArray[0] = "en_US";
        ArrayList a3 = Lists.newArrayList((Object[])objectArray);
        if (!"en_US".equals(a2.currentLanguage)) {
            a3.add(a2.currentLanguage);
        }
        currentLocale.loadLocaleDataFiles(a, a3);
        StringTranslate.replaceWith(LanguageManager.currentLocale.properties);
    }

    public void parseLanguageMetadata(List list) {
        LanguageManager a;
        a.languageMap.clear();
        for (IResourcePack a2 : list) {
            try {
                Class2557 a3 = (Class2557)a2.method672(a.theMetadataSerializer, "language");
                if (a3 == null) continue;
                for (Language a4 : a3.getCollection()) {
                    if (a.languageMap.containsKey(a4.getLanguageCode())) continue;
                    a.languageMap.put(a4.getLanguageCode(), a4);
                }
            }
            catch (RuntimeException a5) {
                logger.warn(new StringBuilder().insert(0, "Unable to parse metadata section of resourcepack: ").append(a2.getPackName()).toString(), (Throwable)a5);
            }
            catch (IOException a6) {
                logger.warn(new StringBuilder().insert(0, "Unable to parse metadata section of resourcepack: ").append(a2.getPackName()).toString(), (Throwable)a6);
            }
        }
    }

    public boolean isCurrentLanguageBidirectional() {
        LanguageManager a;
        if (a.getCurrentLanguage() != null && a.getCurrentLanguage().isBidirectional()) {
            return true;
        }
        return false;
    }

    public Language getCurrentLanguage() {
        LanguageManager a;
        LanguageManager languageManager = a;
        if (languageManager.languageMap.containsKey(languageManager.currentLanguage)) {
            LanguageManager languageManager2 = a;
            return (Language)languageManager2.languageMap.get(languageManager2.currentLanguage);
        }
        return (Language)a.languageMap.get("en_US");
    }

    /*
     * WARNING - void declaration
     */
    public LanguageManager(IMetadataSerializer iMetadataSerializer, String string) {
        void a;
        LanguageManager a2;
        LanguageManager languageManager = a2;
        a2.languageMap = Maps.newHashMap();
        languageManager.theMetadataSerializer = a;
        languageManager.currentLanguage = string;
        I18n.setLocale(currentLocale);
    }

    static {
        Locale locale;
        logger = LogManager.getLogger();
        locale.checkUnicode();
        currentLocale = locale;
    }
}

