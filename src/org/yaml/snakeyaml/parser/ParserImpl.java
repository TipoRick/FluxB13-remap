/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import java.util.HashMap;
import java.util.Map;
import org.yaml.snakeyaml.DumperOptions$Version;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.AliasEvent;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.Event$ID;
import org.yaml.snakeyaml.events.ImplicitTuple;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.events.ScalarEvent;
import org.yaml.snakeyaml.events.SequenceStartEvent;
import org.yaml.snakeyaml.parser.Parser;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingValue;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntryMappingEnd;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowSequenceEntryMappingValue;
import org.yaml.snakeyaml.parser.ParserImpl$ParseImplicitDocumentStart;
import org.yaml.snakeyaml.parser.ParserImpl$ParseIndentlessSequenceEntry;
import org.yaml.snakeyaml.parser.ParserImpl$ParseStreamStart;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.parser.VersionTagsTuple;
import org.yaml.snakeyaml.reader.StreamReader;
import org.yaml.snakeyaml.scanner.Scanner;
import org.yaml.snakeyaml.scanner.ScannerImpl;
import org.yaml.snakeyaml.tokens.AliasToken;
import org.yaml.snakeyaml.tokens.AnchorToken;
import org.yaml.snakeyaml.tokens.DirectiveToken;
import org.yaml.snakeyaml.tokens.ScalarToken;
import org.yaml.snakeyaml.tokens.TagToken;
import org.yaml.snakeyaml.tokens.Token$ID;
import org.yaml.snakeyaml.util.ArrayStack;

public class ParserImpl
implements Parser {
    private Event currentEvent;
    private static final Map DEFAULT_TAGS = new HashMap();
    private final ArrayStack states;
    private VersionTagsTuple directives;
    public final Scanner scanner;
    private final ArrayStack marks;
    private Production state;

    public Event peekEvent() {
        ParserImpl a;
        a.getEvent();
        Event a2 = a.currentEvent;
        a.currentEvent = null;
        return a2;
    }

    public static Event access$2200(ParserImpl a) {
        return a.parseFlowNode();
    }

    public static ArrayStack access$600(ParserImpl a) {
        return a.marks;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private Event parseNode(boolean a, boolean a) {
        a = null;
        a = null;
        a = null;
        v0 = new Token$ID[1];
        v0[0] = Token$ID.StreamEnd;
        if (a.scanner.checkToken(v0)) {
            a = (AliasToken)a.scanner.getToken();
            a = new AliasEvent(a.getValue(), a.getStartMark(), a.getEndMark());
            a.state = (Production)a.states.pop();
            return a;
        }
        a = null;
        a = null;
        v1 = new Token$ID[1];
        v1[0] = Token$ID.Comment;
        if (a.scanner.checkToken(v1)) {
            a = (AnchorToken)a.scanner.getToken();
            a = a.getStartMark();
            a = a.getEndMark();
            a = a.getValue();
            v2 = new Token$ID[1];
            v2[0] = Token$ID.Error;
            if (a.scanner.checkToken(v2)) {
                a = (TagToken)a.scanner.getToken();
                a = a.getStartMark();
                a = a.getEndMark();
                a = a.getValue();
            }
        } else {
            v3 = new Token$ID[1];
            v3[0] = Token$ID.Error;
            if (a.scanner.checkToken(v3)) {
                a = (TagToken)a.scanner.getToken();
                a = a = a.getStartMark();
                a = a.getEndMark();
                a = a.getValue();
                v4 = new Token$ID[1];
                v4[0] = Token$ID.Comment;
                if (a.scanner.checkToken(v4)) {
                    a = (AnchorToken)a.scanner.getToken();
                    a = a.getEndMark();
                    a = a.getValue();
                }
            }
        }
        a = null;
        if (a == null) ** GOTO lbl83
        v5 = a;
        a = v5.getHandle();
        a = v5.getSuffix();
        if (a != null) {
            if (!a.directives.getTags().containsKey(a)) {
                throw new ParserException("while parsing a node", a, "found undefined tag handle " + (String)a, a);
            }
            a = (String)a.directives.getTags().get(a) + (String)a;
            v6 = a;
        } else {
            a = a;
lbl83:
            // 2 sources

            v6 = a;
        }
        if (v6 == null) {
            a = a = a.scanner.peekToken().getStartMark();
        }
        a /* !! */  = null;
        a = a == null || a.equals("!");
        if (a) {
            v7 = new Token$ID[1];
            v7[0] = Token$ID.BlockEnd;
            if (a.scanner.checkToken(v7)) {
                a = a.scanner.peekToken().getEndMark();
                a /* !! */  = new SequenceStartEvent(a, (String)a, a, a, a, Boolean.FALSE);
                v8 = a;
                a.state = new ParserImpl$ParseFlowSequenceEntryMappingValue(a, null);
                return a /* !! */ ;
            }
        }
        v9 = new Token$ID[1];
        v9[0] = Token$ID.BlockMappingStart;
        if (a.scanner.checkToken(v9)) {
            a = (ScalarToken)a.scanner.getToken();
            a = a.getEndMark();
            if (a.getPlain() && a == null || "!".equals(a)) {
                a = new ImplicitTuple(true, false);
            } else if (a == null) {
                v10 = new ImplicitTuple(false, true);
                a = v10;
            } else {
                v10 = new ImplicitTuple(false, false);
                a = v10;
            }
            a /* !! */  = new ScalarEvent(a, (String)a, a, a.getArguments(), a, a, Character.valueOf(a.getStyle()));
            a.state = (Production)a.states.pop();
            return a /* !! */ ;
        }
        v11 = new Token$ID[1];
        v11[0] = Token$ID.Tag;
        v12 = a;
        if (a.scanner.checkToken(v11)) {
            a = v12.scanner.peekToken().getEndMark();
            a /* !! */  = new SequenceStartEvent(a, (String)a, a, a, a, Boolean.TRUE);
            v13 = a;
            a.state = new ParserImpl$ParseImplicitDocumentStart(a, null);
            return a /* !! */ ;
        }
        v14 = new Token$ID[1];
        v14[0] = Token$ID.Anchor;
        if (v12.scanner.checkToken(v14)) {
            a = a.scanner.peekToken().getEndMark();
            a /* !! */  = new MappingStartEvent(a, (String)a, a, a, a, Boolean.TRUE);
            v15 = a;
            a.state = new ParserImpl$ParseFlowMappingValue(a, null);
            return a /* !! */ ;
        }
        if (a) {
            v16 = new Token$ID[1];
            v16[0] = Token$ID.BlockEntry;
            if (a.scanner.checkToken(v16)) {
                a = a.scanner.peekToken().getStartMark();
                a /* !! */  = new SequenceStartEvent(a, (String)a, a, a, a, Boolean.FALSE);
                v17 = a;
                a.state = new ParserImpl$ParseFlowSequenceEntryMappingEnd(a, null);
                return a /* !! */ ;
            }
        }
        if (a) {
            v18 = new Token$ID[1];
            v18[0] = Token$ID.Whitespace;
            if (a.scanner.checkToken(v18)) {
                a = a.scanner.peekToken().getStartMark();
                a /* !! */  = new MappingStartEvent(a, (String)a, a, a, a, Boolean.FALSE);
                v19 = a;
                a.state = new ParserImpl$ParseStreamStart(a, null);
                return a /* !! */ ;
            }
        }
        if (a != null || a != null) {
            a /* !! */  = new ScalarEvent(a, (String)a, new ImplicitTuple(a, false), "", a, a, Character.valueOf('\u0000'));
            a.state = (Production)a.states.pop();
            return a /* !! */ ;
        }
        if (a) {
            a = "block";
            v20 = a;
        } else {
            a = "flow";
            v20 = a;
        }
        a = v20.scanner.peekToken();
        throw new ParserException(new StringBuilder().insert(0, "while parsing a ").append((String)a).append(" node").toString(), a, "expected the node content, but found " + (Object)a.getTokenId(), a.getStartMark());
    }

    public static Event access$2400(ParserImpl a) {
        return a.parseBlockNodeOrIndentlessSequence();
    }

    public static VersionTagsTuple access$900(ParserImpl a) {
        return a.processDirectives();
    }

    public static Map access$400() {
        return DEFAULT_TAGS;
    }

    /*
     * Enabled aggressive block sorting
     */
    private VersionTagsTuple processDirectives() {
        ParserImpl a;
        DumperOptions$Version a2 = null;
        HashMap<Object, Object> a3 = new HashMap<Object, Object>();
        block3: while (true) {
            Object a4;
            Object a5;
            Object a6;
            Token$ID[] token$IDArray = new Token$ID[1];
            token$IDArray[0] = Token$ID.Scalar;
            if (!a.scanner.checkToken(token$IDArray)) break;
            DirectiveToken a7 = (DirectiveToken)a.scanner.getToken();
            if (a7.getArguments().equals("YAML")) {
                if (a2 != null) {
                    throw new ParserException(null, null, "found duplicate YAML directive", a7.getStartMark());
                }
                a6 = a7.getValue();
                a5 = (Integer)a6.get(0);
                if ((Integer)a5 != 1) {
                    throw new ParserException(null, null, "found incompatible YAML document (version 1.* is required)", a7.getStartMark());
                }
                a4 = (Integer)a6.get(1);
                switch ((Integer)a4) {
                    case 0: {
                        a2 = DumperOptions$Version.V1_1;
                        continue block3;
                    }
                }
                a2 = DumperOptions$Version.V1_0;
                continue;
            }
            if (!a7.getArguments().equals("TAG")) continue;
            a6 = a7.getValue();
            a5 = (String)a6.get(0);
            a4 = (String)a6.get(1);
            if (a3.containsKey(a5)) {
                throw new ParserException(null, null, "duplicate tag handle " + (String)a5, a7.getStartMark());
            }
            a3.put(a5, a4);
        }
        if (a2 != null || !a3.isEmpty()) {
            for (Object a6 : DEFAULT_TAGS.keySet()) {
                if (a3.containsKey(a6)) continue;
                Object object = a6;
                a3.put(object, DEFAULT_TAGS.get(object));
            }
            a.directives = new VersionTagsTuple(a2, a3);
        }
        return a.directives;
    }

    public Event getEvent() {
        ParserImpl a;
        if (a.currentEvent == null && a.state != null) {
            a.currentEvent = a.state.produce();
        }
        return a.currentEvent;
    }

    public static ArrayStack access$1100(ParserImpl a) {
        return a.states;
    }

    public boolean checkEvent(Event$ID a) {
        ParserImpl a2;
        ParserImpl parserImpl = a2;
        parserImpl.getEvent();
        if (parserImpl.currentEvent != null && a2.currentEvent.is(a)) {
            return true;
        }
        return false;
    }

    private Event processEmptyScalar(Mark a) {
        Mark mark = a;
        return new ScalarEvent(null, null, new ImplicitTuple(true, false), "", mark, mark, Character.valueOf('\u0000'));
    }

    public static Production access$102(ParserImpl a, Production a2) {
        a.state = a2;
        return a.state;
    }

    static {
        DEFAULT_TAGS.put("!", "!");
        DEFAULT_TAGS.put("!!", "tag:yaml.org,2002:");
    }

    public static Event access$1300(ParserImpl a, boolean a2, boolean a3) {
        return a.parseNode(a2, a3);
    }

    private Event parseFlowNode() {
        ParserImpl a;
        return a.parseNode(false, false);
    }

    private Event parseBlockNodeOrIndentlessSequence() {
        ParserImpl a;
        return a.parseNode(true, true);
    }

    public static Event access$1200(ParserImpl a, Mark a2) {
        return a.processEmptyScalar(a2);
    }

    /*
     * WARNING - void declaration
     */
    public ParserImpl(StreamReader streamReader) {
        a2(new ScannerImpl((StreamReader)a));
        void a;
        ParserImpl a2;
    }

    public static VersionTagsTuple access$302(ParserImpl a, VersionTagsTuple a2) {
        a.directives = a2;
        return a.directives;
    }

    public ParserImpl(Scanner a) {
        ParserImpl a2;
        ParserImpl parserImpl = a2;
        ParserImpl parserImpl2 = a2;
        parserImpl2.scanner = a;
        parserImpl2.currentEvent = null;
        ParserImpl parserImpl3 = a2;
        parserImpl.directives = new VersionTagsTuple(null, new HashMap(DEFAULT_TAGS));
        ParserImpl parserImpl4 = a2;
        parserImpl3.states = new ArrayStack(100);
        ParserImpl parserImpl5 = a2;
        parserImpl.marks = new ArrayStack(10);
        ParserImpl parserImpl6 = a2;
        parserImpl.state = new ParserImpl$ParseIndentlessSequenceEntry(a2, null);
    }
}

