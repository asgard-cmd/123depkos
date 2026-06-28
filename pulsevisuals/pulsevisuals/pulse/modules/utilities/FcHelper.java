package pulse.modules.utilities;

import java.util.Iterator;
import java.util.List;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;

@ModuleInfo(a = "FC Helper", b = "Предпросмотр зоны действия донат-предметов", c = ModuleCategory.UTILITIES)
public class FcHelper extends ClientModule {
    private final BooleanSetting e = new BooleanSetting("Шаровая молния", Bool.from(1));
    private final BooleanSetting f = new BooleanSetting("Ком слизи", Bool.from(1));
    private final BooleanSetting g = new BooleanSetting("Черепаший захват", Bool.from(1));
    private final BooleanSetting h = new BooleanSetting("Паутина судьбы", Bool.from(1));
    private final BooleanSetting i = new BooleanSetting("Стан", Bool.from(1));
    private final BooleanSetting j = new BooleanSetting("Магнитный шар", Bool.from(1));
    public static int a;
    public static boolean b;

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        if (c.field_1687 == null || c.field_1724 == null) {
            return;
        }
        class_4587 class_4587VarA = worldRenderEvent.a();
        float fB = worldRenderEvent.b();
        class_1792 class_1792VarMethod_7909 = c.field_1724.method_6047().method_7909();
        class_1792 class_1792VarMethod_79092 = c.field_1724.method_6079().method_7909();
        if (this.e.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_8137 || class_1792VarMethod_79092 == class_1802.field_8137)) {
            a(class_4587VarA, fB);
        }
        if (this.f.k().booleanValue()) {
            if (class_1792VarMethod_7909 == class_1802.field_8777 || class_1792VarMethod_79092 == class_1802.field_8777) {
                b(class_4587VarA, fB);
            } else if (b) {
                throw new RuntimeException();
            }
        }
        if (this.g.k().booleanValue()) {
            if (class_1792VarMethod_7909 == class_1802.field_8161) {
            } else if (class_1792VarMethod_79092 == class_1802.field_8161) {
            }
            a(class_4587VarA);
        }
        if (this.h.k().booleanValue()) {
            if (class_1792VarMethod_7909 == class_1802.field_8786 || class_1792VarMethod_79092 == class_1802.field_8786) {
                b(class_4587VarA);
            } else {
            }
        }
        if (this.i.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_8449 || class_1792VarMethod_79092 == class_1802.field_8449)) {
            c(class_4587VarA, fB);
        }
        if (this.j.k().booleanValue()) {
            if (class_1792VarMethod_7909 == class_1802.field_8450 || class_1792VarMethod_79092 == class_1802.field_8450) {
                d(class_4587VarA, fB);
            }
        }
    }

    private void a(class_4587 class_4587Var, float f) {
        class_243 class_243VarA = a(f);
        class_238 class_238Var = new class_238(class_243VarA.field_1352 - 10.0d, class_243VarA.field_1351 - 10.0d, class_243VarA.field_1350 - 10.0d, class_243VarA.field_1352 + 10.0d, class_243VarA.field_1351 + 10.0d, class_243VarA.field_1350 + 10.0d);
        WorldRenderUtils.a(class_4587Var, class_238Var, !a(class_238Var) ? -1 : -16711936);
    }

    private void b(class_4587 class_4587Var, float f) {
        class_243 class_243VarA = a(f);
        double d = class_243VarA.field_1351 + 1.0d;
        WorldRenderUtils.a(class_4587Var, new class_238(class_243VarA.field_1352 - 5.0d, d, class_243VarA.field_1350 - 5.0d, class_243VarA.field_1352 + 5.0d, d, class_243VarA.field_1350 + 5.0d), !b(new class_238(class_243VarA.field_1352 - 5.0d, d - 5.0d, class_243VarA.field_1350 - 5.0d, class_243VarA.field_1352 + 5.0d, d + 5.0d, class_243VarA.field_1350 + 5.0d)) ? -1 : -16711936);
    }

    private void a(class_4587 class_4587Var) {
        class_2338 class_2338VarMethod_24515 = c.field_1724.method_24515();
        double dMethod_10263 = class_2338VarMethod_24515.method_10263() - 3;
        double dMethod_10264 = class_2338VarMethod_24515.method_10264() - 1;
        int iMethod_10260 = class_2338VarMethod_24515.method_10260();
        double d = (2 * (iMethod_10260 & (-4))) - (iMethod_10260 ^ 3);
        int iMethod_10263 = class_2338VarMethod_24515.method_10263();
        double d2 = (2 * (iMethod_10263 | 4)) - (iMethod_10263 ^ 4);
        int iMethod_10264 = class_2338VarMethod_24515.method_10264();
        class_238 class_238Var = new class_238(dMethod_10263, dMethod_10264, d, d2, (iMethod_10264 & (-6)) + (5 & (iMethod_10264 ^ (-1))) + (2 * (iMethod_10264 & 5)), (class_2338VarMethod_24515.method_10260() - (-5)) - 1);
        WorldRenderUtils.a(class_4587Var, class_238Var, !b(class_238Var) ? -1 : -16711936);
    }

    private void b(class_4587 class_4587Var) {
        double dMethod_10263;
        double d;
        double dMethod_10260;
        double d2;
        class_2338 class_2338VarMethod_24515 = c.field_1724.method_24515();
        float fMethod_36454 = ((c.field_1724.method_36454() % 360.0f) + 360.0f) % 360.0f;
        class_2338 class_2338VarMethod_10069 = (fMethod_36454 >= 315.0f || fMethod_36454 < 45.0f) ? class_2338VarMethod_24515.method_10069(0, 0, 3) : (fMethod_36454 < 45.0f || fMethod_36454 >= 135.0f) ? (fMethod_36454 < 135.0f || fMethod_36454 >= 225.0f) ? class_2338VarMethod_24515.method_10069(3, 0, 0) : class_2338VarMethod_24515.method_10069(0, 0, -3) : class_2338VarMethod_24515.method_10069(-3, 0, 0);
        double dMethod_10264 = class_2338VarMethod_10069.method_10264();
        int iMethod_10264 = class_2338VarMethod_10069.method_10264();
        double d3 = (iMethod_10264 | 3) + (iMethod_10264 & 3);
        if (fMethod_36454 >= 315.0f || fMethod_36454 < 45.0f || (fMethod_36454 >= 135.0f && fMethod_36454 < 225.0f)) {
            int iMethod_10263 = class_2338VarMethod_10069.method_10263();
            dMethod_10263 = (iMethod_10263 & (-2)) - ((iMethod_10263 ^ (-1)) & 1);
            int iMethod_102632 = class_2338VarMethod_10069.method_10263();
            d = (iMethod_102632 ^ 2) + (2 * (iMethod_102632 & 2));
            dMethod_10260 = class_2338VarMethod_10069.method_10260();
            int iMethod_10260 = class_2338VarMethod_10069.method_10260();
            d2 = (iMethod_10260 & (-2)) + (1 & (iMethod_10260 ^ (-1))) + (2 * (iMethod_10260 & 1));
        } else {
            dMethod_10263 = class_2338VarMethod_10069.method_10263();
            int iMethod_102633 = class_2338VarMethod_10069.method_10263();
            d = (iMethod_102633 & (-2)) + (1 & (iMethod_102633 ^ (-1))) + (2 * (iMethod_102633 & 1));
            dMethod_10260 = class_2338VarMethod_10069.method_10260() - 1;
            int iMethod_102602 = class_2338VarMethod_10069.method_10260();
            d2 = (iMethod_102602 ^ 2) + (2 * (iMethod_102602 & 2));
        }
        class_238 class_238Var = new class_238(dMethod_10263, dMethod_10264, dMethod_10260, d, d3, d2);
        WorldRenderUtils.a(class_4587Var, class_238Var, !b(class_238Var) ? -1 : -16711936);
    }

    private void c(class_4587 class_4587Var, float f) {
        int i;
        class_243 class_243VarA = a(f);
        class_238 class_238Var = new class_238(class_243VarA.field_1352 - 30.0d, class_243VarA.field_1351 - 30.0d, class_243VarA.field_1350 - 30.0d, class_243VarA.field_1352 + 30.0d, class_243VarA.field_1351 + 30.0d, class_243VarA.field_1350 + 30.0d);
        if (b(class_238Var)) {
            i = -16711936;
        } else {
            i = -1;
        }
        WorldRenderUtils.a(class_4587Var, class_238Var, i);
    }

    private void d(class_4587 class_4587Var, float f) {
        class_243 class_243VarA = a(f);
        WorldRenderUtils.a(class_4587Var, new class_238(class_243VarA.field_1352 - 7.0d, class_243VarA.field_1351 + 1.0d, class_243VarA.field_1350 - 7.0d, class_243VarA.field_1352 + 7.0d, class_243VarA.field_1351 + 1.0d, class_243VarA.field_1350 + 7.0d), !b(new class_238(class_243VarA.field_1352 - 7.0d, class_243VarA.field_1351 - 6.0d, class_243VarA.field_1350 - 7.0d, class_243VarA.field_1352 + 7.0d, class_243VarA.field_1351 + 8.0d, class_243VarA.field_1350 + 7.0d)) ? -1 : -16711936);
    }

    private class_243 a(float f) {
        return new class_243(c.field_1724.field_6014 + ((c.field_1724.method_23317() - c.field_1724.field_6014) * ((double) f)), c.field_1724.field_6036 + ((c.field_1724.method_23318() - c.field_1724.field_6036) * ((double) f)), c.field_1724.field_5969 + ((c.field_1724.method_23321() - c.field_1724.field_5969) * ((double) f)));
    }

    private boolean a(class_238 class_238Var) {
        Iterator<class_1297> it = EntityFinder.a(class_1297Var -> {
            return Bool.from(((class_1297Var instanceof class_1657) && class_238Var.method_1006(class_1297Var.method_19538())) ? 1 : 0);
        }, EntityTargetType.PLAYER).iterator();
        while (it.hasNext()) {
            class_1657 class_1657Var = (class_1297) it.next();
            if (class_1657Var != c.field_1724) {
                class_1657 class_1657Var2 = class_1657Var;
                if (!EntityUtils.a((class_1309) class_1657Var2) && !FriendLookup.a(class_1657Var2.method_5477().getString()) && class_1657Var2.method_6118(class_1304.field_6174).method_7909() == class_1802.field_8833) {
                    return Bool.from(1);
                }
            }
        }
        return Bool.from(0);
    }

    private boolean b(class_238 class_238Var) {
        Iterator<class_1297> it = EntityFinder.a(class_1297Var -> {
            return Bool.from(((class_1297Var instanceof class_1657) && class_238Var.method_1006(class_1297Var.method_19538())) ? 1 : 0);
        }, EntityTargetType.PLAYER).iterator();
        while (it.hasNext()) {
            class_1657 class_1657Var = (class_1297) it.next();
            if (class_1657Var != c.field_1724) {
                class_1657 class_1657Var2 = class_1657Var;
                if (!EntityUtils.a((class_1309) class_1657Var2) && !FriendLookup.a(class_1657Var2.method_5477().getString())) {
                    return Bool.from(1);
                }
            }
        }
        return Bool.from(0);
    }

    private boolean a(List<class_2338> list) {
        Iterator<class_1297> it = EntityFinder.a(class_1297Var -> {
            return class_1297Var instanceof class_1657;
        }, EntityTargetType.PLAYER).iterator();
        while (it.hasNext()) {
            class_1657 class_1657Var = (class_1297) it.next();
            if (class_1657Var != c.field_1724) {
                if (FriendLookup.a(class_1657Var.method_5477().getString())) {
                    continue;
                } else {
                    class_2338 class_2338VarMethod_24515 = class_1657Var.method_24515();
                    Iterator<class_2338> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (class_2338VarMethod_24515.equals(it2.next())) {
                            return Bool.from(1);
                        }
                    }
                    if (b) {
                    }
                }
            } else if (b) {
                throw new RuntimeException();
            }
        }
        return Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
