/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import java.util.List;
import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.error.YAMLException;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class DirectiveToken
extends Token {
    private final String name;
    private final List value;

    /*
     * WARNING - void declaration
     */
    public DirectiveToken(String string, List list, Mark mark, Mark mark2) {
        super((Mark)a4, (Mark)a3);
        void a;
        void a2;
        void a3;
        void a4;
        DirectiveToken a5;
        a5.name = a2;
        if (list != null) {
            if (a.size() != 2) {
                throw new YAMLException(new StringBuilder().insert(0, "Two strings must be provided instead of ").append(String.valueOf(a.size())).toString());
            }
        }
        a5.value = a;
    }

    public String getName() {
        DirectiveToken a;
        if (a.value != null) {
            return new StringBuilder().insert(0, "name=").append(a.name).append(", value=[").append(a.value.get(0)).append(", ").append(a.value.get(1)).append("]").toString();
        }
        return new StringBuilder().insert(0, "name=").append(a.name).toString();
    }

    public List getValue() {
        DirectiveToken a;
        return a.value;
    }

    public String getArguments() {
        DirectiveToken a;
        return a.name;
    }

    public Token$ID getTokenId() {
        return Token$ID.Scalar;
    }
}

