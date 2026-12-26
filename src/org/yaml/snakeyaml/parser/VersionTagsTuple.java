/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import java.util.Map;
import org.yaml.snakeyaml.DumperOptions$Version;

public class VersionTagsTuple {
    private DumperOptions$Version version;
    private Map tags;

    public DumperOptions$Version getVersion() {
        VersionTagsTuple a;
        return a.version;
    }

    public String toString() {
        VersionTagsTuple a;
        Object[] objectArray = new Object[2];
        objectArray[0] = a.version;
        objectArray[1] = a.tags;
        return String.format("VersionTagsTuple<%s, %s>", objectArray);
    }

    public Map getTags() {
        VersionTagsTuple a;
        return a.tags;
    }

    /*
     * WARNING - void declaration
     */
    public VersionTagsTuple(DumperOptions$Version dumperOptions$Version, Map map) {
        void a;
        VersionTagsTuple a2;
        VersionTagsTuple versionTagsTuple = a2;
        versionTagsTuple.version = a;
        versionTagsTuple.tags = map;
    }
}

