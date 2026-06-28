package pulse.modules.utilities;

import java.util.Optional;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1713;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2846;
import net.minecraft.class_437;
import net.minecraft.class_490;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.KeySetting;
import pulse.settings.ModeSetting;

@ModuleInfo(a = "Item Swap", b = "Автоматически меняет предмет в левой руке при нажатии клавиши", c = ModuleCategory.UTILITIES)
public class ItemSwap extends ClientModule {
    private final ModeSetting e = new ModeSetting(c("嶺ⓗ力⒭淋⒮ﶗ⒣", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=ꟳ꒡ꁸ꤉絿蹞⑳謲㑤=\ua7cf꒡ꁴ꤈絅蹝⑻謧㑚}\ua7e2꒠ꁽ꤀", 1466892229, -1006099257, 42423026, 3875472), new String[]{"Сфера", "Тотем"}, "Сфера");
    private final ModeSetting f = new ModeSetting("Менять на", new String[]{"Сфера", "Тотем"}, "Тотем");
    private final KeySetting g = new KeySetting("Кнопка свапа", -1);
    private boolean h = Bool.from(0);
    private boolean i = Bool.from(0);
    private int j = 0;
    private int k = 0;
    private boolean l = Bool.from(0);
    private int m = 0;
    private int n = 0;
    private String o = "";
    private int p = -1;
    private int q = -1;
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(KeyInputEvent keyInputEvent) {
        if (c.field_1724 != null && c.field_1687 != null && c.field_1755 == null && keyInputEvent.a() == this.g.a() && keyInputEvent.c() == 1) {
            this.o = q();
            Optional<Integer> optionalA = a(class_1799Var -> {
                return a(class_1799Var, this.o);
            });
            if (optionalA.isPresent()) {
                b(optionalA.get().intValue());
                return;
            }
            if (!a(this.o)) {
                c.field_1724.method_7353(class_2561.method_43470("§cНе найден предмет для свапа!"), Bool.from(1));
                return;
            }
            this.h = Bool.from(1);
            this.j = 0;
            this.l = Bool.from(0);
            this.m = 0;
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1724 != null) {
            if (this.i) {
                n();
            }
            if (this.h) {
                o();
            }
        }
    }

    private void b(int i) {
        this.p = c.field_1724.method_31548().field_7545;
        this.q = i;
        this.i = Bool.from(1);
        this.k = 0;
        this.n = 0;
    }

    private void n() {
        if (this.n > 0) {
            this.n--;
        }
        switch (this.k) {
            case EventPriority.MEDIUM /* 0 */:
                c.field_1724.method_31548().field_7545 = this.q;
                this.n = 2;
                this.k = 1;
                break;
            case ConfigState.a /* 1 */:
                c.field_1724.field_3944.method_52787(new class_2846(class_2846.class_2847.field_12969, class_2338.field_10980, class_2350.field_11033));
                this.n = 2;
                this.k = 2;
                break;
            case 2:
                c.field_1724.method_31548().field_7545 = this.p;
                c.field_1724.method_7353(class_2561.method_43470("§fСвапнул на ").method_10852(c.field_1724.method_6079().method_7964()), Bool.from(1));
                this.i = Bool.from(0);
                this.k = 0;
                break;
        }
    }

    private void o() {
        if (this.m > 0) {
            int i = this.m;
            this.m = (i & (-2)) - ((i ^ (-1)) & 1);
            return;
        }
        switch (this.j) {
            case EventPriority.MEDIUM /* 0 */:
                if (c.field_1724.method_31549().field_7477) {
                    this.j = 1;
                } else if (!b(class_1799Var -> {
                    return a(class_1799Var, this.o);
                }).isPresent()) {
                    c.field_1724.method_7353(class_2561.method_43470("§cНе найден предмет для свапа!"), Bool.from(1));
                    this.h = Bool.from(0);
                } else {
                    if (!(c.field_1755 instanceof class_490)) {
                        c.method_1507(new class_490(c.field_1724));
                    }
                    this.m = 2;
                    this.j = 1;
                }
                break;
            case ConfigState.a /* 1 */:
                if ((c.field_1755 instanceof class_490) && !this.l) {
                    p();
                    this.l = Bool.from(1);
                    this.m = 2;
                    this.j = 2;
                    break;
                }
                break;
            case 2:
                if (c.field_1755 instanceof class_490) {
                    c.method_1507((class_437) null);
                }
                this.h = Bool.from(0);
                this.j = 0;
                break;
        }
    }

    private void p() {
        Optional<Integer> optionalB = b(class_1799Var -> {
            return a(class_1799Var, this.o);
        });
        if (optionalB.isPresent()) {
            c(optionalB.get().intValue());
            c.field_1724.method_7353(class_2561.method_43470("§fСвапнул на ").method_10852(c.field_1724.method_6079().method_7964()), Bool.from(1));
        }
    }

    private void c(int i) {
        c.field_1761.method_2906(c.field_1724.field_7512.field_7763, i, 40, class_1713.field_7791, c.field_1724);
    }

    private String q() {
        class_1799 class_1799VarMethod_6079 = c.field_1724.method_6079();
        String strD = this.e.d();
        return !a(class_1799VarMethod_6079, strD) ? strD : this.f.d();
    }

    private boolean a(String str) {
        return ("Тотем".equals(str) || "Сфера".equals(str)) ? Bool.from(1) : Bool.from(0);
    }

    private boolean a(class_1799 class_1799Var, String str) {
        if (class_1799Var.method_7960()) {
            return Bool.from(0);
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case 1009763266:
                if (str.equals("Сфера")) {
                    b2 = 0;
                }
                break;
            case 1010520205:
                if (str.equals("Тотем")) {
                    b2 = 1;
                }
                break;
        }
        switch (b2) {
            case EventPriority.MEDIUM /* 0 */:
                return Bool.from(class_1799Var.method_7909() != class_1802.field_8575 ? 0 : 1);
            case ConfigState.a /* 1 */:
                return Bool.from(class_1799Var.method_7909() != class_1802.field_8288 ? 0 : 1);
            default:
                return Bool.from(0);
        }
    }

    private Optional<Integer> a(Predicate<class_1799> predicate) {
        for (int i = 0; i < 9; i++) {
            if (predicate.test(c.field_1724.method_31548().method_5438(i))) {
                return Optional.of(Integer.valueOf(i));
            }
        }
        return Optional.empty();
    }

    private Optional<Integer> b(Predicate<class_1799> predicate) {
        for (int i = 9; i < 36; i++) {
            if (predicate.test(c.field_1724.method_31548().method_5438(i))) {
                return Optional.of(Integer.valueOf(i));
            }
        }
        return Optional.empty();
    }

    @Override
    public void e() {
        super.e();
        this.h = Bool.from(0);
        this.i = Bool.from(0);
        this.j = 0;
        this.k = 0;
        this.l = Bool.from(0);
        this.m = 0;
        this.n = 0;
    }

    @Override
    public void f() {
        super.f();
        if (c.field_1755 instanceof class_490) {
            c.field_1724.method_7346();
        }
        this.i = Bool.from(0);
        this.h = Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
