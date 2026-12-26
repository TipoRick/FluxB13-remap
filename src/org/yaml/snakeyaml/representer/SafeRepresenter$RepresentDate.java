/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentDate
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    /*
     * WARNING - void declaration
     */
    public Node representData(Object a) {
        SafeRepresenter$RepresentDate safeRepresenter$RepresentDate;
        StringBuilder a2;
        SafeRepresenter$RepresentDate a3;
        Calendar calendar;
        Calendar a4;
        if (a instanceof Calendar) {
            calendar = a4 = (Calendar)a;
        } else {
            a4 = Calendar.getInstance(a3.this$0.getTimeZone() == null ? TimeZone.getTimeZone("UTC") : a3.this$0.timeZone);
            a4.setTime((Date)a);
            calendar = a4;
        }
        int a5 = calendar.get(1);
        Calendar calendar2 = a4;
        int a6 = calendar2.get(2) + 1;
        int a7 = calendar2.get(5);
        int a8 = calendar2.get(11);
        int a9 = calendar2.get(12);
        int a10 = calendar2.get(13);
        int a11 = calendar2.get(14);
        StringBuilder stringBuilder = a2 = new StringBuilder(String.valueOf(a5));
        while (true) {
            if (stringBuilder.length() >= 4) break;
            StringBuilder stringBuilder2 = a2;
            stringBuilder = stringBuilder2;
            stringBuilder2.insert(0, "0");
        }
        a2.append("-");
        if (a6 < 10) {
            a2.append("0");
        }
        a2.append(String.valueOf(a6));
        a2.append("-");
        if (a7 < 10) {
            a2.append("0");
        }
        a2.append(String.valueOf(a7));
        a2.append("T");
        if (a8 < 10) {
            a2.append("0");
        }
        a2.append(String.valueOf(a8));
        a2.append(":");
        if (a9 < 10) {
            a2.append("0");
        }
        a2.append(String.valueOf(a9));
        a2.append(":");
        if (a10 < 10) {
            a2.append("0");
        }
        a2.append(String.valueOf(a10));
        if (a11 > 0) {
            StringBuilder stringBuilder3;
            if (a11 < 10) {
                StringBuilder stringBuilder4 = a2;
                stringBuilder3 = stringBuilder4;
                stringBuilder4.append(".00");
            } else if (a11 < 100) {
                StringBuilder stringBuilder5 = a2;
                stringBuilder3 = stringBuilder5;
                stringBuilder5.append(".0");
            } else {
                StringBuilder stringBuilder6 = a2;
                stringBuilder3 = stringBuilder6;
                stringBuilder6.append(".");
            }
            stringBuilder3.append(String.valueOf(a11));
        }
        if (TimeZone.getTimeZone("UTC").equals(a4.getTimeZone())) {
            safeRepresenter$RepresentDate = a3;
            a2.append("Z");
        } else {
            void a12;
            int a13 = a4.getTimeZone().getOffset(a4.get(0), a4.get(1), a4.get(2), a4.get(5), a4.get(7), a4.get(14)) / 60000;
            int a14 = a13 / 60;
            int n = a13 % 60;
            a2.append((a14 > 0 ? "+" : "") + a14 + ":" + (a12 < 10 ? new StringBuilder().insert(0, "0").append((int)a12).toString() : Integer.valueOf((int)a12)));
            safeRepresenter$RepresentDate = a3;
        }
        return safeRepresenter$RepresentDate.this$0.method1641(a3.this$0.addClassTag(a.getClass(), Tag.tag11), a2.toString(), null);
    }

    public SafeRepresenter$RepresentDate(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentDate a;
        a.this$0 = safeRepresenter;
    }
}

