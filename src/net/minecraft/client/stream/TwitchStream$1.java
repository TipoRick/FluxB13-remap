/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  com.mojang.authlib.properties.Property
 *  tv.twitch.AuthToken
 */
package net.minecraft.client.stream;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.properties.Property;
import java.io.IOException;
import java.net.URL;
import java.net.URLEncoder;
import net.minecraft.client.stream.IStream$AuthFailureReason;
import net.minecraft.client.stream.TwitchStream;
import net.minecraft.client.stream.TwitchStream$1$1;
import net.minecraft.util.HttpUtil;
import net.minecraft.util.JsonUtils;
import tv.twitch.AuthToken;

public class TwitchStream$1
extends Thread {
    public final TwitchStream field_153084_b;
    public final Property field_153083_a;

    /*
     * WARNING - void declaration
     */
    public TwitchStream$1(TwitchStream twitchStream, String string, Property property) {
        TwitchStream$1 a;
        void a2;
        a.field_153084_b = a2;
        a.field_153083_a = property;
        super(string);
    }

    @Override
    public void run() {
        TwitchStream$1 a;
        block3: {
            try {
                URL a2 = new URL(new StringBuilder().insert(0, "https://api.twitch.tv/kraken?oauth_token=").append(URLEncoder.encode(a.field_153083_a.getValue(), "UTF-8")).toString());
                String a3 = HttpUtil.get(a2);
                JsonObject a4 = JsonUtils.getJsonObject(JsonUtils.getJsonObject(new JsonParser().parse(a3), "Response"), "token");
                if (!JsonUtils.isBoolean(a4, "valid")) break block3;
                String a5 = JsonUtils.getString(a4, "user_name");
                Object[] objectArray = new Object[1];
                objectArray[0] = a5;
                TwitchStream.access$000().debug(TwitchStream.STREAM_MARKER, "Authenticated with twitch; username is {}", objectArray);
                AuthToken a6 = new AuthToken();
                TwitchStream$1 twitchStream$1 = a;
                new AuthToken().data = twitchStream$1.field_153083_a.getValue();
                TwitchStream.access$100(twitchStream$1.field_153084_b).func_152818_a(a5, a6);
                TwitchStream$1 twitchStream$12 = a;
                TwitchStream.access$200(twitchStream$12.field_153084_b).func_152998_c(a5);
                TwitchStream.access$200(twitchStream$12.field_153084_b).func_152994_a(a6);
                Runtime.getRuntime().addShutdownHook(new TwitchStream$1$1(a, "Twitch shutdown hook"));
                TwitchStream.access$100(twitchStream$12.field_153084_b).requestCommercial();
                TwitchStream.access$200(a.field_153084_b).func_152993_m();
                return;
            }
            catch (IOException a7) {
                TwitchStream.access$302(a.field_153084_b, IStream$AuthFailureReason.ERROR);
                TwitchStream.access$000().error(TwitchStream.STREAM_MARKER, "Could not authenticate with twitch", (Throwable)a7);
                return;
            }
        }
        TwitchStream.access$302(a.field_153084_b, IStream$AuthFailureReason.INVALID_TOKEN);
        TwitchStream.access$000().error(TwitchStream.STREAM_MARKER, "Given twitch access token is invalid");
    }
}

