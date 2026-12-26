/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseFlowMappingFirstKey
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseFlowMappingFirstKey(ParserImpl parserImpl) {
        ParserImpl$ParseFlowMappingFirstKey a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseFlowMappingFirstKey(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseFlowMappingFirstKey a3;
    }

    public Event produce() {
        ParserImpl$ParseFlowMappingFirstKey a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.Value;
        if (a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseFlowMappingFirstKey parserImpl$ParseFlowMappingFirstKey = a;
            Token a2 = parserImpl$ParseFlowMappingFirstKey.this$0.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[2];
            token$IDArray2[0] = Token$ID.BlockSequenceStart;
            token$IDArray2[1] = Token$ID.FlowSequenceStart;
            if (!parserImpl$ParseFlowMappingFirstKey.this$0.scanner.checkToken(token$IDArray2)) {
                ParserImpl$ParseFlowMappingFirstKey parserImpl$ParseFlowMappingFirstKey2 = a;
                ParserImpl.access$1100(parserImpl$ParseFlowMappingFirstKey2.this$0).push(new ParserImpl$ParseFlowMappingKey(a.this$0, false));
                return ParserImpl.access$2200(parserImpl$ParseFlowMappingFirstKey2.this$0);
            }
            ParserImpl$ParseFlowMappingFirstKey parserImpl$ParseFlowMappingFirstKey3 = a;
            ParserImpl.access$102(parserImpl$ParseFlowMappingFirstKey3.this$0, new ParserImpl$ParseFlowMappingKey(a.this$0, false));
            return ParserImpl.access$1200(parserImpl$ParseFlowMappingFirstKey3.this$0, a2.getEndMark());
        }
        ParserImpl$ParseFlowMappingFirstKey parserImpl$ParseFlowMappingFirstKey = a;
        ParserImpl.access$102(parserImpl$ParseFlowMappingFirstKey.this$0, new ParserImpl$ParseFlowMappingKey(a.this$0, false));
        Token a3 = a.this$0.scanner.peekToken();
        return ParserImpl.access$1200(parserImpl$ParseFlowMappingFirstKey.this$0, a3.getStartMark());
    }
}

