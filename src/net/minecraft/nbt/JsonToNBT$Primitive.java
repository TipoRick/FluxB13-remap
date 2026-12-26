/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Iterables
 */
package net.minecraft.nbt;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.util.regex.Pattern;
import net.minecraft.nbt.JsonToNBT$Any;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.world.MinecraftException;

public class JsonToNBT$Primitive
extends JsonToNBT$Any {
    private static final Pattern DOUBLE;
    private static final Pattern FLOAT;
    public String jsonValue;
    private static final Pattern BYTE;
    private static final Pattern LONG;
    private static final Pattern SHORT;
    private static final Pattern INTEGER;
    private static final Splitter SPLITTER;
    private static final Pattern DOUBLE_UNTYPED;

    /*
     * Unable to fully structure code
     */
    @Override
    public NBTBase parse() throws MinecraftException {
        block19: {
            block18: {
                try {
                    if (!JsonToNBT$Primitive.SHORT.matcher(a.jsonValue).matches()) break block18;
                    return new NBTTagDouble(Double.parseDouble(a.jsonValue.substring(0, a.jsonValue.length() - 1)));
                }
                catch (NumberFormatException a) {
                    a.jsonValue = a.jsonValue.replaceAll("\\\\\"", "\"");
                    return new NBTTagString(a.jsonValue);
                }
            }
            if (!JsonToNBT$Primitive.BYTE.matcher(a.jsonValue).matches()) break block19;
            return new NBTTagFloat(Float.parseFloat(a.jsonValue.substring(0, a.jsonValue.length() - 1)));
        }
        if (JsonToNBT$Primitive.DOUBLE.matcher(a.jsonValue).matches()) {
            return new NBTTagByte(Byte.parseByte(a.jsonValue.substring(0, a.jsonValue.length() - 1)));
        }
        if (JsonToNBT$Primitive.DOUBLE_UNTYPED.matcher(a.jsonValue).matches()) {
            return new NBTTagLong(Long.parseLong(a.jsonValue.substring(0, a.jsonValue.length() - 1)));
        }
        if (JsonToNBT$Primitive.INTEGER.matcher(a.jsonValue).matches()) {
            return new NBTTagShort(Short.parseShort(a.jsonValue.substring(0, a.jsonValue.length() - 1)));
        }
        if (JsonToNBT$Primitive.LONG.matcher(a.jsonValue).matches()) {
            return new NBTTagInt(Integer.parseInt(a.jsonValue));
        }
        if (JsonToNBT$Primitive.FLOAT.matcher(a.jsonValue).matches()) {
            return new NBTTagDouble(Double.parseDouble(a.jsonValue));
        }
        if (a.jsonValue.equalsIgnoreCase("true") || a.jsonValue.equalsIgnoreCase("false")) {
            return new NBTTagByte((byte)Boolean.parseBoolean(a.jsonValue));
        }
        if (a.jsonValue.startsWith("[") && a.jsonValue.endsWith("]")) {
            a = a.jsonValue.substring(1, a.jsonValue.length() - 1);
            a = (String[])Iterables.toArray((Iterable)JsonToNBT$Primitive.SPLITTER.split((CharSequence)a), String.class);
            try {
                a = new int[a.length];
                v0 = a = 0;
                while (v0 < a.length) {
                    v1 = a++;
                    a[v1] = Integer.parseInt(a[v1].trim());
                    v0 = a;
                }
                return new NBTTagIntArray(a);
            }
            catch (NumberFormatException a) {
                return new NBTTagString(a.jsonValue);
            }
        }
        if (a.jsonValue.startsWith("\"") && a.jsonValue.endsWith("\"")) {
            a.jsonValue = a.jsonValue.substring(1, a.jsonValue.length() - 1);
        }
        a.jsonValue = a.jsonValue.replaceAll("\\\\\"", "\"");
        a = new StringBuilder();
        v2 = a = 0;
        while (v2 < a.jsonValue.length()) {
            if (a >= a.jsonValue.length() - 1) ** GOTO lbl-1000
            if (a.jsonValue.charAt(a) != '\\') ** GOTO lbl-1000
            if (a.jsonValue.charAt(a + 1) == '\\') {
                ++a;
                a.append('\\');
            } else lbl-1000:
            // 3 sources

            {
                a.append(a.jsonValue.charAt(a));
            }
            v2 = ++a;
        }
        return new NBTTagString(a.toString());
    }

    static {
        SHORT = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[d|D]");
        BYTE = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+[f|F]");
        DOUBLE = Pattern.compile("[-+]?[0-9]+[b|B]");
        DOUBLE_UNTYPED = Pattern.compile("[-+]?[0-9]+[l|L]");
        INTEGER = Pattern.compile("[-+]?[0-9]+[s|S]");
        LONG = Pattern.compile("[-+]?[0-9]+");
        FLOAT = Pattern.compile("[-+]?[0-9]*\\.?[0-9]+");
        SPLITTER = Splitter.on((char)',').omitEmptyStrings();
    }

    /*
     * WARNING - void declaration
     */
    public JsonToNBT$Primitive(String string, String string2) {
        void a;
        JsonToNBT$Primitive a2;
        JsonToNBT$Primitive jsonToNBT$Primitive = a2;
        jsonToNBT$Primitive.DOUBLE_UNTYPED = a;
        jsonToNBT$Primitive.jsonValue = string2;
    }
}

