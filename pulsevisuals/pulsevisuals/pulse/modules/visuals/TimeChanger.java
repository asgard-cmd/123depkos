package pulse.modules.visuals;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_2761;
import pulse.events.PacketEvent;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.ModeSetting;

@ModuleInfo(a = "Time Changer", b = "Изменяет время суток в мире", c = ModuleCategory.VISUALS)
public class TimeChanger extends ClientModule {
    private final ModeSetting e = new ModeSetting("Время суток", new String[]{"День", "Закат", "Ночь", "Полночь", "Рассвет"}, "День");
    private final AnimationState f = new AnimationState();
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1687 != null) {
            this.f.a();
            this.f.a(o(), 2.0d, Easing.C, Bool.from(0));
        }
    }

    @EventHandler
    public void a(PacketEvent packetEvent) {
        if (packetEvent.e() == PacketEvent.MessageDirection.RECIEVE) {
            if (packetEvent.d() instanceof class_2761) {
                packetEvent.b();
            } else if (b) {
            }
        }
    }

    public long n() {
        return (long) this.f.j();
    }

    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long o() {
        switch (this.e.d()) {
            case "День":
                return 1000L;
            case "Закат":
                return 12500L;
            case "Ночь":
                return 18000L;
            case "Полночь":
                return 22000L;
            case "Рассвет":
                return 23000L;
            default:
                return 1000L;
        }
    }

    @Override
    public void f() {
        super.f();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
