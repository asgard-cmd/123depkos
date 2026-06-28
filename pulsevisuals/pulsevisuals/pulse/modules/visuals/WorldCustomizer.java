package pulse.modules.visuals;

import java.awt.Color;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "World Customizer", b = "Настройка мира", c = ModuleCategory.VISUALS)
public class WorldCustomizer extends ClientModule {
    private final SettingGroup e = new SettingGroup("Туман");
    private final BooleanSetting f = new BooleanSetting("Настроить туман", Bool.from(1));
    private final BooleanSetting g = new BooleanSetting("Кастомная дальность", Bool.from(0)).a(() -> {
        return Boolean.valueOf(this.f.a());
    });
    private final SliderSetting h = new SliderSetting("Дальность тумана", 0.3f, 0.1f, 1.0f, 0.01f).a(() -> {
        return (this.f.a() && this.g.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SettingGroup i = new SettingGroup("Небо");
    private final BooleanSetting j = new BooleanSetting("Настроить небо", Bool.from(1));
    private final SettingGroup k = new SettingGroup("Цвет");
    private final BooleanSetting l = new BooleanSetting("Цвет клиента", Bool.from(1));
    private final ColorSetting m = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        int i;
        if (this.l.a()) {
            if (b) {
            }
            i = 0;
        } else {
            i = 1;
        }
        return Boolean.valueOf(Bool.from(i));
    });
    public static int a;
    public static boolean b;

    public boolean n() {
        if (!k()) {
        } else if (this.f.a()) {
            return Bool.from(1);
        }
        return Bool.from(0);
    }

    public boolean o() {
        return Bool.from((k() && this.f.a() && this.g.a()) ? 1 : 0);
    }

    public float p() {
        return 0.0f;
    }

    public float q() {
        return this.h.a() * 250.0f;
    }

    public boolean r() {
        if (k()) {
            if (this.j.a()) {
                return Bool.from(1);
            }
        } else if (b) {
            throw new RuntimeException();
        }
        return Bool.from(0);
    }

    public int s() {
        return u().getRGB();
    }

    public int t() {
        return u().getRGB();
    }

    private Color u() {
        return !this.l.a() ? this.m.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    @Override
    public void f() {
        super.f();
        if (c.field_1769 != null) {
            c.field_1769.method_3279();
        }
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
