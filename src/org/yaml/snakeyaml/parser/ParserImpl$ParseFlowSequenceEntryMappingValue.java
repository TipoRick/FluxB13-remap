/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingValue;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseFlowSequenceEntryMappingValue
implements Production {
    public final ParserImpl this$0;

    public ParserImpl$ParseFlowSequenceEntryMappingValue(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseFlowSequenceEntryMappingValue a3;
    }

    public Event produce() {
        ParserImpl$ParseFlowSequenceEntryMappingValue a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.BlockEnd;
        if (a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseFlowSequenceEntryMappingValue parserImpl$ParseFlowSequenceEntryMappingValue = a;
            Token a2 = parserImpl$ParseFlowSequenceEntryMappingValue.this$0.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[4];
            token$IDArray2[0] = Token$ID.BlockEnd;
            token$IDArray2[1] = Token$ID.Directive;
            token$IDArray2[2] = Token$ID.Value;
            token$IDArray2[3] = Token$ID.DocumentEnd;
            if (!parserImpl$ParseFlowSequenceEntryMappingValue.this$0.scanner.checkToken(token$IDArray2)) {
                ParserImpl.access$1100(a.this$0).push(new ParserImpl$ParseFlowSequenceEntryMappingValue(a.this$0));
                return new ParserImpl$ParseBlockMappingValue(a.this$0, null).produce();
            }
            ParserImpl$ParseFlowSequenceEntryMappingValue parserImpl$ParseFlowSequenceEntryMappingValue2 = a;
            ParserImpl.access$102(parserImpl$ParseFlowSequenceEntryMappingValue2.this$0, new ParserImpl$ParseFlowSequenceEntryMappingValue(a.this$0));
            return ParserImpl.access$1200(parserImpl$ParseFlowSequenceEntryMappingValue2.this$0, a2.getEndMark());
        }
        ParserImpl$ParseFlowSequenceEntryMappingValue parserImpl$ParseFlowSequenceEntryMappingValue = a;
        Token a3 = parserImpl$ParseFlowSequenceEntryMappingValue.this$0.scanner.peekToken();
        MappingEndEvent a4 = new MappingEndEvent(a3.getStartMark(), a3.getEndMark());
        ParserImpl.access$102(parserImpl$ParseFlowSequenceEntryMappingValue.this$0, (Production)ParserImpl.access$1100(a.this$0).pop());
        return a4;
    }

    private ParserImpl$ParseFlowSequenceEntryMappingValue(ParserImpl parserImpl) {
        ParserImpl$ParseFlowSequenceEntryMappingValue a;
        a.this$0 = parserImpl;
    }
}

