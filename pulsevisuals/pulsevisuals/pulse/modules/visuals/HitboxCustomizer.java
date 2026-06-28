package pulse.modules.visuals;

import java.awt.Color;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ModeSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Hitbox Customizer", b = "Настраивает отображение хитбоксов сущностей", c = ModuleCategory.VISUALS)
public class HitboxCustomizer extends ClientModule {
    public final ModeSetting a = new ModeSetting("Режим обводки", new String[]{"Обычный", "Углы"}, "Обычный");
    public final SliderSetting b = new SliderSetting("Длина углов", 0.5f, 0.1f, 1.0f, 0.05f).a(() -> {
        return Boolean.valueOf(this.a.b("Углы"));
    });
    private final BooleanSetting g = new BooleanSetting("Линии взгляда", Bool.from(0));
    private final BooleanSetting h = new BooleanSetting("Заполнять", Bool.from(1));
    private final SettingGroup i = new SettingGroup("Цвет");
    private final BooleanSetting j = new BooleanSetting("Цвет клиента", Bool.from(1));
    private final ColorSetting k = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        int i;
        if (this.j.a()) {
            i = 0;
        } else {
            i = 1;
        }
        return Boolean.valueOf(Bool.from(i));
    });
    public static int e;
    public static boolean f;

    public boolean n() {
        return Bool.from((k() && this.g.a()) ? 1 : 0);
    }

    public boolean o() {
        return Bool.from((k() && this.h.a()) ? 1 : 0);
    }

    public Color p() {
        return !this.j.a() ? this.k.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    public boolean q() {
        return this.a.b("Углы");
    }

    public float r() {
        return this.b.a() / 4.0f;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
