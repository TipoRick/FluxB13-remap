/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseDocumentContent;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class ParserImpl$ParseDocumentEnd
implements Production {
    public final ParserImpl this$0;

    public Event produce() {
        ParserImpl$ParseDocumentEnd a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.Value;
        if (a.this$0.scanner.checkToken(token$IDArray)) {
            ParserImpl$ParseDocumentEnd parserImpl$ParseDocumentEnd = a;
            Token a2 = parserImpl$ParseDocumentEnd.this$0.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[2];
            token$IDArray2[0] = Token$ID.BlockSequenceStart;
            token$IDArray2[1] = Token$ID.FlowEntry;
            if (!parserImpl$ParseDocumentEnd.this$0.scanner.checkToken(token$IDArray2)) {
                ParserImpl$ParseDocumentEnd parserImpl$ParseDocumentEnd2 = a;
                ParserImpl.access$1100(parserImpl$ParseDocumentEnd2.this$0).push(new ParserImpl$ParseDocumentContent(a.this$0, null));
                return ParserImpl.access$2200(parserImpl$ParseDocumentEnd2.this$0);
            }
            ParserImpl$ParseDocumentEnd parserImpl$ParseDocumentEnd3 = a;
            ParserImpl.access$102(parserImpl$ParseDocumentEnd3.this$0, new ParserImpl$ParseDocumentContent(a.this$0, null));
            return ParserImpl.access$1200(parserImpl$ParseDocumentEnd3.this$0, a2.getEndMark());
        }
        ParserImpl$ParseDocumentEnd parserImpl$ParseDocumentEnd = a;
        ParserImpl.access$102(parserImpl$ParseDocumentEnd.this$0, new ParserImpl$ParseDocumentContent(a.this$0, null));
        Token a3 = a.this$0.scanner.peekToken();
        return ParserImpl.access$1200(parserImpl$ParseDocumentEnd.this$0, a3.getStartMark());
    }

    public ParserImpl$ParseDocumentEnd(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseDocumentEnd a3;
    }

    private ParserImpl$ParseDocumentEnd(ParserImpl parserImpl) {
        ParserImpl$ParseDocumentEnd a;
        a.this$0 = parserImpl;
    }
}

