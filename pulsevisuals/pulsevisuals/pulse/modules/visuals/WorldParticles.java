package pulse.modules.visuals;

import java.awt.Color;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ModeSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;
import ru.pulse.Pulse;

@ModuleInfo(a = "World Particles", b = "Падающие частицы в мире", c = ModuleCategory.VISUALS)
public class WorldParticles extends ClientModule {
    private final ModeSetting e = new ModeSetting(c("쳡\u12c1쳼ᛙ첄ዉ첂ኻ쳻\u12bf", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=\ua7f0꒼ꁢꤐ絷蹆⑩譸㑀}ꟴ꒹ꁵꤵ絷蹘⑮謾㑴~\ua7e3꒦ꁜꤊ絲蹟⑶謲", -687551823, 1133044142, 541991870, 2495627), new String[]{"Сердце", "Искра", "Снежинка", "Сияние", "Звезда", "Доллар"}, "Снежинка");
    private final ModeSetting f = new ModeSetting("Режим физики", new String[]{"Реалистичная", "Без коллизий", "Без физики"}, "Без физики");
    private final SettingGroup g = new SettingGroup("Спавн");
    private final SliderSetting h = new SliderSetting("Частота спавна", 5.0f, 1.0f, 10.0f, 1.0f);
    private final SliderSetting i = new SliderSetting("Количество за спавн", 5.0f, 1.0f, 15.0f, 1.0f);
    private final SliderSetting j = new SliderSetting("Радиус спавна", 30.0f, 5.0f, 50.0f, 1.0f);
    private final SliderSetting k = new SliderSetting("Высота спавна", 10.0f, 5.0f, 30.0f, 1.0f);
    private final SettingGroup l = new SettingGroup("Частицы");
    private final SliderSetting m = new SliderSetting("Размер", 0.25f, 0.1f, 1.0f, 0.05f);
    private final SliderSetting n = new SliderSetting("Время жизни", 100.0f, 30.0f, 300.0f, 10.0f);
    private final SliderSetting o = new SliderSetting("Сила притяжения", 0.02f, 0.0f, 0.1f, 0.01f);
    private final BooleanSetting p = new BooleanSetting("Горизонтальное движение", true);
    private final SliderSetting q = new SliderSetting("Скорость движения", 0.05f, 0.0f, 0.2f, 0.01f).a(() -> {
        return Boolean.valueOf(this.p.a());
    });
    private final SettingGroup r = new SettingGroup("Цвет");
    private final BooleanSetting s = new BooleanSetting("Цвет клиента", true);
    private final ColorSetting t = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from(this.s.a() ? 0 : 1));
    });
    private long u = 0;
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(WorldRenderStartEvent worldRenderStartEvent) {
        if (c.field_1724 == null || c.field_1687 == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.u >= 1000.0d / ((double) this.h.a())) {
            n();
            this.u = jCurrentTimeMillis;
        }
    }

    private void n() {
        class_243 class_243VarMethod_19538 = c.field_1724.method_19538();
        int iB = this.i.b();
        for (int i = 0; i < iB; i++) {
            HudServiceRegistry.PARTICLES.a(new class_243(class_243VarMethod_19538.field_1352 + ThreadLocalRandom.current().nextDouble(-this.j.a(), this.j.a()), class_243VarMethod_19538.field_1351 + (!this.f.b("Без физики") ? this.k.a() : ThreadLocalRandom.current().nextDouble(0.0d, this.k.a())), class_243VarMethod_19538.field_1350 + ThreadLocalRandom.current().nextDouble(-this.j.a(), this.j.a())), !this.p.a() ? class_243.field_1353 : new class_243(ThreadLocalRandom.current().nextDouble(-this.q.a(), this.q.a()), 0.0d, ThreadLocalRandom.current().nextDouble(-this.q.a(), this.q.a())), this.n.b(), this.m.a() + ((ThreadLocalRandom.current().nextFloat() * 0.1f) - 0.05f), p(), ColorUtils.a(o().getRGB()), this.o.a(), this.f.d());
        }
    }

    private Color o() {
        return !this.s.a() ? this.t.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    private class_2960 p() {
        switch (this.e.d()) {
            case "Сердце":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/heart.png");
            case "Искра":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/sparkle.png");
            case "Снежинка":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/snowflake.png");
            case "Сияние":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/glow.png");
            case "Звезда":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/star.png");
            case "Доллар":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/dollar.png");
            default:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/snowflake.png");
        }
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
