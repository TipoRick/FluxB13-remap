/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiErrorScreen;
import net.minecraft.client.gui.GuiRenameWorld;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld$List;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.NBTException;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.storage.ISaveFormat;
import net.minecraft.world.storage.ISaveHandler;
import net.minecraft.world.storage.SaveFormatComparator;
import net.minecraft.world.storage.WorldInfo;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiSelectWorld
extends GuiScreen
implements GuiYesNoCallback {
    private List field_146639_s;
    private static final Logger logger;
    public GuiScreen parentScreen;
    private String field_146628_f;
    private GuiButton deleteButton;
    private String field_146637_u;
    private GuiButton selectButton;
    private final DateFormat field_146633_h;
    private int field_146640_r;
    private boolean field_146634_i;
    private GuiSelectWorld$List field_146638_t;
    private GuiButton renameButton;
    private boolean field_146643_x;
    private String[] field_146635_w;
    public String field_146636_v;
    private GuiButton recreateButton;

    @Override
    public void initGui() throws IOException {
        GuiSelectWorld a;
        GuiSelectWorld guiSelectWorld = a;
        super.handleKeyboardInput();
        guiSelectWorld.field_146638_t.bindAmountScrolled();
    }

    public String func_146621_a(int a) {
        GuiSelectWorld a2;
        return ((SaveFormatComparator)a2.field_146639_s.get(a)).getDisplayName();
    }

    public static int access$100(GuiSelectWorld a) {
        return a.field_146640_r;
    }

    public static String access$600(GuiSelectWorld a) {
        return a.field_146637_u;
    }

    public static List access$000(GuiSelectWorld a) {
        return a.field_146639_s;
    }

    public static GuiButton access$200(GuiSelectWorld a) {
        return a.selectButton;
    }

    public static DateFormat access$700(GuiSelectWorld a) {
        return a.field_146633_h;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiSelectWorld a2;
            if (a.width == 2) {
                GuiSelectWorld guiSelectWorld = a2;
                String a3 = guiSelectWorld.func_146614_d(guiSelectWorld.field_146640_r);
                if (a3 != null) {
                    GuiSelectWorld guiSelectWorld2 = a2;
                    a2.field_146643_x = true;
                    GuiYesNo a4 = GuiSelectWorld.func_152129_a(guiSelectWorld2, a3, guiSelectWorld2.field_146640_r);
                    ((Minecraft)((Object)guiSelectWorld2.field_146638_t)).displayGuiScreen(a4);
                    return;
                }
            } else {
                if (a.width == 1) {
                    GuiSelectWorld guiSelectWorld = a2;
                    guiSelectWorld.func_146615_e(guiSelectWorld.field_146640_r);
                    return;
                }
                if (a.width == 3) {
                    ((Minecraft)((Object)a2.field_146638_t)).displayGuiScreen(new GuiCreateWorld(a2));
                    return;
                }
                if (a.width == 6) {
                    GuiSelectWorld guiSelectWorld = a2;
                    ((Minecraft)((Object)a2.field_146638_t)).displayGuiScreen(new GuiRenameWorld(guiSelectWorld, guiSelectWorld.func_146621_a(guiSelectWorld.field_146640_r)));
                    return;
                }
                if (a.width == 0) {
                    GuiSelectWorld guiSelectWorld = a2;
                    ((Minecraft)((Object)guiSelectWorld.field_146638_t)).displayGuiScreen(guiSelectWorld.parentScreen);
                    return;
                }
                if (a.width == 7) {
                    GuiCreateWorld a3 = new GuiCreateWorld(a2);
                    GuiSelectWorld guiSelectWorld = a2;
                    ISaveHandler a5 = ((Minecraft)((Object)a2.field_146638_t)).getSaveLoader().getSaveLoader(guiSelectWorld.func_146621_a(guiSelectWorld.field_146640_r), false);
                    WorldInfo a6 = a5.loadWorldInfo();
                    a5.flush();
                    a3.func_146318_a(a6);
                    ((Minecraft)((Object)guiSelectWorld.field_146638_t)).displayGuiScreen(a3);
                    return;
                }
                a2.field_146638_t.actionPerformed(a);
            }
        }
    }

    public static String[] access$900(GuiSelectWorld a) {
        return a.field_146635_w;
    }

    public static String access$800(GuiSelectWorld a) {
        return a.field_146628_f;
    }

    @Override
    public void handleMouseInput() {
        GuiSelectWorld a;
        a.field_146636_v = I18n.format("selectWorld.title", new Object[0]);
        try {
            a.<clinit>();
        }
        catch (NBTException a2) {
            logger.error("Couldn't load level list", (Throwable)a2);
            ((Minecraft)((Object)a.field_146638_t)).displayGuiScreen(new GuiErrorScreen("Unable to load worlds", a2.getMessage()));
            return;
        }
        a.field_146637_u = I18n.format("selectWorld.world", new Object[0]);
        a.field_146628_f = I18n.format("selectWorld.conversion", new Object[0]);
        a.field_146635_w[WorldSettings$GameType.NOT_SET.getID()] = I18n.format("gameMode.survival", new Object[0]);
        a.field_146635_w[WorldSettings$GameType.SURVIVAL.getID()] = I18n.format("gameMode.creative", new Object[0]);
        a.field_146635_w[WorldSettings$GameType.ADVENTURE.getID()] = I18n.format("gameMode.adventure", new Object[0]);
        a.field_146635_w[WorldSettings$GameType.SPECTATOR.getID()] = I18n.format("gameMode.spectator", new Object[0]);
        GuiSelectWorld guiSelectWorld = a;
        a.field_146638_t = new GuiSelectWorld$List(guiSelectWorld, (Minecraft)((Object)guiSelectWorld.field_146638_t));
        a.field_146638_t.func_148132_a(4, 5);
        a.func_146618_g();
        a.field_146638_t.field_148163_i = true;
    }

    public static void func_146627_h() {
        logger = LogManager.getLogger();
    }

    public static int access$102(GuiSelectWorld a, int a2) {
        a.field_146640_r = a2;
        return a.field_146640_r;
    }

    public static GuiButton access$300(GuiSelectWorld a) {
        return a.recreateButton;
    }

    public String func_146614_d(int a) {
        GuiSelectWorld a2;
        String a3 = ((SaveFormatComparator)a2.field_146639_s.get(a)).getFileName();
        if (StringUtils.isEmpty((CharSequence)a3)) {
            a3 = I18n.format("selectWorld.world", new Object[0]) + " " + (a + 1);
        }
        return a3;
    }

    public static GuiButton access$400(GuiSelectWorld a) {
        return a.deleteButton;
    }

    public void func_146615_e(int a) {
        GuiSelectWorld a2;
        ((Minecraft)((Object)a2.field_146638_t)).displayGuiScreen(null);
        if (!a2.field_146634_i) {
            String a3;
            a2.field_146634_i = true;
            String a4 = a2.func_146621_a(a);
            if (a4 == null) {
                a4 = new StringBuilder().insert(0, "World").append(a).toString();
            }
            if ((a3 = a2.func_146614_d(a)) == null) {
                a3 = new StringBuilder().insert(0, "World").append(a).toString();
            }
            if (((Minecraft)((Object)a2.field_146638_t)).getSaveLoader().func_154334_a(a4)) {
                ((Minecraft)((Object)a2.field_146638_t)).launchIntegratedServer(a4, a3, null);
            }
        }
    }

    public static GuiYesNo func_152129_a(GuiYesNoCallback a, String a2, int a3) {
        String a4 = I18n.format("selectWorld.deleteQuestion", new Object[0]);
        String a5 = new StringBuilder().insert(0, "'").append(a2).append("' ").append(I18n.format("selectWorld.deleteWarning", new Object[0])).toString();
        String a6 = I18n.format("selectWorld.deleteButton", new Object[0]);
        String a7 = I18n.format("gui.cancel", new Object[0]);
        return new GuiYesNo(a, a4, a5, a6, a7, a3);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void confirmClicked(boolean a, int a2) {
        GuiSelectWorld a3;
        if (a3.field_146643_x) {
            GuiSelectWorld guiSelectWorld;
            block4: {
                a3.field_146643_x = false;
                if (a) {
                    void a4;
                    ISaveFormat iSaveFormat = ((Minecraft)((Object)a3.field_146638_t)).getSaveLoader();
                    void v0 = a4;
                    v0.flushCache();
                    v0.canLoadWorld(a3.func_146621_a(a2));
                    try {
                        a3.<clinit>();
                        guiSelectWorld = a3;
                        break block4;
                    }
                    catch (NBTException a5) {
                        logger.error("Couldn't load level list", (Throwable)a5);
                    }
                }
                guiSelectWorld = a3;
            }
            ((Minecraft)((Object)guiSelectWorld.field_146638_t)).displayGuiScreen(a3);
        }
    }

    public static GuiButton access$500(GuiSelectWorld a) {
        return a.renameButton;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiSelectWorld a4;
        GuiSelectWorld guiSelectWorld = a4;
        a4.field_146638_t.drawScreen((int)a3, (int)a2, (float)a);
        GuiSelectWorld guiSelectWorld2 = a4;
        guiSelectWorld.drawCenteredString((FontRenderer)((Object)guiSelectWorld.field_146639_s), guiSelectWorld2.field_146636_v, (int)(guiSelectWorld2.selectButton / 2), 20, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    public void func_146618_g() {
        GuiSelectWorld a;
        a.recreateButton = new GuiButton(1, (int)(a.selectButton / 2 - 154), (int)(a.deleteButton - 52), 150, 20, I18n.format("selectWorld.select", new Object[0]));
        a.buttonList.add(a.recreateButton);
        a.buttonList.add(new GuiButton(3, (int)(a.selectButton / 2 + 4), (int)(a.deleteButton - 52), 150, 20, I18n.format("selectWorld.create", new Object[0])));
        a.renameButton = new GuiButton(6, (int)(a.selectButton / 2 - 154), (int)(a.deleteButton - 28), 72, 20, I18n.format("selectWorld.rename", new Object[0]));
        a.buttonList.add(a.renameButton);
        a.selectButton = new GuiButton(2, (int)(a.selectButton / 2 - 76), (int)(a.deleteButton - 28), 72, 20, I18n.format("selectWorld.delete", new Object[0]));
        a.buttonList.add(a.selectButton);
        a.deleteButton = new GuiButton(7, (int)(a.selectButton / 2 + 4), (int)(a.deleteButton - 28), 72, 20, I18n.format("selectWorld.recreate", new Object[0]));
        a.buttonList.add(a.deleteButton);
        a.buttonList.add(new GuiButton(0, (int)(a.selectButton / 2 + 82), (int)(a.deleteButton - 28), 72, 20, I18n.format("gui.cancel", new Object[0])));
        GuiSelectWorld guiSelectWorld = a;
        guiSelectWorld.recreateButton.enabled = false;
        guiSelectWorld.selectButton.enabled = false;
        guiSelectWorld.renameButton.enabled = false;
        guiSelectWorld.deleteButton.enabled = false;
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
    public GuiSelectWorld(GuiScreen guiScreen) {
        void a;
        GuiSelectWorld a2;
        GuiSelectWorld guiSelectWorld = a2;
        GuiSelectWorld guiSelectWorld2 = a2;
        guiSelectWorld2.field_146633_h = new SimpleDateFormat();
        guiSelectWorld.field_146636_v = "Select world";
        guiSelectWorld.field_146635_w = new String[4];
        a2.parentScreen = a;
    }
}

