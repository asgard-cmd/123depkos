package pulse.modules.utilities;

import java.util.List;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_124;
import net.minecraft.class_1268;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_2645;
import net.minecraft.class_2649;
import net.minecraft.class_3944;
import net.minecraft.class_7439;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.TokenSetting;

@ModuleInfo(a = "RW Joiner", b = "Автоматически подключается к выбранному грифу ReallyWorld", c = ModuleCategory.UTILITIES)
public class RwJoiner extends ClientModule {
    private static final String f = "ГРИФЕРСКОЕ ВЫЖИВАНИЕ (1.16.5-1.20.4)";
    private static final int g = 5000;
    private List<class_1799> n;
    private static final long q = 100;
    private static final long r = 1000;
    private static final long v = 3000;
    public static int a;
    public static boolean b;
    private final TokenSetting e = new TokenSetting(c("侴㪳侕㪸俩㺭侚㫍侑㫉侙", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=ꟳ꒡ꁸ꤉絿蹞⑳謲㑤=\ua7d4ꒂꁛꤊ絿蹄⑿謥㑚}\ua7e2꒠ꁽ꤀", 1856588251, -619869876, 328096509, 408831), TokenSetting.TokenType.NUMBER, "1", "Введите номер");
    private final ElapsedTimer h = new ElapsedTimer();
    private int i = -1;
    private String j = "";
    private boolean k = Bool.from(0);
    private boolean l = Bool.from(0);
    private boolean m = Bool.from(0);
    private int o = 0;
    private long p = 0;
    private boolean s = Bool.from(0);
    private long t = 0;
    private long u = 0;

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1724 == null || c.field_1687 == null || !q()) {
            return;
        }
        if (this.l) {
            if (this.h.a() >= 5000) {
                this.l = Bool.from(0);
                p();
                this.t = 0L;
                n();
                return;
            }
            return;
        }
        if (this.k || this.s) {
            return;
        }
        if (this.t > 0 && System.currentTimeMillis() - this.t > r) {
            this.t = 0L;
        }
        n();
    }

    private void n() {
        if (System.currentTimeMillis() - this.p >= q) {
            if (this.t <= 0 || System.currentTimeMillis() - this.t >= r) {
                if (this.u <= 0) {
                    if (b) {
                    }
                } else if (System.currentTimeMillis() - this.u < v) {
                    return;
                }
                Optional<Integer> optionalA = a(class_1802.field_8251);
                if (optionalA.isPresent()) {
                    int iIntValue = optionalA.get().intValue();
                    if (c.field_1724.method_31548().field_7545 != iIntValue) {
                        c.field_1724.method_31548().field_7545 = iIntValue;
                        return;
                    }
                    c.field_1761.method_2919(c.field_1724, class_1268.field_5808);
                    this.p = System.currentTimeMillis();
                    this.t = System.currentTimeMillis();
                    this.s = Bool.from(1);
                }
            }
        }
    }

    private Optional<Integer> a(class_1792 class_1792Var) {
        for (int i = 0; i < 9; i++) {
            class_1799 class_1799VarMethod_5438 = c.field_1724.method_31548().method_5438(i);
            if (!class_1799VarMethod_5438.method_7960() && class_1799VarMethod_5438.method_7909() == class_1792Var) {
                return Optional.of(Integer.valueOf(i));
            }
        }
        return Optional.empty();
    }

    private void o() {
        if (this.n == null || this.n.isEmpty() || System.currentTimeMillis() - this.p < q) {
            return;
        }
        if (this.j.contains("Выбор сервера")) {
            if (!this.m) {
                int iB = b(f);
                if (iB == -1) {
                    p();
                    d();
                    return;
                } else {
                    c.field_1761.method_2906(this.i, iB, 0, class_1713.field_7790, c.field_1724);
                    this.m = Bool.from(1);
                    this.p = System.currentTimeMillis();
                    return;
                }
            }
            if (b) {
            }
        }
        if (this.j.contains("Выбор мира грифа") && this.m && this.e.d()) {
            try {
                int iB2 = b("ГРИФ #" + Integer.parseInt(this.e.k()));
                if (iB2 == -1) {
                    p();
                    return;
                }
                c.field_1761.method_2906(this.i, iB2, 0, class_1713.field_7790, c.field_1724);
                int i = this.o;
                this.o = (i | 1) + (i & 1);
                this.p = System.currentTimeMillis();
                this.u = System.currentTimeMillis();
                p();
            } catch (NumberFormatException e) {
            }
        }
    }

    private void a(String str) {
        ChatMessages.a((Object) (g() + ": " + str));
    }

    private void p() {
        this.i = -1;
        this.j = "";
        this.k = Bool.from(0);
        this.n = null;
        this.m = Bool.from(0);
        this.s = Bool.from(0);
        this.t = 0L;
    }

    @EventHandler
    public void a(PacketEvent packetEvent) {
        String strMethod_539;
        if (packetEvent.d() instanceof class_3944) {
            class_3944 class_3944VarD = packetEvent.d();
            String strMethod_5392 = class_124.method_539(class_3944VarD.method_17594().getString());
            if (strMethod_5392.contains("Выбор сервера") || strMethod_5392.contains("Выбор мира грифа")) {
                this.i = class_3944VarD.method_17592();
                this.j = strMethod_5392;
                this.k = Bool.from(1);
                this.s = Bool.from(0);
                packetEvent.b();
                return;
            }
            return;
        }
        if (packetEvent.d() instanceof class_2649) {
            class_2649 class_2649VarD = packetEvent.d();
            if (class_2649VarD.method_11440() == this.i || (this.i != -1 && this.k)) {
                this.n = class_2649VarD.method_11441();
                o();
                packetEvent.b();
                return;
            }
        }
        if ((packetEvent.d() instanceof class_2645) && ((class_2645) packetEvent.d()).getSyncId() == this.i) {
            p();
            packetEvent.b();
            return;
        }
        if (!(packetEvent.d() instanceof class_7439) || (strMethod_539 = class_124.method_539(packetEvent.d().comp_763().getString())) == null) {
            return;
        }
        if (strMethod_539.contains("Не удалось подключиться к серверу") || strMethod_539.contains("Подождите несколько секунд перед повторым подключением") || strMethod_539.contains("сервер переполнен") || strMethod_539.contains("Unable to connect")) {
            if (!strMethod_539.contains("Unable to connect")) {
                packetEvent.b();
            } else if (b) {
            }
            this.l = Bool.from(1);
            this.h.b();
            p();
        }
    }

    @EventHandler
    public void a(WorldChangeEvent worldChangeEvent) {
        if (l() && !this.l && this.e.d()) {
            try {
                a("Успешно подключено к Гриф #" + Integer.parseInt(this.e.k()));
                d();
            } catch (NumberFormatException e) {
            }
        }
    }

    @EventHandler
    public void a(MouseButtonEvent mouseButtonEvent) {
    }

    private boolean q() {
        if (c.field_1705 == null || c.field_1705.method_1750() == null) {
            return Bool.from(0);
        }
        try {
            class_2561 header = c.field_1705.method_1750().getHeader();
            if (header == null) {
                return Bool.from(0);
            }
            String strMethod_539 = class_124.method_539(header.getString());
            if (strMethod_539 != null) {

                if (strMethod_539.contains("Вы находитесь в: Lobby")) {
                    return Bool.from(1);
                }
            }
            return Bool.from(0);
        } catch (Exception e) {
            return Bool.from(0);
        }
    }

    private int b(String str) {
        String strMethod_539;
        if (this.n == null) {
            return -1;
        }
        for (int i = 0; i < this.n.size(); i++) {
            class_1799 class_1799Var = this.n.get(i);
            if (!class_1799Var.method_7960() && (strMethod_539 = class_124.method_539(class_1799Var.method_7964().getString())) != null && strMethod_539.contains(str)) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public void e() {
        super.e();
        if (c.field_1724 == null || c.field_1687 == null) {
            d();
            return;
        }
        if (!q()) {
            d();
            return;
        }
        this.l = Bool.from(0);
        this.k = Bool.from(0);
        this.o = 0;
        this.s = Bool.from(0);
        this.p = 0L;
        this.t = 0L;
        this.u = 0L;
        this.h.b();
    }

    @Override
    public void f() {
        super.f();
        p();
        this.l = Bool.from(0);
        this.o = 0;
        this.s = Bool.from(0);
        this.u = 0L;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
