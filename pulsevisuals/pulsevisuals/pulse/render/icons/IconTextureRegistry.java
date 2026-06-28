package pulse.render.icons;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1011;
import net.minecraft.class_2960;
import org.jetbrains.annotations.Nullable;
import ru.pulse.Pulse;

public final class IconTextureRegistry {
    public static final String WATER = "water";
    public static final String ARROW_V = "arrow_v";
    public static final String KEYBOARD = "keyboard";
    public static final String ICON = "icon";
    public static final String LIGHTNING = "lightning";
    public static final String PULSE_ICON = "pulse_icon";
    public static final String SEARCH = "search";
    public static final String ARROW = "arrow";
    public static final String UP_ARROW = "up_arrow";
    public static final String LOGO = "logo";
    public static final String CALENDAR = "calendar";
    public static final String DEATH = "death";
    public static final String DIAMOND = "diamond";
    public static final String FAST = "fast";
    public static final String HOME = "home";
    public static final String LOCKED = "locked";
    public static final String MOUNTAIN = "mountain";
    public static final String REPAIR = "repair";
    public static final String SHIELD = "shield";
    public static final String TRASH = "trash";
    public static final String PLAY = "play";
    public static final String SHARE = "share";
    public static final String SAVE = "save";
    public static final String PLUS = "plus";
    public static final String KEY = "key";
    public static final String EDIT = "edit";
    public static final String LOAD = "load";
    public static final String PULSE_ICO = "pulse_ico";
    private static final String DEFAULT_KEY = "icon";
    private static final Map<String, TextureInfo> TEXTURES = new HashMap();

    public static final class TextureInfo {
        private final class_2960 identifier;
        private final int width;
        private final int height;

        public TextureInfo(class_2960 class_2960Var, int i, int i2) {
            this.identifier = class_2960Var;
            this.width = i;
            this.height = i2;
        }

        public class_2960 a() {
            return this.identifier;
        }

        public int b() {
            return this.width;
        }

        public int c() {
            return this.height;
        }
    }

    private IconTextureRegistry() {
    }

    public static void load() {
        if (TEXTURES.isEmpty()) {
            register("shadow", "textures/shadow.png");
            register(LOGO, "textures/logo.png");
            register("icon", "textures/icon.png");
            register(UP_ARROW, "textures/up_arrow.png");
            register(ARROW, "textures/arrow.png");
            register(Pulse.CLIENT_NAME, "textures/pulse.png");
            register("pulse_logo", "textures/pulse_logo.png");
            register("target", "textures/target.png");
            register(WATER, "textures/clickgui/pulse_water.png");
            register("pulse_water", "textures/clickgui/pulse_water.png");
            register(SEARCH, "textures/clickgui/search.png");
            register(KEYBOARD, "textures/clickgui/keyboard.png");
            register(CALENDAR, "textures/clickgui/calendar.png");
            register(DEATH, "textures/clickgui/death.png");
            register(DIAMOND, "textures/clickgui/diamond.png");
            register(FAST, "textures/clickgui/fast.png");
            register(HOME, "textures/clickgui/home.png");
            register(LOCKED, "textures/clickgui/locked.png");
            register(MOUNTAIN, "textures/clickgui/mountain.png");
            register(REPAIR, "textures/clickgui/repair.png");
            register(SHIELD, "textures/clickgui/shield.png");
            register(TRASH, "textures/clickgui/trash.png");
            register(PLAY, "textures/clickgui/play.png");
            register(SHARE, "textures/clickgui/share.png");
            register(SAVE, "textures/clickgui/save.png");
            register(PLUS, "textures/clickgui/plus.png");
            register(KEY, "textures/clickgui/key.png");
            register(EDIT, "textures/clickgui/edit.png");
            register(LOAD, "textures/clickgui/load.png");
            register(PULSE_ICO, "textures/clickgui/pulse_ico.png");
            register("bell", "textures/clickgui/bell.png");
            register("warning", "textures/clickgui/warning.png");
            register("music", "textures/clickgui/music.png");
            register("arrows_left", "textures/clickgui/arrows_left.png");
            register("arrows_right", "textures/clickgui/arrows_right.png");
            register("pause", "textures/clickgui/pause.png");
            register("play_button", "textures/clickgui/play_button.png");
            register("potions", "textures/clickgui/potions.png");
            register("hotkeys", "textures/clickgui/hotkeys.png");
            register("cooldowns", "textures/clickgui/cooldowns.png");
            register("configs", "textures/clickgui/configs.png");
            register("events", "textures/clickgui/events.png");
            register("friends", "textures/clickgui/friends.png");
            register("hud", "textures/clickgui/hud.png");
            register("markers", "textures/clickgui/markers.png");
            register("modules", "textures/clickgui/modules.png");
            register("utilities", "textures/clickgui/utilities.png");
            register("visuals", "textures/clickgui/visuals.png");
            register("example_group", "textures/clickgui/example_group.png");
            registerPotionAliases();
        }
    }

    public static class_2960 get(String str) {
        TextureInfo info = getInfo(str);
        return info == null ? class_2960.method_60655(Pulse.CLIENT_NAME, "textures/icon.png") : info.a();
    }

    @Nullable
    public static TextureInfo getInfo(String str) {
        load();
        TextureInfo textureInfo = TEXTURES.get(normalizeKey(str));
        return textureInfo != null ? textureInfo : TEXTURES.get("icon");
    }

    private static void register(String str, String str2) {
        class_2960 class_2960VarMethod_60655 = class_2960.method_60655(Pulse.CLIENT_NAME, str2);
        int iMethod_4307 = 1;
        int iMethod_4323 = 1;
        try {
            InputStream resourceAsStream = IconTextureRegistry.class.getResourceAsStream("/assets/pulse/" + str2);
            try {
                if (resourceAsStream == null) {
                    Pulse.getLOGGER().warn("Texture file not found: /assets/pulse/{}", str2);
                } else {
                    class_1011 class_1011VarMethod_4309 = class_1011.method_4309(resourceAsStream);
                    iMethod_4307 = class_1011VarMethod_4309.method_4307();
                    iMethod_4323 = class_1011VarMethod_4309.method_4323();
                    class_1011VarMethod_4309.close();
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
            } finally {
            }
        } catch (IOException e) {
            Pulse.getLOGGER().warn("Failed to read texture: /assets/pulse/{}", str2, e);
        }
        TEXTURES.put(str, new TextureInfo(class_2960VarMethod_60655, iMethod_4307, iMethod_4323));
    }

    private static void registerPotionAliases() {
        TextureInfo textureInfo = TEXTURES.get("potions");
        for (String str : new String[]{"absorption", "bad_omen", "blindness", "conduit_power", "dolphins_grace", "fire_resistance", "glowing", "haste", "health_boost", "hero_of_the_village", "hunger", "instant_damage", "instant_health", "invisibility", "jump_boost", "levitation", "luck", "mining_fatigue", "nausea", "night_vision", "poison", "regeneration", "resistance", "saturation", "slow_falling", "slowness", "speed", "strength", "unluck", "water_breathing", "weakness", "wither"}) {
            TEXTURES.put(str, textureInfo);
        }
    }

    private static String normalizeKey(String str) {
        return (str == null || str.isBlank() || !str.matches("[a-z0-9_./-]+")) ? "icon" : str;
    }
}
