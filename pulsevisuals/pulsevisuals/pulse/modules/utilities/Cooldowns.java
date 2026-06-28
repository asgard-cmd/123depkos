package pulse.modules.utilities;

import java.util.HashMap;
import java.util.Map;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1294;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1812;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_6880;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Cooldowns", b = "Добавляет кастомный кулдаун на зелья исцеления", c = ModuleCategory.UTILITIES)
public class Cooldowns extends ClientModule {
    private final BooleanSetting e = new BooleanSetting("Преобразовывать задержки", Bool.from(1));
    private final BooleanSetting f = new BooleanSetting("Только в Пвп (Исцеление)", Bool.from(1));
    private final SliderSetting g = new SliderSetting("Размер шрифта таймеров", 1.0f, 0.5f, 2.0f, 0.1f);
    private final Map<class_1792, Long> h = new HashMap();
    public static int a;
    public static boolean b;

    @Override
    public void f() {
        this.h.clear();
        super.f();
    }

    @EventHandler
    public void a(ItemUseFinishEvent itemUseFinishEvent) {
        if (!this.f.k().booleanValue()) {
        } else if (!CombatState.a().a()) {
            return;
        }
        class_1799 class_1799VarD = itemUseFinishEvent.d();
        if (a(class_1799VarD)) {
            this.h.put(class_1799VarD.method_7909(), Long.valueOf(System.currentTimeMillis()));
        }
    }

    @EventHandler
    public void a(ItemUseEvent itemUseEvent) {
        if (c.field_1724 != null) {
            if (a(itemUseEvent.d().method_5998(itemUseEvent.f()))) {
                if (System.currentTimeMillis() - this.h.getOrDefault(r0.method_7909(), 0L).longValue() < 18500.0d) {
                    itemUseEvent.b();
                }
            }
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (!this.f.k().booleanValue()) {
        } else {
            if (CombatState.a().a()) {
                return;
            }
            this.h.clear();
        }
    }

    public static boolean a(class_1799 class_1799Var) {
        class_1844 class_1844Var;
        if (!(class_1799Var.method_7909() instanceof class_1812)) {
            return Bool.from(0);
        }
        if (class_1799Var.method_57826(class_9334.field_49651) && (class_1844Var = (class_1844) class_1799Var.method_57824(class_9334.field_49651)) != null) {
            return (class_1844Var.comp_2378().isPresent() && ((class_1842) ((class_6880) class_1844Var.comp_2378().get()).comp_349()).method_8049().stream().anyMatch(class_1293Var -> {
                return Bool.from(class_1293Var.method_5579() != class_1294.field_5915 ? 0 : 1);
            })) ? Bool.from(1) : class_1844Var.comp_2380().stream().anyMatch(class_1293Var2 -> {
                return Bool.from(class_1293Var2.method_5579() != class_1294.field_5915 ? 0 : 1);
            });
        }
        return Bool.from(0);
    }

    private float c(class_1792 class_1792Var) {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h.getOrDefault(class_1792Var, 0L).longValue();
        if (jCurrentTimeMillis >= 18500.0d) {
            this.h.remove(class_1792Var);
            return 0.0f;
        }
        return 1.0f - ((float) (jCurrentTimeMillis / 18500.0d));
    }

    public float a(class_1792 class_1792Var) {
        return c(class_1792Var);
    }

    public boolean b(class_1792 class_1792Var) {
        if (this.h.containsKey(class_1792Var)) {
            if (a(class_1792Var) > 0.0f) {
                return Bool.from(1);
            }
        } else if (b) {
            throw new ExceptionInInitializerError();
        }
        return Bool.from(0);
    }

    public boolean n() {
        return this.e.k().booleanValue();
    }

    @Generated
    public BooleanSetting o() {
        return this.e;
    }

    @Generated
    public BooleanSetting p() {
        return this.f;
    }

    @Generated
    public SliderSetting q() {
        return this.g;
    }

    @Generated
    public Map<class_1792, Long> r() {
        return this.h;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
