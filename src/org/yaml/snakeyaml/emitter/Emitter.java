/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.regex.Pattern;
import net.minecraft.client.renderer.texture.IIconCreator;
import org.yaml.snakeyaml.DumperOptions;
import org.yaml.snakeyaml.DumperOptions$Version;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFirstBlockSequenceItem;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFirstDocumentStart;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFirstFlowMappingKey;
import org.yaml.snakeyaml.emitter.Emitter$ExpectFirstFlowSequenceItem;
import org.yaml.snakeyaml.emitter.Emitter$ExpectStreamStart;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.emitter.ScalarAnalysis;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.CollectionEndEvent;
import org.yaml.snakeyaml.events.CollectionStartEvent;
import org.yaml.snakeyaml.events.DocumentEndEvent;
import org.yaml.snakeyaml.events.DocumentStartEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.NodeEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.events.SequenceStartEvent;
import org.yaml.snakeyaml.events.StreamStartEvent;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Constant;
import org.yaml.snakeyaml.serializer.SerializerException;
import org.yaml.snakeyaml.util.ArrayStack;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class Emitter
implements IIconCreator {
    private boolean rootContext;
    private ScalarAnalysis analysis;
    private int MIN_INDENT;
    private int MAX_INDENT;
    private Integer indent;
    public static final int flowLevel = 10;
    private Map ESCAPE_REPLACEMENTS;
    private boolean mappingContext;
    private static final char[] SPACE;
    private Boolean canonical;
    private String preparedAnchor;
    private int column;
    private boolean simpleKeyContext;
    private int bestIndent;
    private boolean whitespace;
    private final Queue events;
    private boolean indention;
    private boolean openEnded;
    private EmitterState state;
    private static final Pattern HANDLE_FORMAT;
    public static final int indicatorIndent = 1;
    private static final Map DEFAULT_TAG_PREFIXES;
    private Character style;
    private char[] bestLineBreak;
    private String preparedTag;
    private final ArrayStack states;
    private Boolean prettyFlow;
    private int bestWidth;
    private static final Map tagPrefixes;
    private Event event;
    private boolean allowUnicode;
    private final Writer stream;
    private static final Pattern ANCHOR_FORMAT;
    private boolean splitLines;
    private final ArrayStack indents;

    public static boolean access$400(Emitter a) {
        return a.whitespace;
    }

    public static String prepareTagHandle(String a) {
        if (a.length() == 0) {
            throw new SerializerException("anchor must not be empty");
        }
        if (!HANDLE_FORMAT.matcher(a).matches()) {
            throw new SerializerException(new StringBuilder().insert(0, "invalid character in the anchor: ").append(a).toString());
        }
        return a;
    }

    public static String access$800(Emitter a, String a2) {
        return a.determineBlockHints(a2);
    }

    /*
     * WARNING - void declaration
     */
    public Emitter(Writer writer, DumperOptions dumperOptions) {
        void a;
        void a2;
        Emitter a3;
        Emitter emitter = a3;
        void v1 = a2;
        Emitter emitter2 = a3;
        Emitter emitter3 = a3;
        Emitter emitter4 = a3;
        Emitter emitter5 = a3;
        Emitter emitter6 = a3;
        Emitter emitter7 = a3;
        a3.stream = a;
        Emitter emitter8 = a3;
        emitter7.states = new ArrayStack(100);
        Emitter emitter9 = a3;
        emitter8.state = new Emitter$ExpectStreamStart(a3, null);
        Emitter emitter10 = a3;
        emitter7.events = new ArrayBlockingQueue(100);
        emitter6.event = null;
        Emitter emitter11 = a3;
        emitter6.indents = new ArrayStack(10);
        emitter6.indent = null;
        emitter5.column = 0;
        emitter5.rootContext = false;
        emitter4.splitLines = false;
        emitter4.bestWidth = 0;
        emitter3.openEnded = true;
        emitter3.simpleKeyContext = true;
        emitter2.whitespace = false;
        emitter2.prettyFlow = a2.isFlag6();
        a3.canonical = v1.method1748();
        emitter.allowUnicode = v1.isFlag4();
        emitter.MAX_INDENT = 2;
        if (dumperOptions.getIntValue2() > 1) {
            if (a2.getIntValue2() < 10) {
                a3.MAX_INDENT = a2.getIntValue2();
            }
        }
        a3.MIN_INDENT = a2.getIntValue3();
        a3.bestIndent = 80;
        if (a2.getIntValue() > a3.MAX_INDENT * 2) {
            a3.bestIndent = a2.getIntValue();
        }
        Emitter emitter12 = a3;
        Emitter emitter13 = a3;
        void v14 = a2;
        a3.bestLineBreak = v14.getDumperOptions$LineBreak().getString().toCharArray();
        emitter13.mappingContext = v14.isFlag5();
        Emitter emitter14 = a3;
        emitter13.ESCAPE_REPLACEMENTS = new LinkedHashMap();
        emitter13.preparedTag = null;
        emitter12.preparedAnchor = null;
        emitter12.analysis = null;
        a3.style = null;
    }

    public void expectAlias() throws IOException {
        Emitter a;
        a.processScalar();
    }

    public void expectScalar() throws IOException {
        int a;
        Emitter emitter;
        Emitter a2;
        if (a2.indent != null) {
            Emitter emitter2 = a2;
            emitter = emitter2;
            a = emitter2.indent;
        } else {
            a = 0;
            emitter = a2;
        }
        if (!emitter.simpleKeyContext || a2.bestWidth > a || a2.bestWidth == a && !a2.openEnded) {
            a2.writeVersionDirective(null);
        }
        a2.writeWhitespace(a - a2.bestWidth);
    }

    public static ArrayStack access$1500(Emitter a) {
        return a.states;
    }

    public static int access$2010(Emitter a) {
        int n = a.column;
        a.column = n - 1;
        return n;
    }

    private boolean needMoreEvents() {
        Emitter a;
        if (a.events.isEmpty()) {
            return true;
        }
        Event a2 = (Event)a.events.peek();
        if (a2 instanceof DocumentStartEvent) {
            return a.needEvents(1);
        }
        if (a2 instanceof SequenceStartEvent) {
            return a.needEvents(2);
        }
        if (a2 instanceof MappingStartEvent) {
            return a.needEvents(3);
        }
        return false;
    }

    public static EmitterState access$202(Emitter a, EmitterState a2) {
        a.state = a2;
        return a.state;
    }

    public static Boolean access$1000(Emitter a) {
        return a.canonical;
    }

    /*
     * WARNING - void declaration
     */
    private void writeSingleQuoted(String a, boolean a2) throws IOException {
        int a3;
        Emitter a4;
        a4.writeIndicator("\"", true, 0 != 0, false);
        int a5 = 0;
        int n = a3 = 0;
        while (n <= a.length()) {
            Character a6;
            block25: {
                block24: {
                    a6 = null;
                    if (a3 < a.length()) {
                        a6 = Character.valueOf(a.charAt(a3));
                    }
                    if (a6 == null) break block24;
                    if ("\"\\\u0085\u2028\u2029\ufeff".indexOf(a6.charValue()) != -1) break block24;
                    if (' ' > a6.charValue()) break block24;
                    if (a6.charValue() <= '~') break block25;
                }
                if (a5 < a3) {
                    void a7;
                    int n2 = a3 - a5;
                    Emitter emitter = a4;
                    emitter.bestWidth += a7;
                    emitter.stream.write(a, a5, (int)a7);
                    a5 = a3;
                }
                if (a6 != null) {
                    Emitter emitter;
                    String a8;
                    if (tagPrefixes.containsKey(a6)) {
                        a8 = new StringBuilder().insert(0, "\\").append((String)tagPrefixes.get(a6)).toString();
                        emitter = a4;
                    } else if (!a4.allowUnicode || !StreamReader.isPrintable(a6.charValue())) {
                        Object a9;
                        if (a6.charValue() <= '\u00ff') {
                            a9 = new StringBuilder().insert(0, "0").append(Integer.toString(a6.charValue(), 16)).toString();
                            String string = a9;
                            a8 = new StringBuilder().insert(0, "\\x").append(string.substring(string.length() - 2)).toString();
                            emitter = a4;
                        } else if (a6.charValue() >= '\ud800' && a6.charValue() <= '\udbff') {
                            if (a3 + 1 < a.length()) {
                                String a10;
                                a9 = Character.valueOf(a.charAt(++a3));
                                String string = a10 = new StringBuilder().insert(0, "000").append(Long.toHexString(Character.toCodePoint(a6.charValue(), ((Character)a9).charValue()))).toString();
                                a8 = new StringBuilder().insert(0, "\\U").append(string.substring(string.length() - 8)).toString();
                                emitter = a4;
                            } else {
                                Object object = a9 = new StringBuilder().insert(0, "000").append(Integer.toString(a6.charValue(), 16)).toString();
                                a8 = new StringBuilder().insert(0, "\\u").append(((String)object).substring(((String)object).length() - 4)).toString();
                                emitter = a4;
                            }
                        } else {
                            Object object = a9 = new StringBuilder().insert(0, "000").append(Integer.toString(a6.charValue(), 16)).toString();
                            a8 = new StringBuilder().insert(0, "\\u").append(((String)object).substring(((String)object).length() - 4)).toString();
                            emitter = a4;
                        }
                    } else {
                        a8 = String.valueOf(a6);
                        emitter = a4;
                    }
                    emitter.bestWidth += a8.length();
                    a4.stream.write(a8);
                    a5 = a3 + 1;
                }
            }
            if (0 < a3) {
                if (a3 < a.length() - 1) {
                    if ((a6.charValue() == ' ' || a5 >= a3) && a4.bestWidth + (a3 - a5) > a4.bestIndent && a2) {
                        int n3;
                        String a8;
                        if (a5 >= a3) {
                            a8 = "\\";
                            n3 = a5;
                        } else {
                            a8 = new StringBuilder().insert(0, a.substring(a5, a3)).append("\\").toString();
                            n3 = a5;
                        }
                        if (n3 < a3) {
                            a5 = a3;
                        }
                        Emitter emitter = a4;
                        a4.bestWidth += a8.length();
                        emitter.stream.write(a8);
                        emitter.expectScalar();
                        emitter.openEnded = false;
                        a4.simpleKeyContext = false;
                        if (a.charAt(a5) == ' ') {
                            a8 = "\\";
                            Emitter emitter2 = a4;
                            emitter2.bestWidth += a8.length();
                            emitter2.stream.write(a8);
                        }
                    }
                }
            }
            n = ++a3;
        }
        a4.writeIndicator("\"", false, false, false);
    }

    private void expectFlowSequence() throws IOException {
        Emitter a;
        Emitter emitter = a;
        a.writeIndicator("[", true, true, false);
        ++emitter.column;
        emitter.increaseIndent(true, false);
        if (emitter.canonical.booleanValue()) {
            a.expectScalar();
        }
        a.state = new Emitter$ExpectFirstFlowSequenceItem(a, null);
    }

    private boolean checkEmptySequence() {
        Emitter a;
        if (!(a.event instanceof DocumentStartEvent) || a.events.isEmpty()) {
            return false;
        }
        Event a2 = (Event)a.events.peek();
        if (a2 instanceof ScalarEvent) {
            ScalarEvent a3 = (ScalarEvent)a2;
            if (a3.getArguments() == null && a3.getValue() == null && a3.getImplicit() != null && a3.getArguments().length() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean checkEmptyMapping() {
        Emitter a;
        if (a.event instanceof MappingStartEvent && !a.events.isEmpty() && a.events.peek() instanceof SequenceEndEvent) {
            return true;
        }
        return false;
    }

    private String prepareTagPrefix(String a) {
        if (a.length() == 0) {
            throw new SerializerException("tag prefix must not be empty");
        }
        StringBuilder a2 = new StringBuilder();
        int a3 = 0;
        int a4 = 0;
        if (a.charAt(0) == '!') {
            a4 = 1;
        }
        int n = a4;
        while (n < a.length()) {
            n = ++a4;
        }
        if (a3 < a4) {
            a2.append(a.substring(a3, a4));
        }
        return a2.toString();
    }

    public static ArrayStack access$1900(Emitter a) {
        return a.indents;
    }

    public static boolean access$1100(Emitter a) {
        return a.mappingContext;
    }

    private boolean checkEmptyDocument() {
        String string;
        Emitter a;
        int a2 = 0;
        if (a.event instanceof NodeEvent && ((NodeEvent)a.event).getArguments() != null) {
            if (a.preparedTag == null) {
                a.preparedTag = Emitter.prepareTagHandle(((NodeEvent)a.event).getArguments());
            }
            a2 += a.preparedTag.length();
        }
        String a3 = null;
        if (a.event instanceof ScalarEvent) {
            string = a3 = ((ScalarEvent)a.event).getValue();
        } else {
            if (a.event instanceof CollectionStartEvent) {
                a3 = ((CollectionStartEvent)a.event).getTag();
            }
            string = a3;
        }
        if (string != null) {
            if (a.preparedAnchor == null) {
                a.preparedAnchor = a.prepareAnchor(a3);
            }
            a2 += a.preparedAnchor.length();
        }
        if (a.event instanceof ScalarEvent) {
            if (a.analysis == null) {
                Emitter emitter = a;
                emitter.analysis = emitter.analyzeScalar(((ScalarEvent)emitter.event).getArguments());
            }
            a2 += a.analysis.scalar.length();
        }
        if (a2 < 128 && (a.event instanceof AliasEvent || a.event instanceof ScalarEvent && !a.analysis.allowFlowPlain && !a.analysis.allowSingleQuoted || a.checkSimpleKey() || a.checkEmptyMapping())) {
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public void writeDoubleQuoted(String a, boolean a) throws IOException {
        if (a.indention) {
            a.whitespace = true;
        }
        if (a.length() == 0) {
            return;
        }
        if (!a.openEnded) {
            v0 = a;
            ++v0.bestWidth;
            v0.stream.write(Emitter.SPACE);
        }
        a.openEnded = false;
        a.simpleKeyContext = false;
        a = false;
        a = false;
        a = 0;
        v1 = a = 0;
        while (v1 <= a.length()) {
            block15: {
                block14: {
                    block16: {
                        block13: {
                            a = '\u0000';
                            if (a < a.length()) {
                                a = a.charAt(a);
                            }
                            if (!a) break block13;
                            if (a == ' ') break block14;
                            if (a + 1 != a) ** GOTO lbl-1000
                            v2 = a;
                            if (v2.bestWidth > v2.bestIndent && a) {
                                v3 = a;
                                v4 = a;
                                a.expectScalar();
                                v4.openEnded = false;
                                v4.simpleKeyContext = false;
                            } else lbl-1000:
                            // 2 sources

                            {
                                var8_8 = a - a;
                                v3 = a;
                                v5 = a;
                                v5.bestWidth += a;
                                v5.stream.write(a, a, a);
                            }
                            a = v3;
                            v6 = a;
                            break block15;
                        }
                        if (!a) break block16;
                        if (!Constant.constant3.method912(a)) break block14;
                        if (a.charAt(a) == '\n') {
                            a.writeVersionDirective(null);
                        }
                        a = a.substring(a, a);
                        a = a.toCharArray();
                        a = a.length;
                        v7 = a = 0;
                        while (v7 < a) {
                            a = a[a];
                            if (a == '\n') {
                                a.writeVersionDirective(null);
                            } else {
                                a.writeVersionDirective(String.valueOf(a));
                            }
                            v7 = ++a;
                        }
                        a.expectScalar();
                        a.openEnded = false;
                        a.simpleKeyContext = false;
                        a = a;
                        v6 = a;
                        break block15;
                    }
                    if (a == '\u0000' || Constant.constant3.method913(a)) {
                        a = a - a;
                        v8 = a;
                        v8.bestWidth += a;
                        v8.stream.write(a, a, a);
                        a = a;
                    }
                }
                v6 = a;
            }
            if (v6 != '\u0000') {
                a = a == ' ';
                a = Constant.constant3.method913(a);
            }
            v1 = ++a;
        }
    }

    /*
     * Unable to fully structure code
     */
    private ScalarAnalysis analyzeScalar(String a) {
        if (a.length() == 0) {
            return new ScalarAnalysis(a, true, false, false, true, true, false);
        }
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        a = false;
        if (a.startsWith("---") || a.startsWith("...")) {
            a = true;
            a = true;
        }
        a = true;
        if (a.length() == 1) ** GOTO lbl-1000
        if (Constant.constant7.method913(a.charAt(1))) lbl-1000:
        // 2 sources

        {
            v0 = true;
        } else {
            v0 = false;
        }
        a = v0;
        a = false;
        a = false;
        v1 = a = 0;
        while (v1 < a.length()) {
            block44: {
                block40: {
                    block43: {
                        block42: {
                            block41: {
                                block39: {
                                    block36: {
                                        block38: {
                                            block37: {
                                                a = a.charAt(a);
                                                if (a != 0) break block36;
                                                if ("#,[]{}&*!|>'\"%@`".indexOf(a) != -1) {
                                                    a = true;
                                                    a = true;
                                                }
                                                if (a == '?') break block37;
                                                if (a != ':') break block38;
                                            }
                                            a = true;
                                            if (a) {
                                                a = true;
                                            }
                                        }
                                        if (a == '-' && a) {
                                            a = true;
                                            a = true;
                                        }
                                        break block39;
                                    }
                                    if (",?[]{}".indexOf(a) != -1) {
                                        a = true;
                                    }
                                    if (a == ':') {
                                        a = true;
                                        if (a) {
                                            a = true;
                                        }
                                    }
                                    if (a == '#' && a) {
                                        a = true;
                                        a = true;
                                    }
                                }
                                v2 = Constant.constant3.method913(a);
                                a = (char)v2;
                                if (v2) {
                                    a = true;
                                }
                                if (a == '\n') break block40;
                                if (' ' > a) break block41;
                                if (a <= '~') break block40;
                            }
                            if (a == '\u0085') break block42;
                            if (('\u00a0' > a || a > '\ud7ff') && (57344 > a || a > 65533)) break block43;
                        }
                        if (a == '\ufeff') break block43;
                        if (a.allowUnicode) break block40;
                        a = true;
                        v3 = a;
                        break block44;
                    }
                    a = true;
                }
                v3 = a;
            }
            if (v3 == ' ') {
                if (a == 0) {
                    a = true;
                }
                if (a == a.length() - 1) {
                    a = true;
                }
                if (a) {
                    a = true;
                }
                a = true;
                a = false;
            } else if (a != '\u0000') {
                if (a == 0) {
                    a = true;
                }
                if (a == a.length() - 1) {
                    a = true;
                }
                if (a) {
                    a = true;
                }
                a = false;
                a = true;
            } else {
                a = false;
                a = false;
            }
            a = Constant.constant5.method913(a) || a != '\u0000';
            if (++a + 1 >= a.length()) ** GOTO lbl-1000
            if (Constant.constant5.method913(a.charAt(a + 1)) || a != '\u0000') lbl-1000:
            // 2 sources

            {
                v4 = true;
            } else {
                v4 = false;
            }
            a = v4;
            v1 = a;
        }
        a = '\u0001';
        a = '\u0001';
        a = '\u0001';
        a = '\u0001';
        if (a || a || a || a) {
            a = '\u0000';
            a = '\u0000';
        }
        if (a) {
            a = '\u0000';
        }
        if (a) {
            a = '\u0000';
            a = '\u0000';
            a = '\u0000';
        }
        if (a || a) {
            a = '\u0000';
            a = '\u0000';
            a = '\u0000';
            a = '\u0000';
        }
        if (a) {
            a = '\u0000';
        }
        if (a) {
            a = '\u0000';
        }
        if (a) {
            a = '\u0000';
        }
        return new ScalarAnalysis(a, false, a, (boolean)a, (boolean)a, (boolean)a, (boolean)a);
    }

    private void expectFlowMapping() throws IOException {
        Emitter a;
        String a2 = null;
        if (a.event instanceof ScalarEvent) {
            ScalarEvent a3 = (ScalarEvent)a.event;
            a2 = a3.getValue();
            if (a.style == null) {
                a.style = a.chooseScalarStyle();
            }
            if ((!a.prettyFlow.booleanValue() || a2 == null) && (a.style == null && a3.getImplicit().bothFalse() || a.style != null && a3.getImplicit().canOmitTagInPlainScalar())) {
                a.preparedAnchor = null;
                return;
            }
            if (a3.getImplicit().bothFalse() && a2 == null) {
                a2 = "!";
                a.preparedAnchor = null;
            }
        } else {
            CollectionStartEvent a4 = (CollectionStartEvent)a.event;
            a2 = a4.getTag();
            if ((!a.prettyFlow.booleanValue() || a2 == null) && a4.getImplicit()) {
                a.preparedAnchor = null;
                return;
            }
        }
        if (a2 == null) {
            throw new SerializerException("tag is not specified");
        }
        if (a.preparedAnchor == null) {
            a.preparedAnchor = a.prepareAnchor(a2);
        }
        Emitter emitter = a;
        emitter.writeIndicator(emitter.preparedAnchor, true, false, false);
        a.preparedAnchor = null;
    }

    public static boolean access$2300(Emitter a) {
        return a.checkEmptySequence();
    }

    public void emit(Event a) throws IOException {
        Emitter a2;
        Emitter emitter = a2;
        Emitter emitter2 = emitter;
        emitter.events.add(a);
        while (!emitter2.needMoreEvents()) {
            a2.event = (Event)a2.events.poll();
            Emitter emitter3 = a2;
            emitter2 = emitter3;
            emitter3.state.expect();
            emitter3.event = null;
        }
    }

    private void writeWhitespace(int a) throws IOException {
        Emitter a2;
        int a3;
        if (a <= 0) {
            return;
        }
        a2.openEnded = true;
        char[] a4 = new char[a];
        int n = a3 = 0;
        while (n < a4.length) {
            a4[a3++] = 32;
            n = a3;
        }
        Emitter emitter = a2;
        emitter.bestWidth += a;
        emitter.stream.write(a4);
    }

    private boolean needEvents(int a) {
        Emitter a2;
        int a3 = 0;
        Iterator a4 = a2.events.iterator();
        a4.next();
        while (a4.hasNext()) {
            int n;
            Event a5 = (Event)a4.next();
            if (a5 instanceof DocumentStartEvent || a5 instanceof CollectionStartEvent) {
                n = ++a3;
            } else if (a5 instanceof DocumentEndEvent || a5 instanceof CollectionEndEvent) {
                n = --a3;
            } else {
                if (a5 instanceof StreamStartEvent) {
                    a3 = -1;
                }
                n = a3;
            }
            if (n >= 0) continue;
            return false;
        }
        if (a2.events.size() < a + 1) {
            return true;
        }
        return false;
    }

    private Character chooseScalarStyle() {
        block19: {
            Emitter a;
            block18: {
                ScalarEvent a2;
                block16: {
                    block17: {
                        block15: {
                            block14: {
                                block13: {
                                    a2 = (ScalarEvent)a.event;
                                    if (a.analysis == null) {
                                        a.analysis = a.analyzeScalar(a2.getArguments());
                                    }
                                    if (a2.getStyle() == null) break block13;
                                    if (a2.getStyle().charValue() == '\"') break block14;
                                }
                                if (!a.prettyFlow.booleanValue()) break block15;
                            }
                            return Character.valueOf('\"');
                        }
                        if (a2.getStyle() == null && a2.getImplicit().bothFalse() && (!a.splitLines || !a.analysis.allowFlowPlain && !a.analysis.allowSingleQuoted) && (a.column != 0 && a.analysis.allowBlock || a.column == 0 && a.analysis.empty)) {
                            return null;
                        }
                        if (a2.getStyle() == null) break block16;
                        if (a2.getStyle().charValue() == '|') break block17;
                        if (a2.getStyle().charValue() != '>') break block16;
                    }
                    if (a.column == 0 && !a.splitLines && a.analysis.allowBlockPlain) {
                        return a2.getStyle();
                    }
                }
                if (a2.getStyle() == null) break block18;
                if (a2.getStyle().charValue() != '\'') break block19;
            }
            if (!(!a.analysis.multiline || a.splitLines && a.analysis.allowSingleQuoted)) {
                return Character.valueOf('\'');
            }
        }
        return Character.valueOf('\"');
    }

    private void expectBlockSequence() throws IOException {
        Emitter a;
        this.increaseIndent(false, false);
        Emitter emitter = this;
        a.state = new Emitter$ExpectFirstBlockSequenceItem(a, null);
    }

    /*
     * WARNING - void declaration
     */
    public void writeTagDirective(String string, String string2) throws IOException {
        void a;
        void a2;
        Emitter a3;
        Emitter emitter = a3;
        Emitter emitter2 = a3;
        emitter2.stream.write("%TAG ");
        emitter2.stream.write((String)a2);
        emitter.stream.write(SPACE);
        emitter.stream.write((String)a);
        emitter.writeVersionDirective(null);
    }

    public static int access$2100(Emitter a) {
        return a.MIN_INDENT;
    }

    private void expectBlockMapping() throws IOException {
        Emitter a;
        if (((NodeEvent)a.event).getArguments() == null) {
            throw new SerializerException("anchor is not specified for alias");
        }
        Emitter emitter = a;
        emitter.writeLineBreak("*");
        emitter.state = (EmitterState)emitter.states.pop();
    }

    public static Map access$700() {
        return DEFAULT_TAG_PREFIXES;
    }

    /*
     * Unable to fully structure code
     */
    public void writeFolded(String var1_1, boolean var2_2) throws IOException {
        a = this.prepareTag(var1_1);
        a.writeIndicator(">" + a, true, false, false);
        if (a.length() > 0) {
            v0 = a;
            if (v0.charAt(v0.length() - 1) == '+') {
                a.whitespace = true;
            }
        }
        a.writeVersionDirective(null);
        a = true;
        a = false;
        a = true;
        a = 0;
        v1 = a = 0;
        while (v1 <= a.length()) {
            block18: {
                block17: {
                    block19: {
                        block16: {
                            a = '\u0000';
                            if (a < a.length()) {
                                a = a.charAt(a);
                            }
                            if (!a) break block16;
                            if (a != '\u0000' && !Constant.constant3.method912(a)) break block17;
                            if (!a && a != '\u0000') {
                                if (a != ' ') {
                                    if (a.charAt(a) == '\n') {
                                        a.writeVersionDirective(null);
                                    }
                                }
                            }
                            a = a == ' ';
                            a = a.substring(a, a);
                            a = a.toCharArray();
                            a = a.length;
                            v2 = a = 0;
                            while (v2 < a) {
                                a = a[a];
                                if (a == '\n') {
                                    a.writeVersionDirective(null);
                                } else {
                                    a.writeVersionDirective(String.valueOf(a));
                                }
                                v2 = ++a;
                            }
                            if (a != '\u0000') {
                                a.expectScalar();
                            }
                            a = a;
                            v3 = a;
                            break block18;
                        }
                        if (!a) break block19;
                        if (a == ' ') break block17;
                        if (a + 1 != a) ** GOTO lbl-1000
                        v4 = a;
                        if (v4.bestWidth > v4.bestIndent && a != false) {
                            v5 = a;
                            a.expectScalar();
                        } else lbl-1000:
                        // 2 sources

                        {
                            a = a - a;
                            v5 = a;
                            v6 = a;
                            v6.bestWidth += a;
                            v6.stream.write((String)a, a, a);
                        }
                        a = v5;
                        v3 = a;
                        break block18;
                    }
                    if (Constant.constant3.method915(a, "\u0000 ")) {
                        a = a - a;
                        v7 = a;
                        v7.bestWidth += a;
                        v7.stream.write((String)a, a, a);
                        if (a == '\u0000') {
                            a.writeVersionDirective(null);
                        }
                        a = a;
                    }
                }
                v3 = a;
            }
            if (v3 != '\u0000') {
                a = Constant.constant3.method913(a);
                a = a == ' ';
            }
            v1 = ++a;
        }
    }

    public static Integer access$1802(Emitter a, Integer a2) {
        a.indent = a2;
        return a.indent;
    }

    private void processTag() throws IOException {
        Emitter emitter;
        Emitter a;
        ScalarEvent a2 = (ScalarEvent)a.event;
        if (a.analysis == null) {
            a.analysis = a.analyzeScalar(a2.getArguments());
        }
        if (a.style == null) {
            a.style = a.chooseScalarStyle();
        }
        boolean a3 = !a.splitLines && a.mappingContext;
        if (a.style == null) {
            Emitter emitter2 = a;
            emitter = emitter2;
            emitter2.writeDoubleQuoted(emitter2.analysis.scalar, a3);
        } else {
            switch (a.style.charValue()) {
                case '\"': {
                    Emitter emitter3 = a;
                    while (false) {
                    }
                    emitter = emitter3;
                    emitter3.writeSingleQuoted(emitter3.analysis.scalar, a3);
                    break;
                }
                case '\'': {
                    Emitter emitter4 = a;
                    emitter = emitter4;
                    emitter4.writePlain(emitter4.analysis.scalar, a3);
                    break;
                }
                case '>': {
                    Emitter emitter5 = a;
                    emitter = emitter5;
                    emitter5.writeFolded(emitter5.analysis.scalar, a3);
                    break;
                }
                case '|': {
                    Emitter emitter6 = a;
                    emitter = emitter6;
                    emitter6.writeLiteral(emitter6.analysis.scalar);
                    break;
                }
                default: {
                    throw new YAMLException(new StringBuilder().insert(0, "Unexpected style: ").append(a.style).toString());
                }
            }
        }
        emitter.analysis = null;
        a.style = null;
    }

    public void processScalar() throws IOException {
        Emitter a;
        a.stream.flush();
    }

    public static Map access$600(Emitter a) {
        return a.ESCAPE_REPLACEMENTS;
    }

    /*
     * WARNING - void declaration
     */
    public void processAnchor(String string) throws IOException {
        void a;
        Emitter a2;
        Emitter emitter = a2;
        emitter.stream.write("%YAML ");
        emitter.stream.write((String)a);
        emitter.writeVersionDirective(null);
    }

    private String prepareTag(String a) {
        StringBuilder stringBuilder;
        block5: {
            StringBuilder a2;
            block7: {
                block6: {
                    block4: {
                        a2 = new StringBuilder();
                        if (Constant.constant3.method915(a.charAt(0), " ")) {
                            Emitter a3;
                            a2.append(a3.MAX_INDENT);
                        }
                        String string = a;
                        char a4 = string.charAt(string.length() - 1);
                        if (!Constant.constant3.method912(a4)) break block4;
                        StringBuilder stringBuilder2 = a2;
                        stringBuilder = stringBuilder2;
                        stringBuilder2.append("-");
                        break block5;
                    }
                    if (a.length() == 1) break block6;
                    String string = a;
                    if (!Constant.constant3.method913(string.charAt(string.length() - 2))) break block7;
                }
                a2.append("+");
            }
            stringBuilder = a2;
        }
        return stringBuilder.toString();
    }

    private String prepareVersion(DumperOptions$Version a) {
        if (a.major() != 1) {
            throw new SerializerException(new StringBuilder().insert(0, "unsupported YAML version: ").append((Object)a).toString());
        }
        return a.getRepresentation();
    }

    private void writeLineBreak(String a) throws IOException {
        Emitter a2;
        NodeEvent a3 = (NodeEvent)a2.event;
        if (a3.getArguments() == null) {
            a2.preparedTag = null;
            return;
        }
        if (a2.preparedTag == null) {
            a2.preparedTag = Emitter.prepareTagHandle(a3.getArguments());
        }
        Emitter emitter = a2;
        emitter.writeIndicator(new StringBuilder().insert(0, a).append(emitter.preparedTag).toString(), true, false, false);
        a2.preparedTag = null;
    }

    public static String access$500(Emitter a, DumperOptions$Version a2) {
        return a.prepareVersion(a2);
    }

    public static Map access$602(Emitter a, Map a2) {
        a.ESCAPE_REPLACEMENTS = a2;
        return a.ESCAPE_REPLACEMENTS;
    }

    /*
     * WARNING - void declaration
     */
    private void writeVersionDirective(String string) throws IOException {
        void a;
        Emitter a2;
        Emitter emitter = a2;
        a2.openEnded = true;
        emitter.simpleKeyContext = true;
        emitter.bestWidth = 0;
        if (string == null) {
            Emitter emitter2 = a2;
            emitter2.stream.write(emitter2.bestLineBreak);
            return;
        }
        a2.stream.write((String)a);
    }

    public static Event access$100(Emitter a) {
        return a.event;
    }

    private boolean checkSimpleKey() {
        Emitter a;
        if (a.event instanceof SequenceStartEvent && !a.events.isEmpty() && a.events.peek() instanceof MappingEndEvent) {
            return true;
        }
        return false;
    }

    public static int access$2200(Emitter a) {
        return a.bestIndent;
    }

    public static Boolean access$2400(Emitter a) {
        return a.prettyFlow;
    }

    private String prepareAnchor(String a) {
        int a2;
        String a32;
        Emitter a4;
        if (a.length() == 0) {
            throw new SerializerException("tag must not be empty");
        }
        if ("!".equals(a)) {
            return a;
        }
        String a5 = null;
        String a6 = a;
        for (String a32 : a4.ESCAPE_REPLACEMENTS.keySet()) {
            if (!a.startsWith(a32) || !"!".equals(a32) && a32.length() >= a.length()) continue;
            a5 = a32;
        }
        if (a5 != null) {
            a6 = a.substring(a5.length());
            a5 = (String)a4.ESCAPE_REPLACEMENTS.get(a5);
        }
        String string = (a2 = a6.length()) > 0 ? a6.substring(0, a2) : (a32 = "");
        if (a5 != null) {
            return new StringBuilder().insert(0, a5).append(a32).toString();
        }
        return new StringBuilder().insert(0, "!<").append(a32).append(">").toString();
    }

    public static boolean access$2700(Emitter a) {
        return a.checkEmptyDocument();
    }

    public static String access$900(Emitter a, String a2) {
        return a.prepareTagPrefix(a2);
    }

    public static void access$3300(Emitter a, int a2) throws IOException {
        a.writeWhitespace(a2);
    }

    public static int access$3200(Emitter a) {
        return a.bestWidth;
    }

    private String determineBlockHints(String a) {
        block6: {
            block5: {
                if (a.length() == 0) {
                    throw new SerializerException("tag handle must not be empty");
                }
                if (a.charAt(0) != '!') break block5;
                String string = a;
                if (string.charAt(string.length() - 1) == '!') break block6;
            }
            throw new SerializerException(new StringBuilder().insert(0, "tag handle must start and end with '!': ").append(a).toString());
        }
        if (!"!".equals(a) && !ANCHOR_FORMAT.matcher(a).matches()) {
            throw new SerializerException(new StringBuilder().insert(0, "invalid character in the tag handle: ").append(a).toString());
        }
        return a;
    }

    public void flushStream() {
    }

    private void writeStreamStart() throws IOException {
        Emitter a;
        boolean bl = a.rootContext && !a.simpleKeyContext;
        a.increaseIndent(false, bl);
        Emitter emitter = a;
        a.state = new Emitter$ExpectFirstDocumentStart(a, null);
    }

    public static void access$1600(Emitter a, boolean a2, boolean a3, boolean a4) throws IOException {
        a.expectNode(a2, a3, a4);
    }

    /*
     * Unable to fully structure code
     */
    private void writePlain(String a, boolean a) throws IOException {
        a.writeIndicator("'", true, false, false);
        a = false;
        a = false;
        a = 0;
        v0 = a = 0;
        while (v0 <= a.length()) {
            block14: {
                block13: {
                    block15: {
                        block11: {
                            block12: {
                                a = '\u0000';
                                if (a < a.length()) {
                                    a = a.charAt(a);
                                }
                                if (!a) break block11;
                                if (a == '\u0000') break block12;
                                if (a == ' ') break block13;
                            }
                            if (a + 1 != a) ** GOTO lbl-1000
                            v1 = a;
                            if (v1.bestWidth > v1.bestIndent && a && a != 0 && a != a.length()) {
                                v2 = a;
                                a.expectScalar();
                            } else lbl-1000:
                            // 2 sources

                            {
                                var8_8 = a - a;
                                v2 = a;
                                v3 = a;
                                v3.bestWidth += a;
                                v3.stream.write(a, a, a);
                            }
                            a = v2;
                            v4 = a;
                            break block14;
                        }
                        if (!a) break block15;
                        if (a != '\u0000' && !Constant.constant3.method912(a)) break block13;
                        if (a.charAt(a) == '\n') {
                            a.writeVersionDirective(null);
                        }
                        a = a.substring(a, a);
                        a = a.toCharArray();
                        a = a.length;
                        v5 = a = 0;
                        while (v5 < a) {
                            a = a[a];
                            if (a == '\n') {
                                a.writeVersionDirective(null);
                            } else {
                                a.writeVersionDirective(String.valueOf(a));
                            }
                            v5 = ++a;
                        }
                        a.expectScalar();
                        a = a;
                        v4 = a;
                        break block14;
                    }
                    if (Constant.constant3.method915(a, "\u0000 '") && a < a) {
                        a = a - a;
                        v6 = a;
                        v6.bestWidth += a;
                        v6.stream.write(a, a, a);
                        a = a;
                    }
                }
                v4 = a;
            }
            if (v4 == '\'') {
                v7 = a;
                v7.bestWidth += 2;
                v7.stream.write("''");
                a = a + 1;
            }
            if (a != '\u0000') {
                a = a == ' ';
                a = Constant.constant3.method913(a);
            }
            v0 = ++a;
        }
        a.writeIndicator("'", false, false, false);
    }

    private void writeStreamEnd() throws IOException {
        Emitter a;
        Emitter emitter = a;
        a.writeIndicator("{", true, true, false);
        ++emitter.column;
        emitter.increaseIndent(true, false);
        if (emitter.canonical.booleanValue()) {
            a.expectScalar();
        }
        a.state = new Emitter$ExpectFirstFlowMappingKey(a, null);
    }

    /*
     * WARNING - void declaration
     */
    private void expectNode(boolean bl, boolean bl2, boolean bl3) throws IOException {
        Emitter a;
        void a2;
        void a3;
        a.indention = a3;
        a.rootContext = a2;
        a.splitLines = bl3;
        if (a.event instanceof AliasEvent) {
            a.expectBlockMapping();
            return;
        }
        if (a.event instanceof ScalarEvent || a.event instanceof CollectionStartEvent) {
            Emitter emitter = a;
            emitter.writeLineBreak("&");
            emitter.expectFlowMapping();
            if (emitter.event instanceof ScalarEvent) {
                a.<clinit>2();
                return;
            }
            if (a.event instanceof SequenceStartEvent) {
                if (a.column != 0 || a.prettyFlow.booleanValue() || ((SequenceStartEvent)a.event).getFlowStyle().booleanValue() || a.checkSimpleKey()) {
                    a.expectFlowSequence();
                    return;
                }
                a.writeStreamStart();
                return;
            }
            if (a.column != 0 || a.prettyFlow.booleanValue() || ((MappingStartEvent)a.event).getFlowStyle().booleanValue() || a.checkEmptyMapping()) {
                a.writeStreamEnd();
                return;
            }
            a.expectBlockSequence();
            return;
        }
        throw new SerializerException(new StringBuilder().insert(0, "expected NodeEvent, but got ").append(a.event).toString());
    }

    static {
        tagPrefixes = new HashMap();
        char[] cArray = new char[1];
        cArray[0] = 32;
        SPACE = cArray;
        tagPrefixes.put(Character.valueOf('\u0000'), "0");
        tagPrefixes.put(Character.valueOf('\u0007'), "a");
        tagPrefixes.put(Character.valueOf('\b'), "b");
        tagPrefixes.put(Character.valueOf('\t'), "t");
        tagPrefixes.put(Character.valueOf('\n'), "n");
        tagPrefixes.put(Character.valueOf('\u000b'), "v");
        tagPrefixes.put(Character.valueOf('\f'), "f");
        tagPrefixes.put(Character.valueOf('\r'), "r");
        tagPrefixes.put(Character.valueOf('\u001b'), "e");
        tagPrefixes.put(Character.valueOf('\"'), "\"");
        tagPrefixes.put(Character.valueOf('\\'), "\\");
        tagPrefixes.put(Character.valueOf('\u0085'), "N");
        tagPrefixes.put(Character.valueOf('\u00a0'), "_");
        tagPrefixes.put(Character.valueOf('\u2028'), "L");
        tagPrefixes.put(Character.valueOf('\u2029'), "P");
        DEFAULT_TAG_PREFIXES = new LinkedHashMap();
        DEFAULT_TAG_PREFIXES.put("!", "!");
        DEFAULT_TAG_PREFIXES.put("tag:yaml.org,2002:", "!!");
        ANCHOR_FORMAT = Pattern.compile("^![-_\\w]*!$");
        HANDLE_FORMAT = Pattern.compile("^[-_\\w]*$");
    }

    /*
     * WARNING - void declaration
     */
    public void writeLiteral(String string) throws IOException {
        void a;
        int a2;
        Emitter a3;
        String a4 = this.prepareTag(string);
        a3.writeIndicator("|" + a4, true, false, false);
        if (a4.length() > 0) {
            String string2 = a4;
            if (string2.charAt(string2.length() - 1) == '+') {
                a3.whitespace = true;
            }
        }
        a3.writeVersionDirective(null);
        boolean a5 = true;
        int a6 = 0;
        int n = a2 = 0;
        while (n <= a.length()) {
            char c;
            char a7;
            block13: {
                block12: {
                    block11: {
                        int a8;
                        a7 = '\u0000';
                        if (a2 < a.length()) {
                            a7 = a.charAt(a2);
                        }
                        if (!a5) break block11;
                        if (a7 != '\u0000' && !Constant.constant3.method912(a7)) break block12;
                        char[] a9 = a.substring(a6, a2).toCharArray();
                        int a10 = a9.length;
                        int n2 = a8 = 0;
                        while (n2 < a10) {
                            char a11 = a9[a8];
                            if (a11 == '\n') {
                                a3.writeVersionDirective(null);
                            } else {
                                a3.writeVersionDirective(String.valueOf(a11));
                            }
                            n2 = ++a8;
                        }
                        if (a7 != '\u0000') {
                            a3.expectScalar();
                        }
                        a6 = a2;
                        c = a7;
                        break block13;
                    }
                    if (a7 == '\u0000' || Constant.constant3.method913(a7)) {
                        int n3 = a6;
                        a3.stream.write((String)a, n3, a2 - n3);
                        if (a7 == '\u0000') {
                            a3.writeVersionDirective(null);
                        }
                        a6 = a2;
                    }
                }
                c = a7;
            }
            if (c != '\u0000') {
                a5 = Constant.constant3.method913(a7);
            }
            n = ++a2;
        }
    }

    private void <clinit>2() throws IOException {
        Emitter a;
        Emitter emitter = a;
        emitter.increaseIndent(true, false);
        emitter.processTag();
        emitter.indent = (Integer)emitter.indents.pop();
        a.state = (EmitterState)a.states.pop();
    }

    public void writeIndicator(String a, boolean a2, boolean a3, boolean a4) throws IOException {
        Emitter a5;
        if (!a5.openEnded && a2) {
            Emitter emitter = a5;
            ++emitter.bestWidth;
            emitter.stream.write(SPACE);
        }
        a5.openEnded = a3;
        a5.simpleKeyContext = a5.simpleKeyContext && a4;
        Emitter emitter = a5;
        emitter.bestWidth += a.length();
        emitter.whitespace = false;
        emitter.stream.write(a);
    }

    /*
     * WARNING - void declaration
     */
    private void increaseIndent(boolean bl, boolean bl2) {
        void a;
        Emitter a2;
        Emitter emitter = a2;
        this.indents.push(emitter.indent);
        if (emitter.indent == null) {
            void a3;
            if (a3 != false) {
                a2.indent = a2.MAX_INDENT;
                return;
            }
            a2.indent = 0;
            return;
        }
        if (a == false) {
            a2.indent = a2.indent + a2.MAX_INDENT;
        }
    }
}

