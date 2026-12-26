/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.settings;

import net.minecraft.util.MathHelper;

public final class GameSettings$Options
extends Enum {
    public static final /* enum */ GameSettings$Options INVERT_MOUSE;
    public static final /* enum */ GameSettings$Options SENSITIVITY;
    public static final /* enum */ GameSettings$Options FOV;
    public static final /* enum */ GameSettings$Options GAMMA;
    private final boolean enumFloat;
    public static final /* enum */ GameSettings$Options SATURATION;
    public static final /* enum */ GameSettings$Options RENDER_DISTANCE;
    public static final /* enum */ GameSettings$Options VIEW_BOBBING;
    public static final /* enum */ GameSettings$Options ANAGLYPH;
    public static final /* enum */ GameSettings$Options FRAMERATE_LIMIT;
    public static final /* enum */ GameSettings$Options FBO_ENABLE;
    public static final /* enum */ GameSettings$Options RENDER_CLOUDS;
    public static final /* enum */ GameSettings$Options GRAPHICS;
    public static final /* enum */ GameSettings$Options AMBIENT_OCCLUSION;
    public static final /* enum */ GameSettings$Options GUI_SCALE;
    public static final /* enum */ GameSettings$Options PARTICLES;
    public static final /* enum */ GameSettings$Options CHAT_VISIBILITY;
    public static final /* enum */ GameSettings$Options CHAT_COLOR;
    public static final /* enum */ GameSettings$Options CHAT_LINKS;
    private final String enumString;
    public static final /* enum */ GameSettings$Options CHAT_OPACITY;
    public static final /* enum */ GameSettings$Options CHAT_LINKS_PROMPT;
    private final boolean enumBoolean;
    public static final /* enum */ GameSettings$Options SNOOPER_ENABLED;
    public static final /* enum */ GameSettings$Options USE_FULLSCREEN;
    public static final /* enum */ GameSettings$Options ENABLE_VSYNC;
    public static final /* enum */ GameSettings$Options USE_VBO;
    private static final GameSettings$Options[] $VALUES;
    public static final /* enum */ GameSettings$Options TOUCHSCREEN;
    public static final /* enum */ GameSettings$Options CHAT_SCALE;
    public static final /* enum */ GameSettings$Options CHAT_WIDTH;
    public static final /* enum */ GameSettings$Options CHAT_HEIGHT_FOCUSED;
    public static final /* enum */ GameSettings$Options CHAT_HEIGHT_UNFOCUSED;
    public static final /* enum */ GameSettings$Options MIPMAP_LEVELS;
    public static final /* enum */ GameSettings$Options FORCE_UNICODE_FONT;
    public static final /* enum */ GameSettings$Options STREAM_BYTES_PER_PIXEL;
    public static final /* enum */ GameSettings$Options STREAM_VOLUME_MIC;
    public static final /* enum */ GameSettings$Options STREAM_VOLUME_SYSTEM;
    public static final /* enum */ GameSettings$Options STREAM_KBPS;
    public static final /* enum */ GameSettings$Options STREAM_FPS;
    public static final /* enum */ GameSettings$Options STREAM_COMPRESSION;
    public static final /* enum */ GameSettings$Options STREAM_SEND_METADATA;
    public static final /* enum */ GameSettings$Options STREAM_CHAT_ENABLED;
    public static final /* enum */ GameSettings$Options STREAM_CHAT_USER_FILTER;
    public static final /* enum */ GameSettings$Options STREAM_MIC_TOGGLE_BEHAVIOR;
    public static final /* enum */ GameSettings$Options BLOCK_ALTERNATIVES;
    public static final /* enum */ GameSettings$Options REDUCED_DEBUG_INFO;
    public static final /* enum */ GameSettings$Options ENTITY_SHADOWS;
    public static final /* enum */ GameSettings$Options gameSettings$Options;
    public static final /* enum */ GameSettings$Options gameSettings$Options2;
    public static final /* enum */ GameSettings$Options gameSettings$Options3;
    public static final /* enum */ GameSettings$Options gameSettings$Options4;
    public static final /* enum */ GameSettings$Options gameSettings$Options5;
    public static final /* enum */ GameSettings$Options gameSettings$Options6;
    public static final /* enum */ GameSettings$Options gameSettings$Options7;
    private float valueStep;
    public static final /* enum */ GameSettings$Options gameSettings$Options8;
    public static final /* enum */ GameSettings$Options gameSettings$Options9;
    private float valueMin;
    public static final /* enum */ GameSettings$Options gameSettings$Options10;
    public static final /* enum */ GameSettings$Options gameSettings$Options11;
    public static final /* enum */ GameSettings$Options gameSettings$Options12;
    public static final /* enum */ GameSettings$Options gameSettings$Options13;
    public static final /* enum */ GameSettings$Options gameSettings$Options14;
    public static final /* enum */ GameSettings$Options gameSettings$Options15;
    public static final /* enum */ GameSettings$Options gameSettings$Options16;
    public static final /* enum */ GameSettings$Options gameSettings$Options17;
    public static final /* enum */ GameSettings$Options gameSettings$Options18;
    public static final /* enum */ GameSettings$Options gameSettings$Options19;
    public static final /* enum */ GameSettings$Options gameSettings$Options20;
    public static final /* enum */ GameSettings$Options gameSettings$Options21;
    public static final /* enum */ GameSettings$Options gameSettings$Options22;
    public static final /* enum */ GameSettings$Options gameSettings$Options23;
    private final float valueMax;
    public static final /* enum */ GameSettings$Options gameSettings$Options24;
    public static final /* enum */ GameSettings$Options gameSettings$Options25;
    public static final /* enum */ GameSettings$Options gameSettings$Options26;
    public static final /* enum */ GameSettings$Options gameSettings$Options27;
    public static final /* enum */ GameSettings$Options gameSettings$Options28;
    public static final /* enum */ GameSettings$Options gameSettings$Options29;
    public static final /* enum */ GameSettings$Options gameSettings$Options30;
    public static final /* enum */ GameSettings$Options gameSettings$Options31;
    public static final /* enum */ GameSettings$Options gameSettings$Options32;
    public static final /* enum */ GameSettings$Options gameSettings$Options33;
    public static final /* enum */ GameSettings$Options gameSettings$Options34;
    public static final /* enum */ GameSettings$Options gameSettings$Options35;
    public static final /* enum */ GameSettings$Options gameSettings$Options36;
    public static final /* enum */ GameSettings$Options gameSettings$Options37;
    public static final /* enum */ GameSettings$Options gameSettings$Options38;
    public static final /* enum */ GameSettings$Options gameSettings$Options39;
    public static final /* enum */ GameSettings$Options gameSettings$Options40;
    public static final /* enum */ GameSettings$Options gameSettings$Options41;
    public static final /* enum */ GameSettings$Options gameSettings$Options42;
    public static final /* enum */ GameSettings$Options gameSettings$Options43;
    public static final /* enum */ GameSettings$Options gameSettings$Options44;
    public static final /* enum */ GameSettings$Options gameSettings$Options45;
    public static final /* enum */ GameSettings$Options gameSettings$Options46;
    public static final /* enum */ GameSettings$Options gameSettings$Options47;
    public static final /* enum */ GameSettings$Options gameSettings$Options48;
    public static final /* enum */ GameSettings$Options gameSettings$Options49;
    public static final /* enum */ GameSettings$Options gameSettings$Options50;
    private static final GameSettings$Options[] array;
    public static final /* enum */ GameSettings$Options gameSettings$Options51;
    public static final /* enum */ GameSettings$Options gameSettings$Options52;
    public static final /* enum */ GameSettings$Options gameSettings$Options53;
    public static final /* enum */ GameSettings$Options gameSettings$Options54;
    public static final /* enum */ GameSettings$Options gameSettings$Options55;
    public static final /* enum */ GameSettings$Options gameSettings$Options56;
    public static final /* enum */ GameSettings$Options gameSettings$Options57;
    public static final /* enum */ GameSettings$Options gameSettings$Options58;
    public static final /* enum */ GameSettings$Options gameSettings$Options59;
    public static final /* enum */ GameSettings$Options gameSettings$Options60;
    public static final /* enum */ GameSettings$Options gameSettings$Options61;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GameSettings$Options(String a, boolean a2, boolean a3) {
        a6((String)var1_-1, (int)var2_-1, a, a2 ? '\u0001' : '\u0000', (String)a3, (boolean)a5, (boolean)a4, 0.0f, 1.0f, 0.0f);
        void a4;
        void a5;
        void var2_-1;
        void var1_-1;
        GameSettings$Options a6;
    }

    public String getEnumString() {
        GameSettings$Options a;
        return a.enumString;
    }

    public static float access$000(GameSettings$Options a) {
        return a.valueMin;
    }

    static {
        SENSITIVITY = new GameSettings$Options("INVERT_MOUSE", 0, "INVERT_MOUSE", 0, "options.invertMouse", false, true);
        gameSettings$Options8 = new GameSettings$Options("SENSITIVITY", 1, "SENSITIVITY", 1, "options.sensitivity", true, false);
        STREAM_FPS = new GameSettings$Options("FOV", 2, "FOV", 2, "options.fov", true, false, 30.0f, 110.0f, 1.0f);
        RENDER_DISTANCE = new GameSettings$Options("GAMMA", 3, "GAMMA", 3, "options.gamma", true, false);
        gameSettings$Options41 = new GameSettings$Options("SATURATION", 4, "SATURATION", 4, "options.saturation", true, false);
        GAMMA = new GameSettings$Options("RENDER_DISTANCE", 5, "RENDER_DISTANCE", 5, "options.renderDistance", true, false, 2.0f, 16.0f, 1.0f);
        gameSettings$Options47 = new GameSettings$Options("VIEW_BOBBING", 6, "VIEW_BOBBING", 6, "options.viewBobbing", false, true);
        gameSettings$Options11 = new GameSettings$Options("ANAGLYPH", 7, "ANAGLYPH", 7, "options.anaglyph", false, true);
        gameSettings$Options18 = new GameSettings$Options("FRAMERATE_LIMIT", 8, "FRAMERATE_LIMIT", 8, "options.framerateLimit", true, false, 0.0f, 260.0f, 5.0f);
        gameSettings$Options22 = new GameSettings$Options("FBO_ENABLE", 9, "FBO_ENABLE", 9, "options.fboEnable", false, true);
        PARTICLES = new GameSettings$Options("RENDER_CLOUDS", 10, "RENDER_CLOUDS", 10, "options.renderClouds", false, false);
        MIPMAP_LEVELS = new GameSettings$Options("GRAPHICS", 11, "GRAPHICS", 11, "options.graphics", false, false);
        gameSettings$Options35 = new GameSettings$Options("AMBIENT_OCCLUSION", 12, "AMBIENT_OCCLUSION", 12, "options.ao", false, false);
        gameSettings$Options51 = new GameSettings$Options("GUI_SCALE", 13, "GUI_SCALE", 13, "options.guiScale", false, false);
        STREAM_KBPS = new GameSettings$Options("PARTICLES", 14, "PARTICLES", 14, "options.particles", false, false);
        STREAM_SEND_METADATA = new GameSettings$Options("CHAT_VISIBILITY", 15, "CHAT_VISIBILITY", 15, "options.chat.visibility", false, false);
        CHAT_VISIBILITY = new GameSettings$Options("CHAT_COLOR", 16, "CHAT_COLOR", 16, "options.chat.color", false, true);
        gameSettings$Options13 = new GameSettings$Options("CHAT_LINKS", 17, "CHAT_LINKS", 17, "options.chat.links", false, true);
        VIEW_BOBBING = new GameSettings$Options("CHAT_OPACITY", 18, "CHAT_OPACITY", 18, "options.chat.opacity", true, false);
        STREAM_VOLUME_SYSTEM = new GameSettings$Options("CHAT_LINKS_PROMPT", 19, "CHAT_LINKS_PROMPT", 19, "options.chat.links.prompt", false, true);
        gameSettings$Options10 = new GameSettings$Options("SNOOPER_ENABLED", 20, "SNOOPER_ENABLED", 20, "options.snooper", false, true);
        gameSettings$Options21 = new GameSettings$Options("USE_FULLSCREEN", 21, "USE_FULLSCREEN", 21, "options.fullscreen", false, true);
        USE_VBO = new GameSettings$Options("ENABLE_VSYNC", 22, "ENABLE_VSYNC", 22, "options.vsync", false, true);
        gameSettings$Options19 = new GameSettings$Options("USE_VBO", 23, "USE_VBO", 23, "options.vbo", false, true);
        CHAT_LINKS = new GameSettings$Options("TOUCHSCREEN", 24, "TOUCHSCREEN", 24, "options.touchscreen", false, true);
        gameSettings$Options50 = new GameSettings$Options("CHAT_SCALE", 25, "CHAT_SCALE", 25, "options.chat.scale", true, false);
        gameSettings$Options3 = new GameSettings$Options("CHAT_WIDTH", 26, "CHAT_WIDTH", 26, "options.chat.width", true, false);
        CHAT_OPACITY = new GameSettings$Options("CHAT_HEIGHT_FOCUSED", 27, "CHAT_HEIGHT_FOCUSED", 27, "options.chat.height.focused", true, false);
        AMBIENT_OCCLUSION = new GameSettings$Options("CHAT_HEIGHT_UNFOCUSED", 28, "CHAT_HEIGHT_UNFOCUSED", 28, "options.chat.height.unfocused", true, false);
        BLOCK_ALTERNATIVES = new GameSettings$Options("MIPMAP_LEVELS", 29, "MIPMAP_LEVELS", 29, "options.mipmapLevels", true, false, 0.0f, 4.0f, 1.0f);
        gameSettings$Options59 = new GameSettings$Options("FORCE_UNICODE_FONT", 30, "FORCE_UNICODE_FONT", 30, "options.forceUnicodeFont", false, true);
        STREAM_MIC_TOGGLE_BEHAVIOR = new GameSettings$Options("STREAM_BYTES_PER_PIXEL", 31, "STREAM_BYTES_PER_PIXEL", 31, "options.stream.bytesPerPixel", true, false);
        FORCE_UNICODE_FONT = new GameSettings$Options("STREAM_VOLUME_MIC", 32, "STREAM_VOLUME_MIC", 32, "options.stream.micVolumne", true, false);
        gameSettings$Options28 = new GameSettings$Options("STREAM_VOLUME_SYSTEM", 33, "STREAM_VOLUME_SYSTEM", 33, "options.stream.systemVolume", true, false);
        gameSettings$Options55 = new GameSettings$Options("STREAM_KBPS", 34, "STREAM_KBPS", 34, "options.stream.kbps", true, false);
        SATURATION = new GameSettings$Options("STREAM_FPS", 35, "STREAM_FPS", 35, "options.stream.fps", true, false);
        STREAM_CHAT_USER_FILTER = new GameSettings$Options("STREAM_COMPRESSION", 36, "STREAM_COMPRESSION", 36, "options.stream.compression", false, false);
        gameSettings$Options27 = new GameSettings$Options("STREAM_SEND_METADATA", 37, "STREAM_SEND_METADATA", 37, "options.stream.sendMetadata", false, true);
        gameSettings$Options44 = new GameSettings$Options("STREAM_CHAT_ENABLED", 38, "STREAM_CHAT_ENABLED", 38, "options.stream.chat.enabled", false, false);
        gameSettings$Options43 = new GameSettings$Options("STREAM_CHAT_USER_FILTER", 39, "STREAM_CHAT_USER_FILTER", 39, "options.stream.chat.userFilter", false, false);
        gameSettings$Options61 = new GameSettings$Options("STREAM_MIC_TOGGLE_BEHAVIOR", 40, "STREAM_MIC_TOGGLE_BEHAVIOR", 40, "options.stream.micToggleBehavior", false, false);
        STREAM_COMPRESSION = new GameSettings$Options("BLOCK_ALTERNATIVES", 41, "BLOCK_ALTERNATIVES", 41, "options.blockAlternatives", false, true);
        gameSettings$Options29 = new GameSettings$Options("REDUCED_DEBUG_INFO", 42, "REDUCED_DEBUG_INFO", 42, "options.reducedDebugInfo", false, true);
        gameSettings$Options45 = new GameSettings$Options("ENTITY_SHADOWS", 43, "ENTITY_SHADOWS", 43, "options.entityShadows", false, true);
        gameSettings$Options2 = new GameSettings$Options("FOG_FANCY", 44, "FOG", 999, "Fog", false, false);
        gameSettings$Options25 = new GameSettings$Options("FOG_START", 45, "", 999, "Fog Start", false, false);
        gameSettings$Options60 = new GameSettings$Options("MIPMAP_TYPE", 46, "", 999, "Mipmap Type", true, false, 0.0f, 3.0f, 1.0f);
        STREAM_BYTES_PER_PIXEL = new GameSettings$Options("SMOOTH_FPS", 47, "", 999, "Smooth FPS", false, false);
        gameSettings$Options20 = new GameSettings$Options("CLOUDS", 48, "", 999, "Clouds", false, false);
        gameSettings$Options58 = new GameSettings$Options("CLOUD_HEIGHT", 49, "", 999, "Cloud Height", true, false);
        gameSettings$Options34 = new GameSettings$Options("TREES", 50, "", 999, "Trees", false, false);
        REDUCED_DEBUG_INFO = new GameSettings$Options("RAIN", 51, "", 999, "Rain & Snow", false, false);
        gameSettings$Options15 = new GameSettings$Options("ANIMATED_WATER", 52, "", 999, "Water Animated", false, false);
        FOV = new GameSettings$Options("ANIMATED_LAVA", 53, "", 999, "Lava Animated", false, false);
        gameSettings$Options36 = new GameSettings$Options("ANIMATED_FIRE", 54, "", 999, "Fire Animated", false, false);
        gameSettings$Options33 = new GameSettings$Options("ANIMATED_PORTAL", 55, "", 999, "Portal Animated", false, false);
        CHAT_WIDTH = new GameSettings$Options("AO_LEVEL", 56, "", 999, "Smooth Lighting Level", true, false);
        CHAT_HEIGHT_UNFOCUSED = new GameSettings$Options("LAGOMETER", 57, "", 999, "Lagometer", false, false);
        gameSettings$Options7 = new GameSettings$Options("SHOW_FPS", 58, "", 999, "Show FPS", false, false);
        RENDER_CLOUDS = new GameSettings$Options("AUTOSAVE_TICKS", 59, "", 999, "Autosave", false, false);
        gameSettings$Options57 = new GameSettings$Options("BETTER_GRASS", 60, "", 999, "Better Grass", false, false);
        gameSettings$Options49 = new GameSettings$Options("ANIMATED_REDSTONE", 61, "", 999, "Redstone Animated", false, false);
        GRAPHICS = new GameSettings$Options("ANIMATED_EXPLOSION", 62, "", 999, "Explosion Animated", false, false);
        gameSettings$Options42 = new GameSettings$Options("ANIMATED_FLAME", 63, "", 999, "Flame Animated", false, false);
        gameSettings$Options37 = new GameSettings$Options("ANIMATED_SMOKE", 64, "", 999, "Smoke Animated", false, false);
        gameSettings$Options23 = new GameSettings$Options("WEATHER", 65, "", 999, "Weather", false, false);
        gameSettings$Options56 = new GameSettings$Options("SKY", 66, "", 999, "Sky", false, false);
        gameSettings$Options16 = new GameSettings$Options("STARS", 67, "", 999, "Stars", false, false);
        gameSettings$Options31 = new GameSettings$Options("SUN_MOON", 68, "", 999, "Sun & Moon", false, false);
        ANAGLYPH = new GameSettings$Options("VIGNETTE", 69, "", 999, "Vignette", false, false);
        CHAT_HEIGHT_FOCUSED = new GameSettings$Options("CHUNK_UPDATES", 70, "", 999, "Chunk Updates", false, false);
        gameSettings$Options6 = new GameSettings$Options("CHUNK_UPDATES_DYNAMIC", 71, "", 999, "Dynamic Updates", false, false);
        FRAMERATE_LIMIT = new GameSettings$Options("TIME", 72, "", 999, "Time", false, false);
        gameSettings$Options32 = new GameSettings$Options("CLEAR_WATER", 73, "", 999, "Clear Water", false, false);
        gameSettings$Options54 = new GameSettings$Options("SMOOTH_WORLD", 74, "", 999, "Smooth World", false, false);
        gameSettings$Options26 = new GameSettings$Options("VOID_PARTICLES", 75, "", 999, "Void Particles", false, false);
        GUI_SCALE = new GameSettings$Options("WATER_PARTICLES", 76, "", 999, "Water Particles", false, false);
        SNOOPER_ENABLED = new GameSettings$Options("RAIN_SPLASH", 77, "", 999, "Rain Splash", false, false);
        STREAM_CHAT_ENABLED = new GameSettings$Options("PORTAL_PARTICLES", 78, "", 999, "Portal Particles", false, false);
        gameSettings$Options52 = new GameSettings$Options("POTION_PARTICLES", 79, "", 999, "Potion Particles", false, false);
        TOUCHSCREEN = new GameSettings$Options("FIREWORK_PARTICLES", 80, "", 999, "Firework Particles", false, false);
        INVERT_MOUSE = new GameSettings$Options("PROFILER", 81, "", 999, "Debug Profiler", false, false);
        gameSettings$Options = new GameSettings$Options("DRIPPING_WATER_LAVA", 82, "", 999, "Dripping Water/Lava", false, false);
        gameSettings$Options14 = new GameSettings$Options("BETTER_SNOW", 83, "", 999, "Better Snow", false, false);
        CHAT_SCALE = new GameSettings$Options("FULLSCREEN_MODE", 84, "", 999, "Fullscreen Mode", false, false);
        gameSettings$Options17 = new GameSettings$Options("ANIMATED_TERRAIN", 85, "", 999, "Terrain Animated", false, false);
        gameSettings$Options48 = new GameSettings$Options("SWAMP_COLORS", 86, "", 999, "Swamp Colors", false, false);
        ENABLE_VSYNC = new GameSettings$Options("RANDOM_MOBS", 87, "", 999, "Random Mobs", false, false);
        gameSettings$Options30 = new GameSettings$Options("SMOOTH_BIOMES", 88, "", 999, "Smooth Biomes", false, false);
        CHAT_COLOR = new GameSettings$Options("CUSTOM_FONTS", 89, "", 999, "Custom FontManager", false, false);
        gameSettings$Options40 = new GameSettings$Options("CUSTOM_COLORS", 90, "", 999, "Custom Colors", false, false);
        gameSettings$Options5 = new GameSettings$Options("SHOW_CAPES", 91, "", 999, "Show Capes", false, false);
        USE_FULLSCREEN = new GameSettings$Options("CONNECTED_TEXTURES", 92, "", 999, "Connected Textures", false, false);
        gameSettings$Options53 = new GameSettings$Options("AA_LEVEL", 93, "", 999, "Antialiasing", true, false, 0.0f, 16.0f, 1.0f);
        gameSettings$Options12 = new GameSettings$Options("AF_LEVEL", 94, "", 999, "Anisotropic Filtering", true, false, 1.0f, 16.0f, 1.0f);
        gameSettings$Options46 = new GameSettings$Options("ANIMATED_TEXTURES", 95, "", 999, "Textures Animated", false, false);
        CHAT_LINKS_PROMPT = new GameSettings$Options("NATURAL_TEXTURES", 96, "", 999, "Natural Textures", false, false);
        gameSettings$Options24 = new GameSettings$Options("CHUNK_LOADING", 97, "", 999, "Chunk Loading", false, false);
        ENTITY_SHADOWS = new GameSettings$Options("HELD_ITEM_TOOLTIPS", 98, "", 999, "Held Item Tooltips", false, false);
        STREAM_VOLUME_MIC = new GameSettings$Options("DROPPED_ITEMS", 99, "", 999, "Dropped Items", false, false);
        gameSettings$Options38 = new GameSettings$Options("LAZY_CHUNK_LOADING", 100, "", 999, "Lazy Chunk Loading", false, false);
        gameSettings$Options39 = new GameSettings$Options("CUSTOM_SKY", 101, "", 999, "Custom Sky", false, false);
        gameSettings$Options9 = new GameSettings$Options("FAST_MATH", 102, "", 999, "Fast Math", false, false);
        FBO_ENABLE = new GameSettings$Options("FAST_RENDER", 103, "", 999, "Fast Render", false, false);
        gameSettings$Options4 = new GameSettings$Options("TRANSLUCENT_BLOCKS", 104, "", 999, "Translucent Blocks", false, false);
        GameSettings$Options[] gameSettings$OptionsArray = new GameSettings$Options[105];
        gameSettings$OptionsArray[0] = SENSITIVITY;
        gameSettings$OptionsArray[1] = gameSettings$Options8;
        gameSettings$OptionsArray[2] = STREAM_FPS;
        gameSettings$OptionsArray[3] = RENDER_DISTANCE;
        gameSettings$OptionsArray[4] = gameSettings$Options41;
        gameSettings$OptionsArray[5] = GAMMA;
        gameSettings$OptionsArray[6] = gameSettings$Options47;
        gameSettings$OptionsArray[7] = gameSettings$Options11;
        gameSettings$OptionsArray[8] = gameSettings$Options18;
        gameSettings$OptionsArray[9] = gameSettings$Options22;
        gameSettings$OptionsArray[10] = PARTICLES;
        gameSettings$OptionsArray[11] = MIPMAP_LEVELS;
        gameSettings$OptionsArray[12] = gameSettings$Options35;
        gameSettings$OptionsArray[13] = gameSettings$Options51;
        gameSettings$OptionsArray[14] = STREAM_KBPS;
        gameSettings$OptionsArray[15] = STREAM_SEND_METADATA;
        gameSettings$OptionsArray[16] = CHAT_VISIBILITY;
        gameSettings$OptionsArray[17] = gameSettings$Options13;
        gameSettings$OptionsArray[18] = VIEW_BOBBING;
        gameSettings$OptionsArray[19] = STREAM_VOLUME_SYSTEM;
        gameSettings$OptionsArray[20] = gameSettings$Options10;
        gameSettings$OptionsArray[21] = gameSettings$Options21;
        gameSettings$OptionsArray[22] = USE_VBO;
        gameSettings$OptionsArray[23] = gameSettings$Options19;
        gameSettings$OptionsArray[24] = CHAT_LINKS;
        gameSettings$OptionsArray[25] = gameSettings$Options50;
        gameSettings$OptionsArray[26] = gameSettings$Options3;
        gameSettings$OptionsArray[27] = CHAT_OPACITY;
        gameSettings$OptionsArray[28] = AMBIENT_OCCLUSION;
        gameSettings$OptionsArray[29] = BLOCK_ALTERNATIVES;
        gameSettings$OptionsArray[30] = gameSettings$Options59;
        gameSettings$OptionsArray[31] = STREAM_MIC_TOGGLE_BEHAVIOR;
        gameSettings$OptionsArray[32] = FORCE_UNICODE_FONT;
        gameSettings$OptionsArray[33] = gameSettings$Options28;
        gameSettings$OptionsArray[34] = gameSettings$Options55;
        gameSettings$OptionsArray[35] = SATURATION;
        gameSettings$OptionsArray[36] = STREAM_CHAT_USER_FILTER;
        gameSettings$OptionsArray[37] = gameSettings$Options27;
        gameSettings$OptionsArray[38] = gameSettings$Options44;
        gameSettings$OptionsArray[39] = gameSettings$Options43;
        gameSettings$OptionsArray[40] = gameSettings$Options61;
        gameSettings$OptionsArray[41] = STREAM_COMPRESSION;
        gameSettings$OptionsArray[42] = gameSettings$Options29;
        gameSettings$OptionsArray[43] = gameSettings$Options45;
        gameSettings$OptionsArray[44] = gameSettings$Options2;
        gameSettings$OptionsArray[45] = gameSettings$Options25;
        gameSettings$OptionsArray[46] = gameSettings$Options60;
        gameSettings$OptionsArray[47] = STREAM_BYTES_PER_PIXEL;
        gameSettings$OptionsArray[48] = gameSettings$Options20;
        gameSettings$OptionsArray[49] = gameSettings$Options58;
        gameSettings$OptionsArray[50] = gameSettings$Options34;
        gameSettings$OptionsArray[51] = REDUCED_DEBUG_INFO;
        gameSettings$OptionsArray[52] = gameSettings$Options15;
        gameSettings$OptionsArray[53] = FOV;
        gameSettings$OptionsArray[54] = gameSettings$Options36;
        gameSettings$OptionsArray[55] = gameSettings$Options33;
        gameSettings$OptionsArray[56] = CHAT_WIDTH;
        gameSettings$OptionsArray[57] = CHAT_HEIGHT_UNFOCUSED;
        gameSettings$OptionsArray[58] = gameSettings$Options7;
        gameSettings$OptionsArray[59] = RENDER_CLOUDS;
        gameSettings$OptionsArray[60] = gameSettings$Options57;
        gameSettings$OptionsArray[61] = gameSettings$Options49;
        gameSettings$OptionsArray[62] = GRAPHICS;
        gameSettings$OptionsArray[63] = gameSettings$Options42;
        gameSettings$OptionsArray[64] = gameSettings$Options37;
        gameSettings$OptionsArray[65] = gameSettings$Options23;
        gameSettings$OptionsArray[66] = gameSettings$Options56;
        gameSettings$OptionsArray[67] = gameSettings$Options16;
        gameSettings$OptionsArray[68] = gameSettings$Options31;
        gameSettings$OptionsArray[69] = ANAGLYPH;
        gameSettings$OptionsArray[70] = CHAT_HEIGHT_FOCUSED;
        gameSettings$OptionsArray[71] = gameSettings$Options6;
        gameSettings$OptionsArray[72] = FRAMERATE_LIMIT;
        gameSettings$OptionsArray[73] = gameSettings$Options32;
        gameSettings$OptionsArray[74] = gameSettings$Options54;
        gameSettings$OptionsArray[75] = gameSettings$Options26;
        gameSettings$OptionsArray[76] = GUI_SCALE;
        gameSettings$OptionsArray[77] = SNOOPER_ENABLED;
        gameSettings$OptionsArray[78] = STREAM_CHAT_ENABLED;
        gameSettings$OptionsArray[79] = gameSettings$Options52;
        gameSettings$OptionsArray[80] = TOUCHSCREEN;
        gameSettings$OptionsArray[81] = INVERT_MOUSE;
        gameSettings$OptionsArray[82] = gameSettings$Options;
        gameSettings$OptionsArray[83] = gameSettings$Options14;
        gameSettings$OptionsArray[84] = CHAT_SCALE;
        gameSettings$OptionsArray[85] = gameSettings$Options17;
        gameSettings$OptionsArray[86] = gameSettings$Options48;
        gameSettings$OptionsArray[87] = ENABLE_VSYNC;
        gameSettings$OptionsArray[88] = gameSettings$Options30;
        gameSettings$OptionsArray[89] = CHAT_COLOR;
        gameSettings$OptionsArray[90] = gameSettings$Options40;
        gameSettings$OptionsArray[91] = gameSettings$Options5;
        gameSettings$OptionsArray[92] = USE_FULLSCREEN;
        gameSettings$OptionsArray[93] = gameSettings$Options53;
        gameSettings$OptionsArray[94] = gameSettings$Options12;
        gameSettings$OptionsArray[95] = gameSettings$Options46;
        gameSettings$OptionsArray[96] = CHAT_LINKS_PROMPT;
        gameSettings$OptionsArray[97] = gameSettings$Options24;
        gameSettings$OptionsArray[98] = ENTITY_SHADOWS;
        gameSettings$OptionsArray[99] = STREAM_VOLUME_MIC;
        gameSettings$OptionsArray[100] = gameSettings$Options38;
        gameSettings$OptionsArray[101] = gameSettings$Options39;
        gameSettings$OptionsArray[102] = gameSettings$Options9;
        gameSettings$OptionsArray[103] = FBO_ENABLE;
        gameSettings$OptionsArray[104] = gameSettings$Options4;
        array = gameSettings$OptionsArray;
        GameSettings$Options[] gameSettings$OptionsArray2 = new GameSettings$Options[44];
        gameSettings$OptionsArray2[0] = SENSITIVITY;
        gameSettings$OptionsArray2[1] = gameSettings$Options8;
        gameSettings$OptionsArray2[2] = STREAM_FPS;
        gameSettings$OptionsArray2[3] = RENDER_DISTANCE;
        gameSettings$OptionsArray2[4] = gameSettings$Options41;
        gameSettings$OptionsArray2[5] = GAMMA;
        gameSettings$OptionsArray2[6] = gameSettings$Options47;
        gameSettings$OptionsArray2[7] = gameSettings$Options11;
        gameSettings$OptionsArray2[8] = gameSettings$Options18;
        gameSettings$OptionsArray2[9] = gameSettings$Options22;
        gameSettings$OptionsArray2[10] = PARTICLES;
        gameSettings$OptionsArray2[11] = MIPMAP_LEVELS;
        gameSettings$OptionsArray2[12] = gameSettings$Options35;
        gameSettings$OptionsArray2[13] = gameSettings$Options51;
        gameSettings$OptionsArray2[14] = STREAM_KBPS;
        gameSettings$OptionsArray2[15] = STREAM_SEND_METADATA;
        gameSettings$OptionsArray2[16] = CHAT_VISIBILITY;
        gameSettings$OptionsArray2[17] = gameSettings$Options13;
        gameSettings$OptionsArray2[18] = VIEW_BOBBING;
        gameSettings$OptionsArray2[19] = STREAM_VOLUME_SYSTEM;
        gameSettings$OptionsArray2[20] = gameSettings$Options10;
        gameSettings$OptionsArray2[21] = gameSettings$Options21;
        gameSettings$OptionsArray2[22] = USE_VBO;
        gameSettings$OptionsArray2[23] = gameSettings$Options19;
        gameSettings$OptionsArray2[24] = CHAT_LINKS;
        gameSettings$OptionsArray2[25] = gameSettings$Options50;
        gameSettings$OptionsArray2[26] = gameSettings$Options3;
        gameSettings$OptionsArray2[27] = CHAT_OPACITY;
        gameSettings$OptionsArray2[28] = AMBIENT_OCCLUSION;
        gameSettings$OptionsArray2[29] = BLOCK_ALTERNATIVES;
        gameSettings$OptionsArray2[30] = gameSettings$Options59;
        gameSettings$OptionsArray2[31] = STREAM_MIC_TOGGLE_BEHAVIOR;
        gameSettings$OptionsArray2[32] = FORCE_UNICODE_FONT;
        gameSettings$OptionsArray2[33] = gameSettings$Options28;
        gameSettings$OptionsArray2[34] = gameSettings$Options55;
        gameSettings$OptionsArray2[35] = SATURATION;
        gameSettings$OptionsArray2[36] = STREAM_CHAT_USER_FILTER;
        gameSettings$OptionsArray2[37] = gameSettings$Options27;
        gameSettings$OptionsArray2[38] = gameSettings$Options44;
        gameSettings$OptionsArray2[39] = gameSettings$Options43;
        gameSettings$OptionsArray2[40] = gameSettings$Options61;
        gameSettings$OptionsArray2[41] = STREAM_COMPRESSION;
        gameSettings$OptionsArray2[42] = gameSettings$Options29;
        gameSettings$OptionsArray2[43] = gameSettings$Options45;
        $VALUES = gameSettings$OptionsArray2;
    }

    public static float access$100(GameSettings$Options a) {
        return a.valueStep;
    }

    public float normalizeValue(float a) {
        GameSettings$Options a2;
        a = a2.snapToStep(a);
        GameSettings$Options gameSettings$Options = a2;
        return MathHelper.clamp_float(a, gameSettings$Options.valueMin, gameSettings$Options.valueStep);
    }

    public static GameSettings$Options valueOf(String a) {
        return Enum.valueOf(GameSettings$Options.class, a);
    }

    public float getValueMax() {
        GameSettings$Options a;
        return a.valueStep;
    }

    public float denormalizeValue(float a) {
        GameSettings$Options a2;
        GameSettings$Options gameSettings$Options = a2;
        return MathHelper.clamp_float((a2.normalizeValue(a) - a2.valueMin) / (gameSettings$Options.valueStep - gameSettings$Options.valueMin), 0.0f, 1.0f);
    }

    public int returnEnumOrdinal() {
        GameSettings$Options a;
        return a.ordinal();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GameSettings$Options(String string3, boolean bl, boolean bl2, float f, float f2, float f3) {
        void var10_8;
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void var2_-1;
        void var1_-1;
        GameSettings$Options a6;
        GameSettings$Options gameSettings$Options = a6;
        GameSettings$Options gameSettings$Options2 = a6;
        GameSettings$Options gameSettings$Options3 = a6;
        gameSettings$Options3.enumString = a5;
        gameSettings$Options3.enumBoolean = a4;
        gameSettings$Options2.enumFloat = a3;
        gameSettings$Options2.valueMin = a2;
        gameSettings$Options.valueStep = a;
        gameSettings$Options.valueMax = var10_8;
    }

    public void setValueMax(float a) {
        a.valueStep = a;
    }

    public boolean getEnumFloat() {
        GameSettings$Options a;
        return a.enumBoolean;
    }

    /*
     * WARNING - void declaration
     */
    public float snapToStepClamp(float f) {
        void a;
        GameSettings$Options a2;
        GameSettings$Options gameSettings$Options = this;
        GameSettings$Options gameSettings$Options2 = a2;
        return gameSettings$Options2.normalizeValue(gameSettings$Options.valueMin + (gameSettings$Options.valueStep - gameSettings$Options2.valueMin) * MathHelper.clamp_float((float)a, 0.0f, 1.0f));
    }

    public float snapToStep(float a) {
        GameSettings$Options a2;
        if (a2.valueMax > 0.0f) {
            a = a2.valueMax * (float)Math.round(a / a2.valueMax);
        }
        return a;
    }

    public static GameSettings$Options getEnumOptions(int a) {
        int n;
        GameSettings$Options[] gameSettings$OptionsArray = GameSettings$Options.values();
        int n2 = gameSettings$OptionsArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            GameSettings$Options a2 = gameSettings$OptionsArray[n];
            if (a2.returnEnumOrdinal() == a) {
                return a2;
            }
            n3 = ++n;
        }
        return null;
    }

    public static GameSettings$Options[] values() {
        return (GameSettings$Options[])array.clone();
    }

    public boolean getEnumBoolean() {
        GameSettings$Options a;
        return a.enumFloat;
    }
}

