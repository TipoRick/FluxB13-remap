/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Maps
 *  com.google.common.io.Files
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources;

import com.google.common.base.Charsets;
import com.google.common.collect.Maps;
import com.google.common.io.Files;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.Map;
import net.minecraft.util.JsonUtils;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ResourceIndex {
    private static final Logger logger = LogManager.getLogger();
    private final Map resourceMap = Maps.newHashMap();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public ResourceIndex(File file, String string) {
        ResourceIndex a;
        if (string != null) {
            void a2;
            void a3;
            File a4 = new File((File)a3, "objects");
            File a5 = new File((File)a3, "indexes/" + (String)a2 + ".json");
            BufferedReader a6 = null;
            try {
                a6 = Files.newReader((File)a5, (Charset)Charsets.UTF_8);
                JsonObject a7 = new JsonParser().parse((Reader)a6).getAsJsonObject();
                JsonObject a8 = JsonUtils.getJsonObject(a7, "objects", null);
                if (a8 != null) {
                    for (Map.Entry a9 : a8.entrySet()) {
                        JsonObject a10 = (JsonObject)a9.getValue();
                        String[] a11 = ((String)a9.getKey()).split("/", 2);
                        String a12 = a11.length == 1 ? a11[0] : new StringBuilder().insert(0, a11[0]).append(":").append(a11[1]).toString();
                        String a13 = JsonUtils.getString(a10, "hash");
                        File a14 = new File(a4, a13.substring(0, 2) + "/" + a13);
                        a.resourceMap.put(a12, a14);
                    }
                }
                return;
            }
            catch (JsonParseException a15) {
                logger.error(new StringBuilder().insert(0, "Unable to parse resource index file: ").append(a5).toString());
                return;
            }
            catch (FileNotFoundException a16) {
                logger.error(new StringBuilder().insert(0, "Can't find the resource index file: ").append(a5).toString());
                return;
            }
            finally {
                IOUtils.closeQuietly((Reader)a6);
            }
        }
    }

    public Map getResourceMap() {
        ResourceIndex a;
        return a.resourceMap;
    }
}

