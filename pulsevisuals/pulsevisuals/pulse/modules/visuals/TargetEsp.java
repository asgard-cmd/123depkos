package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ModeSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;
import ru.pulse.Pulse;

@ModuleInfo(a = "Target ESP", b = "Отображает ESP вокруг цели", c = ModuleCategory.VISUALS)
public class TargetEsp extends ClientModule {
    public static int a;
    public static boolean b;
    private final ModeSetting e = new ModeSetting(c("뻁괦뻗괫뻝", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=\ua7f0꒼ꁢꤐ絷蹆⑩譸㑃sꟴ꒲ꁴꤑ絓蹹⑊謚㑸vꟳ꒹ꁴ", 843233427, -1631820186, 84511868, 1813345), new String[]{"Призраки", "Круг", "Квадратик", "Орбита"}, "Орбита");
    private final SettingGroup f = new SettingGroup("Призраки").a(() -> {
        return Boolean.valueOf(this.e.b("Призраки"));
    });
    private final SliderSetting g = new SliderSetting("Скорость анимации", 1.5f, 0.5f, 5.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.e.b("Призраки"));
    });
    private final SliderSetting h = new SliderSetting("Размер частиц", 0.25f, 0.05f, 0.5f, 0.01f).a(() -> {
        return Boolean.valueOf(this.e.b("Призраки"));
    });
    private final SliderSetting i = new SliderSetting("Количество призраков", 4.0f, 2.0f, 6.0f, 1.0f).a(() -> {
        return Boolean.valueOf(this.e.b("Призраки"));
    });
    private final SettingGroup j = new SettingGroup("Круг").a(() -> {
        return Boolean.valueOf(this.e.b("Круг"));
    });
    private final SliderSetting k = new SliderSetting("Скорость анимации", 1.5f, 0.5f, 5.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.e.b("Круг"));
    });
    private final SettingGroup l = new SettingGroup("Квадратик").a(() -> {
        return Boolean.valueOf(this.e.b("Квадратик"));
    });
    private final SliderSetting m = new SliderSetting("Скорость анимации", 2.5f, 0.5f, 5.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.e.b("Квадратик"));
    });
    private final SliderSetting n = new SliderSetting("Размер квадратика", 1.4f, 0.5f, 2.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.e.b("Квадратик"));
    });
    private final SettingGroup o = new SettingGroup("Орбита").a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final ModeSetting p = new ModeSetting("Форма", new String[]{"Стрелки", "Ромбы", "Кубы"}, "Стрелки").a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting q = new SliderSetting("Скорость анимации", 1.5f, 0.5f, 5.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting r = new SliderSetting("Фигур по кругу", 3.0f, 2.0f, 8.0f, 1.0f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting s = new SliderSetting("Слоёв по высоте", 3.0f, 2.0f, 5.0f, 1.0f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting t = new SliderSetting("Отступ между слоями", 1.0f, 0.3f, 2.0f, 0.05f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting u = new SliderSetting("Дистанция", 0.9f, 0.5f, 2.0f, 0.05f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting v = new SliderSetting("Размер фигур", 0.2f, 0.08f, 0.4f, 0.01f).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final BooleanSetting w = new BooleanSetting("Вращение", true).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final BooleanSetting x = new BooleanSetting("Шейдер", true).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final ModeSetting y = new ModeSetting("Тип шейдера", new String[]{"Небула", "Звёзды", "Паутина", "Плазма"}, "Небула").a(() -> {
        return (this.e.b("Орбита") && this.x.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting z = new BooleanSetting("Свечение", true).a(() -> {
        return Boolean.valueOf(this.e.b("Орбита"));
    });
    private final SliderSetting A = new SliderSetting("Размер свечения", 0.85f, 0.1f, 1.0f, 0.05f).a(() -> {
        return Boolean.valueOf(Bool.from((this.e.b("Орбита") && this.z.a()) ? 1 : 0));
    });
    private final SliderSetting B = new SliderSetting("Прозрачность свечения", 0.25f, 0.1f, 1.0f, 0.05f).a(() -> {
        return Boolean.valueOf(Bool.from((this.e.b("Орбита") && this.z.a()) ? 1 : 0));
    });
    private final SettingGroup C = new SettingGroup("Цвет");
    private final BooleanSetting D = new BooleanSetting("Цвет клиента", true);
    private final ColorSetting E = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from(this.D.a() ? 0 : 1));
    });
    private final SettingGroup F = new SettingGroup("При ударе");
    private final BooleanSetting G = new BooleanSetting("Включить", Bool.from(-1673835725));
    private final BooleanSetting H = new BooleanSetting("Изменять цвет", true).a(() -> {
        return Boolean.valueOf(this.G.a());
    });
    private final ColorSetting I = new ColorSetting("Цвет урона", new Color(255, 50, 50)).a(() -> {
        return Boolean.valueOf(Bool.from((this.G.a() && this.H.a()) ? 1 : 0));
    });
    private final BooleanSetting J = new BooleanSetting("Ускорять анимацию", true).a(() -> {
        return Boolean.valueOf(this.G.a());
    });
    private final SliderSetting K = new SliderSetting("Множитель ускорения", 3.0f, 1.2f, 5.0f, 0.1f).a(() -> {
        return Boolean.valueOf(Bool.from((this.G.a() && this.J.a()) ? 1 : 0));
    });
    private final SliderSetting L = new SliderSetting("Длительность эффекта", 0.8f, 0.3f, 2.0f, 0.1f).a(() -> {
        return Boolean.valueOf(Bool.from((this.G.a() && this.J.a()) ? 1 : 0));
    });
    private final Map<class_1309, AnimationState> M = new HashMap();
    private final class_2960 N = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/target.png");
    private final BooleanSetting targetPlayers = new BooleanSetting("Players", true);
    private final BooleanSetting targetMobs = new BooleanSetting("Mobs", true);
    private final Map<class_1309, Integer> O = new HashMap();
    private final Map<class_1309, Long> P = new HashMap();
    private final Map<class_1309, Double> Q = new HashMap();
    private final Map<class_1309, Double> R = new HashMap();
    private long S = System.currentTimeMillis();

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        this.S = System.currentTimeMillis();
        float fMin = Math.min((r0 - this.S) / 1000.0f, 0.1f);
        class_1309 class_1309VarP = p();
        if (class_1309VarP != null && a(class_1309VarP)) {
            this.M.computeIfAbsent(class_1309VarP, class_1309Var -> {
                return new AnimationState();
            }).a(1.0d, 0.5d, Easing.f, Bool.from(1));
        }
        HashSet<class_1309> hashSet = new HashSet();
        for (Map.Entry<class_1309, AnimationState> entry : this.M.entrySet()) {
            class_1309 key = entry.getKey();
            if (a(key)) {
                AnimationState value = entry.getValue();
                if (key != class_1309VarP) {
                    value.a(0.0d, 0.5d, Easing.f, Bool.from(1));
                }
                value.a();
                if (!value.d() || value.i() != 0.0d) {
                    a(key, fMin);
                    switch (this.e.d()) {
                        case "Призраки":
                            b(worldRenderEvent, key, (float) value.j());
                            break;
                        case "Круг":
                            c(worldRenderEvent, key, (float) value.j());
                            break;
                        case "Квадратик":
                            a(worldRenderEvent, key, (float) value.j());
                            break;
                        case "Орбита":
                            d(worldRenderEvent, key, (float) value.j());
                            break;
                    }
                } else {
                    hashSet.add(key);
                }
            } else {
                hashSet.add(key);
            }
        }
        for (class_1309 class_1309Var2 : hashSet) {
            this.M.remove(class_1309Var2);
            this.Q.remove(class_1309Var2);
            this.R.remove(class_1309Var2);
        }
    }

    private void a(class_1309 class_1309Var, float f) {
        float fC = c(class_1309Var);
        this.Q.put(class_1309Var, Double.valueOf((this.Q.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue() + (((double) (f * fC)) * 50.0d)) % 360.0d));
        this.R.put(class_1309Var, Double.valueOf(this.R.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue() + (((double) (f * fC)) * 2.5d)));
    }

    private boolean a(class_1309 class_1309Var) {
        if (class_1309Var == null) {
            return Bool.from(0);
        }
        if (!matchesTargetType(class_1309Var)) {
            return false;
        }
        if (class_1309Var.method_5805() && class_1309Var.method_37908() == c.field_1687) {
            return (class_1309Var.method_17681() <= 0.0f || class_1309Var.method_17682() <= 0.0f) ? Bool.from(0) : class_1309Var.method_5858(c.field_1724) <= 10000.0d ? Bool.from(1) : Bool.from(0);
        }
        return Bool.from(0);
    }

    private class_1309 p() {
        if (c.field_1724 == null || c.field_1687 == null) {
            return null;
        }
        class_1309 class_1309VarH = HudServiceRegistry.TARGETS.h();
        if (a(class_1309VarH)) {
            return class_1309VarH;
        }
        class_1297 class_1297Var = c.field_1692;
        if (class_1297Var instanceof class_1309) {
            class_1309 class_1309Var = (class_1309) class_1297Var;
            if (a(class_1309Var)) {
                return class_1309Var;
            }
        }
        class_1309 class_1309Var2 = null;
        double d = 4096.0d;
        for (class_1309 class_1309Var3 : c.field_1687.method_8390(class_1309.class, c.field_1724.method_5829().method_1014(64.0d), class_1309Var4 -> {
            return a(class_1309Var4);
        })) {
            double dMethod_5858 = class_1309Var3.method_5858(c.field_1724);
            if (dMethod_5858 < d) {
                d = dMethod_5858;
                class_1309Var2 = class_1309Var3;
            }
        }
        return class_1309Var2;
    }

    private boolean matchesTargetType(class_1309 class_1309Var) {
        if (class_1309Var == null || class_1309Var == c.field_1724) {
            return false;
        }
        return class_1309Var instanceof class_1657 ? this.targetPlayers.a() : this.targetMobs.a();
    }

    private void a(WorldRenderEvent worldRenderEvent, class_1309 class_1309Var, float f) {
        if (f <= 0.0f || class_1309Var == null || !a(class_1309Var)) {
            return;
        }
        class_243 class_243VarB = EntityUtils.b(class_1309Var, worldRenderEvent.b());
        if (class_243VarB == null) {
            class_243VarB = class_1309Var.method_19538();
        }
        if (class_243VarB != null) {
            double dDoubleValue = this.Q.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue();
            double dDoubleValue2 = this.R.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue();
            float fA = ((float) (((double) this.n.a()) * (1.0d + (0.05d * Math.sin(dDoubleValue2))))) * f;
            WorldRenderUtils.a(worldRenderEvent.a(), new class_243(class_243VarB.field_1352, class_243VarB.field_1351 + ((double) (class_1309Var.method_17682() / 2.0f)), class_243VarB.field_1350), fA, ColorUtils.a(ColorUtils.a(b(class_1309Var).getRGB()), Math.max(1, (int) (f * 255.0f))), this.N, (float) dDoubleValue, Bool.from(1));
        }
    }

    private void b(WorldRenderEvent worldRenderEvent, class_1309 class_1309Var, float f) {
        if (!a(class_1309Var) || f <= 0.0f) {
            return;
        }
        class_243 class_243VarB = EntityUtils.b(class_1309Var, worldRenderEvent.b());
        if (class_243VarB == null) {
            class_243VarB = class_1309Var.method_19538();
        }
        if (class_243VarB != null) {
            double radians = Math.toRadians(50.0d) / 15.0d;
            int iB = this.i.b();
            double dDoubleValue = this.R.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue();
            double dMax = ((double) Math.max(class_1309Var.method_17681(), 0.5f)) + 0.3d;
            double dMax2 = class_243VarB.field_1351 + ((double) (Math.max(class_1309Var.method_17682(), 0.5f) / 2.0f));
            double d = f;
            class_243[] class_243VarArr = new class_243[6];
            class_243VarArr[0 | 0] = new class_243(1.0d, 1.0d, 1.0d);
            class_243VarArr[1] = new class_243(-1.0d, 1.0d, -1.0d);
            class_243VarArr[2] = new class_243(1.0d, -1.0d, 1.0d);
            class_243VarArr[3] = new class_243(-1.0d, -1.0d, 1.0d);
            class_243VarArr[4] = new class_243(1.0d, 1.0d, -1.0d);
            class_243VarArr[5] = new class_243(-1.0d, -1.0d, -1.0d);
            for (int i = 0; i < iB; i++) {
                double d2 = dDoubleValue + ((((double) i) * 3.141592653589793d) / 2.0d);
                class_243 class_243Var = class_243VarArr[i];
                double dSqrt = Math.sqrt((class_243Var.field_1352 * class_243Var.field_1352) + (class_243Var.field_1351 * class_243Var.field_1351) + (class_243Var.field_1350 * class_243Var.field_1350));
                class_243 class_243Var2 = new class_243(class_243Var.field_1352 / dSqrt, class_243Var.field_1351 / dSqrt, class_243Var.field_1350 / dSqrt);
                class_243 class_243Var3 = new class_243(0.0d, 1.0d, 0.0d);
                if (Math.abs((class_243Var2.field_1352 * class_243Var3.field_1352) + (class_243Var2.field_1351 * class_243Var3.field_1351) + (class_243Var2.field_1350 * class_243Var3.field_1350)) > 0.99d) {
                    class_243Var3 = new class_243(1.0d, 0.0d, 0.0d);
                }
                class_243 class_243Var4 = new class_243((class_243Var2.field_1351 * class_243Var3.field_1350) - (class_243Var2.field_1350 * class_243Var3.field_1351), (class_243Var2.field_1350 * class_243Var3.field_1352) - (class_243Var2.field_1352 * class_243Var3.field_1350), (class_243Var2.field_1352 * class_243Var3.field_1351) - (class_243Var2.field_1351 * class_243Var3.field_1352));
                double dSqrt2 = Math.sqrt((class_243Var4.field_1352 * class_243Var4.field_1352) + (class_243Var4.field_1351 * class_243Var4.field_1351) + (class_243Var4.field_1350 * class_243Var4.field_1350));
                class_243 class_243Var5 = new class_243(class_243Var4.field_1352 / dSqrt2, class_243Var4.field_1351 / dSqrt2, class_243Var4.field_1350 / dSqrt2);
                class_243 class_243Var6 = new class_243((class_243Var2.field_1351 * class_243Var5.field_1350) - (class_243Var2.field_1350 * class_243Var5.field_1351), (class_243Var2.field_1350 * class_243Var5.field_1352) - (class_243Var2.field_1352 * class_243Var5.field_1350), (class_243Var2.field_1352 * class_243Var5.field_1351) - (class_243Var2.field_1351 * class_243Var5.field_1352));
                double dSqrt3 = Math.sqrt((class_243Var6.field_1352 * class_243Var6.field_1352) + (class_243Var6.field_1351 * class_243Var6.field_1351) + (class_243Var6.field_1350 * class_243Var6.field_1350));
                class_243 class_243Var7 = new class_243(class_243Var6.field_1352 / dSqrt3, class_243Var6.field_1351 / dSqrt3, class_243Var6.field_1350 / dSqrt3);
                for (int i2 = 0; i2 < 15; i2++) {
                    double d3 = (((double) i2) * radians) + d2;
                    double dCos = Math.cos(d3);
                    double dSin = Math.sin(d3);
                    class_243 class_243Var8 = new class_243(((class_243Var5.field_1352 * dCos) + (class_243Var7.field_1352 * dSin)) * dMax, ((class_243Var5.field_1351 * dCos) + (class_243Var7.field_1351 * dSin)) * dMax, ((class_243Var5.field_1350 * dCos) + (class_243Var7.field_1350 * dSin)) * dMax);
                    double d4 = class_243VarB.field_1352 + class_243Var8.field_1352;
                    double d5 = dMax2 + class_243Var8.field_1351;
                    double d6 = class_243VarB.field_1350 + class_243Var8.field_1350;
                    try {
                        WorldRenderUtils.a(worldRenderEvent.a(), new class_243(d4, d5, d6), this.h.a() * (1.0f + (i2 / 15.0f)), ColorUtils.a(ColorUtils.a(b(class_1309Var).getRGB()), Math.max(1, (int) (d * 150.0d))));
                    } catch (Exception e) {
                    }
                }
            }
        }
    }

    private void c(WorldRenderEvent worldRenderEvent, class_1309 class_1309Var, float f) {
        if (f <= 0.0f || class_1309Var == null || !a(class_1309Var)) {
            return;
        }
        float fMethod_17681 = class_1309Var.method_17681() * 0.7f;
        class_243 class_243VarB = EntityUtils.b(class_1309Var, worldRenderEvent.b());
        if (class_243VarB == null) {
            class_243VarB = class_1309Var.method_19538();
        }
        double dDoubleValue = this.R.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue() % 6.283185307179586d;
        double d = 6.283185307179586d / 2.0d;
        boolean z = dDoubleValue > d;
        double d2 = dDoubleValue / d;
        double d3 = !z ? 1.0d - d2 : d2 - 1.0d;
        double dPow = d3 >= 0.5d ? 1.0d - (Math.pow(((-2.0d) * d3) + 2.0d, 2.0d) / 2.0d) : 2.0d * d3 * d3;
        double dMethod_17682 = ((double) (class_1309Var.method_17682() / 2.0f)) * (dPow <= 0.5d ? dPow : 1.0d - dPow) * ((double) (!z ? 1 : -1));
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        class_4587 class_4587VarA = worldRenderEvent.a();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        Color colorB = b(class_1309Var);
        Matrix4f matrix4fMethod_23761 = class_4587VarA.method_23760().method_23761();
        class_4587VarA.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.setShader(class_10142.field_53876);
        GL11.glEnable(2848);
        GL11.glHint(3154, 4354);
        RenderSystem.lineWidth(3.0f);
        class_287 class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        for (int i = 0; i <= 360; i++) {
            double dCos = Math.cos(Math.toRadians(i));
            double dSin = Math.sin(Math.toRadians(i));
            int red = colorB.getRed();
            int green = colorB.getGreen();
            int blue = colorB.getBlue();
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) ((class_243VarB.field_1352 + (dCos * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1352), (float) ((class_243VarB.field_1351 + (((double) class_1309Var.method_17682()) * dPow)) - class_243VarMethod_19326.field_1351), (float) ((class_243VarB.field_1350 + (dSin * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1350)).method_1336(red, green, blue, (int) (100.0f * f));
            class_287VarMethod_60827.method_22918(matrix4fMethod_23761, (float) ((class_243VarB.field_1352 + (dCos * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1352), (float) (((class_243VarB.field_1351 + (((double) class_1309Var.method_17682()) * dPow)) + dMethod_17682) - class_243VarMethod_19326.field_1351), (float) ((class_243VarB.field_1350 + (dSin * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1350)).method_1336(red, green, blue, 0);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        class_287 class_287VarMethod_608272 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        for (int i2 = 0; i2 <= 360; i2++) {
            class_287VarMethod_608272.method_22918(matrix4fMethod_23761, (float) ((class_243VarB.field_1352 + (Math.cos(Math.toRadians(i2)) * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1352), (float) ((class_243VarB.field_1351 + (((double) class_1309Var.method_17682()) * dPow)) - class_243VarMethod_19326.field_1351), (float) ((class_243VarB.field_1350 + (Math.sin(Math.toRadians(i2)) * ((double) fMethod_17681))) - class_243VarMethod_19326.field_1350)).method_1336(colorB.getRed(), colorB.getGreen(), colorB.getBlue(), (int) (255.0f * f));
        }
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.depthMask(Bool.from(1));
        GL11.glDisable(2848);
        class_4587VarA.method_22909();
    }

    private String a(ModeSetting modeSetting) {
        switch (modeSetting.d()) {
            case "Звёзды":
                return "block_starfield";
            case "Паутина":
                return "block_cobweb";
            case "Плазма":
                return "block_plasma";
            default:
                return "block_nebula";
        }
    }

    private void d(WorldRenderEvent worldRenderEvent, class_1309 class_1309Var, float f) {
        if (f > 0.0f && a(class_1309Var)) {
            class_243 class_243VarB = EntityUtils.b(class_1309Var, worldRenderEvent.b());
            if (class_243VarB == null) {
                class_243VarB = class_1309Var.method_19538();
            }
            if (class_243VarB == null) {
                return;
            }
            class_4587 class_4587VarA = worldRenderEvent.a();
            class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
            Color colorB = b(class_1309Var);
            int iB = this.r.b();
            int iB2 = this.s.b();
            float fA = this.u.a() + (class_1309Var.method_17681() / 2.0f);
            float fA2 = this.v.a() * f;
            float fMethod_17682 = class_1309Var.method_17682();
            class_243 class_243Var = new class_243(class_243VarB.field_1352, class_243VarB.field_1351 + ((double) (fMethod_17682 / 2.0f)), class_243VarB.field_1350);
            double dDoubleValue = this.w.a() ? this.Q.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue() : 0.0d;
            double dDoubleValue2 = this.R.getOrDefault(class_1309Var, Double.valueOf(0.0d)).doubleValue();
            float fSin = (float) (((double) fA) + (Math.sin(dDoubleValue2) * 0.08d));
            Optional<PulseShaderProgram> optionalEmpty = Optional.empty();
            if (this.x.a()) {
                optionalEmpty = ShaderLibrary.getRegistry().find(a(this.y));
            }
            String strD = this.p.d();
            float f2 = ((iB2 - 2) + 1) / 2.0f;
            float fA3 = fMethod_17682 * this.t.a();
            float f3 = (fMethod_17682 - fA3) / 2.0f;
            if (this.z.a()) {
                float fA4 = this.A.a();
                int iA = ColorUtils.a(ColorUtils.a(colorB.getRGB()), (int) (f * 255.0f * this.B.a()));
                for (int i = 0; i < iB2; i++) {
                    float f4 = (float) (class_243VarB.field_1351 + ((double) (f3 + ((fA3 * i) / ((iB2 & (-2)) - ((iB2 ^ (-1)) & 1))))));
                    float fAbs = fSin * (1.0f - ((Math.abs(i - f2) / Math.max(f2, 0.001f)) * 0.3f));
                    double d = ((360.0d / ((double) iB)) / 2.0d) * ((double) (i % 2));
                    for (int i2 = 0; i2 < iB; i2++) {
                        double radians = Math.toRadians(dDoubleValue + d + ((360.0d * ((double) i2)) / ((double) iB)));
                        float fCos = (float) (class_243Var.field_1352 + (((double) fAbs) * Math.cos(radians)));
                        float fSin2 = (float) (class_243Var.field_1350 + (((double) fAbs) * Math.sin(radians)));
                        float f5 = fCos;
                        float f6 = f4;
                        float f7 = fSin2;
                        if (strD.equals("Стрелки")) {
                            double d2 = class_243Var.field_1352 - ((double) fCos);
                            double d3 = class_243Var.field_1351 - ((double) f4);
                            double d4 = class_243Var.field_1350 - ((double) fSin2);
                            double dSqrt = Math.sqrt((d2 * d2) + (d3 * d3) + (d4 * d4));
                            if (dSqrt > 0.001d) {
                                d2 /= dSqrt;
                                d3 /= dSqrt;
                                d4 /= dSqrt;
                            }
                            float f8 = fA2 * 0.75f;
                            f5 = (float) (((double) f5) + (d2 * ((double) f8)));
                            f6 = (float) (((double) f6) + (d3 * ((double) f8)));
                            f7 = (float) (((double) f7) + (d4 * ((double) f8)));
                        }
                        WorldRenderUtils.a(class_4587VarA, new class_243(f5, f6, f7), fA4, iA);
                    }
                }
            }
            class_4587VarA.method_22903();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.depthMask(Bool.from(0));
            if (optionalEmpty.isPresent()) {
                PulseShaderProgram pulseShaderProgram = optionalEmpty.get();
                pulseShaderProgram.d();
                pulseShaderProgram.a("time", (float) (dDoubleValue2 * 0.4d));
                pulseShaderProgram.a("screenSize", c.method_22683().method_4489(), c.method_22683().method_4506());
                pulseShaderProgram.a("baseColor", colorB.getRed() / 255.0f, colorB.getGreen() / 255.0f, colorB.getBlue() / 255.0f, 1.0f);
                pulseShaderProgram.a("alpha", f * 0.85f);
            } else {
                RenderSystem.setShader(class_10142.field_53876);
            }
            Matrix4f matrix4fMethod_23761 = class_4587VarA.method_23760().method_23761();
            for (int i3 = 0; i3 < iB2; i3++) {
                float f9 = (float) (class_243VarB.field_1351 + ((double) (f3 + ((fA3 * i3) / ((2 * (iB2 & (-2))) - (iB2 ^ 1))))));
                float fAbs2 = fSin * (1.0f - ((Math.abs(i3 - f2) / Math.max(f2, 0.001f)) * 0.3f));
                double d5 = ((360.0d / ((double) iB)) / 2.0d) * ((double) (i3 % 2));
                for (int i4 = 0; i4 < iB; i4++) {
                    double radians2 = Math.toRadians(dDoubleValue + d5 + ((360.0d * ((double) i4)) / ((double) iB)));
                    float fCos2 = (float) (class_243Var.field_1352 + (((double) fAbs2) * Math.cos(radians2)));
                    float fSin3 = (float) (class_243Var.field_1350 + (((double) fAbs2) * Math.sin(radians2)));
                    double d6 = class_243Var.field_1352 - ((double) fCos2);
                    double d7 = class_243Var.field_1351 - ((double) f9);
                    double d8 = class_243Var.field_1350 - ((double) fSin3);
                    double dSqrt2 = Math.sqrt((d6 * d6) + (d7 * d7) + (d8 * d8));
                    double d9 = d6 / dSqrt2;
                    double d10 = d7 / dSqrt2;
                    double d11 = d8 / dSqrt2;
                    double d12 = (d10 * 0.0d) - (d11 * 1.0d);
                    double d13 = (d11 * 0.0d) - (d9 * 0.0d);
                    double d14 = (d9 * 1.0d) - (d10 * 0.0d);
                    double dSqrt3 = Math.sqrt((d12 * d12) + (d13 * d13) + (d14 * d14));
                    if (dSqrt3 > 0.001d) {
                        d12 /= dSqrt3;
                        d13 /= dSqrt3;
                        d14 /= dSqrt3;
                    }
                    double d15 = (d13 * d11) - (d14 * d10);
                    double d16 = (d14 * d9) - (d12 * d11);
                    double d17 = (d12 * d10) - (d13 * d9);
                    int i5 = (int) (f * 220.0f);
                    byte b2 = -1;
                    switch (strD.hashCode()) {
                        case -327492349:
                            if (strD.equals("Стрелки")) {
                                b2 = 0;
                            }
                            break;
                        case 32363363:
                            if (strD.equals("Кубы")) {
                                b2 = 2;
                            }
                            break;
                        case 1008667288:
                            if (strD.equals("Ромбы")) {
                                b2 = 1;
                            }
                            break;
                    }
                    switch (b2) {
                        case EventPriority.MEDIUM /* 0 */:
                            a(matrix4fMethod_23761, class_243VarMethod_19326, colorB, optionalEmpty.isPresent(), fCos2, f9, fSin3, d9, d10, d11, d15, d16, d17, d12, d13, d14, fA2, i5);
                            break;
                        case ConfigState.a /* 1 */:
                            b(matrix4fMethod_23761, class_243VarMethod_19326, colorB, optionalEmpty.isPresent(), fCos2, f9, fSin3, d9, d10, d11, d15, d16, d17, d12, d13, d14, fA2, i5);
                            break;
                        case 2:
                            a(matrix4fMethod_23761, class_243VarMethod_19326, colorB, optionalEmpty.isPresent(), fCos2, f9, fSin3, d15, d16, d17, d12, d13, d14, fA2, i5);
                            break;
                    }
                }
            }
            if (optionalEmpty.isPresent()) {
                optionalEmpty.get().e();
            }
            RenderSystem.depthMask(Bool.from(1));
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            class_4587VarA.method_22909();
        }
    }

    private void a(Matrix4f matrix4f, class_243 class_243Var, Color color, boolean z, float f, float f2, float f3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, float f4, int i) {
        float f5 = f4 * 0.5f;
        a(matrix4f, color, z, (float) ((((double) f) + ((d * ((double) f4)) * 1.5d)) - class_243Var.field_1352), (float) ((((double) f2) + ((d2 * ((double) f4)) * 1.5d)) - class_243Var.field_1351), (float) ((((double) f3) + ((d3 * ((double) f4)) * 1.5d)) - class_243Var.field_1350), (float) ((((double) f) + (d4 * ((double) f5))) - class_243Var.field_1352), (float) ((((double) f2) + (d5 * ((double) f5))) - class_243Var.field_1351), (float) ((((double) f3) + (d6 * ((double) f5))) - class_243Var.field_1350), (float) ((((double) f) - (d4 * ((double) f5))) - class_243Var.field_1352), (float) ((((double) f2) - (d5 * ((double) f5))) - class_243Var.field_1351), (float) ((((double) f3) - (d6 * ((double) f5))) - class_243Var.field_1350), (float) ((((double) f) + (d7 * ((double) f5))) - class_243Var.field_1352), (float) ((((double) f2) + (d8 * ((double) f5))) - class_243Var.field_1351), (float) ((((double) f3) + (d9 * ((double) f5))) - class_243Var.field_1350), (float) ((((double) f) - (d7 * ((double) f5))) - class_243Var.field_1352), (float) ((((double) f2) - (d8 * ((double) f5))) - class_243Var.field_1351), (float) ((((double) f3) - (d9 * ((double) f5))) - class_243Var.field_1350), i);
    }

    private void b(Matrix4f matrix4f, class_243 class_243Var, Color color, boolean z, float f, float f2, float f3, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, float f4, int i) {
        double d10 = (d5 * d9) - (d6 * d8);
        double d11 = (d6 * d7) - (d4 * d9);
        double d12 = (d4 * d8) - (d5 * d7);
        float f5 = (float) ((((double) f) + ((d4 * ((double) f4)) * 1.2d)) - class_243Var.field_1352);
        float f6 = (float) ((((double) f2) + ((d5 * ((double) f4)) * 1.2d)) - class_243Var.field_1351);
        float f7 = (float) ((((double) f3) + ((d6 * ((double) f4)) * 1.2d)) - class_243Var.field_1350);
        float f8 = (float) ((((double) f) - ((d4 * ((double) f4)) * 1.2d)) - class_243Var.field_1352);
        float f9 = (float) ((((double) f2) - ((d5 * ((double) f4)) * 1.2d)) - class_243Var.field_1351);
        float f10 = (float) ((((double) f3) - ((d6 * ((double) f4)) * 1.2d)) - class_243Var.field_1350);
        float f11 = f4 * 0.6f;
        float f12 = (float) (((((double) f) + (d7 * ((double) f11))) + (d10 * ((double) f11))) - class_243Var.field_1352);
        float f13 = (float) (((((double) f2) + (d8 * ((double) f11))) + (d11 * ((double) f11))) - class_243Var.field_1351);
        float f14 = (float) (((((double) f3) + (d9 * ((double) f11))) + (d12 * ((double) f11))) - class_243Var.field_1350);
        float f15 = (float) (((((double) f) + (d7 * ((double) f11))) - (d10 * ((double) f11))) - class_243Var.field_1352);
        float f16 = (float) (((((double) f2) + (d8 * ((double) f11))) - (d11 * ((double) f11))) - class_243Var.field_1351);
        float f17 = (float) (((((double) f3) + (d9 * ((double) f11))) - (d12 * ((double) f11))) - class_243Var.field_1350);
        float f18 = (float) (((((double) f) - (d7 * ((double) f11))) - (d10 * ((double) f11))) - class_243Var.field_1352);
        float f19 = (float) (((((double) f2) - (d8 * ((double) f11))) - (d11 * ((double) f11))) - class_243Var.field_1351);
        float f20 = (float) (((((double) f3) - (d9 * ((double) f11))) - (d12 * ((double) f11))) - class_243Var.field_1350);
        float f21 = (float) (((((double) f) - (d7 * ((double) f11))) + (d10 * ((double) f11))) - class_243Var.field_1352);
        float f22 = (float) (((((double) f2) - (d8 * ((double) f11))) + (d11 * ((double) f11))) - class_243Var.field_1351);
        float f23 = (float) (((((double) f3) - (d9 * ((double) f11))) + (d12 * ((double) f11))) - class_243Var.field_1350);
        a(matrix4f, color, z, f5, f6, f7, f12, f13, f14, f15, f16, f17, i);
        a(matrix4f, color, z, f5, f6, f7, f15, f16, f17, f18, f19, f20, i);
        a(matrix4f, color, z, f5, f6, f7, f18, f19, f20, f21, f22, f23, i);
        a(matrix4f, color, z, f5, f6, f7, f21, f22, f23, f12, f13, f14, i);
        a(matrix4f, color, z, f8, f9, f10, f15, f16, f17, f12, f13, f14, i);
        a(matrix4f, color, z, f8, f9, f10, f18, f19, f20, f15, f16, f17, i);
        a(matrix4f, color, z, f8, f9, f10, f21, f22, f23, f18, f19, f20, i);
        a(matrix4f, color, z, f8, f9, f10, f12, f13, f14, f21, f22, f23, i);
    }

    private void a(Matrix4f matrix4f, class_243 class_243Var, Color color, boolean z, float f, float f2, float f3, double d, double d2, double d3, double d4, double d5, double d6, float f4, int i) {
        float f5 = f4 * 0.5f;
        double d7 = (d2 * d6) - (d3 * d5);
        double d8 = (d3 * d4) - (d * d6);
        double d9 = (d * d5) - (d2 * d4);
        float[][] fArr = new float[8][3];
        int i2 = 0;
        for (int i3 = -1; i3 <= 1; i3 += 2) {
            for (int i4 = -1; i4 <= 1; i4 += 2) {
                for (int i5 = -1; i5 <= 1; i5 += 2) {
                    fArr[i2][0] = (float) ((((((double) f) + ((d * ((double) f5)) * ((double) i3))) + ((d4 * ((double) f5)) * ((double) i4))) + ((d7 * ((double) f5)) * ((double) i5))) - class_243Var.field_1352);
                    fArr[i2][1] = (float) ((((((double) f2) + ((d2 * ((double) f5)) * ((double) i3))) + ((d5 * ((double) f5)) * ((double) i4))) + ((d8 * ((double) f5)) * ((double) i5))) - class_243Var.field_1351);
                    fArr[i2][2] = (float) ((((((double) f3) + ((d3 * ((double) f5)) * ((double) i3))) + ((d6 * ((double) f5)) * ((double) i4))) + ((d9 * ((double) f5)) * ((double) i5))) - class_243Var.field_1350);
                    i2++;
                }
            }
        }
        for (Object[] objArr : new int[]{new int[]{0, 1, 3, 2}, new int[]{4, 6, 7, 5}, new int[]{0, 4, 5, 1}, new int[]{2, 3, 7, 6}, new int[]{0, 2, 6, 4}, new int[]{1, 5, 7, 3}}) {
            a(matrix4f, color, z, fArr[objArr[0]][0], fArr[objArr[0]][1], fArr[objArr[0]][2], fArr[objArr[1]][0], fArr[objArr[1]][1], fArr[objArr[1]][2], fArr[objArr[2]][0], fArr[objArr[2]][1], fArr[objArr[2]][2], i);
            a(matrix4f, color, z, fArr[objArr[0]][0], fArr[objArr[0]][1], fArr[objArr[0]][2], fArr[objArr[2]][0], fArr[objArr[2]][1], fArr[objArr[2]][2], fArr[objArr[3]][0], fArr[objArr[3]][1], fArr[objArr[3]][2], i);
        }
    }

    private void a(Matrix4f matrix4f, Color color, boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, int i) {
        if (!z) {
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27379, class_290.field_1576);
            class_287VarMethod_60827.method_22918(matrix4f, f, f2, f3).method_1336(color.getRed(), color.getGreen(), color.getBlue(), i);
            class_287VarMethod_60827.method_22918(matrix4f, f4, f5, f6).method_1336(color.getRed(), color.getGreen(), color.getBlue(), (i * 3) / 4);
            class_287VarMethod_60827.method_22918(matrix4f, f7, f8, f9).method_1336(color.getRed(), color.getGreen(), color.getBlue(), (i * 3) / 4);
            class_286.method_43433(class_287VarMethod_60827.method_60800());
            return;
        }
        Vector4f vector4fTransform = matrix4f.transform(new Vector4f(f, f2, f3, 1.0f));
        Vector4f vector4fTransform2 = matrix4f.transform(new Vector4f(f4, f5, f6, 1.0f));
        Vector4f vector4fTransform3 = matrix4f.transform(new Vector4f(f7, f8, f9, 1.0f));
        float[] fArr = new float[15];
        fArr[0] = vector4fTransform.x;
        fArr[1] = vector4fTransform.y;
        fArr[2] = vector4fTransform.z;
        fArr[3] = 0.5f;
        fArr[4] = 0.0f;
        fArr[5] = vector4fTransform2.x;
        fArr[6] = vector4fTransform2.y;
        fArr[7] = vector4fTransform2.z;
        fArr[8] = 0.0f;
        fArr[8 | 1] = 1.0f;
        fArr[10] = vector4fTransform3.x;
        fArr[11] = vector4fTransform3.y;
        fArr[12] = vector4fTransform3.z;
        fArr[13] = 1.0f;
        fArr[14] = 1.0f;
        PulseShaderProgram.a(fArr, 3);
    }

    private void a(Matrix4f matrix4f, Color color, boolean z, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, int i) {
        a(matrix4f, color, z, f, f2, f3, f4, f5, f6, f10, f11, f12, i);
        a(matrix4f, color, z, f, f2, f3, f10, f11, f12, f7, f8, f9, i);
        a(matrix4f, color, z, f, f2, f3, f7, f8, f9, f13, f14, f15, i);
        a(matrix4f, color, z, f, f2, f3, f13, f14, f15, f4, f5, f6, i);
    }

    private Color b(class_1309 class_1309Var) {
        if (this.G.a()) {
            if (!this.H.a()) {
            } else if (class_1309Var != null && class_1309Var.field_6235 > 0) {
                float f = class_1309Var.field_6235 / 10.0f;
                Color colorN = n();
                Color colorA = this.I.a();
                int red = (int) (colorN.getRed() + ((colorA.getRed() - colorN.getRed()) * f));
                float green = colorN.getGreen();
                int green2 = colorA.getGreen();
                int green3 = colorN.getGreen();
                return new Color(Math.max(0, Math.min(255, red)), Math.max(0, Math.min(255, (int) (green + (((2 * (green2 & (green3 ^ (-1)))) - (green2 ^ green3)) * f)))), Math.max(0, Math.min(255, (int) (colorN.getBlue() + ((colorA.getBlue() - colorN.getBlue()) * f)))));
            }
        }
        return n();
    }

    private Color n() {
        if (this.D.a()) {
            ClientColor clientColor = ModuleRegistry.CLIENT_COLOR;
            if (clientColor != null) {
                return clientColor.n();
            }
        } else {
        }
        return this.E.a();
    }

    private float o() {
        switch (this.e.d()) {
            case "Призраки":
                return this.g.a();
            case "Круг":
                return this.k.a();
            case "Квадратик":
                return this.m.a();
            case "Орбита":
                return this.q.a();
            default:
                return 1.5f;
        }
    }

    private float c(class_1309 class_1309Var) {
        float f;
        float fO = o();
        if (!this.G.a() || !this.J.a() || class_1309Var == null) {
            return fO;
        }
        int i = class_1309Var.field_6235;
        int iIntValue = this.O.getOrDefault(class_1309Var, 0).intValue();
        this.O.put(class_1309Var, Integer.valueOf(i));
        if (i >= 9 && iIntValue < 9) {
            this.P.put(class_1309Var, Long.valueOf(System.currentTimeMillis()));
        }
        if (this.P.get(class_1309Var) == null) {
            return fO;
        }
        float fCurrentTimeMillis = (System.currentTimeMillis() - r0.longValue()) / 1000.0f;
        float fA = this.L.a();
        if (fCurrentTimeMillis > fA) {
            return fO;
        }
        float f2 = fCurrentTimeMillis / fA;
        if (f2 >= 0.15f) {
            float f3 = (f2 - 0.15f) / 0.85f;
            f = 1.0f - ((f3 * f3) * (3.0f - (2.0f * f3)));
        } else {
            float f4 = f2 / 0.15f;
            f = f4 * f4 * (3.0f - (2.0f * f4));
        }
        return fO * (1.0f + ((this.K.a() - 1.0f) * f));
    }

    @Override
    public void f() {
        super.f();
        this.M.clear();
        this.O.clear();
        this.P.clear();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
