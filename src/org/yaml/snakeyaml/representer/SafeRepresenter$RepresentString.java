/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import java.io.UnsupportedEncodingException;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;
import org.yaml.snakeyaml.nodes.Node;
import org.yaml.snakeyaml.nodes.Tag;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.representer.SafeRepresenter;
import org.yaml.snakeyaml.serializer.AnchorGenerator;

public class SafeRepresenter$RepresentString
implements AnchorGenerator {
    public final SafeRepresenter this$0;

    /*
     * WARNING - void declaration
     */
    public Node representData(Object a) {
        SafeRepresenter$RepresentString a2;
        Tag a3 = Tag.tag9;
        Character a4 = null;
        String a5 = a.toString();
        if (StreamReader.NON_PRINTABLE.matcher(a5).find()) {
            void a6;
            a3 = Tag.tag4;
            try {
                char[] cArray = Base64Coder.encode(a5.getBytes("UTF-8"));
            }
            catch (UnsupportedEncodingException a7) {
                throw new YAMLException(a7);
            }
            a5 = String.valueOf((char[])a6);
            a4 = Character.valueOf('|');
        }
        if (a2.this$0.character == null && SafeRepresenter.MULTILINE_PATTERN.matcher(a5).find()) {
            a4 = Character.valueOf('|');
        }
        return a2.this$0.method1641(a3, a5, a4);
    }

    public SafeRepresenter$RepresentString(SafeRepresenter safeRepresenter) {
        SafeRepresenter$RepresentString a;
        a.this$0 = safeRepresenter;
    }
}

