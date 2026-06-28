package pulse.modules.utilities;

import java.util.Iterator;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_6880;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;

@ModuleInfo(a = "Auto Potion", b = "Автоматически использует выбранные зелья", c = ModuleCategory.UTILITIES)
public class AutoPotion extends ClientModule {
    private boolean g;
    public static int a;
    public static boolean b;
    private final BooleanSetting e = new BooleanSetting("Невидимость", Bool.from(1));
    private final BooleanSetting f = new BooleanSetting("Скорость", Bool.from(0));
    private int h = -1;
    private boolean i = Bool.from(0);

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1687 == null || c.field_1724 == null) {
            return;
        }
        if (!this.g) {
            this.i = c.field_1690.field_1904.method_1434();
        }
        int i = -1;
        int i2 = -1;
        if (this.e.k().booleanValue()) {
            if (!c.field_1724.method_6059(class_1294.field_5905) || (c.field_1724.method_6112(class_1294.field_5905) != null && c.field_1724.method_6112(class_1294.field_5905).method_5584() <= 100)) {
                int i3 = 0;
                while (true) {
                    if (i3 < 9) {
                        class_1799 class_1799VarMethod_5438 = c.field_1724.method_31548().method_5438(i3);
                        if (!class_1799VarMethod_5438.method_7960() && class_1799VarMethod_5438.method_7909() == class_1802.field_8574 && a(class_1799VarMethod_5438, class_1294.field_5905)) {
                            i = i3;
                            break;
                        }
                        i3++;
                    } else {
                        break;
                    }
                }
            }
        }
        if (this.f.k().booleanValue()) {
            if (!c.field_1724.method_6059(class_1294.field_5904) || (c.field_1724.method_6112(class_1294.field_5904) != null && c.field_1724.method_6112(class_1294.field_5904).method_5584() <= 100)) {
                int i4 = 0;
                while (true) {
                    if (i4 >= 9) {
                        break;
                    }
                    class_1799 class_1799VarMethod_54382 = c.field_1724.method_31548().method_5438(i4);
                    if (!class_1799VarMethod_54382.method_7960() && class_1799VarMethod_54382.method_7909() == class_1802.field_8574) {
                        if (a(class_1799VarMethod_54382, class_1294.field_5904)) {
                            i2 = i4;
                            break;
                        } else if (b) {
                        }
                    }
                    i4++;
                }
            }
        }
        int i5 = -1;
        if (i != -1) {
            i5 = i;
        } else if (i2 != -1) {
            i5 = i2;
        }
        if (i5 != -1) {
            if (!this.g) {
                this.h = c.field_1724.method_31548().field_7545;
            }
            c.field_1724.method_31548().field_7545 = i5;
            c.field_1690.field_1904.method_23481(Bool.from(1));
            this.g = Bool.from(1);
            return;
        }
        if (this.g) {
            if (this.h != -1) {
                c.field_1724.method_31548().field_7545 = this.h;
                this.h = -1;
            }
            c.field_1690.field_1904.method_23481(this.i);
            this.g = Bool.from(0);
        }
    }

    private boolean a(class_1799 class_1799Var, class_6880<class_1291> class_6880Var) {
        class_1844 class_1844Var = (class_1844) class_1799Var.method_57824(class_9334.field_49651);
        if (class_1844Var == null) {
            return Bool.from(0);
        }
        Iterator it = class_1844Var.comp_2380().iterator();
        while (it.hasNext()) {
            if (((class_1293) it.next()).method_5579().equals(class_6880Var)) {
                return Bool.from(1);
            }
        }
        return ((Boolean) class_1844Var.comp_2378().map(class_6880Var2 -> {
            return Boolean.valueOf(((class_1842) class_6880Var2.comp_349()).method_8049().stream().anyMatch(class_1293Var -> {
                return class_1293Var.method_5579().equals(class_6880Var);
            }));
        }).orElse(Boolean.valueOf(Bool.from(0)))).booleanValue();
    }

    @Override
    public void f() {
        super.f();
        if (this.g) {
            c.field_1690.field_1904.method_23481(this.i);
        }
        if (this.h != -1) {
            c.field_1724.method_31548().field_7545 = this.h;
        }
        this.g = Bool.from(0);
        this.h = -1;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
