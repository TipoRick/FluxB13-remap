/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.Representer$RepresentJavaBean;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentArray;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentBoolean;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentByteArray;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentDate;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentIterator;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentList;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentMap;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentNull;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentNumber;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentPrimitiveArray;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentSet;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentString;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentUuid;
import today.flux.misc.Class1377;

public class SafeRepresenter
extends SafeRepresenter$RepresentSet {
    public Map classTags;
    public TimeZone timeZone = null;
    public static Pattern MULTILINE_PATTERN = Pattern.compile("\n|\u0085|\u2028|\u2029");

    public Tag getTag(Class a, Tag a2) {
        SafeRepresenter a3;
        if (a2 == null) {
            throw new NullPointerException("Tag must be provided.");
        }
        return a3.classTags.put(a, a2);
    }

    public void setTimeZone(TimeZone a) {
        a.timeZone = a;
    }

    public TimeZone getTimeZone() {
        SafeRepresenter a;
        return a.timeZone;
    }

    public Tag addClassTag(Class a, Tag a2) {
        SafeRepresenter a3;
        if (a3.classTags.containsKey(a)) {
            return (Tag)a3.classTags.get(a);
        }
        return a2;
    }

    public SafeRepresenter() {
        SafeRepresenter a;
        a.anchorGenerator = new SafeRepresenter$RepresentNull(a);
        a.timeZone.put(String.class, new SafeRepresenter$RepresentString(a));
        a.timeZone.put(Boolean.class, new SafeRepresenter$RepresentBoolean(a));
        a.timeZone.put(Character.class, new SafeRepresenter$RepresentString(a));
        a.timeZone.put(UUID.class, new SafeRepresenter$RepresentUuid(a));
        a.timeZone.put(byte[].class, new SafeRepresenter$RepresentByteArray(a));
        SafeRepresenter$RepresentPrimitiveArray a2 = new SafeRepresenter$RepresentPrimitiveArray(a);
        a.timeZone.put(short[].class, a2);
        a.timeZone.put(int[].class, a2);
        a.timeZone.put(long[].class, a2);
        a.timeZone.put(float[].class, a2);
        a.timeZone.put(double[].class, a2);
        a.timeZone.put(char[].class, a2);
        a.timeZone.put(boolean[].class, a2);
        a.map.put(Number.class, new SafeRepresenter$RepresentNumber(a));
        a.map.put(List.class, new Class1377(a));
        a.map.put(Map.class, new Representer$RepresentJavaBean(a));
        a.map.put(Set.class, new SafeRepresenter$RepresentList(a));
        a.map.put(Iterator.class, new SafeRepresenter$RepresentIterator(a));
        a.map.put(new Object[0].getClass(), new SafeRepresenter$RepresentArray(a));
        a.map.put(Date.class, new SafeRepresenter$RepresentDate(a));
        a.map.put(Enum.class, new SafeRepresenter$RepresentMap(a));
        a.map.put(Calendar.class, new SafeRepresenter$RepresentDate(a));
        SafeRepresenter safeRepresenter = a;
        safeRepresenter.classTags = new HashMap();
    }
}

