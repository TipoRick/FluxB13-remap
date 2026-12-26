/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.ArabicShaping
 *  com.ibm.icu.text.ArabicShapingException
 *  com.ibm.icu.text.Bidi
 *  org.apache.commons.io.IOUtils
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.gui;

import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.ArabicShapingException;
import com.ibm.icu.text.Bidi;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.lwjgl.opengl.GL11;
import today.flux.utility.SystemInfo;

public class FontRenderer
implements IResourceManagerReloadListener {
    private boolean unicodeFlag;
    private float posX;
    private boolean bidiFlag;
    private boolean randomStyle;
    public boolean boldStyle;
    private float posY;
    public float red;
    public int FONT_HEIGHT;
    public GameSettings gameSettings;
    private float[] array;
    private boolean italicStyle;
    private ResourceLocation locationFontTexture;
    public ResourceLocation resourceLocation;
    private static final ResourceLocation[] unicodePageLocations;
    private float blue;
    private float green;
    private byte[] glyphWidth;
    private int[] charWidth;
    public Random fontRandom;
    private float alpha;
    private float floatValue;
    private boolean underlineStyle;
    private boolean strikethroughStyle;
    private final TextureManager renderEngine;
    private int textColor;
    private boolean flag;

    public int drawStringWithShadow(String a, float a2, float a3, int a4) {
        FontRenderer a5;
        return a5.drawString(a, a2, a3, a4, true);
    }

    public int getStringWidth(String a) {
        int a2;
        if (a == null) {
            return 0;
        }
        float a3 = 0.0f;
        boolean a4 = false;
        int n = a2 = 0;
        while (n < a.length()) {
            float a5;
            block5: {
                block8: {
                    block6: {
                        block7: {
                            float f;
                            FontRenderer a6;
                            char a7 = a.charAt(a2);
                            a5 = a6.method2155(a7);
                            if (!(f < 0.0f)) break block5;
                            if (a2 >= a.length() - 1) break block5;
                            a7 = a.charAt(++a2);
                            if (a7 == 'l') break block6;
                            if (a7 == 'L') break block6;
                            if (a7 == 'r') break block7;
                            if (a7 != 'R') break block8;
                        }
                        a4 = false;
                        break block8;
                    }
                    a4 = true;
                }
                a5 = 0.0f;
            }
            a3 += a5;
            if (a4 && a5 > 0.0f) {
                a3 += 1.0f;
            }
            n = ++a2;
        }
        return (int)a3;
    }

    /*
     * Unable to fully structure code
     */
    private int splitStringWidth(String a, int a) {
        block12: {
            a = a.length();
            a = 0.0f;
            a = 0;
            a = -1;
            a = false;
            v0 = a;
            while (v0 < a) {
                block13: {
                    a = a.charAt(a);
                    switch (a) {
                        case '\n': {
                            --a;
                            while (false) {
                            }
                            v1 = a;
                            break block13;
                        }
                        case ' ': {
                            a = a;
                        }
                        default: {
                            a += a.method2155(a);
                            if (!a) break;
                            a += 1.0f;
                            v1 = a;
                            break block13;
                        }
                        case '\u00a7': {
                            if (a >= a - 1) break;
                            a = a.charAt(++a);
                            if (a == 'l') ** GOTO lbl52
                            if (a == 'L') ** GOTO lbl52
                            if (a != 'r') {
                                if (a != 'R' && !FontRenderer.isFormatSpecial(a)) break;
                            }
                            a = false;
                            v1 = a;
                            break block13;
lbl52:
                            // 2 sources

                            a = true;
                        }
                    }
                    v1 = a;
                }
                if (v1 == '\n') {
                    a = ++a;
                    v2 = a;
                    break block12;
                }
                if (a > (float)a) {
                    v2 = a;
                    break block12;
                }
                v0 = ++a;
            }
            v2 = a;
        }
        if (v2 != a) {
            if (a != -1 && a < a) {
                return a;
            }
        }
        return a;
    }

    private String bidiReorder(String a) {
        String string = a;
        while (string != null && a.endsWith("\n")) {
            String string2 = a;
            string = string2.substring(0, string2.length() - 1);
        }
        return a;
    }

    private void loadGlyphTexture(int a) {
        FontRenderer a2;
        a2.renderEngine.deleteTexture(a2.getUnicodePageLocation(a));
    }

    private static boolean isFormatColor(char a) {
        block5: {
            block3: {
                block4: {
                    block2: {
                        if (a < 'k') break block2;
                        if (a <= 'o') break block3;
                    }
                    if (a < 'K') break block4;
                    if (a <= 'O') break block3;
                }
                if (a == 'r') break block3;
                if (a != 'R') break block5;
            }
            return true;
        }
        return false;
    }

    /*
     * Unable to fully structure code
     */
    public String trimStringToWidth(String a, int a) {
        v0 = a;
        a = a.splitStringWidth(v0, a);
        if (v0.length() <= a) {
            return a;
        }
        v1 = a;
        a = v1.substring(0, a);
        a = v1.charAt(a);
        if (a == ' ') ** GOTO lbl-1000
        if (a == '\n') lbl-1000:
        // 2 sources

        {
            v2 = true;
        } else {
            v2 = false;
        }
        a = v2;
        a = new StringBuilder().insert(0, FontRenderer.trimStringNewline(a)).append(a.substring(a + (a ? 1 : 0))).toString();
        return new StringBuilder().insert(0, a).append("\n").append(a.trimStringToWidth(a, a)).toString();
    }

    public static void readFontTexture() {
        unicodePageLocations = new ResourceLocation[256];
    }

    @Override
    public void onResourceManagerReload(IResourceManager iResourceManager) {
        int a;
        FontRenderer a2;
        a2.locationFontTexture = FontRenderer.method2153(a2.resourceLocation);
        int n = a = 0;
        while (n < unicodePageLocations.length) {
            FontRenderer.unicodePageLocations[a++] = null;
            n = a;
        }
        a2.readGlyphSizes();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String trimStringNewline(String a) {
        String a2 = "";
        int a3 = -1;
        int a4 = a.length();
        while (true) {
            a3 = a.indexOf(167, a3 + 1);
            if (a3 == -1) {
                return a2;
            }
            if (a3 >= a4 - 1) continue;
            char a5 = a.charAt(a3 + 1);
            if (FontRenderer.isFormatSpecial(a5)) {
                a2 = new StringBuilder().insert(0, "\u00a7").append(a5).toString();
                continue;
            }
            if (!FontRenderer.isFormatColor(a5)) continue;
            a2 = new StringBuilder().insert(0, a2).append("\u00a7").append(a5).toString();
        }
    }

    /*
     * Unable to fully structure code
     */
    private void readGlyphSizes() {
        try {
            a = TextureUtil.readBufferedImage(Minecraft.getMinecraft().getResourceManager().getResource(a.locationFontTexture).getInputStream());
        }
        catch (IOException a) {
            throw new RuntimeException(a);
        }
        a = a.getWidth();
        v0 = a;
        a = v0.getHeight();
        a = a / 16;
        a = a / 16;
        a.red = a = (float)a / 128.0f;
        a = new int[a * a];
        v0.getRGB(0, 0, a, a, a, 0, a);
        var8_9 = false;
        v1 = a;
        while (true) {
            block10: {
                if (v1 >= 256) break;
                a = a % 16;
                a = a / 16;
                a = 0;
                v2 = a = a - 1;
                while (v2 >= 0) {
                    a = a * a + a;
                    a = true;
                    v3 = a = 0;
                    while (v3 < a && a) {
                        a = (a * a + a) * a;
                        if ((a[a + a] >> 24 & 255) > 16) {
                            a = false;
                        }
                        v3 = ++a;
                    }
                    if (!a) {
                        v4 = a;
                        break block10;
                    }
                    v2 = --a;
                }
                v4 = a;
            }
            if (v4 == 65) {
                // empty if block
            }
            if (a != 32) ** GOTO lbl88
            if (a <= 8) {
                a = (int)(2.0f * a);
                v5 = a;
            } else {
                a = (int)(1.5f * a);
lbl88:
                // 2 sources

                v5 = a;
            }
            v5.array[a++] = (float)(a + 1) / a + 1.0f;
            v1 = a;
        }
        a.<clinit>();
    }

    private String getFormatFromString(String a) {
        try {
            Bidi a2;
            Bidi bidi = a2 = new Bidi(new ArabicShaping(8).shape(a), 127);
            bidi.setReorderingMode(0);
            return bidi.writeReordered(2);
        }
        catch (ArabicShapingException a3) {
            return a;
        }
    }

    private float func_181559_a(char a, boolean a2) {
        FontRenderer a3;
        if (a == ' ') {
            return a3.array[a];
        }
        int a4 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(a);
        if (a4 != -1 && !a3.unicodeFlag) {
            return a3.renderDefaultChar(a4, a2);
        }
        return a3.renderUnicodeChar(a, a2);
    }

    /*
     * WARNING - void declaration
     */
    public FontRenderer(GameSettings gameSettings, ResourceLocation resourceLocation, TextureManager textureManager, boolean bl) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        FontRenderer a6;
        FontRenderer fontRenderer = a6;
        FontRenderer fontRenderer2 = a6;
        FontRenderer fontRenderer3 = a6;
        FontRenderer fontRenderer4 = a6;
        a6.array = new float[256];
        fontRenderer4.FONT_HEIGHT = 9;
        FontRenderer fontRenderer5 = a6;
        fontRenderer4.fontRandom = new Random();
        fontRenderer4.glyphWidth = new byte[65536];
        fontRenderer3.charWidth = new int[32];
        fontRenderer3.boldStyle = true;
        fontRenderer2.red = 1.0f;
        fontRenderer2.gameSettings = a5;
        fontRenderer.resourceLocation = a4;
        fontRenderer.locationFontTexture = a4;
        a6.renderEngine = a3;
        a6.unicodeFlag = a2;
        a6.locationFontTexture = FontRenderer.method2153(a6.resourceLocation);
        a3.deleteTexture(a6.locationFontTexture);
        int n = a = 0;
        while (true) {
            if (n >= 32) break;
            int a7 = (a >> 3 & 1) * 85;
            int a8 = (a >> 2 & 1) * 170 + a7;
            int a9 = (a >> 1 & 1) * 170 + a7;
            int a10 = (a >> 0 & 1) * 170 + a7;
            if (a == 6) {
                a8 += 85;
            }
            if (a5.flag9) {
                int a11 = (a8 * 30 + a9 * 59 + a10 * 11) / 100;
                int a12 = (a8 * 30 + a9 * 70) / 100;
                int a13 = (a8 * 30 + a10 * 70) / 100;
                a8 = a11;
                a9 = a12;
                a10 = a13;
            }
            if (a >= 16) {
                a8 /= 4;
                a9 /= 4;
                a10 /= 4;
            }
            a6.charWidth[a++] = (a8 & 0xFF) << 16 | (a9 & 0xFF) << 8 | a10 & 0xFF;
            n = a;
        }
        a6.method2156();
    }

    /*
     * Unable to fully structure code
     */
    public String trimStringToWidth(String a, int a, boolean a) {
        block7: {
            a = new StringBuilder();
            a = 0.0f;
            a = a ? a.length() - 1 : 0;
            a = a ? -1 : 1;
            a = false;
            a = false;
            v0 = a = a;
            while (v0 >= 0 && a < a.length() && a < (float)a) {
                block11: {
                    block8: {
                        block9: {
                            block10: {
                                a = a.charAt(a);
                                a = a.method2155(a);
                                if (!a) break block8;
                                a = false;
                                if (a == 'l') break block9;
                                if (a == 'L') break block9;
                                if (a == 'r') break block10;
                                if (a != 'R') ** GOTO lbl51
                            }
                            a = false;
                            v1 = a;
                            break block11;
                        }
                        a = true;
                        v1 = a;
                        break block11;
                    }
                    if (a < 0.0f) {
                        a = true;
                        v1 = a;
                    } else {
                        a += a;
                        if (a) {
                            a += 1.0f;
                        }
lbl51:
                        // 4 sources

                        v1 = a;
                    }
                }
                if (v1 > (float)a) {
                    v2 = a;
                    break block7;
                }
                v3 = a;
                if (a) {
                    v3.insert(0, a);
                    v4 = a;
                } else {
                    v3.append(a);
                    v4 = a;
                }
                v0 = v4 + a;
            }
            v2 = a;
        }
        return v2.toString();
    }

    private static ResourceLocation method2153(ResourceLocation a) {
        if (!SystemInfo.method2590()) {
            return a;
        }
        if (a == null) {
            return a;
        }
        String a2 = a.getResourceDomain();
        String a3 = "textures/";
        String a4 = "mcpatcher/";
        if (!a2.startsWith(a3)) {
            return a;
        }
        a2 = a2.substring(a3.length());
        a2 = new StringBuilder().insert(0, a4).append(a2).toString();
        ResourceLocation a5 = new ResourceLocation(a.toString(), a2);
        if (SystemInfo.method2579(SystemInfo.method2533(), a5)) {
            return a5;
        }
        return a;
    }

    /*
     * Unable to fully structure code
     */
    private void renderStringAtPos(String a, boolean a) {
        v0 = a = 0;
        while (v0 < a.length()) {
            block33: {
                block34: {
                    block28: {
                        block32: {
                            block29: {
                                block31: {
                                    block30: {
                                        a = a.charAt(a);
                                        if (a != '\u00a7') break block28;
                                        if (a + 1 >= a.length()) break block28;
                                        a = "0123456789abcdefklmnor".indexOf(a.toLowerCase().charAt(a + 1));
                                        if (a >= 16) break block29;
                                        v1 = a;
                                        v2 = a;
                                        a.italicStyle = false;
                                        v2.underlineStyle = false;
                                        v2.strikethroughStyle = false;
                                        v1.bidiFlag = false;
                                        v1.flag = false;
                                        if (a < 0) break block30;
                                        if (a <= 15) break block31;
                                    }
                                    a = 15;
                                }
                                if (a) {
                                    a += 16;
                                }
                                a.textColor = a = a.charWidth[a];
                                GlStateManager.color((float)(a >> 16) / 255.0f, (float)(a >> 8 & 255) / 255.0f, (float)(a & 255) / 255.0f, a.posX);
                                break block32;
                            }
                            if (a == 16) {
                                a.italicStyle = true;
                            } else if (a == 17) {
                                a.underlineStyle = true;
                            } else if (a == 18) {
                                a.strikethroughStyle = true;
                            } else if (a == 19) {
                                a.bidiFlag = true;
                            } else if (a == 20) {
                                a.flag = true;
                            } else if (a == 21) {
                                v3 = a;
                                a.italicStyle = false;
                                v3.underlineStyle = false;
                                v3.strikethroughStyle = false;
                                a.bidiFlag = false;
                                a.flag = false;
                                v4 = a;
                                GlStateManager.color(a.alpha, v4.blue, v4.green, a.posX);
                            }
                        }
                        ++a;
                        break block33;
                    }
                    a = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(a);
                    if (a.italicStyle) {
                        if (a != -1) {
                            a = a.getCharWidth(a);
                            while (a != a.getCharWidth(a = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".charAt(a = a.fontRandom.nextInt("\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".length())))) {
                            }
                            a = a;
                        }
                    }
                    v5 = a = a.unicodeFlag != false ? 0.5f : 1.0f / a.red;
                    if (a == '\u0000') break block34;
                    if (a != -1 && !a.unicodeFlag) ** GOTO lbl-1000
                }
                if (a) {
                    v6 = '\u0001';
                } else lbl-1000:
                // 2 sources

                {
                    v6 = '\u0000';
                }
                a = v6;
                if (a != '\u0000') {
                    v7 = a;
                    v7.posY -= a;
                    v7.floatValue -= a;
                }
                a = a.func_181559_a(a, a.flag);
                if (a != '\u0000') {
                    v8 = a;
                    v8.posY += a;
                    v8.floatValue += a;
                }
                if (a.underlineStyle) {
                    a.posY += a;
                    if (a != '\u0000') {
                        v9 = a;
                        v9.posY -= a;
                        v9.floatValue -= a;
                    }
                    a.func_181559_a(a, a.flag);
                    a.posY -= a;
                    if (a != '\u0000') {
                        v10 = a;
                        v10.posY += a;
                        v10.floatValue += a;
                    }
                    a += a;
                }
                if (a.strikethroughStyle) {
                    a = Tessellator.getInstance();
                    a = a.getWorldRenderer();
                    GlStateManager.enableRescaleNormal();
                    v11 = a;
                    v12 = a;
                    v13 = a;
                    v13.begin(7, DefaultVertexFormats.POSITION_TEX);
                    v14 = a;
                    v13.pos(a.posY, v14.floatValue + (float)(v14.FONT_HEIGHT / 2), 0.0).noColor();
                    v15 = a;
                    a.pos(v12.posY + a, v15.floatValue + (float)(v15.FONT_HEIGHT / 2), 0.0).noColor();
                    v16 = a;
                    v11.pos(v12.posY + a, v16.floatValue + (float)(v16.FONT_HEIGHT / 2) - 1.0f, 0.0).noColor();
                    v17 = a;
                    v11.pos(a.posY, v17.floatValue + (float)(v17.FONT_HEIGHT / 2) - 1.0f, 0.0).noColor();
                    a.<clinit>();
                    GlStateManager.disableNormalize();
                }
                if (a.bidiFlag) {
                    a = Tessellator.getInstance();
                    a = a.getWorldRenderer();
                    GlStateManager.enableRescaleNormal();
                    a.begin(7, DefaultVertexFormats.POSITION_TEX);
                    var11_12 = a.bidiFlag ? -1 : 0;
                    v18 = a;
                    v19 = a;
                    v20 = a;
                    a.pos(a.posY + (float)a, v20.floatValue + (float)v20.FONT_HEIGHT, 0.0).noColor();
                    v21 = a;
                    a.pos(v19.posY + a, v21.floatValue + (float)v21.FONT_HEIGHT, 0.0).noColor();
                    v22 = a;
                    v18.pos(v19.posY + a, v22.floatValue + (float)v22.FONT_HEIGHT - 1.0f, 0.0).noColor();
                    v23 = a;
                    v18.pos(a.posY + (float)a, v23.floatValue + (float)v23.FONT_HEIGHT - 1.0f, 0.0).noColor();
                    a.<clinit>();
                    GlStateManager.disableNormalize();
                }
                a.posY += a;
            }
            v0 = ++a;
        }
    }

    private void resetStyles() {
        FontRenderer a;
        FontRenderer fontRenderer = a;
        FontRenderer fontRenderer2 = a;
        a.italicStyle = false;
        fontRenderer2.underlineStyle = false;
        fontRenderer2.flag = false;
        fontRenderer.bidiFlag = false;
        fontRenderer.strikethroughStyle = false;
    }

    public int drawString(String a, int a2, int a3, int a4) {
        FontRenderer a5;
        if (!a5.boldStyle) {
            return 0;
        }
        return a5.drawString(a, a2, a3, a4, false);
    }

    private float renderDefaultChar(int a, boolean a2) {
        FontRenderer a3;
        int a4 = a % 16 * 8;
        int a5 = a / 16 * 8;
        boolean a6 = a2;
        FontRenderer fontRenderer = a3;
        FontRenderer fontRenderer2 = a3;
        fontRenderer.renderEngine.deleteTexture(fontRenderer2.locationFontTexture);
        float a7 = fontRenderer.array[a];
        float a8 = 7.99f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)((float)a4 / 128.0f), (float)((float)a5 / 128.0f));
        GL11.glVertex3f((float)(fontRenderer2.posY + (float)a6), (float)a3.floatValue, (float)0.0f);
        GL11.glTexCoord2f((float)((float)a4 / 128.0f), (float)(((float)a5 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(fontRenderer.posY - (float)a6), (float)(a3.floatValue + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)(((float)a4 + a8 - 1.0f) / 128.0f), (float)((float)a5 / 128.0f));
        GL11.glVertex3f((float)(fontRenderer.posY + a8 - 1.0f + (float)a6), (float)a3.floatValue, (float)0.0f);
        GL11.glTexCoord2f((float)(((float)a4 + a8 - 1.0f) / 128.0f), (float)(((float)a5 + 7.99f) / 128.0f));
        GL11.glVertex3f((float)(fontRenderer.posY + a8 - 1.0f - (float)a6), (float)(a3.floatValue + 7.99f), (float)0.0f);
        GL11.glEnd();
        return a7;
    }

    public List listFormattedStringToWidth(String a, int a2) {
        FontRenderer a3;
        return Arrays.asList(a3.trimStringToWidth(a, a2).split("\n"));
    }

    private ResourceLocation getUnicodePageLocation(int a) {
        if (unicodePageLocations[a] == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            FontRenderer.unicodePageLocations[a] = new ResourceLocation(String.format("textures/font/unicode_page_%02x.png", objectArray));
            int n = a;
            FontRenderer.unicodePageLocations[n] = FontRenderer.method2153(unicodePageLocations[n]);
        }
        return unicodePageLocations[a];
    }

    public void setUnicodeFlag(boolean a) {
        a.randomStyle = a;
    }

    public boolean getUnicodeFlag() {
        FontRenderer a;
        return a.randomStyle;
    }

    public int getCharWidth(char a) {
        FontRenderer a2;
        return Math.round(a2.method2155(a));
    }

    /*
     * WARNING - void declaration
     */
    public void method2154(String string, float f, float f2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        fontRenderer.drawStringWithShadow(string, (float)(a4 - (float)(fontRenderer.getStringWidth((String)a3) / 2)), (float)a2, (int)a);
    }

    private float renderUnicodeChar(char a, boolean a2) {
        FontRenderer a3;
        if (a3.glyphWidth[a] == 0) {
            return 0.0f;
        }
        int a4 = a / 256;
        FontRenderer fontRenderer = a3;
        fontRenderer.loadGlyphTexture(a4);
        int a5 = fontRenderer.glyphWidth[a] >>> 4;
        int a6 = fontRenderer.glyphWidth[a] & 0xF;
        float a7 = a5;
        float a8 = a6 + 1;
        float a9 = (float)(a % 16 * 16) + a7;
        float a10 = (a & 0xFF) / 16 * 16;
        float a11 = a8 - a7 - 0.02f;
        float a12 = a2 ? 1.0f : 0.0f;
        GL11.glBegin((int)5);
        GL11.glTexCoord2f((float)(a9 / 256.0f), (float)(a10 / 256.0f));
        float f = a9;
        FontRenderer fontRenderer2 = a3;
        GL11.glVertex3f((float)(a3.posY + a12), (float)fontRenderer2.floatValue, (float)0.0f);
        GL11.glTexCoord2f((float)(f / 256.0f), (float)((a10 + 15.98f) / 256.0f));
        FontRenderer fontRenderer3 = a3;
        GL11.glVertex3f((float)(fontRenderer2.posY - a12), (float)(fontRenderer3.floatValue + 7.99f), (float)0.0f);
        GL11.glTexCoord2f((float)((f + a11) / 256.0f), (float)(a10 / 256.0f));
        FontRenderer fontRenderer4 = a3;
        GL11.glVertex3f((float)(fontRenderer3.posY + a11 / 2.0f + a12), (float)fontRenderer4.floatValue, (float)0.0f);
        GL11.glTexCoord2f((float)((f + a11) / 256.0f), (float)((a10 + 15.98f) / 256.0f));
        GL11.glVertex3f((float)(fontRenderer4.posY + a11 / 2.0f - a12), (float)(a3.floatValue + 7.99f), (float)0.0f);
        GL11.glEnd();
        return (a8 - a7) / 2.0f + 1.0f;
    }

    private float method2155(char a) {
        FontRenderer a2;
        if (a == '\u00a7') {
            return -1.0f;
        }
        if (a == ' ') {
            return a2.array[32];
        }
        int a3 = "\u00c0\u00c1\u00c2\u00c8\u00ca\u00cb\u00cd\u00d3\u00d4\u00d5\u00da\u00df\u00e3\u00f5\u011f\u0130\u0131\u0152\u0153\u015e\u015f\u0174\u0175\u017e\u0207\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000\u00c7\u00fc\u00e9\u00e2\u00e4\u00e0\u00e5\u00e7\u00ea\u00eb\u00e8\u00ef\u00ee\u00ec\u00c4\u00c5\u00c9\u00e6\u00c6\u00f4\u00f6\u00f2\u00fb\u00f9\u00ff\u00d6\u00dc\u00f8\u00a3\u00d8\u00d7\u0192\u00e1\u00ed\u00f3\u00fa\u00f1\u00d1\u00aa\u00ba\u00bf\u00ae\u00ac\u00bd\u00bc\u00a1\u00ab\u00bb\u2591\u2592\u2593\u2502\u2524\u2561\u2562\u2556\u2555\u2563\u2551\u2557\u255d\u255c\u255b\u2510\u2514\u2534\u252c\u251c\u2500\u253c\u255e\u255f\u255a\u2554\u2569\u2566\u2560\u2550\u256c\u2567\u2568\u2564\u2565\u2559\u2558\u2552\u2553\u256b\u256a\u2518\u250c\u2588\u2584\u258c\u2590\u2580\u03b1\u03b2\u0393\u03c0\u03a3\u03c3\u03bc\u03c4\u03a6\u0398\u03a9\u03b4\u221e\u2205\u2208\u2229\u2261\u00b1\u2265\u2264\u2320\u2321\u00f7\u2248\u00b0\u2219\u00b7\u221a\u207f\u00b2\u25a0\u0000".indexOf(a);
        if (a > '\u0000') {
            if (a3 != -1 && !a2.unicodeFlag) {
                return a2.array[a3];
            }
        }
        if (a2.glyphWidth[a] != 0) {
            FontRenderer fontRenderer = a2;
            int a4 = fontRenderer.glyphWidth[a] >>> 4;
            int a5 = fontRenderer.glyphWidth[a] & 0xF;
            if (a5 > 7) {
                a5 = 15;
                a4 = 0;
            }
            return (++a5 - a4) / 2 + 1;
        }
        return 0.0f;
    }

    private static boolean isFormatSpecial(char a) {
        block5: {
            block3: {
                block4: {
                    block2: {
                        if (a < '0') break block2;
                        if (a <= '9') break block3;
                    }
                    if (a < 'a') break block4;
                    if (a <= 'f') break block3;
                }
                if (a < 'A') break block5;
                if (a > 'F') break block5;
            }
            return true;
        }
        return false;
    }

    public void setBidiFlag(boolean a) {
        a.unicodeFlag = a;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    public void drawSplitString(String string, int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        a5.resetStyles();
        fontRenderer.textColor = a4;
        String a6 = fontRenderer.bidiReorder(string);
        fontRenderer.renderSplitString(a6, (int)a3, (int)a2, (int)a, false);
    }

    public int getColorCode(char a) {
        FontRenderer a2;
        int a3 = "0123456789abcdef".indexOf(a);
        if (a3 >= 0 && a3 < a2.charWidth.length) {
            return a2.charWidth[a3];
        }
        return 0xFFFFFF;
    }

    private void method2156() {
        InputStream a = null;
        try {
            FontRenderer a2;
            a = Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation("font/glyph_sizes.bin")).getInputStream();
            a.read(a2.glyphWidth);
        }
        catch (IOException a3) {
            try {
                throw new RuntimeException(a3);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(a);
                throw throwable;
            }
        }
        IOUtils.closeQuietly((InputStream)a);
        return;
    }

    public int drawString(String a, float a2, float a3, int a4, boolean a5) {
        FontRenderer a6;
        GlStateManager.disableTexture2D();
        a6.resetStyles();
        if (a5) {
            int a7 = a6.renderString(a, a2 + 1.0f, a3 + 1.0f, a4, true);
            a7 = Math.max(a7, a6.renderString(a, a2, a3, a4, false));
            return a7;
        }
        int a8 = a6.renderString(a, a2, a3, a4, false);
        return a8;
    }

    private void renderSplitString(String a, int a2, int a3, int a4, boolean a5) {
        FontRenderer a6;
        Iterator iterator;
        Iterator iterator2 = iterator = a6.listFormattedStringToWidth(a, a4).iterator();
        while (iterator2.hasNext()) {
            Object a7 = iterator.next();
            a6.renderStringAligned((String)a7, a2, a3, a4, a6.textColor, a5);
            a3 += a6.FONT_HEIGHT;
            iterator2 = iterator;
        }
    }

    public boolean getBidiFlag() {
        FontRenderer a;
        return a.unicodeFlag;
    }

    private int renderString(String a, float a2, float a3, int a4, boolean a5) {
        FontRenderer a6;
        if (a == null) {
            return 0;
        }
        if (a6.randomStyle) {
            a = a6.getFormatFromString(a);
        }
        if ((a4 & 0xFC000000) == 0) {
            a4 |= 0xFF000000;
        }
        if (a5) {
            a4 = (a4 & 0xFCFCFC) >> 2 | a4 & 0xFF000000;
        }
        int n = a4;
        FontRenderer fontRenderer = a6;
        fontRenderer.alpha = (float)(a4 >> 16 & 0xFF) / 255.0f;
        fontRenderer.blue = (float)(a4 >> 8 & 0xFF) / 255.0f;
        a6.green = (float)(n & 0xFF) / 255.0f;
        a6.posX = (float)(n >> 24 & 0xFF) / 255.0f;
        FontRenderer fontRenderer2 = a6;
        GlStateManager.color(a6.alpha, fontRenderer2.blue, fontRenderer2.green, a6.posX);
        a6.posY = a2;
        a6.floatValue = a3;
        a6.renderStringAtPos(a, a5);
        return (int)a6.posY;
    }

    public int sizeStringToWidth(String a, int a2) {
        FontRenderer a3;
        return a3.FONT_HEIGHT * a3.listFormattedStringToWidth(a, a2).size();
    }

    public String wrapFormattedStringToWidth(String a, int a2) {
        FontRenderer a3;
        return a3.trimStringToWidth(a, a2, false);
    }

    private int renderStringAligned(String a, int a2, int a3, int a4, int a5, boolean a6) {
        FontRenderer a7;
        if (a7.randomStyle) {
            FontRenderer fontRenderer = a7;
            int a8 = fontRenderer.getStringWidth(fontRenderer.getFormatFromString(a));
            a2 = a2 + a4 - a8;
        }
        return a7.renderString(a, a2, a3, a5, a6);
    }
}

