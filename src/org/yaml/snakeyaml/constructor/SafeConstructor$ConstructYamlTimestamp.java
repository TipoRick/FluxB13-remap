/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import java.util.Calendar;
import java.util.TimeZone;
import java.util.regex.Matcher;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.SafeConstructor;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.ScalarNode;

public class SafeConstructor$ConstructYamlTimestamp
extends AbstractConstruct {
    private Calendar calendar;

    public SafeConstructor$ConstructYamlTimestamp() {
        SafeConstructor$ConstructYamlTimestamp a;
    }

    public Calendar getCalendar() {
        SafeConstructor$ConstructYamlTimestamp a;
        return a.calendar;
    }

    public Object construct(Node a) {
        TimeZone a2;
        SafeConstructor$ConstructYamlTimestamp safeConstructor$ConstructYamlTimestamp;
        SafeConstructor$ConstructYamlTimestamp a3;
        String a4 = ((ScalarNode)a).getValue();
        Matcher a5 = SafeConstructor.access$300().matcher(a4);
        if (a5.matches()) {
            Matcher matcher = a5;
            String a6 = matcher.group(1);
            String a7 = matcher.group(2);
            String a8 = matcher.group(3);
            SafeConstructor$ConstructYamlTimestamp safeConstructor$ConstructYamlTimestamp2 = a3;
            safeConstructor$ConstructYamlTimestamp2.calendar = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
            safeConstructor$ConstructYamlTimestamp2.calendar.clear();
            safeConstructor$ConstructYamlTimestamp2.calendar.set(1, Integer.parseInt(a6));
            safeConstructor$ConstructYamlTimestamp2.calendar.set(2, Integer.parseInt(a7) - 1);
            safeConstructor$ConstructYamlTimestamp2.calendar.set(5, Integer.parseInt(a8));
            return safeConstructor$ConstructYamlTimestamp2.calendar.getTime();
        }
        a5 = SafeConstructor.access$200().matcher(a4);
        if (!a5.matches()) {
            throw new YAMLException(new StringBuilder().insert(0, "Unexpected timestamp: ").append(a4).toString());
        }
        Matcher matcher = a5;
        String a9 = matcher.group(1);
        String a10 = matcher.group(2);
        String a11 = matcher.group(3);
        String a12 = matcher.group(4);
        String a13 = matcher.group(5);
        String a14 = matcher.group(6);
        String a15 = matcher.group(7);
        if (a15 != null) {
            a14 = new StringBuilder().insert(0, a14).append(".").append(a15).toString();
        }
        double a16 = Double.parseDouble(a14);
        int a17 = (int)Math.round(Math.floor(a16));
        int a18 = (int)Math.round((a16 - (double)a17) * 1000.0);
        Matcher matcher2 = a5;
        String a19 = matcher2.group(8);
        String a20 = matcher2.group(9);
        if (a19 != null) {
            String a21 = a20 != null ? new StringBuilder().insert(0, ":").append(a20).toString() : "00";
            TimeZone timeZone = TimeZone.getTimeZone(new StringBuilder().insert(0, "GMT").append(a19).append(a21).toString());
            safeConstructor$ConstructYamlTimestamp = a3;
        } else {
            a2 = TimeZone.getTimeZone("UTC");
            safeConstructor$ConstructYamlTimestamp = a3;
        }
        safeConstructor$ConstructYamlTimestamp.calendar = Calendar.getInstance(a2);
        SafeConstructor$ConstructYamlTimestamp safeConstructor$ConstructYamlTimestamp3 = a3;
        safeConstructor$ConstructYamlTimestamp3.calendar.set(1, Integer.parseInt(a9));
        safeConstructor$ConstructYamlTimestamp3.calendar.set(2, Integer.parseInt(a10) - 1);
        safeConstructor$ConstructYamlTimestamp3.calendar.set(5, Integer.parseInt(a11));
        safeConstructor$ConstructYamlTimestamp3.calendar.set(11, Integer.parseInt(a12));
        safeConstructor$ConstructYamlTimestamp3.calendar.set(12, Integer.parseInt(a13));
        safeConstructor$ConstructYamlTimestamp3.calendar.set(13, a17);
        safeConstructor$ConstructYamlTimestamp3.calendar.set(14, a18);
        return safeConstructor$ConstructYamlTimestamp3.calendar.getTime();
    }
}

