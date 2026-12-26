/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.SequenceEndEvent;
import org.yaml.snakeyaml.parser.ParserException;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.representer.SafeRepresenter$IteratorWrapper;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseBlockMappingKey
implements Production {
    public final ParserImpl this$0;

    public Event produce() {
        ParserImpl$ParseBlockMappingKey a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.Directive;
        if (a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseBlockMappingKey parserImpl$ParseBlockMappingKey = a;
            Token a2 = parserImpl$ParseBlockMappingKey.this$0.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[3];
            token$IDArray2[0] = Token$ID.Directive;
            token$IDArray2[1] = Token$ID.Value;
            token$IDArray2[2] = Token$ID.DocumentEnd;
            if (!parserImpl$ParseBlockMappingKey.this$0.scanner.checkToken(token$IDArray2)) {
                ParserImpl$ParseBlockMappingKey parserImpl$ParseBlockMappingKey2 = a;
                ParserImpl.access$1100(parserImpl$ParseBlockMappingKey2.this$0).push(new SafeRepresenter$IteratorWrapper(a.this$0, null));
                return ParserImpl.access$2400(parserImpl$ParseBlockMappingKey2.this$0);
            }
            ParserImpl$ParseBlockMappingKey parserImpl$ParseBlockMappingKey3 = a;
            ParserImpl.access$102(parserImpl$ParseBlockMappingKey3.this$0, new SafeRepresenter$IteratorWrapper(a.this$0, null));
            return ParserImpl.access$1200(parserImpl$ParseBlockMappingKey3.this$0, a2.getEndMark());
        }
        Token$ID[] token$IDArray3 = new Token$ID[1];
        token$IDArray3[0] = Token$ID.DocumentEnd;
        if (!a.this$0.scanner.checkToken(token$IDArray3)) {
            Token a3 = a.this$0.scanner.peekToken();
            throw new ParserException("while parsing a block mapping", (Mark)ParserImpl.access$600(a.this$0).pop(), new StringBuilder().insert(0, "expected <block end>, but found ").append((Object)a3.getTokenId()).toString(), a3.getStartMark());
        }
        ParserImpl$ParseBlockMappingKey parserImpl$ParseBlockMappingKey = a;
        Token a4 = parserImpl$ParseBlockMappingKey.this$0.scanner.getToken();
        SequenceEndEvent a5 = new SequenceEndEvent(a4.getStartMark(), a4.getEndMark());
        ParserImpl.access$102(parserImpl$ParseBlockMappingKey.this$0, (Production)ParserImpl.access$1100(a.this$0).pop());
        ParserImpl.access$600(a.this$0).pop();
        return a5;
    }

    public ParserImpl$ParseBlockMappingKey(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockMappingKey a3;
    }

    private ParserImpl$ParseBlockMappingKey(ParserImpl parserImpl) {
        ParserImpl$ParseBlockMappingKey a;
        a.this$0 = parserImpl;
    }
}

