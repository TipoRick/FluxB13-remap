/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingValue;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token$ID;

public class Class1194
implements Production {
    public final ParserImpl parserImpl;

    public Event method496() {
        Class1194 a;
        Token$ID[] token$IDArray = new Token$ID[4];
        token$IDArray[0] = Token$ID.Scalar;
        token$IDArray[1] = Token$ID.FlowSequenceEnd;
        token$IDArray[2] = Token$ID.Alias;
        token$IDArray[3] = Token$ID.StreamStart;
        if (a.parserImpl.scanner.checkToken(token$IDArray)) {
            Class1194 class1194 = a;
            Event a2 = ParserImpl.access$1200(a.parserImpl, class1194.parserImpl.scanner.peekToken().getStartMark());
            ParserImpl.access$102(class1194.parserImpl, (Production)ParserImpl.access$1100(a.parserImpl).pop());
            return a2;
        }
        return new ParserImpl$ParseBlockMappingValue(a.parserImpl, null).produce();
    }

    public Class1194(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        Class1194 a3;
    }

    private Class1194(ParserImpl parserImpl) {
        Class1194 a;
        a.parserImpl = parserImpl;
    }
}

