/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingFirstKey;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingFirstKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseFlowMappingKey
implements Production {
    private boolean first;
    public final ParserImpl this$0;

    /*
     * Enabled aggressive block sorting
     */
    public Event produce() {
        ParserImpl$ParseFlowMappingKey a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.FlowSequenceStart;
        if (!a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey;
            if (!a.first) {
                Token$ID[] token$IDArray2 = new Token$ID[1];
                token$IDArray2[0] = Token$ID.BlockSequenceStart;
                if (!a.this$0.scanner.checkToken(token$IDArray2)) {
                    Token a2 = a.this$0.scanner.peekToken();
                    throw new ParserException("while parsing a flow mapping", (Mark)ParserImpl.access$600(a.this$0).pop(), new StringBuilder().insert(0, "expected ',' or '}', but got ").append((Object)a2.getTokenId()).toString(), a2.getStartMark());
                }
                ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey2 = a;
                parserImpl$ParseFlowMappingKey = parserImpl$ParseFlowMappingKey2;
                parserImpl$ParseFlowMappingKey2.this$0.scanner.getToken();
            } else {
                parserImpl$ParseFlowMappingKey = a;
            }
            Token$ID[] token$IDArray3 = new Token$ID[1];
            token$IDArray3[0] = Token$ID.Directive;
            if (parserImpl$ParseFlowMappingKey.this$0.scanner.checkToken(token$IDArray3)) {
                ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey3 = a;
                Token a3 = parserImpl$ParseFlowMappingKey3.this$0.scanner.getToken();
                Token$ID[] token$IDArray4 = new Token$ID[3];
                token$IDArray4[0] = Token$ID.Value;
                token$IDArray4[1] = Token$ID.BlockSequenceStart;
                token$IDArray4[2] = Token$ID.FlowSequenceStart;
                if (!parserImpl$ParseFlowMappingKey3.this$0.scanner.checkToken(token$IDArray4)) {
                    ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey4 = a;
                    ParserImpl.access$1100(parserImpl$ParseFlowMappingKey4.this$0).push(new ParserImpl$ParseFlowMappingFirstKey(a.this$0, null));
                    return ParserImpl.access$2200(parserImpl$ParseFlowMappingKey4.this$0);
                }
                ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey5 = a;
                ParserImpl.access$102(parserImpl$ParseFlowMappingKey5.this$0, new ParserImpl$ParseFlowMappingFirstKey(a.this$0, null));
                return ParserImpl.access$1200(parserImpl$ParseFlowMappingKey5.this$0, a3.getEndMark());
            }
            Token$ID[] token$IDArray5 = new Token$ID[1];
            token$IDArray5[0] = Token$ID.FlowSequenceStart;
            if (!a.this$0.scanner.checkToken(token$IDArray5)) {
                ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey6 = a;
                ParserImpl.access$1100(parserImpl$ParseFlowMappingKey6.this$0).push(new ParserImpl$ParseBlockMappingFirstKey(a.this$0, null));
                return ParserImpl.access$2200(parserImpl$ParseFlowMappingKey6.this$0);
            }
        }
        ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey = a;
        Token a4 = parserImpl$ParseFlowMappingKey.this$0.scanner.getToken();
        SequenceEndEvent a5 = new SequenceEndEvent(a4.getStartMark(), a4.getEndMark());
        ParserImpl.access$102(parserImpl$ParseFlowMappingKey.this$0, (Production)ParserImpl.access$1100(a.this$0).pop());
        ParserImpl.access$600(a.this$0).pop();
        return a5;
    }

    public ParserImpl$ParseFlowMappingKey(ParserImpl parserImpl, boolean bl) {
        ParserImpl$ParseFlowMappingKey a;
        ParserImpl$ParseFlowMappingKey parserImpl$ParseFlowMappingKey = a;
        a.this$0 = parserImpl;
        parserImpl$ParseFlowMappingKey.first = false;
        parserImpl$ParseFlowMappingKey.first = bl;
    }
}

