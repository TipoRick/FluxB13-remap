/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.MappingEndEvent;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingValue;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.FlowMappingStartToken;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseBlockSequenceEntry
implements Production {
    public final ParserImpl this$0;

    public ParserImpl$ParseBlockSequenceEntry(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockSequenceEntry a3;
    }

    public Event produce() {
        ParserImpl$ParseBlockSequenceEntry a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.BlockEnd;
        if (a.this$0.scanner.checkToken(token$IDArray)) {
            FlowMappingStartToken a2 = (FlowMappingStartToken)a.this$0.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[2];
            token$IDArray2[0] = Token$ID.BlockEnd;
            token$IDArray2[1] = Token$ID.DocumentEnd;
            if (!a.this$0.scanner.checkToken(token$IDArray2)) {
                ParserImpl.access$1100(a.this$0).push(new ParserImpl$ParseBlockSequenceEntry(a.this$0));
                return new ParserImpl$ParseBlockMappingValue(a.this$0, null).produce();
            }
            ParserImpl$ParseBlockSequenceEntry parserImpl$ParseBlockSequenceEntry = a;
            ParserImpl.access$102(parserImpl$ParseBlockSequenceEntry.this$0, new ParserImpl$ParseBlockSequenceEntry(a.this$0));
            return ParserImpl.access$1200(parserImpl$ParseBlockSequenceEntry.this$0, a2.getEndMark());
        }
        Token$ID[] token$IDArray3 = new Token$ID[1];
        token$IDArray3[0] = Token$ID.DocumentEnd;
        if (!a.this$0.scanner.checkToken(token$IDArray3)) {
            Token a3 = a.this$0.scanner.peekToken();
            throw new ParserException("while parsing a block collection", (Mark)ParserImpl.access$600(a.this$0).pop(), new StringBuilder().insert(0, "expected <block end>, but found ").append((Object)a3.getTokenId()).toString(), a3.getStartMark());
        }
        ParserImpl$ParseBlockSequenceEntry parserImpl$ParseBlockSequenceEntry = a;
        Token a4 = parserImpl$ParseBlockSequenceEntry.this$0.scanner.getToken();
        MappingEndEvent a5 = new MappingEndEvent(a4.getStartMark(), a4.getEndMark());
        ParserImpl.access$102(parserImpl$ParseBlockSequenceEntry.this$0, (Production)ParserImpl.access$1100(a.this$0).pop());
        ParserImpl.access$600(a.this$0).pop();
        return a5;
    }

    private ParserImpl$ParseBlockSequenceEntry(ParserImpl parserImpl) {
        ParserImpl$ParseBlockSequenceEntry a;
        a.this$0 = parserImpl;
    }
}

