/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.nbt;

import java.util.Stack;
import java.util.regex.Pattern;
import net.minecraft.nbt.JsonToNBT$Any;
import net.minecraft.nbt.JsonToNBT$Compound;
import net.minecraft.nbt.JsonToNBT$List;
import net.minecraft.nbt.JsonToNBT$Primitive;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.MinecraftException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class JsonToNBT {
    private static final Logger logger = LogManager.getLogger();
    private static final Pattern field_179273_b = Pattern.compile("\\[[-+\\d|,\\s]+\\]");

    private static String func_150314_a(String a, boolean a2) throws MinecraftException {
        if (a2 && ((a = a.trim()).startsWith("{") || a.startsWith("["))) {
            return a;
        }
        int a3 = JsonToNBT.func_150312_a(a, ':');
        if (a3 == -1) {
            if (a2) {
                return a;
            }
            throw new MinecraftException(new StringBuilder().insert(0, "Unable to locate name/value separator for string: ").append(a).toString());
        }
        return a.substring(a3 + 1).trim();
    }

    public static int func_150310_b(String a) throws MinecraftException {
        int a2;
        int a3 = 0;
        boolean a4 = false;
        Stack<Character> a5 = new Stack<Character>();
        int n = a2 = 0;
        while (n < a.length()) {
            block17: {
                char a6;
                block18: {
                    block21: {
                        block19: {
                            block20: {
                                block16: {
                                    a6 = a.charAt(a2);
                                    if (a6 != '\"') break block16;
                                    if (JsonToNBT.func_179271_b(a, a2)) {
                                        if (!a4) {
                                            throw new MinecraftException(new StringBuilder().insert(0, "Illegal use of \\\": ").append(a).toString());
                                        }
                                    } else {
                                        a4 = !a4;
                                    }
                                    break block17;
                                }
                                if (a4) break block17;
                                if (a6 == '{') break block18;
                                if (a6 == '[') break block18;
                                if (a6 != '}') break block19;
                                if (a5.isEmpty()) break block20;
                                if (((Character)a5.pop()).charValue() == '{') break block19;
                            }
                            throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced curly brackets {}: ").append(a).toString());
                        }
                        if (a6 != ']') break block17;
                        if (a5.isEmpty()) break block21;
                        if (((Character)a5.pop()).charValue() == '[') break block17;
                    }
                    throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced square brackets []: ").append(a).toString());
                }
                if (a5.isEmpty()) {
                    ++a3;
                }
                a5.push(Character.valueOf(a6));
            }
            n = ++a2;
        }
        if (a4) {
            throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced quotation: ").append(a).toString());
        }
        if (!a5.isEmpty()) {
            throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced brackets: ").append(a).toString());
        }
        if (a3 == 0 && !a.isEmpty()) {
            a3 = 1;
        }
        return a3;
    }

    private static JsonToNBT$Any func_179270_a(String a, boolean a2) throws MinecraftException {
        String string = a;
        String a3 = JsonToNBT.func_150313_b(string, a2);
        String a4 = JsonToNBT.func_150314_a(string, a2);
        String[] stringArray = new String[2];
        stringArray[0] = a3;
        stringArray[1] = a4;
        return JsonToNBT.func_179272_a(stringArray);
    }

    public static NBTTagCompound getTagFromJson(String a) throws MinecraftException {
        if (!(a = a.trim()).startsWith("{")) {
            throw new MinecraftException("Invalid tag encountered, expected '{' as first char.");
        }
        if (JsonToNBT.func_150310_b(a) != 1) {
            throw new MinecraftException("Encountered multiple top tags, only one expected");
        }
        return (NBTTagCompound)JsonToNBT.func_150316_a("tag", a).parse();
    }

    public JsonToNBT() {
        JsonToNBT a;
    }

    public static JsonToNBT$Any func_179272_a(String ... a) throws MinecraftException {
        return JsonToNBT.func_150316_a(a[0], a[1]);
    }

    private static String func_179269_a(String a, int a2) throws MinecraftException {
        Stack<Character> a3 = new Stack<Character>();
        int a4 = a2 + 1;
        boolean a5 = false;
        boolean a6 = false;
        boolean a7 = false;
        int a8 = 0;
        int n = a4;
        while (n < a.length()) {
            char c;
            block17: {
                char a9;
                block16: {
                    block18: {
                        block21: {
                            block22: {
                                block19: {
                                    block20: {
                                        block14: {
                                            block15: {
                                                a9 = a.charAt(a4);
                                                if (a9 != '\"') break block14;
                                                if (!JsonToNBT.func_179271_b(a, a4)) break block15;
                                                if (!a5) {
                                                    throw new MinecraftException(new StringBuilder().insert(0, "Illegal use of \\\": ").append(a).toString());
                                                }
                                                break block16;
                                            }
                                            a5 = !a5;
                                            if (a5 && !a7) {
                                                a6 = true;
                                            }
                                            if (a5) break block16;
                                            a8 = a4;
                                            c = a9;
                                            break block17;
                                        }
                                        if (a5) break block16;
                                        if (a9 == '{') break block18;
                                        if (a9 == '[') break block18;
                                        if (a9 != '}') break block19;
                                        if (a3.isEmpty()) break block20;
                                        if (((Character)a3.pop()).charValue() == '{') break block19;
                                    }
                                    throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced curly brackets {}: ").append(a).toString());
                                }
                                if (a9 != ']') break block21;
                                if (a3.isEmpty()) break block22;
                                if (((Character)a3.pop()).charValue() == '[') break block21;
                            }
                            throw new MinecraftException(new StringBuilder().insert(0, "Unbalanced square brackets []: ").append(a).toString());
                        }
                        if (a9 == ',' && a3.isEmpty()) {
                            return a.substring(0, a4);
                        }
                        break block16;
                    }
                    a3.push(Character.valueOf(a9));
                }
                c = a9;
            }
            if (!Character.isWhitespace(c)) {
                if (!a5 && a6 && a8 != a4) {
                    return a.substring(0, a8 + 1);
                }
                a7 = true;
            }
            n = ++a4;
        }
        return a.substring(0, a4);
    }

    private static String func_150313_b(String a, boolean a2) throws MinecraftException {
        if (a2 && ((a = a.trim()).startsWith("{") || a.startsWith("["))) {
            return "";
        }
        int a3 = JsonToNBT.func_150312_a(a, ':');
        if (a3 == -1) {
            if (a2) {
                return "";
            }
            throw new MinecraftException(new StringBuilder().insert(0, "Unable to locate name/value separator for string: ").append(a).toString());
        }
        return a.substring(0, a3).trim();
    }

    private static boolean func_179271_b(String a, int a2) {
        if (a2 > 0) {
            if (a.charAt(a2 - 1) == '\\') {
                if (!JsonToNBT.func_179271_b(a, a2 - 1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static JsonToNBT$Any func_150316_a(String a, String a2) throws MinecraftException {
        if ((a2 = a2.trim()).startsWith("{")) {
            String string = a2;
            a2 = string.substring(1, string.length() - 1);
            JsonToNBT$Compound a3 = new JsonToNBT$Compound(a);
            String string2 = a2;
            while (string2.length() > 0) {
                char a4;
                String a5 = JsonToNBT.func_150311_c(a2, true);
                if (a5.length() > 0) {
                    a4 = '\u0000';
                    a3.field_150491_b.add(JsonToNBT.func_179270_a(a5, a4 != '\u0000'));
                }
                if (a2.length() < a5.length() + 1) {
                    return a3;
                }
                a4 = a2.charAt(a5.length());
                if (a4 != ',') {
                    if (a4 != '{') {
                        if (a4 != '}') {
                            if (a4 != '[') {
                                if (a4 != ']') {
                                    throw new MinecraftException(new StringBuilder().insert(0, "Unexpected token '").append(a4).append("' at: ").append(a2.substring(a5.length())).toString());
                                }
                            }
                        }
                    }
                }
                string2 = a2.substring(a5.length() + 1);
            }
            return a3;
        }
        if (a2.startsWith("[") && !field_179273_b.matcher(a2).matches()) {
            String string = a2;
            a2 = string.substring(1, string.length() - 1);
            JsonToNBT$List a6 = new JsonToNBT$List(a);
            String string3 = a2;
            while (string3.length() > 0) {
                char a7;
                String a8 = JsonToNBT.func_150311_c(a2, false);
                if (a8.length() > 0) {
                    a7 = '\u0001';
                    a6.field_150492_b.add(JsonToNBT.func_179270_a(a8, a7 != '\u0000'));
                }
                if (a2.length() < a8.length() + 1) {
                    return a6;
                }
                a7 = a2.charAt(a8.length());
                if (a7 != ',') {
                    if (a7 != '{') {
                        if (a7 != '}') {
                            if (a7 != '[') {
                                if (a7 != ']') {
                                    throw new MinecraftException(new StringBuilder().insert(0, "Unexpected token '").append(a7).append("' at: ").append(a2.substring(a8.length())).toString());
                                }
                            }
                        }
                    }
                }
                string3 = a2.substring(a8.length() + 1);
            }
            return a6;
        }
        return new JsonToNBT$Primitive(a, a2);
    }

    private static String func_150311_c(String a, boolean a2) throws MinecraftException {
        String string = a;
        int a3 = JsonToNBT.func_150312_a(string, ':');
        int a4 = JsonToNBT.func_150312_a(string, ',');
        if (a2) {
            if (a3 == -1) {
                throw new MinecraftException(new StringBuilder().insert(0, "Unable to locate name/value separator for string: ").append(a).toString());
            }
            if (a4 != -1 && a4 < a3) {
                throw new MinecraftException(new StringBuilder().insert(0, "Name error at: ").append(a).toString());
            }
        } else if (a3 == -1 || a3 > a4) {
            a3 = -1;
        }
        return JsonToNBT.func_179269_a(a, a3);
    }

    private static int func_150312_a(String a, char a2) {
        int a3 = 0;
        boolean a4 = true;
        int n = a3;
        while (n < a.length()) {
            block8: {
                block9: {
                    char a5;
                    block7: {
                        a5 = a.charAt(a3);
                        if (a5 != '\"') break block7;
                        if (!JsonToNBT.func_179271_b(a, a3)) {
                            a4 = !a4;
                        }
                        break block8;
                    }
                    if (!a4) break block8;
                    if (a5 == a2) {
                        return a3;
                    }
                    if (a5 == '{') break block9;
                    if (a5 != '[') break block8;
                }
                return -1;
            }
            n = ++a3;
        }
        return -1;
    }
}

