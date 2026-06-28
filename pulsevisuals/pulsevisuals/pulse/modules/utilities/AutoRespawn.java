package pulse.modules.utilities;

import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_418;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.TokenSetting;

@ModuleInfo(a = "Auto Respawn", b = "Автоматически возрождает игрока после смерти", c = ModuleCategory.UTILITIES)
public class AutoRespawn extends ClientModule {
    private final BooleanSetting e = new BooleanSetting("Авто возрождение", "Автоматически возрождаться после смерти", Bool.from(1));
    private final BooleanSetting f = new BooleanSetting("Отправлять команду после возрождения", "Отправлять команду после возрождения", Bool.from(0));
    private final TokenSetting g;
    private boolean h;
    private boolean i;
    private int j;
    public static int a;
    public static boolean b;

    public AutoRespawn() {
        TokenSetting tokenSetting = new TokenSetting("Команда", TokenSetting.TokenType.COMMAND, "/home");
        BooleanSetting booleanSetting = this.f;
        Objects.requireNonNull(booleanSetting);
        this.g = tokenSetting.a(booleanSetting::k);
        this.h = Bool.from(0);
    }

    @EventHandler
    public void a(PlayerDeathEvent playerDeathEvent) {
        if (playerDeathEvent.a() == c.field_1724) {
            this.i = Bool.from(1);
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1724 == null || c.field_1687 == null) {
            return;
        }
        if (c.field_1755 instanceof class_418) {
            int i = this.j;
            this.j = (2 * (i | 1)) - (i ^ 1);
        }
        if (this.i && !(c.field_1755 instanceof class_418) && c.field_1724.field_6012 > 30) {
            ChatMessages.a(this.g.a());
            this.i = Bool.from(0);
            this.j = 0;
        }
        class_437 class_437Var = c.field_1755;
        if (class_437Var instanceof class_418) {
            class_418 class_418Var = (class_418) class_437Var;
            if (!this.h) {
                this.h = Bool.from(1);
            }
            if (this.e.k().booleanValue() && a(class_418Var)) {
                c.field_1724.method_7331();
                c.field_1755 = null;
                this.j = 0;
                return;
            }
            return;
        }
        if (!this.h) {
            if (b) {
            }
            return;
        }
        if (c.field_1724.method_5805()) {
            this.h = Bool.from(0);
            if (!this.f.k().booleanValue() || this.g.a().isEmpty()) {
                return;
            }
            ChatMessages.a(this.g.a());
        }
    }

    private boolean a(class_418 class_418Var) {
        try {
            for (Object obj : class_418Var.method_25396()) {
                if ((obj instanceof class_4185) && ((class_4185) obj).field_22763) {
                    return Bool.from(1);
                }
            }
            return Bool.from(0);
        } catch (Exception e) {
            return Bool.from(0);
        }
    }

    @Override
    public void f() {
        super.f();
        this.h = Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
