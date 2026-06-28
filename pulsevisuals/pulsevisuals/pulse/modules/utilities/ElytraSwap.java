package pulse.modules.utilities;

import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10192;
import net.minecraft.class_1304;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_490;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.KeySetting;

@ModuleInfo(a = "Elytra Swap", b = "Автоматически меняет нагрудник на элитры при падении", c = ModuleCategory.UTILITIES)
public class ElytraSwap extends ClientModule {
    private final KeySetting e = new KeySetting(c("ⱋ藲Ɐ藰Ⱬ藿⡱薎Ᵽ藿Ɱ藿", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=ꟳ꒡ꁸ꤉絿蹞⑳謲㑤=ꟃ꒹ꁨꤑ絤蹋⑉謠㑶b\ua7cb꒺ꁵꤐ絺蹏", 219228707, 2037755986, 46742329, 426941), -1);
    private boolean f = Bool.from(0);
    private int g = 0;
    private boolean h = Bool.from(0);
    private int i = 0;
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(KeyInputEvent keyInputEvent) {
        if (c.field_1724 == null || c.field_1687 == null || c.field_1755 != null || keyInputEvent.a() != this.e.k().intValue() || keyInputEvent.c() != 1 || this.f) {
            return;
        }
        this.f = Bool.from(1);
        this.g = 0;
        this.h = Bool.from(0);
        this.i = 0;
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1724 == null || !this.f) {
            return;
        }
        if (this.i > 0) {
            int i = this.i;
            this.i = (i ^ 1) - (2 * ((i ^ (-1)) & 1));
        }
        switch (this.g) {
            case EventPriority.MEDIUM /* 0 */:
                if (!c.field_1724.method_31549().field_7477) {
                    if (!q()) {
                        if (!o().isPresent()) {
                            c.field_1724.method_7353(class_2561.method_30163(g() + ": Свап отменен: нет элитр."), Bool.from(1));
                            this.f = Bool.from(0);
                        }
                    } else if (!p().isPresent()) {
                        c.field_1724.method_7353(class_2561.method_30163(g() + ": Свап отменен: нет нагрудника."), Bool.from(1));
                        this.f = Bool.from(0);
                    }
                    if (!(c.field_1755 instanceof class_490)) {
                        c.method_1507(new class_490(c.field_1724));
                    }
                    this.i = 2;
                    this.g = 1;
                } else {
                    this.g = 1;
                }
                break;
            case ConfigState.a /* 1 */:
                if ((c.field_1755 instanceof class_490) && !this.h) {
                    n();
                    this.h = Bool.from(1);
                    this.i = 2;
                    this.g = 2;
                    break;
                }
                break;
            case 2:
                if (c.field_1755 instanceof class_490) {
                    c.field_1724.method_7346();
                }
                this.f = Bool.from(0);
                this.g = 0;
                break;
        }
    }

    private void n() {
        if (q()) {
            Optional<Integer> optionalP = p();
            if (optionalP.isPresent()) {
                b(optionalP.get().intValue());
                c.field_1724.method_7353(class_2561.method_30163(g() + ": Снял элитры."), Bool.from(1));
                return;
            }
            return;
        }
        Optional<Integer> optionalO = o();
        if (optionalO.isPresent()) {
            b(optionalO.get().intValue());
            c.field_1724.method_7353(class_2561.method_30163(g() + ": Надел элитры."), Bool.from(1));
        }
    }

    private void b(int i) {
        c.field_1761.method_2906(c.field_1724.field_7512.field_7763, i, 40, class_1713.field_7791, c.field_1724);
        c.field_1761.method_2906(c.field_1724.field_7512.field_7763, 6, 40, class_1713.field_7791, c.field_1724);
        c.field_1761.method_2906(c.field_1724.field_7512.field_7763, i, 40, class_1713.field_7791, c.field_1724);
    }

    private Optional<Integer> o() {
        return InventoryFinder.a(class_1799Var -> {
            return Bool.from(class_1799Var.method_7909() != class_1802.field_8833 ? 0 : 1);
        }, Bool.from(1), Bool.from(0));
    }

    private Optional<Integer> p() {
        return InventoryFinder.a(this::a, Bool.from(1), Bool.from(0));
    }

    private boolean a(class_1799 class_1799Var) {
        if (class_1799Var.method_7909() == class_1802.field_8833) {
            return Bool.from(0);
        }
        class_10192 class_10192Var = (class_10192) class_1799Var.method_57824(class_9334.field_54196);
        return Bool.from((class_10192Var == null || class_10192Var.comp_3174() != class_1304.field_6174) ? 0 : 1);
    }

    private boolean q() {
        return Bool.from(c.field_1724.method_6118(class_1304.field_6174).method_7909() != class_1802.field_8833 ? 0 : 1);
    }

    @Override
    public void e() {
        super.e();
        this.f = Bool.from(0);
        this.g = 0;
        this.h = Bool.from(0);
        this.i = 0;
    }

    @Override
    public void f() {
        super.f();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
