package pulse.modules.utilities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import lombok.Generated;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_4081;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ItemToggleSetting;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Item Highliter", b = "Подсвечивает указанные предметы в инвентаре", c = ModuleCategory.UTILITIES)
public class ItemHighlighter extends ClientModule {
    private final BooleanSetting e = new BooleanSetting("Пульсация", Bool.from(0));
    private final SliderSetting f = new SliderSetting("Альфа", 170.0f, 0.0f, 255.0f, 1.0f);
    private final ItemToggleSetting g = new ItemToggleSetting("Дезориентация", class_1802.field_8449, Bool.from(0), new Color(100, 255, 100));
    private final ItemToggleSetting h = new ItemToggleSetting("Огненный смерч", class_1802.field_8814, Bool.from(0), new Color(255, 100, 0));
    private final ItemToggleSetting i = new ItemToggleSetting("Явная пыль", class_1802.field_8479, Bool.from(0), new Color(255, 255, 255));
    private final ItemToggleSetting j = new ItemToggleSetting("Тотем бессмертия", class_1802.field_8288, Bool.from(0), new Color(255, 215, 0));
    private final ItemToggleSetting k = new ItemToggleSetting("Бутылка опыта", class_1802.field_8287, Bool.from(0), new Color(100, 255, EventPriority.HIGHEST));
    private final ItemToggleSetting l = new ItemToggleSetting("Трапка", class_1802.field_22021, Bool.from(0), new Color(150, 150, 255));
    private final ItemToggleSetting m = new ItemToggleSetting("Пласт", class_1802.field_8551, Bool.from(0), new Color(180, 180, 180));
    private final ItemToggleSetting n = new ItemToggleSetting("Золотое яблоко", class_1802.field_8463, Bool.from(0), new Color(255, 215, 0));
    private final ItemToggleSetting o = new ItemToggleSetting("Чарка", class_1802.field_8367, Bool.from(0), new Color(255, 100, 255));
    private final ItemToggleSetting p = new ItemToggleSetting("Хорус", class_1802.field_8233, Bool.from(0), new Color(EventPriority.HIGHEST, 100, 255));
    private final ItemToggleSetting q = new ItemToggleSetting("Эндер пёрл", class_1802.field_8634, Bool.from(0), new Color(0, 255, 150));
    private final ItemToggleSetting r = new ItemToggleSetting("Снежок заморозка", class_1802.field_8543, Bool.from(0), new Color(EventPriority.HIGHEST, 230, 255));
    private final ItemToggleSetting s = new ItemToggleSetting("Трапка 2", class_1802.field_8882, Bool.from(0), new Color(EventPriority.HIGHEST, 170, 140));
    private final ItemToggleSetting t = new ItemToggleSetting("Стан", class_1802.field_8137, Bool.from(0), new Color(180, 140, 100));
    private final ItemToggleSetting u = new ItemToggleSetting("Светильник джека", class_1802.field_8693, Bool.from(777949212), new Color(255, 150, 0));
    private final ItemToggleSetting v = new ItemToggleSetting("Взрывная трапка", class_1802.field_8662, Bool.from(-1775773688), new Color(255, 50, 50));
    private final BooleanSetting w = new BooleanSetting("Положительные зелья", Bool.from(842908090));
    private final ColorSetting x;
    private final BooleanSetting y;
    private final ColorSetting z;
    private final Map<class_1792, ItemToggleSetting> A;
    public static int a;
    public static boolean b;

    private enum ChangeType {
        POSITIVE,
        NEGATIVE,
        MIXED,
        NONE;

        public static int e;
        public static boolean f;

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return str;
        }
    }

    public ItemHighlighter() {
        ColorSetting colorSetting = new ColorSetting("Цвет положительных", new Color(100, 255, 100));
        BooleanSetting booleanSetting = this.w;
        Objects.requireNonNull(booleanSetting);
        this.x = colorSetting.a(booleanSetting::k);
        this.y = new BooleanSetting("Негативные зелья", true);
        ColorSetting colorSetting2 = new ColorSetting("Цвет негативных", new Color(255, 100, 100));
        BooleanSetting booleanSetting2 = this.y;
        Objects.requireNonNull(booleanSetting2);
        this.z = colorSetting2.a(booleanSetting2::k);
        HashMap map = new HashMap();
        map.put(class_1802.field_8449, this.g);
        map.put(class_1802.field_8814, this.h);
        map.put(class_1802.field_8479, this.i);
        map.put(class_1802.field_8288, this.j);
        map.put(class_1802.field_8287, this.k);
        map.put(class_1802.field_22021, this.l);
        map.put(class_1802.field_8551, this.m);
        map.put(class_1802.field_8463, this.n);
        map.put(class_1802.field_8367, this.o);
        map.put(class_1802.field_8233, this.p);
        map.put(class_1802.field_8634, this.q);
        map.put(class_1802.field_8543, this.r);
        map.put(class_1802.field_8882, this.s);
        map.put(class_1802.field_8137, this.t);
        map.put(class_1802.field_8693, this.u);
        map.put(class_1802.field_8662, this.v);
        this.A = Collections.unmodifiableMap(map);
    }

    public boolean a(class_1799 class_1799Var) {
        if (!k() || class_1799Var.method_7960()) {
            return Bool.from(0);
        }
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        ItemToggleSetting itemToggleSetting = this.A.get(class_1792VarMethod_7909);
        if (itemToggleSetting != null && itemToggleSetting.k().booleanValue()) {
            return Bool.from(1);
        }
        if (b(class_1792VarMethod_7909)) {
            ChangeType changeTypeC = c(class_1799Var);
            if (changeTypeC == ChangeType.POSITIVE && this.w.k().booleanValue()) {
                return Bool.from(1);
            }
            if (changeTypeC == ChangeType.NEGATIVE && this.y.k().booleanValue()) {
                return Bool.from(1);
            }
        }
        return Bool.from(0);
    }

    private boolean b(class_1792 class_1792Var) {
        return Bool.from((class_1792Var == class_1802.field_8574 || class_1792Var == class_1802.field_8436 || class_1792Var == class_1802.field_8150) ? 1 : 0);
    }

    private ChangeType c(class_1799 class_1799Var) {
        class_1844 class_1844Var = (class_1844) class_1799Var.method_57824(class_9334.field_49651);
        if (class_1844Var == null) {
            return ChangeType.NONE;
        }
        int i = 0;
        int i2 = 0;
        boolean z = false;
        Iterator it = class_1844Var.method_57397().iterator();
        while (it.hasNext()) {
            z = true;
            class_4081 class_4081VarMethod_18792 = ((class_1291) ((class_1293) it.next()).method_5579().comp_349()).method_18792();
            if (class_4081VarMethod_18792 == class_4081.field_18271) {
                i++;
            } else if (class_4081VarMethod_18792 == class_4081.field_18272) {
                i2++;
            }
        }
        if (!z) {
            return ChangeType.NONE;
        }
        if (i > i2) {
            return ChangeType.POSITIVE;
        }
        return i2 <= i ? i <= 0 ? ChangeType.NONE : ChangeType.POSITIVE : ChangeType.NEGATIVE;
    }

    public Color a(class_1792 class_1792Var) {
        ItemToggleSetting itemToggleSetting = this.A.get(class_1792Var);
        return itemToggleSetting != null ? itemToggleSetting.d() : Color.WHITE;
    }

    public Color b(class_1799 class_1799Var) {
        class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
        ItemToggleSetting itemToggleSetting = this.A.get(class_1792VarMethod_7909);
        if (itemToggleSetting != null && itemToggleSetting.k().booleanValue()) {
            return itemToggleSetting.d();
        }
        if (b(class_1792VarMethod_7909)) {
            ChangeType changeTypeC = c(class_1799Var);
            if (changeTypeC == ChangeType.POSITIVE && this.w.k().booleanValue()) {
                return this.x.a();
            }
            if (changeTypeC == ChangeType.NEGATIVE && this.y.k().booleanValue()) {
                return this.z.a();
            }
        }
        return Color.WHITE;
    }

    public int n() {
        if (!this.e.k().booleanValue()) {
            return this.f.b();
        }
        int iB = this.f.b();
        double dSin = (Math.sin(System.currentTimeMillis() / 100.0d) * 0.5d) + 0.5d;
        int iMax = Math.max(0, iB / 2);
        int i = iB / 2;
        int iMin = Math.min(255, (iB & (i ^ (-1))) + (i & (iB ^ (-1))) + (2 * (iB & i)));
        int i2 = (int) (((double) ((iMin ^ iMax) - (2 * ((iMin ^ (-1)) & iMax)))) * dSin);
        return (iMax ^ i2) + (2 * (iMax & i2));
    }

    public List<class_1792> o() {
        if (c.field_1724 == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (class_1799 class_1799Var : c.field_1724.method_31548().field_7547) {
            if (a(class_1799Var)) {
                class_1792 class_1792VarMethod_7909 = class_1799Var.method_7909();
                if (!arrayList.contains(class_1792VarMethod_7909)) {
                    arrayList.add(class_1792VarMethod_7909);
                }
            }
        }
        return arrayList;
    }

    @Generated
    public BooleanSetting p() {
        return this.e;
    }

    @Generated
    public ItemToggleSetting q() {
        return this.g;
    }

    @Generated
    public ItemToggleSetting r() {
        return this.h;
    }

    @Generated
    public ItemToggleSetting s() {
        return this.i;
    }

    @Generated
    public ItemToggleSetting t() {
        return this.j;
    }

    @Generated
    public ItemToggleSetting u() {
        return this.k;
    }

    @Generated
    public ItemToggleSetting v() {
        return this.l;
    }

    @Generated
    public ItemToggleSetting w() {
        return this.m;
    }

    @Generated
    public ItemToggleSetting x() {
        return this.n;
    }

    @Generated
    public ItemToggleSetting y() {
        return this.o;
    }

    @Generated
    public ItemToggleSetting z() {
        return this.p;
    }

    @Generated
    public ItemToggleSetting A() {
        return this.q;
    }

    @Generated
    public ItemToggleSetting B() {
        return this.r;
    }

    @Generated
    public ItemToggleSetting C() {
        return this.s;
    }

    @Generated
    public ItemToggleSetting D() {
        return this.t;
    }

    @Generated
    public ItemToggleSetting E() {
        return this.u;
    }

    @Generated
    public ItemToggleSetting F() {
        return this.v;
    }

    @Generated
    public BooleanSetting G() {
        return this.w;
    }

    @Generated
    public ColorSetting H() {
        return this.x;
    }

    @Generated
    public BooleanSetting I() {
        return this.y;
    }

    @Generated
    public ColorSetting J() {
        return this.z;
    }

    @Generated
    public Map<class_1792, ItemToggleSetting> K() {
        return this.A;
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
