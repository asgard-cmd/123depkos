package pulse.modules.utilities;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1812;
import net.minecraft.class_1842;
import net.minecraft.class_1844;
import net.minecraft.class_6880;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.KeySetting;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Fast Swap", b = "Быстрый выбор предметов по нажатию клавиш", c = ModuleCategory.UTILITIES)
public class FastSwap extends ClientModule {
    private final KeySetting e = new KeySetting("Кнопка хоруса", -1);
    private final KeySetting f = new KeySetting("Кнопка эндерпёрла", -1);
    private final KeySetting g = new KeySetting("Кнопка зелья исцеления", -1);
    private final KeySetting h = new KeySetting("Кнопка трапки", -1);
    private final KeySetting i = new KeySetting("Кнопка пласта", -1);
    private final KeySetting j = new KeySetting("Кнопка дезориентации", -1);
    private final KeySetting k = new KeySetting("Кнопка явной пыли", -1);
    private final KeySetting l = new KeySetting("Кнопка шаровой молнии", -1);
    private final KeySetting m = new KeySetting("Кнопка кома слизи", -1);
    private final KeySetting n = new KeySetting("Кнопка черепашьего захвата", -1);
    private final KeySetting o = new KeySetting("Кнопка паучьей судьбы", -1);
    private final KeySetting p = new KeySetting("Кнопка стана", -1);
    private final KeySetting q = new KeySetting("Кнопка магнитного шара", -1);
    private final KeySetting r = new KeySetting("Кнопка взрывной трапки", -1);
    private final KeySetting s = new KeySetting("Кнопка взрывной штучки", -1);
    private final KeySetting t = new KeySetting("Кнопка стана звезды", -1);
    private final KeySetting u = new KeySetting("Кнопка кома снега", -1);
    private final BooleanSetting v = new BooleanSetting("Отображать бинды", Bool.from(1));
    private final SliderSetting w = new SliderSetting("Размер шрифта биндов", 1.0f, 0.5f, 2.0f, 0.1f);
    private final List<ItemSwapRule> x;
    public static int a;
    public static boolean b;

    private static final class ItemSwapRule {
        private final KeySetting c;
        private final Predicate<class_1799> d;
        public static int a;
        public static boolean b;

        public ItemSwapRule(KeySetting keySetting, Predicate<class_1799> predicate) {
            this.c = keySetting;
            this.d = predicate;
        }

        public KeySetting a() {
            return this.c;
        }

        public Predicate<class_1799> b() {
            return this.d;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public FastSwap() {
        ItemSwapRule[] itemSwapRuleArr = new ItemSwapRule[17];
        itemSwapRuleArr[0] = new ItemSwapRule(this.h, class_1799Var -> {
            return Bool.from(class_1799Var.method_7909() != class_1802.field_22021 ? 0 : 1);
        });
        itemSwapRuleArr[1] = new ItemSwapRule(this.i, class_1799Var2 -> {
            int i;
            if (class_1799Var2.method_7909() != class_1802.field_8551) {
                i = 0;
            } else {
                i = 1;
            }
            return Bool.from(i);
        });
        itemSwapRuleArr[2] = new ItemSwapRule(this.j, class_1799Var3 -> {
            return Bool.from(class_1799Var3.method_7909() != class_1802.field_8449 ? 0 : 1);
        });
        itemSwapRuleArr[3] = new ItemSwapRule(this.k, class_1799Var4 -> {
            return Bool.from(class_1799Var4.method_7909() != class_1802.field_8479 ? 0 : 1);
        });
        itemSwapRuleArr[0 | 4] = new ItemSwapRule(this.l, class_1799Var5 -> {
            return Bool.from(class_1799Var5.method_7909() != class_1802.field_8137 ? 0 : 1);
        });
        itemSwapRuleArr[5] = new ItemSwapRule(this.m, class_1799Var6 -> {
            return Bool.from(class_1799Var6.method_7909() != class_1802.field_8777 ? 0 : 1);
        });
        itemSwapRuleArr[6] = new ItemSwapRule(this.n, class_1799Var7 -> {
            int i;
            if (class_1799Var7.method_7909() != class_1802.field_8161) {
                i = 0;
            } else {
                i = 1;
                if (b) {
                }
            }
            return Bool.from(i);
        });
        itemSwapRuleArr[7] = new ItemSwapRule(this.o, class_1799Var8 -> {
            return Bool.from(class_1799Var8.method_7909() != class_1802.field_8786 ? 0 : 1);
        });
        itemSwapRuleArr[0 | 8] = new ItemSwapRule(this.p, class_1799Var9 -> {
            return Bool.from(class_1799Var9.method_7909() != class_1802.field_8449 ? 0 : 1);
        });
        itemSwapRuleArr[9] = new ItemSwapRule(this.q, class_1799Var10 -> {
            return Bool.from(class_1799Var10.method_7909() != class_1802.field_8450 ? 0 : 1);
        });
        itemSwapRuleArr[0 | 10] = new ItemSwapRule(this.e, class_1799Var11 -> {
            return Bool.from(class_1799Var11.method_7909() != class_1802.field_8233 ? 0 : 1);
        });
        itemSwapRuleArr[11] = new ItemSwapRule(this.f, class_1799Var12 -> {
            return Bool.from(class_1799Var12.method_7909() != class_1802.field_8634 ? 0 : 1);
        });
        itemSwapRuleArr[12] = new ItemSwapRule(this.g, this::a);
        itemSwapRuleArr[13] = new ItemSwapRule(this.r, class_1799Var13 -> {
            return Bool.from(class_1799Var13.method_7909() != class_1802.field_8662 ? 0 : 1);
        });
        itemSwapRuleArr[10 | 4] = new ItemSwapRule(this.s, class_1799Var14 -> {
            return Bool.from(class_1799Var14.method_7909() != class_1802.field_8814 ? 0 : 1);
        });
        itemSwapRuleArr[15] = new ItemSwapRule(this.t, class_1799Var15 -> {
            return Bool.from(class_1799Var15.method_7909() != class_1802.field_8137 ? 0 : 1);
        });
        itemSwapRuleArr[16] = new ItemSwapRule(this.u, class_1799Var16 -> {
            return Bool.from(class_1799Var16.method_7909() != class_1802.field_8543 ? 0 : 1);
        });
        this.x = Collections.unmodifiableList(Arrays.asList(itemSwapRuleArr));
    }

    @EventHandler
    public void a(KeyInputEvent keyInputEvent) {
        if (c.field_1724 == null || c.field_1755 != null) {
            return;
        }
        int iA = keyInputEvent.a();
        this.x.stream().filter(itemSwapRule -> {
            int iA2 = itemSwapRule.c.a();
            return Bool.from((iA2 == -1 || iA2 == 0 || iA2 != iA) ? 0 : 1);
        }).findFirst().flatMap(itemSwapRule2 -> {
            return InventoryFinder.a(itemSwapRule2.d, Bool.from(0), Bool.from(1));
        }).ifPresent(num -> {
            c.field_1724.method_31548().field_7545 = num.intValue();
        });
    }

    public boolean a(class_1799 class_1799Var) {
        if (class_1799Var.method_7909() != class_1802.field_8574) {
            return Bool.from(0);
        }
        if (class_1799Var.method_7909() instanceof class_1812) {
            Optional optionalComp_2378 = ((class_1844) class_1799Var.method_57825(class_9334.field_49651, class_1844.field_49274)).comp_2378();
            if (optionalComp_2378.isPresent()) {
                Iterator it = ((class_1842) ((class_6880) optionalComp_2378.get()).comp_349()).method_8049().iterator();
                while (it.hasNext()) {
                    if (((class_1293) it.next()).method_5579() == class_1294.field_5915) {
                        return Bool.from(1);
                    }
                    if (b) {
                    }
                }
            }
        }
        return Bool.from(0);
    }

    @Generated
    public KeySetting n() {
        return this.e;
    }

    @Generated
    public KeySetting o() {
        return this.f;
    }

    @Generated
    public KeySetting p() {
        return this.g;
    }

    @Generated
    public KeySetting q() {
        return this.h;
    }

    @Generated
    public KeySetting r() {
        return this.i;
    }

    @Generated
    public KeySetting s() {
        return this.j;
    }

    @Generated
    public KeySetting t() {
        return this.k;
    }

    @Generated
    public KeySetting u() {
        return this.l;
    }

    @Generated
    public KeySetting v() {
        return this.m;
    }

    @Generated
    public KeySetting w() {
        return this.n;
    }

    @Generated
    public KeySetting x() {
        return this.o;
    }

    @Generated
    public KeySetting y() {
        return this.p;
    }

    @Generated
    public KeySetting z() {
        return this.q;
    }

    @Generated
    public KeySetting A() {
        return this.r;
    }

    @Generated
    public KeySetting B() {
        return this.s;
    }

    @Generated
    public KeySetting C() {
        return this.t;
    }

    @Generated
    public KeySetting D() {
        return this.u;
    }

    @Generated
    public BooleanSetting E() {
        return this.v;
    }

    @Generated
    public SliderSetting F() {
        return this.w;
    }

    @Generated
    public List<ItemSwapRule> G() {
        return this.x;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
