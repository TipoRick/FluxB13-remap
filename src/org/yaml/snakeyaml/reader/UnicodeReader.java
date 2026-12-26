/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.reader;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PushbackInputStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;

public class UnicodeReader
extends Reader {
    public InputStreamReader internalIn2 = null;
    private static final int BOM_SIZE = 3;
    private static final Charset UTF8;
    private static final Charset UTF16BE;
    public PushbackInputStream internalIn;
    private static final Charset UTF16LE;

    /*
     * WARNING - void declaration
     */
    public UnicodeReader(InputStream inputStream) {
        void a;
        UnicodeReader a2;
        UnicodeReader unicodeReader = a2;
        a2.internalIn = new PushbackInputStream((InputStream)a, 3);
    }

    /*
     * Unable to fully structure code
     */
    public void init() throws IOException {
        block5: {
            block6: {
                block4: {
                    if (a.internalIn2 != null) {
                        return;
                    }
                    a = new byte[3];
                    a = a.internalIn.read(a, 0, a.length);
                    if (a[0] != -17) break block4;
                    if (a[1] != -69) break block4;
                    if (a[2] != -65) break block4;
                    a = UnicodeReader.UTF16LE;
                    v0 = a = a - 3;
                    break block5;
                }
                if (a[0] != -2) break block6;
                if (a[1] != -1) break block6;
                a = UnicodeReader.UTF8;
                v0 = a = a - 2;
                break block5;
            }
            if (a[0] != -1) ** GOTO lbl-1000
            if (a[1] == -2) {
                a = UnicodeReader.UTF16BE;
                v0 = a = a - 2;
            } else lbl-1000:
            // 2 sources

            {
                a = UnicodeReader.UTF16LE;
                v0 = a = a;
            }
        }
        if (v0 > 0) {
            a.internalIn.unread(a, a - a, a);
        }
        var5_5 = a.newDecoder().onUnmappableCharacter(CodingErrorAction.REPORT);
        v1 = a;
        a.internalIn2 = new InputStreamReader((InputStream)a.internalIn, (CharsetDecoder)a);
    }

    public void close() throws IOException {
        UnicodeReader a;
        UnicodeReader unicodeReader = a;
        unicodeReader.init();
        unicodeReader.internalIn2.close();
    }

    public String getEncoding() {
        UnicodeReader a;
        return a.internalIn2.getEncoding();
    }

    static {
        UTF16LE = Charset.forName("UTF-8");
        UTF8 = Charset.forName("UTF-16BE");
        UTF16BE = Charset.forName("UTF-16LE");
    }

    public int read(char[] a, int a2, int a3) throws IOException {
        UnicodeReader a4;
        UnicodeReader unicodeReader = a4;
        unicodeReader.init();
        return unicodeReader.internalIn2.read(a, a2, a3);
    }
}

