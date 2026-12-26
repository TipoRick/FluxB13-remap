/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class ScalarToken
extends Token {
    private final char style;
    private final String value;
    private final boolean plain;

    public String getValue() {
        ScalarToken a;
        return new StringBuilder().insert(0, "value=").append(a.value).append(", plain=").append(a.plain).append(", style=").append(a.style).toString();
    }

    public char getStyle() {
        ScalarToken a;
        return a.style;
    }

    public String getArguments() {
        ScalarToken a;
        return a.value;
    }

    public boolean getPlain() {
        ScalarToken a;
        return a.plain;
    }

    /*
     * WARNING - void declaration
     */
    public ScalarToken(String string, boolean bl, Mark mark, Mark mark2, char c) {
        void a;
        void a2;
        void a3;
        void a4;
        ScalarToken a5;
        ScalarToken scalarToken = a5;
        super((Mark)a4, (Mark)a3);
        a5.value = a2;
        scalarToken.plain = a;
        scalarToken.style = c;
    }

    public ScalarToken(String a, Mark a2, Mark a3, boolean a4) {
        a5(a, a4, a2, a3, '\u0000');
        ScalarToken a5;
    }

    public Token$ID getTokenId() {
        return Token$ID.BlockMappingStart;
    }
}

