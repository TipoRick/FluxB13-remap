/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.representer;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public class SafeRepresenter$IteratorWrapper
implements Production {
    public final ParserImpl parserImpl;

    private SafeRepresenter$IteratorWrapper(ParserImpl parserImpl) {
        SafeRepresenter$IteratorWrapper a;
        a.parserImpl = parserImpl;
    }

    public Event method1701() {
        SafeRepresenter$IteratorWrapper a;
        Token$ID[] token$IDArray = new Token$ID[1];
        token$IDArray[0] = Token$ID.Value;
        if (a.parserImpl.scanner.checkToken(token$IDArray)) {
            SafeRepresenter$IteratorWrapper safeRepresenter$IteratorWrapper = a;
            Token a2 = safeRepresenter$IteratorWrapper.parserImpl.scanner.getToken();
            Token$ID[] token$IDArray2 = new Token$ID[3];
            token$IDArray2[0] = Token$ID.Directive;
            token$IDArray2[1] = Token$ID.Value;
            token$IDArray2[2] = Token$ID.DocumentEnd;
            if (!safeRepresenter$IteratorWrapper.parserImpl.scanner.checkToken(token$IDArray2)) {
                SafeRepresenter$IteratorWrapper safeRepresenter$IteratorWrapper2 = a;
                ParserImpl.access$1100(safeRepresenter$IteratorWrapper2.parserImpl).push(new ParserImpl$ParseBlockMappingKey(a.parserImpl, null));
                return ParserImpl.access$2400(safeRepresenter$IteratorWrapper2.parserImpl);
            }
            SafeRepresenter$IteratorWrapper safeRepresenter$IteratorWrapper3 = a;
            ParserImpl.access$102(safeRepresenter$IteratorWrapper3.parserImpl, new ParserImpl$ParseBlockMappingKey(a.parserImpl, null));
            return ParserImpl.access$1200(safeRepresenter$IteratorWrapper3.parserImpl, a2.getEndMark());
        }
        SafeRepresenter$IteratorWrapper safeRepresenter$IteratorWrapper = a;
        ParserImpl.access$102(safeRepresenter$IteratorWrapper.parserImpl, new ParserImpl$ParseBlockMappingKey(a.parserImpl, null));
        Token a3 = a.parserImpl.scanner.peekToken();
        return ParserImpl.access$1200(safeRepresenter$IteratorWrapper.parserImpl, a3.getStartMark());
    }

    public SafeRepresenter$IteratorWrapper(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        SafeRepresenter$IteratorWrapper a3;
    }
}

