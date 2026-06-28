package pulse.modules.utilities;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "FT Helper", b = "Предпросмотр зоны действия донат-предметов", c = ModuleCategory.UTILITIES)
public class FtHelper extends ClientModule {
    private final BooleanSetting a = new BooleanSetting("Трапка", Bool.from(1));
    private final BooleanSetting b = new BooleanSetting("Пласт", Bool.from(1));
    private final BooleanSetting e = new BooleanSetting("Дезориентация", Bool.from(1));
    private final BooleanSetting f = new BooleanSetting("Явная пыль", Bool.from(1));
    private final BooleanSetting g = new BooleanSetting("Снежок заморозки", Bool.from(1));
    private final SettingGroup h = new SettingGroup("Настройки трапки");
    private final BooleanSetting i = new BooleanSetting("Таймер действия", Bool.from(1));
    private final BooleanSetting j = new BooleanSetting("Зона драконьей трапки", Bool.from(0));
    private final SettingGroup k = new SettingGroup("Настройки снежка");
    private final SliderSetting l = new SliderSetting("Жирность линии", 2.5f, 0.5f, 10.0f);
    private final SettingGroup m = new SettingGroup("Цвет");
    private final BooleanSetting n = new BooleanSetting("Цвет клиента", Bool.from(1));
    private final ColorSetting o = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from(!this.n.k().booleanValue() ? 1 : 0));
    });
    private boolean p = Bool.from(0);
    private long q = 0;
    private int r = 0;
    private long s = 0;
    private boolean t = Bool.from(0);
    private boolean u = Bool.from(0);
    private class_243 v = null;
    private final List<class_243> w = new CopyOnWriteArrayList();

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        if (c.field_1687 == null || c.field_1724 == null) {
            return;
        }
        class_4587 class_4587VarA = worldRenderEvent.a();
        float fB = worldRenderEvent.b();
        class_1792 class_1792VarMethod_7909 = c.field_1724.method_6047().method_7909();
        class_1792 class_1792VarMethod_79092 = c.field_1724.method_6079().method_7909();
        if (this.a.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_22021 || class_1792VarMethod_79092 == class_1802.field_22021)) {
            a(class_4587VarA);
        }
        if (this.b.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_8551 || class_1792VarMethod_79092 == class_1802.field_8551)) {
            b(class_4587VarA);
        }
        if (this.e.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_8449 || class_1792VarMethod_79092 == class_1802.field_8449)) {
            b(class_4587VarA, fB);
        }
        if (this.f.k().booleanValue() && (class_1792VarMethod_7909 == class_1802.field_8479 || class_1792VarMethod_79092 == class_1802.field_8479)) {
            c(class_4587VarA, fB);
        }
        if (this.g.k().booleanValue()) {
            if (class_1792VarMethod_7909 == class_1802.field_8543 || class_1792VarMethod_79092 == class_1802.field_8543) {
                a(class_4587VarA, fB);
            }
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1687 == null || c.field_1724 == null) {
            return;
        }
        if (this.i.k().booleanValue()) {
            int iN = n();
            boolean zMethod_7904 = c.field_1724.method_7357().method_7904(class_1802.field_22021.method_7854());
            if (zMethod_7904 && !this.u) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = jCurrentTimeMillis - this.s < 500 ? 1 : 0;
                this.p = Bool.from(1);
                this.q = jCurrentTimeMillis;
                this.t = Bool.from(i);
            }
            this.u = zMethod_7904;
            this.r = iN;
        }
        if (this.p && this.i.k().booleanValue()) {
            o();
        }
    }

    @EventHandler
    public void a(SoundPlayEvent soundPlayEvent) {
        if (soundPlayEvent.d().method_4775().toString().equals("minecraft:entity.ender_dragon.growl")) {
            this.s = System.currentTimeMillis();
        }
    }

    private void a(class_4587 class_4587Var, float f) {
    }

    private void a(class_4587 class_4587Var, boolean z) {
    }

    private class_243 a(float f) {
        class_243 class_243VarMethod_5836 = c.field_1724.method_5836(f);
        class_243 class_243VarB = b(f);
        class_243 class_243VarMethod_1019 = class_243VarMethod_5836;
        this.w.add(class_243VarMethod_1019);
        for (int i = 0; i < 200; i++) {
            class_243 class_243Var = class_243VarMethod_1019;
            class_243VarMethod_1019 = class_243VarMethod_1019.method_1019(class_243VarB);
            class_3965 class_3965VarMethod_17742 = c.field_1687.method_17742(new class_3959(class_243Var, class_243VarMethod_1019, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, c.field_1724));
            if (class_3965VarMethod_17742.method_17783() != class_239.class_240.field_1333) {
                this.w.add(class_3965VarMethod_17742.method_17784());
                return class_3965VarMethod_17742.method_17784();
            }
            if (class_243VarMethod_1019.field_1351 < c.field_1687.method_31607()) {
                this.w.add(class_243VarMethod_1019);
                return class_243VarMethod_1019;
            }
            this.w.add(class_243VarMethod_1019);
            class_243VarB = class_243VarB.method_1021(0.99d).method_1023(0.0d, 0.03d, 0.0d);
        }
        return null;
    }

    private class_243 b(float f) {
        return a(c.field_1724.method_36454(), c.field_1724.method_36455()).method_1021(1.5d).method_1019(new class_243(0.0d, c.field_1724.method_18798().field_1351 * 0.5d, 0.0d));
    }

    private class_243 a(float f, float f2) {
        float fMethod_15362 = class_3532.method_15362(f2 * 0.017453292f);
        float fMethod_15374 = class_3532.method_15374(f2 * 0.017453292f);
        float fMethod_153622 = class_3532.method_15362(f * 0.017453292f);
        return new class_243((-class_3532.method_15374(f * 0.017453292f)) * fMethod_15362, -fMethod_15374, fMethod_153622 * fMethod_15362).method_1029();
    }

    private int n() {
        int i = 0;
        for (int i2 = 0; i2 < c.field_1724.method_31548().method_5439(); i2++) {
            class_1799 class_1799VarMethod_5438 = c.field_1724.method_31548().method_5438(i2);
            if (class_1799VarMethod_5438.method_7909() == class_1802.field_22021) {
                int iMethod_7947 = class_1799VarMethod_5438.method_7947();
                int i3 = i;
                i = (2 * (i3 | iMethod_7947)) - (i3 ^ iMethod_7947);
            }
        }
        return i;
    }

    private void o() {
        int i = this.t ? 30000 : 15000;
        if (System.currentTimeMillis() - this.q >= i) {
            this.p = Bool.from(0);
            this.t = Bool.from(0);
        } else {
            c.field_1705.method_1758(class_2561.method_30163(String.format("%s закончится через §b%.1f§f сек.", this.t ? "Драконья трапка" : "Трапка", Double.valueOf((((long) i) - r0) / 1000.0d))), Bool.from(0));
        }
    }

    private void a(class_4587 class_4587Var) {
        class_238 class_238Var;
        class_238 class_238Var2;
        class_2338 class_2338VarMethod_24515 = c.field_1724.method_24515();
        if (this.j.k().booleanValue()) {
            double dMethod_10263 = (class_2338VarMethod_24515.method_10263() - 4) + 1;
            double dMethod_10264 = class_2338VarMethod_24515.method_10264();
            double dMethod_10260 = (class_2338VarMethod_24515.method_10260() - 4) + 1;
            double dMethod_102632 = (class_2338VarMethod_24515.method_10263() - (-5)) - 1;
            int iMethod_10264 = class_2338VarMethod_24515.method_10264();
            double d = (iMethod_10264 & (-7)) + (6 & (iMethod_10264 ^ (-1))) + (2 * (iMethod_10264 & 6));
            int iMethod_10260 = class_2338VarMethod_24515.method_10260();
            class_238Var = new class_238(dMethod_10263, dMethod_10264, dMethod_10260, dMethod_102632, d, (iMethod_10260 & (-5)) + (4 & (iMethod_10260 ^ (-1))) + (2 * (iMethod_10260 & 4)));
            int iMethod_10263 = class_2338VarMethod_24515.method_10263();
            double d2 = ((double) ((iMethod_10263 ^ 3) - (2 * ((iMethod_10263 ^ (-1)) & 3)))) + 0.01d;
            double dMethod_102642 = ((double) class_2338VarMethod_24515.method_10264()) + 0.01d;
            int iMethod_102602 = class_2338VarMethod_24515.method_10260();
            double d3 = ((double) ((2 * (iMethod_102602 & (-4))) - (iMethod_102602 ^ 3))) + 0.01d;
            int iMethod_102632 = class_2338VarMethod_24515.method_10263();
            double d4 = ((double) ((iMethod_102632 ^ 4) + (2 * (iMethod_102632 & 4)))) - 0.01d;
            int iMethod_102642 = class_2338VarMethod_24515.method_10264();
            double d5 = ((double) ((2 * (iMethod_102642 | 6)) - (iMethod_102642 ^ 6))) - 0.01d;
            int iMethod_102603 = class_2338VarMethod_24515.method_10260();
            class_238Var2 = new class_238(d2, dMethod_102642, d3, d4, d5, ((double) ((2 * (iMethod_102603 | 4)) - (iMethod_102603 ^ 4))) - 0.01d);
        } else {
            int iMethod_102633 = class_2338VarMethod_24515.method_10263();
            double d6 = (iMethod_102633 ^ 2) - (2 * ((iMethod_102633 ^ (-1)) & 2));
            double dMethod_102643 = class_2338VarMethod_24515.method_10264();
            double dMethod_102602 = class_2338VarMethod_24515.method_10260() - 2;
            int iMethod_102634 = class_2338VarMethod_24515.method_10263();
            double d7 = (2 * (iMethod_102634 | 3)) - (iMethod_102634 ^ 3);
            int iMethod_102643 = class_2338VarMethod_24515.method_10264();
            double d8 = (2 * (iMethod_102643 | 4)) - (iMethod_102643 ^ 4);
            int iMethod_102604 = class_2338VarMethod_24515.method_10260();
            class_238Var = new class_238(d6, dMethod_102643, dMethod_102602, d7, d8, (iMethod_102604 | 3) + (iMethod_102604 & 3));
            int iMethod_102635 = class_2338VarMethod_24515.method_10263();
            double d9 = ((double) ((iMethod_102635 & (-3)) - ((iMethod_102635 ^ (-1)) & 2))) + 0.01d;
            double dMethod_102644 = ((double) class_2338VarMethod_24515.method_10264()) + 0.01d;
            int iMethod_102605 = class_2338VarMethod_24515.method_10260();
            double d10 = ((double) ((iMethod_102605 & (-3)) - ((iMethod_102605 ^ (-1)) & 2))) + 0.01d;
            int iMethod_102636 = class_2338VarMethod_24515.method_10263();
            double d11 = ((double) (((iMethod_102636 & (-4)) + (3 & (iMethod_102636 ^ (-1)))) + (2 * (iMethod_102636 & 3)))) - 0.01d;
            int iMethod_102644 = class_2338VarMethod_24515.method_10264();
            class_238Var2 = new class_238(d9, dMethod_102644, d10, d11, ((double) ((iMethod_102644 ^ 4) + (2 * (iMethod_102644 & 4)))) - 0.01d, ((double) ((class_2338VarMethod_24515.method_10260() - (-4)) - 1)) - 0.01d);
        }
        int rgb = p().getRGB();
        if (a(class_238Var)) {
            rgb = -16711936;
        }
        WorldRenderUtils.b(class_4587Var, class_238Var2, rgb);
    }

    private void b(class_4587 class_4587Var) {
        char c;
        class_2338 class_2338VarMethod_10069;
        class_238 class_238Var;
        class_238 class_238Var2;
        int i;
        int i2;
        class_238 class_238Var3;
        class_238 class_238Var4;
        class_2338 class_2338VarMethod_24515 = c.field_1724.method_24515();
        float fMethod_36454 = c.field_1724.method_36454();
        float fMethod_36455 = c.field_1724.method_36455();
        int rgb = p().getRGB();
        boolean zBooleanValue = this.j.k().booleanValue();
        if (Math.abs(fMethod_36455) > 45.0f) {
            if (fMethod_36455 < -45.0f) {
                if (zBooleanValue) {
                    int iMethod_10263 = class_2338VarMethod_24515.method_10263();
                    double d = (iMethod_10263 & (-4)) - ((iMethod_10263 ^ (-1)) & 3);
                    int iMethod_10264 = class_2338VarMethod_24515.method_10264();
                    double d2 = (iMethod_10264 | 3) + (iMethod_10264 & 3);
                    int iMethod_10260 = class_2338VarMethod_24515.method_10260();
                    double d3 = (iMethod_10260 ^ 3) - (2 * ((iMethod_10260 ^ (-1)) & 3));
                    int iMethod_102632 = class_2338VarMethod_24515.method_10263();
                    double d4 = (iMethod_102632 ^ 4) + (2 * (iMethod_102632 & 4));
                    int iMethod_102642 = class_2338VarMethod_24515.method_10264();
                    class_238Var3 = new class_238(d, d2, d3, d4, (iMethod_102642 & (-8)) + (7 & (iMethod_102642 ^ (-1))) + (2 * (iMethod_102642 & 7)), (class_2338VarMethod_24515.method_10260() - (-5)) - 1);
                    int iMethod_102633 = class_2338VarMethod_24515.method_10263();
                    double d5 = ((double) ((2 * (iMethod_102633 & (-4))) - (iMethod_102633 ^ 3))) + 0.01d;
                    int iMethod_102643 = class_2338VarMethod_24515.method_10264();
                    double d6 = ((double) ((iMethod_102643 & (-4)) + (3 & (iMethod_102643 ^ (-1))) + (2 * (iMethod_102643 & 3)))) + 0.01d;
                    int iMethod_102602 = class_2338VarMethod_24515.method_10260();
                    double d7 = ((double) ((2 * (iMethod_102602 & (-4))) - (iMethod_102602 ^ 3))) + 0.01d;
                    int iMethod_102634 = class_2338VarMethod_24515.method_10263();
                    class_238Var4 = new class_238(d5, d6, d7, ((double) ((iMethod_102634 ^ 4) + (2 * (iMethod_102634 & 4)))) - 0.01d, ((double) ((class_2338VarMethod_24515.method_10264() - (-8)) - 1)) - 0.01d, ((double) ((class_2338VarMethod_24515.method_10260() - (-5)) - 1)) - 0.01d);
                } else {
                    double dMethod_10263 = (class_2338VarMethod_24515.method_10263() - 3) + 1;
                    int iMethod_102644 = class_2338VarMethod_24515.method_10264();
                    double d8 = (2 * (iMethod_102644 | 3)) - (iMethod_102644 ^ 3);
                    int iMethod_102603 = class_2338VarMethod_24515.method_10260();
                    double d9 = (2 * (iMethod_102603 & (-3))) - (iMethod_102603 ^ 2);
                    int iMethod_102635 = class_2338VarMethod_24515.method_10263();
                    double d10 = (iMethod_102635 | 3) + (iMethod_102635 & 3);
                    int iMethod_102645 = class_2338VarMethod_24515.method_10264();
                    class_238Var3 = new class_238(dMethod_10263, d8, d9, d10, (2 * (iMethod_102645 | 5)) - (iMethod_102645 ^ 5), (class_2338VarMethod_24515.method_10260() - (-4)) - 1);
                    double dMethod_102632 = ((double) ((class_2338VarMethod_24515.method_10263() - 3) + 1)) + 0.01d;
                    double dMethod_10264 = ((double) ((class_2338VarMethod_24515.method_10264() - (-4)) - 1)) + 0.01d;
                    int iMethod_102604 = class_2338VarMethod_24515.method_10260();
                    double d11 = ((double) ((2 * (iMethod_102604 & (-3))) - (iMethod_102604 ^ 2))) + 0.01d;
                    int iMethod_102636 = class_2338VarMethod_24515.method_10263();
                    double d12 = ((double) ((2 * (iMethod_102636 | 3)) - (iMethod_102636 ^ 3))) - 0.01d;
                    int iMethod_102646 = class_2338VarMethod_24515.method_10264();
                    double d13 = ((double) ((iMethod_102646 | 5) + (iMethod_102646 & 5))) - 0.01d;
                    int iMethod_102605 = class_2338VarMethod_24515.method_10260();
                    class_238Var4 = new class_238(dMethod_102632, dMethod_10264, d11, d12, d13, ((double) ((2 * (iMethod_102605 | 3)) - (iMethod_102605 ^ 3))) - 0.01d);
                }
            } else if (zBooleanValue) {
                int iMethod_102637 = class_2338VarMethod_24515.method_10263();
                double d14 = (2 * (iMethod_102637 & (-4))) - (iMethod_102637 ^ 3);
                int iMethod_102647 = class_2338VarMethod_24515.method_10264();
                double d15 = (2 * (iMethod_102647 & (-4))) - (iMethod_102647 ^ 3);
                int iMethod_102606 = class_2338VarMethod_24515.method_10260();
                double d16 = (iMethod_102606 & (-4)) - ((iMethod_102606 ^ (-1)) & 3);
                int iMethod_102638 = class_2338VarMethod_24515.method_10263();
                double d17 = (2 * (iMethod_102638 | 4)) - (iMethod_102638 ^ 4);
                int iMethod_102648 = class_2338VarMethod_24515.method_10264();
                double d18 = (iMethod_102648 ^ 1) - (2 * ((iMethod_102648 ^ (-1)) & 1));
                int iMethod_102607 = class_2338VarMethod_24515.method_10260();
                class_238Var3 = new class_238(d14, d15, d16, d17, d18, (2 * (iMethod_102607 | 4)) - (iMethod_102607 ^ 4));
                int iMethod_102639 = class_2338VarMethod_24515.method_10263();
                double d19 = ((double) ((iMethod_102639 ^ 3) - (2 * ((iMethod_102639 ^ (-1)) & 3)))) + 0.01d;
                double dMethod_102642 = ((double) (class_2338VarMethod_24515.method_10264() - 3)) + 0.01d;
                int iMethod_102608 = class_2338VarMethod_24515.method_10260();
                double d20 = ((double) ((iMethod_102608 & (-4)) - ((iMethod_102608 ^ (-1)) & 3))) + 0.01d;
                int iMethod_1026310 = class_2338VarMethod_24515.method_10263();
                double d21 = ((double) ((iMethod_1026310 ^ 4) + (2 * (iMethod_1026310 & 4)))) - 0.01d;
                double dMethod_102643 = ((double) ((class_2338VarMethod_24515.method_10264() - 2) + 1)) - 0.01d;
                int iMethod_102609 = class_2338VarMethod_24515.method_10260();
                class_238Var4 = new class_238(d19, dMethod_102642, d20, d21, dMethod_102643, ((double) ((iMethod_102609 ^ 4) + (2 * (iMethod_102609 & 4)))) - 0.01d);
            } else {
                double dMethod_102633 = class_2338VarMethod_24515.method_10263() - 2;
                int iMethod_102649 = class_2338VarMethod_24515.method_10264();
                double d22 = (iMethod_102649 ^ 3) - (2 * ((iMethod_102649 ^ (-1)) & 3));
                double dMethod_10260 = (class_2338VarMethod_24515.method_10260() - 3) + 1;
                int iMethod_1026311 = class_2338VarMethod_24515.method_10263();
                double d23 = (2 * (iMethod_1026311 | 3)) - (iMethod_1026311 ^ 3);
                int iMethod_1026410 = class_2338VarMethod_24515.method_10264();
                double d24 = (iMethod_1026410 ^ 1) - (2 * ((iMethod_1026410 ^ (-1)) & 1));
                int iMethod_1026010 = class_2338VarMethod_24515.method_10260();
                class_238Var3 = new class_238(dMethod_102633, d22, dMethod_10260, d23, d24, (iMethod_1026010 & (-4)) + (3 & (iMethod_1026010 ^ (-1))) + (2 * (iMethod_1026010 & 3)));
                int iMethod_1026312 = class_2338VarMethod_24515.method_10263();
                double d25 = ((double) ((2 * (iMethod_1026312 & (-3))) - (iMethod_1026312 ^ 2))) + 0.01d;
                double dMethod_102644 = ((double) ((class_2338VarMethod_24515.method_10264() - 4) + 1)) + 0.01d;
                double dMethod_102602 = ((double) ((class_2338VarMethod_24515.method_10260() - 3) + 1)) + 0.01d;
                int iMethod_1026313 = class_2338VarMethod_24515.method_10263();
                double d26 = ((double) ((iMethod_1026313 | 3) + (iMethod_1026313 & 3))) - 0.01d;
                int iMethod_1026411 = class_2338VarMethod_24515.method_10264();
                double d27 = ((double) ((2 * (iMethod_1026411 & (-2))) - (iMethod_1026411 ^ 1))) - 0.01d;
                int iMethod_1026011 = class_2338VarMethod_24515.method_10260();
                class_238Var4 = new class_238(d25, dMethod_102644, dMethod_102602, d26, d27, ((double) ((2 * (iMethod_1026011 | 3)) - (iMethod_1026011 ^ 3))) - 0.01d);
            }
            if (a(class_238Var3)) {
                rgb = -16711936;
            }
            WorldRenderUtils.b(class_4587Var, class_238Var4, rgb);
            return;
        }
        float f = ((fMethod_36454 % 360.0f) + 360.0f) % 360.0f;
        if (Math.abs(f - 45.0f) < ((float) 22) || Math.abs(f - 135.0f) < ((float) 22) || Math.abs(f - 225.0f) < ((float) 22) || Math.abs(f - 315.0f) < ((float) 22)) {
            float fAbs = Math.abs(f - 45.0f);
            float fAbs2 = Math.abs(f - 135.0f);
            float fAbs3 = Math.abs(f - 225.0f);
            float fMin = Math.min(Math.min(fAbs, fAbs2), Math.min(fAbs3, Math.abs(f - 315.0f)));
            int i3 = fMin == fAbs ? 45 : fMin == fAbs2 ? 135 : fMin == fAbs3 ? 225 : 315;
            Math.toRadians(i3);
            if (i3 == 45) {
                i = -3;
                i2 = 2;
            } else if (i3 == 135) {
                i = -3;
                i2 = -2;
            } else if (i3 == 225) {
                i = 2;
                i2 = -2;
            } else {
                i = 2;
                i2 = 2;
            }
            class_2338 class_2338VarMethod_100692 = class_2338VarMethod_24515.method_10069(i, -1, i2);
            ArrayList arrayList = new ArrayList();
            int i4 = zBooleanValue ? -3 : -2;
            int i5 = zBooleanValue ? 3 : 2;
            int i6 = zBooleanValue ? 7 : 5;
            if (i3 == 45 || i3 == 225) {
                for (int i7 = i4; i7 <= i5; i7++) {
                    for (int i8 = 0; i8 < i6; i8++) {
                        arrayList.add(class_2338VarMethod_100692.method_10069(i7, i8, i7));
                        arrayList.add(class_2338VarMethod_100692.method_10069((i7 - (-2)) - 1, i8, i7));
                    }
                }
            } else {
                for (int i9 = i4; i9 <= i5; i9++) {
                    for (int i10 = 0; i10 < i6; i10++) {
                        arrayList.add(class_2338VarMethod_100692.method_10069(i9, i10, -i9));
                        int i11 = i9;
                        arrayList.add(class_2338VarMethod_100692.method_10069((i11 ^ 1) + (2 * (i11 & 1)), i10, -i9));
                    }
                }
            }
            if (a(arrayList)) {
                rgb = -16711936;
            }
            WorldRenderUtils.b(class_4587Var, arrayList, rgb);
            return;
        }
        if (f >= 315.0f || f < 45.0f) {
            c = 0;
            class_2338VarMethod_10069 = class_2338VarMethod_24515.method_10069(0, -1, 3);
        } else if (f >= 45.0f && f < 135.0f) {
            c = 'Z';
            class_2338VarMethod_10069 = class_2338VarMethod_24515.method_10069((3 - 1) ^ (-1), -1, 0);
        } else if (f < 135.0f || f >= 225.0f) {
            c = 270;
            class_2338VarMethod_10069 = class_2338VarMethod_24515.method_10069(3, -1, 0);
        } else {
            c = 180;
            class_2338VarMethod_10069 = class_2338VarMethod_24515.method_10069(0, -1, (3 - 1) ^ (-1));
        }
        if (c == 0 || c == 180) {
            if (zBooleanValue) {
                double dMethod_102645 = class_2338VarMethod_10069.method_10264();
                int iMethod_1026012 = class_2338VarMethod_10069.method_10260();
                double d28 = (iMethod_1026012 ^ 1) - (2 * ((iMethod_1026012 ^ (-1)) & 1));
                int iMethod_1026314 = class_2338VarMethod_10069.method_10263();
                double d29 = (2 * (iMethod_1026314 | 4)) - (iMethod_1026314 ^ 4);
                int iMethod_1026412 = class_2338VarMethod_10069.method_10264();
                double d30 = (iMethod_1026412 & (-8)) + (7 & (iMethod_1026412 ^ (-1))) + (2 * (iMethod_1026412 & 7));
                int iMethod_1026013 = class_2338VarMethod_10069.method_10260();
                class_238Var = new class_238((class_2338VarMethod_10069.method_10263() - 4) + 1, dMethod_102645, d28, d29, d30, (iMethod_1026013 & (-2)) + (1 & (iMethod_1026013 ^ (-1))) + (2 * (iMethod_1026013 & 1)));
                int iMethod_1026315 = class_2338VarMethod_10069.method_10263();
                double d31 = ((double) ((iMethod_1026315 & (-4)) - ((iMethod_1026315 ^ (-1)) & 3))) + 0.01d;
                double dMethod_102646 = ((double) class_2338VarMethod_10069.method_10264()) + 0.01d;
                double dMethod_102603 = ((double) (class_2338VarMethod_10069.method_10260() - 1)) + 0.01d;
                int iMethod_1026316 = class_2338VarMethod_10069.method_10263();
                double d32 = ((double) ((iMethod_1026316 ^ 4) + (2 * (iMethod_1026316 & 4)))) - 0.01d;
                int iMethod_1026413 = class_2338VarMethod_10069.method_10264();
                double d33 = ((double) (((iMethod_1026413 & (-8)) + (7 & (iMethod_1026413 ^ (-1)))) + (2 * (iMethod_1026413 & 7)))) - 0.01d;
                int iMethod_1026014 = class_2338VarMethod_10069.method_10260();
                class_238Var2 = new class_238(d31, dMethod_102646, dMethod_102603, d32, d33, ((double) ((2 * (iMethod_1026014 | 1)) - (iMethod_1026014 ^ 1))) - 0.01d);
            } else {
                double dMethod_102634 = class_2338VarMethod_10069.method_10263() - 2;
                double dMethod_102647 = class_2338VarMethod_10069.method_10264();
                int iMethod_1026015 = class_2338VarMethod_10069.method_10260();
                double d34 = (iMethod_1026015 & (-2)) - ((iMethod_1026015 ^ (-1)) & 1);
                int iMethod_1026317 = class_2338VarMethod_10069.method_10263();
                double d35 = (iMethod_1026317 | 3) + (iMethod_1026317 & 3);
                int iMethod_1026414 = class_2338VarMethod_10069.method_10264();
                double d36 = (iMethod_1026414 ^ 5) + (2 * (iMethod_1026414 & 5));
                int iMethod_1026016 = class_2338VarMethod_10069.method_10260();
                class_238Var = new class_238(dMethod_102634, dMethod_102647, d34, d35, d36, (iMethod_1026016 | 1) + (iMethod_1026016 & 1));
                int iMethod_1026318 = class_2338VarMethod_10069.method_10263();
                double d37 = ((double) ((iMethod_1026318 & (-3)) - ((iMethod_1026318 ^ (-1)) & 2))) + 0.01d;
                double dMethod_102648 = ((double) class_2338VarMethod_10069.method_10264()) + 0.01d;
                double dMethod_102604 = ((double) (class_2338VarMethod_10069.method_10260() - 1)) + 0.01d;
                int iMethod_1026319 = class_2338VarMethod_10069.method_10263();
                double d38 = ((double) ((iMethod_1026319 | 3) + (iMethod_1026319 & 3))) - 0.01d;
                int iMethod_1026415 = class_2338VarMethod_10069.method_10264();
                double d39 = ((double) ((iMethod_1026415 | 5) + (iMethod_1026415 & 5))) - 0.01d;
                int iMethod_1026017 = class_2338VarMethod_10069.method_10260();
                class_238Var2 = new class_238(d37, dMethod_102648, dMethod_102604, d38, d39, ((double) ((2 * (iMethod_1026017 | 1)) - (iMethod_1026017 ^ 1))) - 0.01d);
            }
        } else if (zBooleanValue) {
            double dMethod_102635 = class_2338VarMethod_10069.method_10263() - 1;
            double dMethod_102649 = class_2338VarMethod_10069.method_10264();
            int iMethod_1026018 = class_2338VarMethod_10069.method_10260();
            double d40 = (2 * (iMethod_1026018 & (-4))) - (iMethod_1026018 ^ 3);
            int iMethod_1026320 = class_2338VarMethod_10069.method_10263();
            double d41 = (2 * (iMethod_1026320 | 1)) - (iMethod_1026320 ^ 1);
            double dMethod_1026410 = (class_2338VarMethod_10069.method_10264() - (-8)) - 1;
            int iMethod_1026019 = class_2338VarMethod_10069.method_10260();
            class_238Var = new class_238(dMethod_102635, dMethod_102649, d40, d41, dMethod_1026410, (2 * (iMethod_1026019 | 4)) - (iMethod_1026019 ^ 4));
            int iMethod_1026321 = class_2338VarMethod_10069.method_10263();
            double d42 = ((double) ((2 * (iMethod_1026321 & (-2))) - (iMethod_1026321 ^ 1))) + 0.01d;
            double dMethod_1026411 = ((double) class_2338VarMethod_10069.method_10264()) + 0.01d;
            int iMethod_1026020 = class_2338VarMethod_10069.method_10260();
            double d43 = ((double) ((iMethod_1026020 ^ 3) - (2 * ((iMethod_1026020 ^ (-1)) & 3)))) + 0.01d;
            int iMethod_1026322 = class_2338VarMethod_10069.method_10263();
            double d44 = ((double) (((iMethod_1026322 & (-2)) + (1 & (iMethod_1026322 ^ (-1)))) + (2 * (iMethod_1026322 & 1)))) - 0.01d;
            int iMethod_1026416 = class_2338VarMethod_10069.method_10264();
            double d45 = ((double) ((iMethod_1026416 ^ 7) + (2 * (iMethod_1026416 & 7)))) - 0.01d;
            int iMethod_1026021 = class_2338VarMethod_10069.method_10260();
            class_238Var2 = new class_238(d42, dMethod_1026411, d43, d44, d45, ((double) ((2 * (iMethod_1026021 | 4)) - (iMethod_1026021 ^ 4))) - 0.01d);
        } else {
            int iMethod_1026323 = class_2338VarMethod_10069.method_10263();
            double d46 = (2 * (iMethod_1026323 & (-2))) - (iMethod_1026323 ^ 1);
            double dMethod_1026412 = class_2338VarMethod_10069.method_10264();
            int iMethod_1026022 = class_2338VarMethod_10069.method_10260();
            double d47 = (2 * (iMethod_1026022 & (-3))) - (iMethod_1026022 ^ 2);
            double dMethod_102636 = (class_2338VarMethod_10069.method_10263() - (-2)) - 1;
            int iMethod_1026417 = class_2338VarMethod_10069.method_10264();
            double d48 = (iMethod_1026417 & (-6)) + (5 & (iMethod_1026417 ^ (-1))) + (2 * (iMethod_1026417 & 5));
            int iMethod_1026023 = class_2338VarMethod_10069.method_10260();
            class_238Var = new class_238(d46, dMethod_1026412, d47, dMethod_102636, d48, (2 * (iMethod_1026023 | 3)) - (iMethod_1026023 ^ 3));
            double dMethod_1026413 = ((double) class_2338VarMethod_10069.method_10264()) + 0.01d;
            int iMethod_1026024 = class_2338VarMethod_10069.method_10260();
            double d49 = ((double) ((iMethod_1026024 & (-3)) - ((iMethod_1026024 ^ (-1)) & 2))) + 0.01d;
            int iMethod_1026324 = class_2338VarMethod_10069.method_10263();
            double d50 = ((double) (((iMethod_1026324 & (-2)) + (1 & (iMethod_1026324 ^ (-1)))) + (2 * (iMethod_1026324 & 1)))) - 0.01d;
            int iMethod_1026418 = class_2338VarMethod_10069.method_10264();
            double d51 = ((double) (((iMethod_1026418 & (-6)) + (5 & (iMethod_1026418 ^ (-1)))) + (2 * (iMethod_1026418 & 5)))) - 0.01d;
            int iMethod_1026025 = class_2338VarMethod_10069.method_10260();
            class_238Var2 = new class_238(((double) ((class_2338VarMethod_10069.method_10263() - 2) + 1)) + 0.01d, dMethod_1026413, d49, d50, d51, ((double) ((2 * (iMethod_1026025 | 3)) - (iMethod_1026025 ^ 3))) - 0.01d);
        }
        if (a(class_238Var)) {
            rgb = -16711936;
        }
        WorldRenderUtils.b(class_4587Var, class_238Var2, rgb);
    }

    private void b(class_4587 class_4587Var, float f) {
        class_243 class_243VarC = c(f);
        WorldRenderUtils.a(class_4587Var, class_243VarC, 10.0f, 64, a(class_243VarC, 10.0d) ? -16711936 : -1, 0.1f);
    }

    private void c(class_4587 class_4587Var, float f) {
        class_243 class_243VarC = c(f);
        WorldRenderUtils.a(class_4587Var, class_243VarC, 10.0f, 64, a(class_243VarC, 10.0d) ? -16711936 : -1, 0.1f);
    }

    private class_243 c(float f) {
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
                if (!EntityUtils.a((class_1309) class_1657Var2) && !FriendLookup.a(class_1657Var2.method_5477().getString())) {
                    return Bool.from(1);
                }
            }
        }
        return Bool.from(0);
    }

    private boolean a(class_243 class_243Var, double d) {
        double d2 = d * d;
        Iterator<class_1297> it = EntityFinder.a(class_1297Var -> {
            return Bool.from((!(class_1297Var instanceof class_1657) || class_1297Var.method_5707(class_243Var) > d2) ? 0 : 1);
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
            if (class_1657Var != c.field_1724 && !FriendLookup.a(class_1657Var.method_5477().getString())) {
                class_2338 class_2338VarMethod_24515 = class_1657Var.method_24515();
                Iterator<class_2338> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (class_2338VarMethod_24515.equals(it2.next())) {
                        return Bool.from(1);
                    }
                }
            }
        }
        return Bool.from(0);
    }

    private Color p() {
        ClientColor clientColor;
        return (!this.n.k().booleanValue() || (clientColor = ModuleRegistry.CLIENT_COLOR) == null) ? this.o.k() : clientColor.n();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
