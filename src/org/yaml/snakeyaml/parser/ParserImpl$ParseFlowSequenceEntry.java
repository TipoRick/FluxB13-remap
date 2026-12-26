/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.events.MappingStartEvent;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockSequenceFirstEntry;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseFlowSequenceEntry
implements Production {
    public final ParserImpl this$0;
    private boolean first;

    public ParserImpl$ParseFlowSequenceEntry(ParserImpl parserImpl, boolean bl) {
        ParserImpl$ParseFlowSequenceEntry a;
        ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry = a;
        a.this$0 = parserImpl;
        parserImpl$ParseFlowSequenceEntry.first = false;
        parserImpl$ParseFlowSequenceEntry.first = bl;
    }

    /*
     * Enabled aggressive block sorting
     */
    public Event produce() {
        ParserImpl$ParseFlowSequenceEntry a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.FlowEntry;
        if (!a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry;
            if (!a.first) {
                Token$ID[] token$IDArray2 = new Token$ID[1];
                token$IDArray2[0] = Token$ID.BlockSequenceStart;
                if (!a.this$0.scanner.checkToken(token$IDArray2)) {
                    Token a2 = a.this$0.scanner.peekToken();
                    throw new ParserException("while parsing a flow sequence", (Mark)ParserImpl.access$600(a.this$0).pop(), new StringBuilder().insert(0, "expected ',' or ']', but got ").append((Object)a2.getTokenId()).toString(), a2.getStartMark());
                }
                ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry2 = a;
                parserImpl$ParseFlowSequenceEntry = parserImpl$ParseFlowSequenceEntry2;
                parserImpl$ParseFlowSequenceEntry2.this$0.scanner.getToken();
            } else {
                parserImpl$ParseFlowSequenceEntry = a;
            }
            Token$ID[] token$IDArray3 = new Token$ID[1];
            token$IDArray3[0] = Token$ID.Directive;
            if (parserImpl$ParseFlowSequenceEntry.this$0.scanner.checkToken(token$IDArray3)) {
                ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry3 = a;
                Token a3 = parserImpl$ParseFlowSequenceEntry3.this$0.scanner.peekToken();
                MappingStartEvent a4 = new MappingStartEvent(null, null, true, a3.getStartMark(), a3.getEndMark(), Boolean.TRUE);
                ParserImpl.access$102(parserImpl$ParseFlowSequenceEntry3.this$0, new ParserImpl$ParseBlockSequenceFirstEntry(a.this$0, null));
                return a4;
            }
            Token$ID[] token$IDArray4 = new Token$ID[1];
            token$IDArray4[0] = Token$ID.FlowEntry;
            if (!a.this$0.scanner.checkToken(token$IDArray4)) {
                ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry4 = a;
                ParserImpl.access$1100(parserImpl$ParseFlowSequenceEntry4.this$0).push(new ParserImpl$ParseFlowSequenceEntry(a.this$0, false));
                return ParserImpl.access$2200(parserImpl$ParseFlowSequenceEntry4.this$0);
            }
        }
        ParserImpl$ParseFlowSequenceEntry parserImpl$ParseFlowSequenceEntry = a;
        Token a5 = parserImpl$ParseFlowSequenceEntry.this$0.scanner.getToken();
        MappingEndEvent a6 = new MappingEndEvent(a5.getStartMark(), a5.getEndMark());
        ParserImpl.access$102(parserImpl$ParseFlowSequenceEntry.this$0, (Production)ParserImpl.access$1100(a.this$0).pop());
        ParserImpl.access$600(a.this$0).pop();
        return a6;
    }
}

