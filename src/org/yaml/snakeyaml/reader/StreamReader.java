/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.reader;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.Charset;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.reader.ReaderException;
import org.yaml.snakeyaml.reader.UnicodeReader;
import org.yaml.snakeyaml.scanner.Constant;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class StreamReader {
    public static final Pattern NON_PRINTABLE = Pattern.compile("[^\t\n\r -~\u0085\u00a0-\ud7ff\ue000-\ufffd]");
    private int pointer;
    private boolean eof;
    private String name;
    private final Reader stream;
    private int index;
    private char[] data;
    private int line;
    private int column;
    private String buffer;

    public int getColumn() {
        StreamReader a;
        return a.index;
    }

    public String prefix(int a) {
        StreamReader a2;
        StreamReader streamReader = a2;
        String a3 = streamReader.prefixForward(a);
        streamReader.pointer += a;
        streamReader.column += a;
        streamReader.line += a;
        return a3;
    }

    public Mark getMark() {
        StreamReader a;
        StreamReader streamReader = a;
        StreamReader streamReader2 = a;
        StreamReader streamReader3 = a;
        return new Mark(streamReader.name, streamReader.column, streamReader2.index, streamReader2.line, streamReader3.buffer, streamReader3.pointer);
    }

    public char peek(int a) {
        StreamReader a2;
        if (a2.pointer + a + 1 > a2.buffer.length()) {
            a2.update();
        }
        StreamReader streamReader = a2;
        return streamReader.buffer.charAt(streamReader.pointer + a);
    }

    /*
     * WARNING - void declaration
     */
    public StreamReader(Reader reader) {
        void a;
        StreamReader a2;
        StreamReader streamReader = a2;
        StreamReader streamReader2 = a2;
        StreamReader streamReader3 = a2;
        StreamReader streamReader4 = a2;
        streamReader4.pointer = 0;
        streamReader4.eof = true;
        streamReader3.column = 0;
        streamReader3.index = 0;
        streamReader2.line = 0;
        streamReader2.name = "'reader'";
        streamReader.buffer = "";
        streamReader.stream = a;
        a2.eof = false;
        a2.data = new char[1024];
        a2.update();
    }

    public int getIndex() {
        StreamReader a;
        return a.line;
    }

    /*
     * WARNING - void declaration
     */
    public StreamReader(String string) {
        void a;
        StreamReader a2;
        StreamReader streamReader = a2;
        StreamReader streamReader2 = a2;
        StreamReader streamReader3 = a2;
        StreamReader streamReader4 = a2;
        a2.pointer = 0;
        streamReader4.eof = true;
        streamReader4.column = 0;
        streamReader3.index = 0;
        streamReader3.line = 0;
        streamReader2.name = "'string'";
        streamReader2.buffer = "";
        a2.checkPrintable((CharSequence)a);
        StreamReader streamReader5 = a2;
        a2.buffer = (String)a + "\u0000";
        a2.stream = null;
        streamReader.eof = true;
        streamReader.data = null;
    }

    public void checkPrintable(char[] a, int a2, int a3) {
        int a4;
        int n = a4 = a2;
        while (n < a3) {
            char a5 = a[a4];
            if (!StreamReader.isPrintable(a5)) {
                StreamReader a6;
                StreamReader streamReader = a6;
                int a7 = streamReader.column + streamReader.buffer.length() - a6.pointer + a4;
                throw new ReaderException(a6.name, a7, a5, "special characters are not allowed");
            }
            n = ++a4;
        }
    }

    public void checkPrintable(CharSequence a) {
        Matcher a2 = NON_PRINTABLE.matcher(a);
        if (a2.find()) {
            StreamReader a3;
            StreamReader streamReader = a3;
            int a4 = streamReader.column + streamReader.buffer.length() - a3.pointer + a2.start();
            throw new ReaderException(a3.name, a4, a2.group().charAt(0), "special characters are not allowed");
        }
    }

    public static boolean isPrintable(char a) {
        block4: {
            block3: {
                block2: {
                    if (a < ' ') break block2;
                    if (a <= '~') break block3;
                }
                if (a == '\n') break block3;
                if (a == '\r') break block3;
                if (a == '\t') break block3;
                if (a == '\u0085') break block3;
                if ((a < '\u00a0' || a > '\ud7ff') && (a < '\ue000' || a > '\ufffd')) break block4;
            }
            return true;
        }
        return false;
    }

    private void update() {
        StreamReader a;
        if (!a.eof) {
            block4: {
                a.buffer = a.buffer.substring(a.pointer);
                a.pointer = 0;
                try {
                    StreamReader streamReader = a;
                    int a2 = streamReader.stream.read(streamReader.data);
                    if (a2 <= 0) break block4;
                    StreamReader streamReader2 = a;
                    streamReader2.checkPrintable(streamReader2.data, 0, a2);
                    StreamReader streamReader3 = a;
                    a.buffer = new StringBuilder(a.buffer.length() + a2).append(a.buffer).append(a.data, 0, a2).toString();
                    return;
                }
                catch (IOException a3) {
                    throw new YAMLException(a3);
                }
            }
            a.eof = true;
            a.buffer = a.buffer + "\u0000";
            return;
        }
    }

    public char peek() {
        StreamReader a;
        StreamReader streamReader = a;
        return streamReader.buffer.charAt(streamReader.pointer);
    }

    public int getLine() {
        StreamReader a;
        return a.column;
    }

    public String prefixForward(int a) {
        StreamReader a2;
        if (a2.pointer + a >= a2.buffer.length()) {
            a2.update();
        }
        if (a2.pointer + a > a2.buffer.length()) {
            StreamReader streamReader = a2;
            return streamReader.buffer.substring(streamReader.pointer);
        }
        StreamReader streamReader = a2;
        return streamReader.buffer.substring(streamReader.pointer, a2.pointer + a);
    }

    public void <clinit>2() {
        StreamReader a;
        a.forward(1);
    }

    public Charset getEncoding() {
        StreamReader a;
        return Charset.forName(((UnicodeReader)a.stream).getEncoding());
    }

    /*
     * Unable to fully structure code
     */
    public void forward(int a) {
        if (a.pointer + a + 1 >= a.buffer.length()) {
            a.update();
        }
        a = '\u0000';
        v0 = a = 0;
        while (v0 < a) {
            v1 = a;
            v2 = a;
            a = v1.buffer.charAt(v2.pointer);
            ++v1.pointer;
            ++v2.column;
            if (Constant.constant3.method913(a)) ** GOTO lbl31
            if (a != '\r') ** GOTO lbl-1000
            v3 = a;
            if (v3.buffer.charAt(v3.pointer) != '\n') {
lbl31:
                // 2 sources

                ++a.index;
                a.line = 0;
            } else if (a != '\ufeff') {
                ++a.line;
            }
            v0 = ++a;
        }
    }
}

