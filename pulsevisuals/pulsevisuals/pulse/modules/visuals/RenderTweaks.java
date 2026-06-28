package pulse.modules.visuals;

import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.ModeSetting;

@ModuleInfo(a = "Render Tweaks", b = "Отключает различные элементы рендеринга", c = ModuleCategory.VISUALS)
public class RenderTweaks extends ClientModule {
    private static final String[] e = {"Погода", "Тряска урона", "Оверлей огня", "Анимация тотема", "Скорборд", "Боссбар", "Черные сердца", "Пузырьки воздуха", "Свечение игроков"};
    private final ModeSetting f = new ModeSetting("Твики", e, new int[]{0, 1, 2, 3, 6, 7, 8});
    public static int a;
    public static boolean b;

    public boolean n() {
        return (k() && this.f.c("Погода")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean o() {
        return (k() && this.f.c("Тряска урона")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean p() {
        return (k() && this.f.c("Оверлей огня")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean q() {
        return (k() && this.f.c("Анимация тотема")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean r() {
        return (k() && this.f.c("Скорборд")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean s() {
        return (k() && this.f.c("Боссбар")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean t() {
        return (k() && this.f.c("Черные сердца")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean u() {
        return (k() && this.f.c("Пузырьки воздуха")) ? Bool.from(1) : Bool.from(0);
    }

    public boolean v() {
        if (!k()) {
        } else if (this.f.c("Свечение игроков")) {
            return Bool.from(1);
        }
        return Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
