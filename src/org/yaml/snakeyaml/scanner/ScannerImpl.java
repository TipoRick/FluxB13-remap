/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.scanner;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.constructor.ConstructorException;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Constant;
import org.yaml.snakeyaml.scanner.Scanner;
import org.yaml.snakeyaml.scanner.ScannerImpl$Chomping;
import org.yaml.snakeyaml.scanner.SimpleKey;
import org.yaml.snakeyaml.tokens.AliasToken;
import org.yaml.snakeyaml.tokens.AnchorToken;
import org.yaml.snakeyaml.tokens.BlockEntryToken;
import org.yaml.snakeyaml.tokens.BlockSequenceStartToken;
import org.yaml.snakeyaml.tokens.CommentToken;
import org.yaml.snakeyaml.tokens.DirectiveToken;
import org.yaml.snakeyaml.tokens.DocumentEndToken;
import org.yaml.snakeyaml.tokens.DocumentStartToken;
import org.yaml.snakeyaml.tokens.FlowEntryToken;
import org.yaml.snakeyaml.tokens.FlowMappingEndToken;
import org.yaml.snakeyaml.tokens.FlowMappingStartToken;
import org.yaml.snakeyaml.tokens.FlowSequenceEndToken;
import org.yaml.snakeyaml.tokens.FlowSequenceStartToken;
import org.yaml.snakeyaml.tokens.KeyToken;
import org.yaml.snakeyaml.tokens.ScalarToken;
import org.yaml.snakeyaml.tokens.StreamEndToken;
import org.yaml.snakeyaml.tokens.StreamStartToken;
import org.yaml.snakeyaml.tokens.TagToken;
import org.yaml.snakeyaml.tokens.TagTuple;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;
import org.yaml.snakeyaml.tokens.ValueToken;
import org.yaml.snakeyaml.tokens.WhitespaceToken;
import org.yaml.snakeyaml.util.ArrayStack;
import org.yaml.snakeyaml.util.UriEncoder;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class ScannerImpl
implements Scanner {
    private int flowLevel;
    private boolean done;
    private final StreamReader reader;
    private boolean allowSimpleKey;
    private ArrayStack indents;
    private Map ESCAPE_REPLACEMENTS;
    private List tokens;
    public static final Map ESCAPE_CODES;
    private static final Pattern NOT_HEXA;
    private int tokensTaken;
    public static final Map possibleSimpleKeys;
    private int indent;

    private String scanDirectiveName(Mark a) {
        ScannerImpl a2;
        String a3 = a2.scanTagUri("directive", a);
        if (Constant.constant4.method912(a2.reader.peek())) {
            throw new ConstructorException("while scanning a directive", a, "expected ' ', but found " + a2.reader.peek() + "(" + a2.reader.peek() + ")", a2.reader.getMark());
        }
        return a3;
    }

    private String scanTagDirectiveHandle(Mark a) {
        ScannerImpl a2;
        int a3 = 0;
        char a4 = a2.reader.peek(a3);
        while (Constant.constant8.method913(a4)) {
            a4 = a2.reader.peek(++a3);
        }
        if (a3 == 0) {
            throw new ConstructorException("while scanning a directive", a, "expected alphabetic or numeric character, but found " + a4 + "(" + a4 + ")", a2.reader.getMark());
        }
        ScannerImpl scannerImpl = a2;
        String a5 = scannerImpl.reader.prefix(a3);
        a4 = scannerImpl.reader.peek();
        if (Constant.constant4.method912(a4)) {
            throw new ConstructorException("while scanning a directive", a, "expected alphabetic or numeric character, but found " + a4 + "(" + a4 + ")", a2.reader.getMark());
        }
        return a5;
    }

    private String scanTagDirectivePrefix(Mark a) {
        ScannerImpl a2;
        int a3 = 0;
        ScannerImpl scannerImpl = a2;
        while (true) {
            if (scannerImpl.reader.peek(a3) != ' ') break;
            scannerImpl = a2;
            ++a3;
        }
        if (a3 > 0) {
            a2.reader.forward(a3);
        }
        if (a2.reader.peek() == '#') {
            a3 = 0;
            while (Constant.constant6.method912(a2.reader.peek(a3))) {
                ++a3;
            }
            a2.reader.forward(a3);
        }
        ScannerImpl scannerImpl2 = a2;
        char a4 = scannerImpl2.reader.peek();
        String a5 = scannerImpl2.scanLineBreak();
        if (a5.length() == 0 && a4 != '\u0000') {
            throw new ConstructorException("while scanning a directive", a, "expected a comment or a line break, but found " + a4 + "(" + a4 + ")", a2.reader.getMark());
        }
        return a5;
    }

    /*
     * Enabled aggressive block sorting
     */
    private String scanFlowScalarNonSpaces(boolean a, Mark a2) {
        StringBuilder a3 = new StringBuilder();
        while (true) {
            char a4;
            ScannerImpl a5;
            int a6;
            block15: {
                block14: {
                    block13: {
                        a6 = 0;
                        while (Constant.constant7.method914(a5.reader.peek(a6), "'\"\\")) {
                            ++a6;
                        }
                        if (a6 != 0) {
                            a3.append(a5.reader.prefix(a6));
                        }
                        a4 = a5.reader.peek();
                        if (!a) {
                            if (a4 == '\'') {
                                if (a5.reader.peek(1) == '\'') {
                                    a3.append("'");
                                    a5.reader.forward(2);
                                    continue;
                                }
                            }
                        }
                        if (!a) break block13;
                        if (a4 == '\'') break block14;
                    }
                    if (a) break block15;
                    if ("\"\\".indexOf(a4) == -1) break block15;
                }
                a3.append(a4);
                a5.reader.<clinit>2();
                continue;
            }
            if (!a) break;
            if (a4 != '\\') break;
            ScannerImpl scannerImpl = a5;
            scannerImpl.reader.<clinit>2();
            a4 = scannerImpl.reader.peek();
            if (possibleSimpleKeys.containsKey(Character.valueOf(a4))) {
                a3.append((String)possibleSimpleKeys.get(Character.valueOf(a4)));
                a5.reader.<clinit>2();
                continue;
            }
            if (ESCAPE_CODES.containsKey(Character.valueOf(a4))) {
                a6 = (Integer)ESCAPE_CODES.get(Character.valueOf(a4));
                ScannerImpl scannerImpl2 = a5;
                scannerImpl2.reader.<clinit>2();
                String a7 = scannerImpl2.reader.prefixForward(a6);
                if (NOT_HEXA.matcher(a7).find()) {
                    throw new ConstructorException("while scanning a double-quoted scalar", a2, "expected escape sequence of " + a6 + " hexadecimal numbers, but found: " + a7, a5.reader.getMark());
                }
                int a8 = Integer.parseInt(a7, 16);
                String a9 = new String(Character.toChars(a8));
                a3.append(a9);
                a5.reader.forward(a6);
                continue;
            }
            if (a5.scanLineBreak().length() == 0) {
                throw new ConstructorException("while scanning a double-quoted scalar", a2, "found unknown escape character " + a4 + "(" + a4 + ")", a5.reader.getMark());
            }
            a3.append(a5.scanFlowScalarSpaces(a2));
        }
        return a3.toString();
    }

    private void fetchMoreTokens() {
        ScannerImpl a;
        a.fetchFlowScalar('\"');
    }

    public ScannerImpl(StreamReader a) {
        ScannerImpl a2;
        ScannerImpl scannerImpl = a2;
        ScannerImpl scannerImpl2 = a2;
        ScannerImpl scannerImpl3 = a2;
        scannerImpl3.allowSimpleKey = false;
        scannerImpl3.indent = 0;
        scannerImpl2.tokensTaken = 0;
        scannerImpl2.flowLevel = -1;
        scannerImpl.done = true;
        scannerImpl.reader = a;
        ScannerImpl scannerImpl4 = a2;
        a2.tokens = new ArrayList(100);
        ScannerImpl scannerImpl5 = a2;
        scannerImpl4.indents = new ArrayStack(10);
        ScannerImpl scannerImpl6 = a2;
        a2.ESCAPE_REPLACEMENTS = new LinkedHashMap();
        a2.fetchSingle();
    }

    private void stalePossibleSimpleKeys() {
        Mark a;
        ScannerImpl a2;
        ScannerImpl scannerImpl = a2;
        ScannerImpl scannerImpl2 = a2;
        a2.unwindIndent(-1);
        scannerImpl2.fetchTag();
        scannerImpl.done = false;
        scannerImpl2.ESCAPE_REPLACEMENTS.clear();
        Mark mark = a = scannerImpl.reader.getMark();
        FlowSequenceEndToken a3 = new FlowSequenceEndToken(mark, mark);
        scannerImpl.tokens.add(a3);
        a2.allowSimpleKey = true;
    }

    private Token peekToken() {
        Mark a;
        ScannerImpl scannerImpl;
        ScannerImpl a2;
        ScannerImpl scannerImpl2 = a2;
        Mark a3 = scannerImpl2.reader.getMark();
        scannerImpl2.reader.<clinit>2();
        String a4 = scannerImpl2.scanTagDirectiveHandle(a3);
        List a5 = null;
        if ("YAML".equals(a4)) {
            ScannerImpl scannerImpl3 = a2;
            scannerImpl = scannerImpl3;
            a5 = scannerImpl3.scanYamlDirectiveValue(a3);
            a = scannerImpl3.reader.getMark();
        } else if ("TAG".equals(a4)) {
            ScannerImpl scannerImpl4 = a2;
            scannerImpl = scannerImpl4;
            a5 = scannerImpl4.scanTagDirectiveValue(a3);
            a = scannerImpl4.reader.getMark();
        } else {
            a = a2.reader.getMark();
            int a6 = 0;
            while (Constant.constant6.method912(a2.reader.peek(a6))) {
                ++a6;
            }
            if (a6 > 0) {
                a2.reader.forward(a6);
            }
            scannerImpl = a2;
        }
        scannerImpl.scanTagDirectivePrefix(a3);
        return new DirectiveToken(a4, a5, a3, a);
    }

    private void savePossibleSimpleKey() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        scannerImpl.scanToNextToken();
        a.done = false;
        Token a2 = scannerImpl.scanTag();
        a.tokens.add(a2);
    }

    private String scanTagHandle(String a, Mark a2) {
        ScannerImpl a3;
        int a4 = 1;
        ScannerImpl scannerImpl = a3;
        while (true) {
            if (scannerImpl.reader.peek(a4 * 3) != '%') break;
            scannerImpl = a3;
            ++a4;
        }
        ScannerImpl scannerImpl2 = a3;
        ScannerImpl scannerImpl3 = scannerImpl2;
        Mark a5 = scannerImpl2.reader.getMark();
        ByteBuffer a6 = ByteBuffer.allocate(a4);
        while (true) {
            if (scannerImpl3.reader.peek() != '%') break;
            a3.reader.<clinit>2();
            try {
                byte a7 = (byte)Integer.parseInt(a3.reader.prefixForward(2), 16);
                a6.put(a7);
            }
            catch (NumberFormatException a8) {
                throw new ConstructorException(new StringBuilder().insert(0, "while scanning a ").append(a).toString(), a2, "expected URI escape sequence of 2 hexadecimal numbers, but found " + a3.reader.peek() + "(" + a3.reader.peek() + ") and " + a3.reader.peek(1) + "(" + a3.reader.peek(1) + ")", a3.reader.getMark());
            }
            a3.reader.forward(2);
            scannerImpl3 = a3;
        }
        a6.flip();
        try {
            return UriEncoder.method1600(a6);
        }
        catch (CharacterCodingException a9) {
            throw new ConstructorException(new StringBuilder().insert(0, "while scanning a ").append(a).toString(), a2, "expected URI in UTF-8: " + a9.getMessage(), a5);
        }
    }

    private String scanPlainSpaces() {
        String a;
        block10: {
            StringBuilder a2;
            String a3;
            block9: {
                String a4;
                ScannerImpl a5;
                block12: {
                    block11: {
                        int a6 = 0;
                        ScannerImpl scannerImpl = a5;
                        while (true) {
                            if (scannerImpl.reader.peek(a6) != ' ') {
                                if (a5.reader.peek(a6) != '\t') break;
                            }
                            ++a6;
                            scannerImpl = a5;
                        }
                        ScannerImpl scannerImpl2 = a5;
                        a = scannerImpl2.reader.prefix(a6);
                        a3 = scannerImpl2.scanLineBreak();
                        if (a3.length() == 0) break block10;
                        a5.done = true;
                        a4 = a5.reader.prefixForward(3);
                        if ("---".equals(a4)) break block11;
                        if (!"...".equals(a4)) break block12;
                        if (!Constant.constant7.method913(a5.reader.peek(3))) break block12;
                    }
                    return "";
                }
                a2 = new StringBuilder();
                while (true) {
                    ScannerImpl scannerImpl = a5;
                    while (true) {
                        if (scannerImpl.reader.peek() != ' ') break;
                        ScannerImpl scannerImpl3 = a5;
                        scannerImpl = scannerImpl3;
                        scannerImpl3.reader.<clinit>2();
                    }
                    String a7 = a5.scanLineBreak();
                    if (a7.length() == 0) break block9;
                    a2.append(a7);
                    a4 = a5.reader.prefixForward(3);
                    if ("---".equals(a4)) break;
                    if (!"...".equals(a4)) continue;
                    if (Constant.constant7.method913(a5.reader.peek(3))) break;
                }
                return "";
            }
            if (!"\n".equals(a3)) {
                return new StringBuilder().insert(0, a3).append((Object)a2).toString();
            }
            if (a2.length() == 0) {
                return " ";
            }
            return a2.toString();
        }
        return a;
    }

    private String scanTagUri(String a, Mark a2) {
        ScannerImpl a3;
        StringBuilder a4 = new StringBuilder();
        int a5 = 0;
        char a6 = a3.reader.peek(a5);
        while (Constant.constant2.method913(a6)) {
            ScannerImpl scannerImpl;
            if (a6 == '%') {
                StringBuilder stringBuilder = a4.append(a3.reader.prefix(a5));
                a5 = 0;
                ScannerImpl scannerImpl2 = a3;
                scannerImpl = scannerImpl2;
                a4.append(scannerImpl2.scanTagHandle(a, a2));
            } else {
                ++a5;
                scannerImpl = a3;
            }
            a6 = scannerImpl.reader.peek(a5);
        }
        if (a5 != 0) {
            a4.append(a3.reader.prefix(a5));
            a5 = 0;
        }
        if (a4.length() == 0) {
            throw new ConstructorException(new StringBuilder().insert(0, "while scanning a ").append(a).toString(), a2, "expected URI, but found " + a6 + "(" + a6 + ")", a3.reader.getMark());
        }
        return a4.toString();
    }

    private String scanDirectiveIgnoredLine(Mark a) {
        StringBuilder stringBuilder;
        ScannerImpl a2;
        StringBuilder a3 = new StringBuilder();
        int a4 = 0;
        while (true) {
            if (" \t".indexOf(a2.reader.peek(a4)) == -1) break;
            ++a4;
        }
        ScannerImpl scannerImpl = a2;
        String a5 = scannerImpl.reader.prefix(a4);
        if (scannerImpl.reader.peek() == '\u0000') {
            throw new ConstructorException("while scanning a quoted scalar", a, "found unexpected end of stream", a2.reader.getMark());
        }
        String a6 = a2.scanLineBreak();
        if (a6.length() != 0) {
            StringBuilder stringBuilder2;
            String a7 = a2.scanFlowScalarSpaces(a);
            if (!"\n".equals(a6)) {
                StringBuilder stringBuilder3 = a3;
                stringBuilder2 = stringBuilder3;
                stringBuilder3.append(a6);
            } else {
                if (a7.length() == 0) {
                    a3.append(" ");
                }
                stringBuilder2 = a3;
            }
            stringBuilder2.append(a7);
            stringBuilder = a3;
        } else {
            StringBuilder stringBuilder4 = a3;
            stringBuilder = stringBuilder4;
            stringBuilder4.append(a5);
        }
        return stringBuilder.toString();
    }

    private void removePossibleSimpleKey() {
        ScannerImpl a;
        a.fetchDocumentIndicator(false);
    }

    private void fetchDocumentIndicator(boolean a) {
        FlowSequenceStartToken a2;
        ScannerImpl scannerImpl;
        ScannerImpl a3;
        ScannerImpl scannerImpl2 = a3;
        ScannerImpl scannerImpl3 = a3;
        a3.unwindIndent(-1);
        scannerImpl3.fetchTag();
        scannerImpl2.done = false;
        Mark a4 = scannerImpl3.reader.getMark();
        scannerImpl2.reader.forward(3);
        Mark a5 = scannerImpl2.reader.getMark();
        if (a) {
            DocumentEndToken documentEndToken = new DocumentEndToken(a4, a5);
            scannerImpl = a3;
        } else {
            a2 = new FlowSequenceStartToken(a4, a5);
            scannerImpl = a3;
        }
        scannerImpl.tokens.add(a2);
    }

    private String scanUriEscapes(String a, Mark a2) {
        ScannerImpl a3;
        char a4 = a3.reader.peek();
        if (a4 != '!') {
            throw new ConstructorException(new StringBuilder().insert(0, "while scanning a ").append(a).toString(), a2, "expected '!', but found " + a4 + "(" + a4 + ")", a3.reader.getMark());
        }
        int a5 = 1;
        a4 = a3.reader.peek(a5);
        if (a4 != ' ') {
            while (Constant.constant8.method913(a4)) {
                a4 = a3.reader.peek(++a5);
            }
            if (a4 != '!') {
                a3.reader.forward(a5);
                throw new ConstructorException(new StringBuilder().insert(0, "while scanning a ").append(a).toString(), a2, "expected '!', but found " + a4 + "(" + a4 + ")", a3.reader.getMark());
            }
            ++a5;
        }
        return a3.reader.prefix(a5);
    }

    private void fetchFlowCollectionStart(boolean a) {
        WhitespaceToken a2;
        ScannerImpl scannerImpl;
        ScannerImpl a3;
        ScannerImpl scannerImpl2 = a3;
        ScannerImpl scannerImpl3 = a3;
        a3.fetchTag();
        --scannerImpl3.indent;
        scannerImpl2.done = false;
        Mark a4 = scannerImpl3.reader.getMark();
        scannerImpl2.reader.<clinit>2();
        Mark a5 = scannerImpl2.reader.getMark();
        if (a) {
            DocumentStartToken documentStartToken = new DocumentStartToken(a4, a5);
            scannerImpl = a3;
        } else {
            a2 = new WhitespaceToken(a4, a5);
            scannerImpl = a3;
        }
        scannerImpl.tokens.add(a2);
    }

    private Integer scanYamlDirectiveNumber(Mark a) {
        ScannerImpl a2;
        char a3 = a2.reader.peek();
        if (!Character.isDigit(a3)) {
            throw new ConstructorException("while scanning a directive", a, "expected a digit, but found " + a3 + "(" + a3 + ")", a2.reader.getMark());
        }
        int a4 = 0;
        ScannerImpl scannerImpl = a2;
        while (Character.isDigit(scannerImpl.reader.peek(a4))) {
            scannerImpl = a2;
            ++a4;
        }
        return Integer.parseInt(a2.reader.prefix(a4));
    }

    private void fetchStreamStart() {
        ScannerImpl a;
        a.fetchBlockScalar('|');
    }

    private boolean needMoreTokens() {
        block3: {
            block2: {
                ScannerImpl a;
                char a2 = a.reader.peek();
                if (Constant.constant7.method914(a2, "-?:,[]{}#&*!|>'\"%@`")) break block2;
                if (!Constant.constant7.method912(a.reader.peek(1))) break block3;
                if (a2 == '-') break block2;
                if (a.indent != 0) break block3;
                if ("?:".indexOf(a2) == -1) break block3;
            }
            return true;
        }
        return false;
    }

    private boolean checkDirective() {
        ScannerImpl a;
        return Constant.constant7.method913(a.reader.peek(1));
    }

    /*
     * WARNING - void declaration
     */
    private List scanYamlDirectiveValue(Mark a) {
        void a2;
        ScannerImpl a3;
        ScannerImpl scannerImpl = a3;
        while (true) {
            if (scannerImpl.reader.peek() != ' ') break;
            ScannerImpl scannerImpl2 = a3;
            scannerImpl = scannerImpl2;
            scannerImpl2.reader.<clinit>2();
        }
        ScannerImpl scannerImpl3 = a3;
        Integer a4 = scannerImpl3.scanYamlDirectiveNumber(a);
        if (scannerImpl3.reader.peek() != '.') {
            throw new ConstructorException("while scanning a directive", a, "expected a digit or '.', but found " + a3.reader.peek() + "(" + a3.reader.peek() + ")", a3.reader.getMark());
        }
        a3.reader.<clinit>2();
        Integer a5 = a3.scanYamlDirectiveNumber(a);
        if (Constant.constant4.method912(a3.reader.peek())) {
            throw new ConstructorException("while scanning a directive", a, "expected a digit or ' ', but found " + a3.reader.peek() + "(" + a3.reader.peek() + ")", a3.reader.getMark());
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>(2);
        void v3 = a2;
        arrayList.add(a4);
        v3.add(a5);
        return v3;
    }

    private ScannerImpl$Chomping scanBlockScalarIndicators(Mark a) {
        ScannerImpl scannerImpl;
        char a2;
        ScannerImpl a3;
        int a4;
        Boolean a5;
        block13: {
            block12: {
                ScannerImpl scannerImpl2;
                block14: {
                    block11: {
                        ScannerImpl scannerImpl3;
                        block10: {
                            a5 = null;
                            a4 = -1;
                            a2 = a3.reader.peek();
                            if (a2 == '-') break block10;
                            if (a2 != '+') break block11;
                        }
                        if (a2 == '+') {
                            a5 = Boolean.TRUE;
                            scannerImpl3 = a3;
                        } else {
                            a5 = Boolean.FALSE;
                            scannerImpl3 = a3;
                        }
                        scannerImpl3.reader.<clinit>2();
                        a2 = a3.reader.peek();
                        if (!Character.isDigit(a2)) break block12;
                        a4 = Integer.parseInt(String.valueOf(a2));
                        if (a4 == 0) {
                            throw new ConstructorException("while scanning a block scalar", a, "expected indentation indicator in the range 1-9, but found 0", a3.reader.getMark());
                        }
                        ScannerImpl scannerImpl4 = a3;
                        scannerImpl = scannerImpl4;
                        scannerImpl4.reader.<clinit>2();
                        break block13;
                    }
                    if (!Character.isDigit(a2)) break block12;
                    a4 = Integer.parseInt(String.valueOf(a2));
                    if (a4 == 0) {
                        throw new ConstructorException("while scanning a block scalar", a, "expected indentation indicator in the range 1-9, but found 0", a3.reader.getMark());
                    }
                    ScannerImpl scannerImpl5 = a3;
                    scannerImpl5.reader.<clinit>2();
                    a2 = scannerImpl5.reader.peek();
                    if (a2 == '-') break block14;
                    if (a2 != '+') break block12;
                }
                if (a2 == '+') {
                    a5 = Boolean.TRUE;
                    scannerImpl2 = a3;
                } else {
                    a5 = Boolean.FALSE;
                    scannerImpl2 = a3;
                }
                scannerImpl2.reader.<clinit>2();
            }
            scannerImpl = a3;
        }
        a2 = scannerImpl.reader.peek();
        if (Constant.constant4.method912(a2)) {
            throw new ConstructorException("while scanning a block scalar", a, "expected chomping or indentation indicators, but found " + a2, a3.reader.getMark());
        }
        return new ScannerImpl$Chomping(a5, a4);
    }

    private boolean checkDocumentStart() {
        ScannerImpl a;
        if (a.reader.getIndex() == 0) {
            if ("...".equals(a.reader.prefixForward(3))) {
                if (Constant.constant7.method913(a.reader.peek(3))) {
                    return true;
                }
            }
        }
        return false;
    }

    private void fetchStreamEnd() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        scannerImpl.scanToNextToken();
        a.done = false;
        Token a2 = scannerImpl.getToken();
        a.tokens.add(a2);
    }

    private void fetchBlockScalar(char c) {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        a.done = true;
        scannerImpl.fetchTag();
        Token a2 = scannerImpl.scanBlockScalar(c);
        scannerImpl.tokens.add(a2);
    }

    private void fetchDirective() {
        ScannerImpl a;
        if (!a.ESCAPE_REPLACEMENTS.isEmpty()) {
            Iterator a2 = a.ESCAPE_REPLACEMENTS.values().iterator();
            while (a2.hasNext()) {
                SimpleKey a3 = (SimpleKey)a2.next();
                if (a3.getTokenNumber() == a.reader.getColumn()) {
                    if (a.reader.getLine() - a3.getColumn() <= 1024) continue;
                }
                if (a3.isRequired()) {
                    throw new ConstructorException("while scanning a simple key", a3.getMark(), "could not find expected ':'", a.reader.getMark());
                }
                a2.remove();
            }
        }
    }

    private void fetchDocumentStart() {
        ScannerImpl a;
        a.fetchDocumentIndicator(true);
    }

    private Token getToken() {
        Mark a;
        ScannerImpl a2;
        StringBuilder a3 = new StringBuilder();
        ScannerImpl scannerImpl = a2;
        Mark a4 = a = scannerImpl.reader.getMark();
        int a5 = scannerImpl.flowLevel + 1;
        String a6 = "";
        do {
            ScannerImpl scannerImpl2;
            char a7;
            int a8;
            block9: {
                a8 = 0;
                if (a2.reader.peek() == '#') break;
                ScannerImpl scannerImpl3 = a2;
                while (!Constant.constant7.method913(a7 = scannerImpl3.reader.peek(a8))) {
                    if (a2.indent == 0) {
                        if (a7 == ':') {
                            if (Constant.constant7.method913(a2.reader.peek(a8 + 1))) break;
                        }
                    }
                    if (a2.indent != 0) {
                        if (",:?[]{}".indexOf(a7) != -1) {
                            scannerImpl2 = a2;
                            break block9;
                        }
                    }
                    ++a8;
                    scannerImpl3 = a2;
                }
                scannerImpl2 = a2;
            }
            if (scannerImpl2.indent != 0) {
                if (a7 == ':') {
                    if (Constant.constant7.method914(a2.reader.peek(a8 + 1), ",[]{}")) {
                        a2.reader.forward(a8);
                        throw new ConstructorException("while scanning a plain scalar", a, "found unexpected ':'", a2.reader.getMark(), "Please check http://pyyaml.org/wiki/YAMLColonInFlowContext for details.");
                    }
                }
            }
            if (a8 == 0) break;
            a2.done = false;
            a3.append(a6);
            a3.append(a2.reader.prefix(a8));
            ScannerImpl scannerImpl4 = a2;
            a4 = scannerImpl4.reader.getMark();
            a6 = scannerImpl4.scanPlainSpaces();
            if (a6.length() == 0) break;
        } while (a2.reader.peek() != '#' && (a2.indent != 0 || a2.reader.getIndex() >= a5));
        return new ScalarToken(a3.toString(), a, a4, true);
    }

    private void fetchDocumentEnd() {
        ScannerImpl a;
        a.fetchFlowCollectionStart(true);
    }

    private void fetchFlowSequenceStart() {
        ScannerImpl a;
        a.fetchFlowCollectionEnd(true);
    }

    private void fetchFlowMappingStart() {
        Mark a;
        ScannerImpl a2;
        if (a2.indent == 0) {
            if (!a2.done) {
                throw new ConstructorException(null, null, "sequence entries are not allowed here", a2.reader.getMark());
            }
            ScannerImpl scannerImpl = a2;
            if (scannerImpl.addIndent(scannerImpl.reader.getIndex())) {
                ScannerImpl scannerImpl2 = a2;
                Mark mark = a = scannerImpl2.reader.getMark();
                scannerImpl2.tokens.add(new BlockSequenceStartToken(mark, mark));
            }
        }
        ScannerImpl scannerImpl = a2;
        scannerImpl.done = true;
        scannerImpl.fetchTag();
        a = scannerImpl.reader.getMark();
        scannerImpl.reader.<clinit>2();
        Mark a3 = scannerImpl.reader.getMark();
        FlowMappingStartToken a4 = new FlowMappingStartToken(a, a3);
        scannerImpl.tokens.add(a4);
    }

    private void fetchFlowSequenceEnd() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        scannerImpl.done = true;
        scannerImpl.fetchTag();
        Mark a2 = scannerImpl.reader.getMark();
        scannerImpl.reader.<clinit>2();
        Mark a3 = scannerImpl.reader.getMark();
        ValueToken a4 = new ValueToken(a2, a3);
        scannerImpl.tokens.add(a4);
    }

    private void fetchFlowMappingEnd() {
        ScannerImpl a;
        a.fetchFlowCollectionStart(false);
    }

    public boolean checkToken(Token$ID ... a) {
        ScannerImpl a2;
        ScannerImpl scannerImpl = a2;
        while (scannerImpl.checkBlockEntry()) {
            ScannerImpl scannerImpl2 = a2;
            scannerImpl = scannerImpl2;
            scannerImpl2.fetchPlain();
        }
        if (!a2.tokens.isEmpty()) {
            int a3;
            if (a.length == 0) {
                return true;
            }
            Token$ID a4 = ((Token)a2.tokens.get(0)).getTokenId();
            int n = a3 = 0;
            while (n < a.length) {
                if (a4 == a[a3]) {
                    return true;
                }
                n = ++a3;
            }
        }
        return false;
    }

    private void unwindIndent(int a) {
        ScannerImpl a2;
        if (a2.indent != 0) {
            return;
        }
        ScannerImpl scannerImpl = a2;
        while (scannerImpl.flowLevel > a) {
            ScannerImpl scannerImpl2 = a2;
            Mark a3 = scannerImpl2.reader.getMark();
            scannerImpl2.flowLevel = (Integer)scannerImpl2.indents.pop();
            ScannerImpl scannerImpl3 = a2;
            scannerImpl = scannerImpl3;
            Mark mark = a3;
            scannerImpl3.tokens.add(new StreamEndToken(mark, mark));
        }
    }

    /*
     * WARNING - void declaration
     */
    private Token scanBlockScalar(char a) {
        Mark a2;
        Object a3;
        int a4;
        void a5;
        ScannerImpl a6;
        boolean a7 = a == '>';
        StringBuilder a8 = new StringBuilder();
        ScannerImpl scannerImpl = a6;
        Mark a9 = scannerImpl.reader.getMark();
        scannerImpl.reader.<clinit>2();
        ScannerImpl$Chomping scannerImpl$Chomping = scannerImpl.scanBlockScalarIndicators(a9);
        int a10 = a5.getIncrement();
        scannerImpl.scanFlowScalarBreaks(a9);
        int n = a6.flowLevel + 1;
        if (a4 < 1) {
            a4 = 1;
        }
        String a11 = null;
        int a12 = 0;
        int a13 = 0;
        if (a10 == -1) {
            a3 = a6.scanBlockScalarIndentation();
            a11 = (String)a3[0];
            a12 = (Integer)a3[1];
            a2 = (Mark)a3[2];
            a13 = Math.max(a4, a12);
        } else {
            a13 = a4 + a10 - 1;
            a3 = a6.scanBlockScalarBreaks(a13);
            a11 = (String)a3[0];
            a2 = (Mark)a3[1];
        }
        a3 = "";
        while (a6.reader.getIndex() == a13 && a6.reader.peek() != '\u0000') {
            void a14;
            a8.append(a11);
            boolean a15 = " \t".indexOf(a6.reader.peek()) == -1;
            int a16 = 0;
            while (Constant.constant6.method912(a6.reader.peek(a16))) {
                ++a16;
            }
            a8.append(a6.reader.prefix(a16));
            ScannerImpl scannerImpl2 = a6;
            a3 = scannerImpl2.scanLineBreak();
            Object[] objectArray = scannerImpl2.scanBlockScalarBreaks(a13);
            a11 = (String)a14[0];
            a2 = (Mark)a14[1];
            if (a6.reader.getIndex() != a13 || a6.reader.peek() == '\u0000') break;
            if (a7 && "\n".equals(a3) && a15) {
                if (" \t".indexOf(a6.reader.peek()) == -1) {
                    if (a11.length() != 0) continue;
                    a8.append(" ");
                    continue;
                }
            }
            a8.append((String)a3);
        }
        if (a5.chompTailIsTrue()) {
            a8.append((String)a3);
        }
        if (a5.chompTailIsNotFalse()) {
            a8.append(a11);
        }
        return new ScalarToken(a8.toString(), false, a9, a2, a);
    }

    private void fetchFlowEntry() {
        ScannerImpl a;
        a.fetchBlockScalar('>');
    }

    private Object[] scanBlockScalarIndentation() {
        ScannerImpl a;
        StringBuilder a2 = new StringBuilder();
        int a3 = 0;
        Mark a4 = a.reader.getMark();
        while (Constant.constant3.method915(a.reader.peek(), " \r")) {
            if (a.reader.peek() != ' ') {
                a2.append(a.scanLineBreak());
                a4 = a.reader.getMark();
                continue;
            }
            ScannerImpl scannerImpl = a;
            scannerImpl.reader.<clinit>2();
            if (scannerImpl.reader.getIndex() <= a3) continue;
            a3 = a.reader.getIndex();
        }
        Object[] objectArray = new Object[3];
        objectArray[0] = a2.toString();
        objectArray[1] = a3;
        objectArray[2] = a4;
        return objectArray;
    }

    private boolean checkDocumentEnd() {
        ScannerImpl a;
        if (a.indent != 0) {
            return true;
        }
        return Constant.constant7.method913(a.reader.peek(1));
    }

    /*
     * Enabled aggressive block sorting
     */
    private String scanLineBreak() {
        char a;
        ScannerImpl a2;
        block7: {
            block6: {
                a = a2.reader.peek();
                if (a == '\r') break block6;
                if (a == '\n') break block6;
                if (a != '\u0085') break block7;
            }
            if (a == '\r') {
                if ('\n' == a2.reader.peek(1)) {
                    a2.reader.forward(2);
                    return "\n";
                }
            }
            a2.reader.<clinit>2();
            return "\n";
        }
        if (a != '\u2028') {
            if (a != '\u2029') return "";
        }
        a2.reader.<clinit>2();
        return String.valueOf(a);
    }

    private Token scanFlowScalar(char a) {
        ScannerImpl a2;
        boolean a3 = a == '\"';
        StringBuilder a4 = new StringBuilder();
        ScannerImpl scannerImpl = a2;
        ScannerImpl scannerImpl2 = scannerImpl;
        Mark a5 = scannerImpl.reader.getMark();
        char a6 = scannerImpl.reader.peek();
        scannerImpl.reader.<clinit>2();
        a4.append(a2.scanFlowScalarNonSpaces(a3, a5));
        while (scannerImpl2.reader.peek() != a6) {
            ScannerImpl scannerImpl3 = a2;
            a4.append(a2.scanDirectiveIgnoredLine(a5));
            scannerImpl2 = scannerImpl3;
            a4.append(scannerImpl3.scanFlowScalarNonSpaces(a3, a5));
        }
        ScannerImpl scannerImpl4 = a2;
        scannerImpl4.reader.<clinit>2();
        Mark a7 = scannerImpl4.reader.getMark();
        return new ScalarToken(a4.toString(), false, a5, a7, a);
    }

    private int nextPossibleSimpleKey() {
        ScannerImpl a;
        if (!a.ESCAPE_REPLACEMENTS.isEmpty()) {
            return ((SimpleKey)a.ESCAPE_REPLACEMENTS.values().iterator().next()).getLine();
        }
        return -1;
    }

    private Object[] scanBlockScalarBreaks(int a) {
        int a2;
        ScannerImpl a3;
        StringBuilder a4 = new StringBuilder();
        ScannerImpl scannerImpl = a3;
        Mark a5 = scannerImpl.reader.getMark();
        int a6 = 0;
        int n = a2 = scannerImpl.reader.getIndex();
        while (n < a) {
            if (a3.reader.peek(a6) != ' ') break;
            n = ++a2;
            ++a6;
        }
        if (a6 > 0) {
            a3.reader.forward(a6);
        }
        String a7 = null;
        block1: while (true) {
            ScannerImpl scannerImpl2 = a3;
            while ((a7 = scannerImpl2.scanLineBreak()).length() != 0) {
                a4.append(a7);
                ScannerImpl scannerImpl3 = a3;
                a5 = scannerImpl3.reader.getMark();
                a6 = 0;
                a2 = scannerImpl3.reader.getIndex();
                int n2 = a2;
                while (n2 < a) {
                    if (a3.reader.peek(a6) != ' ') break;
                    n2 = ++a2;
                    ++a6;
                }
                if (a6 <= 0) continue block1;
                ScannerImpl scannerImpl4 = a3;
                scannerImpl2 = scannerImpl4;
                scannerImpl4.reader.forward(a6);
            }
            break;
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a4.toString();
        objectArray[1] = a5;
        return objectArray;
    }

    private void fetchBlockEntry() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        a.unwindIndent(-1);
        scannerImpl.fetchTag();
        a.done = false;
        Token a2 = scannerImpl.peekToken();
        a.tokens.add(a2);
    }

    private void fetchKey() {
        ScannerImpl a;
        if (a.reader.getLine() == 0 && a.reader.peek() == '\ufeff') {
            a.reader.<clinit>2();
        }
        boolean a2 = false;
        while (!a2) {
            int a3 = 0;
            ScannerImpl scannerImpl = a;
            while (true) {
                if (scannerImpl.reader.peek(a3) != ' ') break;
                scannerImpl = a;
                ++a3;
            }
            if (a3 > 0) {
                a.reader.forward(a3);
            }
            if (a.reader.peek() == '#') {
                a3 = 0;
                while (Constant.constant6.method912(a.reader.peek(a3))) {
                    ++a3;
                }
                if (a3 > 0) {
                    a.reader.forward(a3);
                }
            }
            if (a.scanLineBreak().length() != 0) {
                if (a.indent != 0) continue;
                a.done = true;
                continue;
            }
            a2 = true;
        }
    }

    private void fetchValue() {
        Mark a;
        ScannerImpl a2;
        if (a2.indent == 0) {
            if (!a2.done) {
                throw new ConstructorException(null, null, "mapping keys are not allowed here", a2.reader.getMark());
            }
            ScannerImpl scannerImpl = a2;
            if (scannerImpl.addIndent(scannerImpl.reader.getIndex())) {
                ScannerImpl scannerImpl2 = a2;
                Mark mark = a = scannerImpl2.reader.getMark();
                scannerImpl2.tokens.add(new CommentToken(mark, mark));
            }
        }
        a2.done = a2.indent == 0;
        ScannerImpl scannerImpl = a2;
        scannerImpl.fetchTag();
        a = scannerImpl.reader.getMark();
        scannerImpl.reader.<clinit>2();
        Mark a3 = scannerImpl.reader.getMark();
        FlowMappingEndToken a4 = new FlowMappingEndToken(a, a3);
        scannerImpl.tokens.add(a4);
    }

    public Token scanDirective() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        while (scannerImpl.checkBlockEntry()) {
            ScannerImpl scannerImpl2 = a;
            scannerImpl = scannerImpl2;
            scannerImpl2.fetchPlain();
        }
        return (Token)a.tokens.get(0);
    }

    private boolean addIndent(int a) {
        ScannerImpl a2;
        if (a2.flowLevel < a) {
            a2.indents.push(a2.flowLevel);
            a2.flowLevel = a;
            return true;
        }
        return false;
    }

    private boolean checkBlockEntry() {
        ScannerImpl a;
        if (a.allowSimpleKey) {
            return false;
        }
        if (a.tokens.isEmpty()) {
            return true;
        }
        ScannerImpl scannerImpl = a;
        scannerImpl.fetchDirective();
        if (scannerImpl.nextPossibleSimpleKey() == a.tokensTaken) {
            return true;
        }
        return false;
    }

    private void fetchFlowCollectionEnd(boolean a) {
        BlockEntryToken a2;
        ScannerImpl scannerImpl;
        ScannerImpl a3;
        ScannerImpl scannerImpl2 = a3;
        ScannerImpl scannerImpl3 = a3;
        a3.scanToNextToken();
        ++scannerImpl3.indent;
        scannerImpl2.done = true;
        Mark a4 = scannerImpl3.reader.getMark();
        scannerImpl2.reader.forward(1);
        Mark a5 = scannerImpl2.reader.getMark();
        if (a) {
            KeyToken keyToken = new KeyToken(a4, a5);
            scannerImpl = a3;
        } else {
            a2 = new BlockEntryToken(a4, a5);
            scannerImpl = a3;
        }
        scannerImpl.tokens.add(a2);
    }

    private Token scanTag() {
        ScannerImpl scannerImpl;
        ScannerImpl a;
        ScannerImpl scannerImpl2 = a;
        Mark a2 = scannerImpl2.reader.getMark();
        char a3 = scannerImpl2.reader.peek(1);
        String a4 = null;
        String a5 = null;
        if (a3 == '<') {
            ScannerImpl scannerImpl3 = a;
            scannerImpl3.reader.forward(2);
            a5 = scannerImpl3.scanTagUri("tag", a2);
            if (scannerImpl3.reader.peek() != '>') {
                throw new ConstructorException("while scanning a tag", a2, "expected '>', but found '" + a.reader.peek() + "' (" + a.reader.peek() + ")", a.reader.getMark());
            }
            ScannerImpl scannerImpl4 = a;
            scannerImpl = scannerImpl4;
            scannerImpl4.reader.<clinit>2();
        } else if (Constant.constant7.method913(a3)) {
            a5 = "!";
            ScannerImpl scannerImpl5 = a;
            scannerImpl = scannerImpl5;
            scannerImpl5.reader.<clinit>2();
        } else {
            ScannerImpl scannerImpl6;
            int a6 = 1;
            boolean a7 = false;
            while (Constant.constant4.method912(a3)) {
                if (a3 == '!') {
                    a7 = true;
                    break;
                }
                a3 = a.reader.peek(++a6);
            }
            a4 = "!";
            if (a7) {
                ScannerImpl scannerImpl7 = a;
                scannerImpl6 = scannerImpl7;
                a4 = scannerImpl7.scanUriEscapes("tag", a2);
            } else {
                a4 = "!";
                ScannerImpl scannerImpl8 = a;
                scannerImpl6 = scannerImpl8;
                scannerImpl8.reader.<clinit>2();
            }
            a5 = scannerImpl6.scanTagUri("tag", a2);
            scannerImpl = a;
        }
        a3 = scannerImpl.reader.peek();
        if (Constant.constant4.method912(a3)) {
            throw new ConstructorException("while scanning a tag", a2, "expected ' ', but found '" + a3 + "' (" + a3 + ")", a.reader.getMark());
        }
        TagTuple a8 = new TagTuple(a4, a5);
        Mark a9 = a.reader.getMark();
        return new TagToken(a8, a2, a9);
    }

    /*
     * WARNING - void declaration
     */
    private Token scanAnchor(boolean a) {
        void a2;
        ScannerImpl a3;
        ScannerImpl scannerImpl = a3;
        Mark a4 = scannerImpl.reader.getMark();
        String string = scannerImpl.reader.peek() == '*' ? "alias" : "anchor";
        ScannerImpl scannerImpl2 = a3;
        scannerImpl2.reader.<clinit>2();
        int a5 = 0;
        char a6 = scannerImpl2.reader.peek(a5);
        while (Constant.constant8.method913(a6)) {
            a6 = a3.reader.peek(++a5);
        }
        if (a5 == 0) {
            throw new ConstructorException(new StringBuilder().insert(0, "while scanning an ").append((String)a2).toString(), a4, "expected alphabetic or numeric character, but found " + a6, a3.reader.getMark());
        }
        ScannerImpl scannerImpl3 = a3;
        String a7 = scannerImpl3.reader.prefix(a5);
        a6 = scannerImpl3.reader.peek();
        if (Constant.constant7.method914(a6, "?:,]}%@`")) {
            throw new ConstructorException(new StringBuilder().insert(0, "while scanning an ").append((String)a2).toString(), a4, "expected alphabetic or numeric character, but found " + a6 + "(" + a3.reader.peek() + ")", a3.reader.getMark());
        }
        Mark a8 = a3.reader.getMark();
        if (a) {
            AnchorToken a9 = new AnchorToken(a7, a4, a8);
            return a9;
        }
        AliasToken a10 = new AliasToken(a7, a4, a8);
        return a10;
    }

    private void fetchAlias() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        a.scanToNextToken();
        scannerImpl.done = false;
        Token a2 = scannerImpl.scanAnchor(false);
        scannerImpl.tokens.add(a2);
    }

    private boolean checkKey() {
        ScannerImpl a;
        if (a.reader.getIndex() == 0) {
            return true;
        }
        return false;
    }

    private String scanBlockScalarIgnoredLine(Mark a) {
        ScannerImpl a2;
        ScannerImpl scannerImpl = a2;
        String a3 = scannerImpl.scanUriEscapes("directive", a);
        char a4 = scannerImpl.reader.peek();
        if (a4 != ' ') {
            throw new ConstructorException("while scanning a directive", a, "expected ' ', but found " + a2.reader.peek() + "(" + a4 + ")", a2.reader.getMark());
        }
        return a3;
    }

    public Token scanPlain() {
        ScannerImpl a;
        if (!a.tokens.isEmpty()) {
            ScannerImpl scannerImpl = a;
            ++scannerImpl.tokensTaken;
            return (Token)scannerImpl.tokens.remove(0);
        }
        return null;
    }

    private void fetchAnchor() {
        ScannerImpl a;
        a.fetchFlowCollectionEnd(false);
    }

    private void fetchTag() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        SimpleKey a2 = (SimpleKey)scannerImpl.ESCAPE_REPLACEMENTS.remove(scannerImpl.indent);
        if (a2 != null && a2.isRequired()) {
            throw new ConstructorException("while scanning a simple key", a2.getMark(), "could not find expected ':'", a.reader.getMark());
        }
    }

    static {
        NOT_HEXA = Pattern.compile("[^0-9A-Fa-f]");
        possibleSimpleKeys = new HashMap();
        ESCAPE_CODES = new HashMap();
        possibleSimpleKeys.put(Character.valueOf('0'), "\u0000");
        possibleSimpleKeys.put(Character.valueOf('a'), "\u0007");
        possibleSimpleKeys.put(Character.valueOf('b'), "\b");
        possibleSimpleKeys.put(Character.valueOf('t'), "\t");
        possibleSimpleKeys.put(Character.valueOf('n'), "\n");
        possibleSimpleKeys.put(Character.valueOf('v'), "\u000b");
        possibleSimpleKeys.put(Character.valueOf('f'), "\f");
        possibleSimpleKeys.put(Character.valueOf('r'), "\r");
        possibleSimpleKeys.put(Character.valueOf('e'), "\u001b");
        possibleSimpleKeys.put(Character.valueOf(' '), " ");
        possibleSimpleKeys.put(Character.valueOf('\"'), "\"");
        possibleSimpleKeys.put(Character.valueOf('\\'), "\\");
        possibleSimpleKeys.put(Character.valueOf('N'), "\u0085");
        possibleSimpleKeys.put(Character.valueOf('_'), "\u00a0");
        possibleSimpleKeys.put(Character.valueOf('L'), "\u2028");
        possibleSimpleKeys.put(Character.valueOf('P'), "\u2029");
        ESCAPE_CODES.put(Character.valueOf('x'), 2);
        ESCAPE_CODES.put(Character.valueOf('u'), 4);
        ESCAPE_CODES.put(Character.valueOf('U'), 8);
    }

    private void fetchFlowScalar(char c) {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        a.scanToNextToken();
        scannerImpl.done = false;
        Token a2 = scannerImpl.scanFlowScalar(c);
        scannerImpl.tokens.add(a2);
    }

    private void fetchFolded() {
        ScannerImpl a;
        a.fetchFlowScalar('\'');
    }

    private String scanFlowScalarSpaces(Mark a) {
        StringBuilder a2 = new StringBuilder();
        while (true) {
            ScannerImpl a3;
            String a4 = a3.reader.prefixForward(3);
            if ("---".equals(a4) || "...".equals(a4)) {
                if (Constant.constant7.method913(a3.reader.peek(3))) {
                    throw new ConstructorException("while scanning a quoted scalar", a, "found unexpected document separator", a3.reader.getMark());
                }
            }
            while (true) {
                if (" \t".indexOf(a3.reader.peek()) == -1) break;
                a3.reader.<clinit>2();
            }
            String a5 = a3.scanLineBreak();
            if (a5.length() == 0) break;
            a2.append(a5);
        }
        return a2.toString();
    }

    private void fetchSingle() {
        Mark a;
        ScannerImpl a2;
        ScannerImpl scannerImpl = a2;
        Mark mark = a = scannerImpl.reader.getMark();
        FlowEntryToken a3 = new FlowEntryToken(mark, mark);
        scannerImpl.tokens.add(a3);
    }

    private void fetchDouble() {
        ScannerImpl a;
        ScannerImpl scannerImpl = a;
        a.scanToNextToken();
        scannerImpl.done = false;
        Token a2 = scannerImpl.scanAnchor(true);
        scannerImpl.tokens.add(a2);
    }

    /*
     * WARNING - void declaration
     */
    private List scanTagDirectiveValue(Mark a) {
        void a2;
        ScannerImpl a3;
        ScannerImpl scannerImpl = a3;
        while (true) {
            if (scannerImpl.reader.peek() != ' ') break;
            ScannerImpl scannerImpl2 = a3;
            scannerImpl = scannerImpl2;
            scannerImpl2.reader.<clinit>2();
        }
        ScannerImpl scannerImpl3 = a3;
        ScannerImpl scannerImpl4 = scannerImpl3;
        String a4 = scannerImpl3.scanBlockScalarIgnoredLine(a);
        while (true) {
            if (scannerImpl4.reader.peek() != ' ') break;
            ScannerImpl scannerImpl5 = a3;
            scannerImpl4 = scannerImpl5;
            scannerImpl5.reader.<clinit>2();
        }
        String a5 = a3.scanDirectiveName(a);
        ArrayList<String> arrayList = new ArrayList<String>(2);
        void v5 = a2;
        arrayList.add(a4);
        v5.add(a5);
        return v5;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void fetchPlain() {
        char c;
        String a;
        ScannerImpl a2;
        block24: {
            ScannerImpl scannerImpl = a2;
            scannerImpl.fetchKey();
            scannerImpl.fetchDirective();
            scannerImpl.unwindIndent(scannerImpl.reader.getIndex());
            char a3 = scannerImpl.reader.peek();
            switch (a3) {
                case '\u0000': {
                    a2.stalePossibleSimpleKeys();
                    return;
                }
                case '%': {
                    if (!a2.checkKey()) break;
                    a2.fetchBlockEntry();
                    return;
                }
                case '-': {
                    if (a2.checkPlain()) {
                        a2.fetchDocumentStart();
                        return;
                    }
                    if (!a2.checkDirective()) break;
                    a2.fetchFlowMappingStart();
                    return;
                }
                case '.': {
                    if (!a2.checkDocumentStart()) break;
                    a2.removePossibleSimpleKey();
                    return;
                }
                case '[': {
                    a2.fetchAnchor();
                    return;
                }
                case '{': {
                    a2.fetchFlowSequenceStart();
                    return;
                }
                case ']': {
                    a2.fetchFlowMappingEnd();
                    return;
                }
                case '}': {
                    a2.fetchDocumentEnd();
                    return;
                }
                case ',': {
                    a2.fetchFlowSequenceEnd();
                    return;
                }
                case '?': {
                    if (!a2.checkValue()) break;
                    a2.fetchValue();
                    return;
                }
                case ':': {
                    if (!a2.checkDocumentEnd()) break;
                    a2.<clinit>2();
                    return;
                }
                case '*': {
                    a2.fetchAlias();
                    return;
                }
                case '&': {
                    a2.fetchDouble();
                    return;
                }
                case '!': {
                    a2.savePossibleSimpleKey();
                    return;
                }
                case '|': {
                    if (a2.indent != 0) break;
                    a2.fetchStreamStart();
                    return;
                }
                case '>': {
                    if (a2.indent != 0) break;
                    a2.fetchFlowEntry();
                    return;
                }
                case '\'': {
                    a2.fetchFolded();
                    return;
                }
                case '\"': {
                    a2.fetchMoreTokens();
                    return;
                }
            }
            if (a2.needMoreTokens()) {
                a2.fetchStreamEnd();
                return;
            }
            a = String.valueOf(a3);
            for (Character a4 : possibleSimpleKeys.keySet()) {
                if (!((String)possibleSimpleKeys.get(a4)).equals(a)) continue;
                a = new StringBuilder().insert(0, "\\").append(a4).toString();
                c = a3;
                break block24;
            }
            c = a3;
        }
        if (c == '\t') {
            a = new StringBuilder().insert(0, a).append("(TAB)").toString();
        }
        Object[] objectArray = new Object[2];
        objectArray[0] = a;
        objectArray[1] = a;
        String a5 = String.format("found character '%s' that cannot start any token. (Do not use %s for indentation)", objectArray);
        throw new ConstructorException("while scanning for the next token", null, a5, a2.reader.getMark());
    }

    private boolean checkValue() {
        ScannerImpl a;
        if (a.indent != 0) {
            return true;
        }
        return Constant.constant7.method913(a.reader.peek(1));
    }

    private String scanFlowScalarBreaks(Mark a) {
        ScannerImpl a2;
        int a3 = 0;
        ScannerImpl scannerImpl = a2;
        while (true) {
            if (scannerImpl.reader.peek(a3) != ' ') break;
            scannerImpl = a2;
            ++a3;
        }
        if (a3 > 0) {
            a2.reader.forward(a3);
        }
        if (a2.reader.peek() == '#') {
            a3 = 0;
            while (Constant.constant6.method912(a2.reader.peek(a3))) {
                ++a3;
            }
            if (a3 > 0) {
                a2.reader.forward(a3);
            }
        }
        ScannerImpl scannerImpl2 = a2;
        char a4 = scannerImpl2.reader.peek();
        String a5 = scannerImpl2.scanLineBreak();
        if (a5.length() == 0 && a4 != '\u0000') {
            throw new ConstructorException("while scanning a block scalar", a, "expected a comment or a line break, but found " + a4, a2.reader.getMark());
        }
        return a5;
    }

    /*
     * Unable to fully structure code
     */
    private void scanToNextToken() {
        if (a.indent != 0) ** GOTO lbl-1000
        v0 = a;
        if (v0.flowLevel == v0.reader.getIndex()) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        a = v1;
        if (a.done) ** GOTO lbl17
        if (!a) {
            v2 = a;
        } else {
            throw new YAMLException("A simple key is required only if it is the first token in the current line");
lbl17:
            // 1 sources

            v2 = a;
        }
        if (v2.done) {
            v3 = a;
            v3.fetchTag();
            v4 = a;
            a = v3.tokensTaken + v4.tokens.size();
            a = new SimpleKey(a, a, a.reader.getLine(), a.reader.getColumn(), a.reader.getIndex(), a.reader.getMark());
            v4.ESCAPE_REPLACEMENTS.put(a.indent, a);
        }
    }

    private void <clinit>2() {
        Mark a;
        ScannerImpl scannerImpl;
        ScannerImpl a2;
        ScannerImpl scannerImpl2 = a2;
        SimpleKey a3 = (SimpleKey)scannerImpl2.ESCAPE_REPLACEMENTS.remove(scannerImpl2.indent);
        if (a3 != null) {
            ScannerImpl scannerImpl3 = a2;
            a2.tokens.add(a3.getLine() - scannerImpl3.tokensTaken, new FlowMappingEndToken(a3.getMark(), a3.getMark()));
            if (scannerImpl3.indent == 0 && a2.addIndent(a3.getIndex())) {
                a2.tokens.add(a3.getLine() - a2.tokensTaken, new CommentToken(a3.getMark(), a3.getMark()));
            }
            scannerImpl = a2;
            a2.done = false;
        } else {
            if (a2.indent == 0 && !a2.done) {
                throw new ConstructorException(null, null, "mapping values are not allowed here", a2.reader.getMark());
            }
            if (a2.indent == 0) {
                ScannerImpl scannerImpl4 = a2;
                if (scannerImpl4.addIndent(scannerImpl4.reader.getIndex())) {
                    ScannerImpl scannerImpl5 = a2;
                    Mark mark = a = scannerImpl5.reader.getMark();
                    scannerImpl5.tokens.add(new CommentToken(mark, mark));
                }
            }
            a2.done = a2.indent == 0;
            ScannerImpl scannerImpl6 = a2;
            scannerImpl = scannerImpl6;
            scannerImpl6.fetchTag();
        }
        a = scannerImpl.reader.getMark();
        ScannerImpl scannerImpl7 = a2;
        scannerImpl7.reader.<clinit>2();
        Mark a4 = scannerImpl7.reader.getMark();
        StreamStartToken a5 = new StreamStartToken(a, a4);
        scannerImpl7.tokens.add(a5);
    }

    private boolean checkPlain() {
        ScannerImpl a;
        if (a.reader.getIndex() == 0) {
            if ("---".equals(a.reader.prefixForward(3))) {
                if (Constant.constant7.method913(a.reader.peek(3))) {
                    return true;
                }
            }
        }
        return false;
    }
}

