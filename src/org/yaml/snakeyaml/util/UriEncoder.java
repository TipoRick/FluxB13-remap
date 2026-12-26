/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.util;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.Escaper;
import org.yaml.snakeyaml.external.com.google.gdata.util.common.base.PercentEscaper;

public abstract class UriEncoder {
    private static final Escaper escaper;
    private static final String text;
    private static final CharsetDecoder charsetDecoder;

    public static String method1598(String a) {
        return escaper.escape(a);
    }

    public static String method1599(String a) {
        try {
            return URLDecoder.decode(a, "UTF-8");
        }
        catch (UnsupportedEncodingException a2) {
            throw new YAMLException(a2);
        }
    }

    public UriEncoder() {
        UriEncoder a;
    }

    static {
        text = "-_.!~*'()@:$&,;=[]/";
        charsetDecoder = Charset.forName("UTF-8").newDecoder().onMalformedInput(CodingErrorAction.REPORT);
        escaper = new PercentEscaper("-_.!~*'()@:$&,;=[]/", false);
    }

    public static String method1600(ByteBuffer a) throws CharacterCodingException {
        return charsetDecoder.decode(a).toString();
    }
}

