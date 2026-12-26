/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Iterator;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MovementInput;
import net.minecraft.util.StringUtils;

public class ChatComponentScore
extends ChatComponentStyle {
    private final String name;
    private final String objective;
    private String value;

    public String getName() {
        ChatComponentScore a;
        return new StringBuilder().insert(0, "ScoreComponent{name='").append(a.objective).append('\'').append(MovementInput.method163("i\u0003l\u0004e\u0015o\u0017c\\!")).append(a.name).append('\'').append(", siblings=").append((Object)a.value).append(MovementInput.method163("M&\u0012r\u0018j\u0004;")).append(a.getChatStyle()).append('}').toString();
    }

    public void setValue(String a) {
        a.value = a;
    }

    /*
     * WARNING - void declaration
     */
    public ChatComponentScore(String string, String string2) {
        void a;
        ChatComponentScore a2;
        ChatComponentScore chatComponentScore = a2;
        a2.value = "";
        chatComponentScore.objective = a;
        chatComponentScore.name = string2;
    }

    public String getObjective() {
        ChatComponentScore a;
        return a.name;
    }

    @Override
    public String getUnformattedTextForChat() {
        ChatComponentScore a;
        return a.objective;
    }

    @Override
    public boolean equals(Object a) {
        ChatComponentScore a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatComponentScore)) {
            return false;
        }
        ChatComponentScore a3 = (ChatComponentScore)a;
        if (a2.objective.equals(a3.objective) && a2.name.equals(a3.name) && super.equals(a)) {
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public String toString() {
        ChatComponentScore chatComponentScore;
        ChatComponentScore a;
        MinecraftServer a2 = MinecraftServer.N();
        if (a2 != null && a2.as() && StringUtils.isNullOrEmpty(a.value)) {
            ScoreObjective a3;
            Scoreboard a4 = a2.a(0).getScoreboard();
            if (a4.entityHasObjective(a.objective, a3 = a4.getObjective(a.name))) {
                Score a5 = a4.getValueFromObjective(a.objective, a3);
                Object[] objectArray = new Object[1];
                objectArray[0] = a5.getScorePoints();
                a.setValue(String.format("%d", objectArray));
                chatComponentScore = a;
                return chatComponentScore.value;
            }
            a.value = "";
        }
        chatComponentScore = a;
        return chatComponentScore.value;
    }

    @Override
    public ChatComponentScore createCopy() {
        ChatComponentScore a;
        ChatComponentScore a2;
        ChatComponentScore chatComponentScore = a2;
        ChatComponentScore chatComponentScore2 = a = new ChatComponentScore(chatComponentScore.objective, chatComponentScore.name);
        chatComponentScore2.setValue(a2.value);
        chatComponentScore2.setChatStyle(a2.getChatStyle().getParent());
        Iterator iterator = a2.getSiblings().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            IChatComponent a3 = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a.appendSibling(a3.createCopy());
        }
        return a;
    }
}

