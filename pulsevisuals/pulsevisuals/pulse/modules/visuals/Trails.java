package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import org.joml.Matrix4f;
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

@ModuleInfo(a = "Trails", b = "Отображает след игрока", c = ModuleCategory.VISUALS)
public class Trails extends ClientModule {
    private double x;
    private double y;
    private double z;
    public static int a;
    public static boolean b;
    private final ModeSetting e = new ModeSetting("Режим ходьбы", new String[]{"Только след", "Только частицы", "След + частицы"}, "Только след");
    private final BooleanSetting f = new BooleanSetting("Показывать от первого лица", Bool.from(0));
    private final SettingGroup g = new SettingGroup("След").a(() -> {
        return Boolean.valueOf(this.e.b("След + частицы"));
    });
    private final ModeSetting h = new ModeSetting("Тип следа", new String[]{"Сплошной", "Пунктир", "Затухающий"}, "Сплошной").a(() -> {
        if (this.e.b("Только след")) {
            if (b) {
                throw new RuntimeException();
            }
        } else if (!this.e.b("След + частицы")) {
            return Boolean.valueOf(Bool.from(0));
        }
        return Boolean.valueOf(Bool.from(1));
    });
    private final SliderSetting i = new SliderSetting("Длина следа", 5.0f, 1.0f, 20.0f, 1.0f).a(() -> {
        return (this.e.b("Только след") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting j = new SliderSetting("Ширина следа", 0.1f, 0.05f, 0.5f, 0.01f).a(() -> {
        return (this.e.b("Только след") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting k = new BooleanSetting("Цвет клиента", Bool.from(1)).a(() -> {
        return (this.e.b("Только след") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ColorSetting l = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return ((this.e.b("Только след") || this.e.b("След + частицы")) && !this.k.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SettingGroup m = new SettingGroup("Частицы").a(() -> {
        return Boolean.valueOf(this.e.b("След + частицы"));
    });
    private final ModeSetting n = new ModeSetting("Режим частиц", new String[]{"Под ногами", "По телу"}, "Под ногами").a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting o = new ModeSetting("Тип частиц", new String[]{"Сердце", "Искра", "Снежинка", "Сияние", "Звезда", "Доллар"}, "Сердце").a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting p = new ModeSetting("Режим физики", new String[]{"Реалистичная", "Без коллизий", "Без физики", "Притяжение"}, "Реалистичная").a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting q = new SliderSetting("Количество частиц", 4.0f, 1.0f, 20.0f, 1.0f).a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting r = new SliderSetting("Размер частиц", 0.3f, 0.1f, 0.75f, 0.05f).a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting s = new SliderSetting("Время жизни", 20.0f, 10.0f, 50.0f, 5.0f).a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting t = new SliderSetting("Сила разлёта", 0.3f, 0.15f, 0.35f, 0.01f).a(() -> {
        return (this.e.b("Только частицы") || this.e.b("След + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting u = new BooleanSetting("Цвет клиента", Bool.from(-950111800)).a(() -> {
        if (this.e.b("Только частицы")) {
            if (b) {
                throw new RuntimeException();
            }
        } else if (!this.e.b("След + частицы")) {
            return Boolean.valueOf(Bool.from(0));
        }
        return Boolean.valueOf(Bool.from(1));
    });
    private final ColorSetting v = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return ((this.e.b("Только частицы") || this.e.b("След + частицы")) && !this.u.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final Deque<TrailPoint> w = new ArrayDeque();
    private boolean A = Bool.from(0);

    private static class TrailPoint {
        final class_243 a;
        final long b;
        public static int c;
        public static boolean d;

        TrailPoint(class_243 class_243Var) {
            this(class_243Var, System.currentTimeMillis());
        }

        TrailPoint(class_243 class_243Var, long j) {
            this.a = class_243Var;
            this.b = j;
        }

        boolean a(int i) {
            return Bool.from(System.currentTimeMillis() - this.b <= ((long) i) ? 0 : 1);
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    @EventHandler
    public void a(WorldRenderStartEvent worldRenderStartEvent) {
        class_746 class_746Var;
        String strD = this.e.d();
        if ((!strD.equals("Только след") && !strD.equals("След + частицы")) || (class_746Var = c.field_1724) == null || c.field_1687 == null) {
            return;
        }
        float fA = worldRenderStartEvent.a();
        this.w.removeIf(trailPoint -> {
            return trailPoint.a(500);
        });
        class_243 class_243Var = new class_243(class_3532.method_16436(fA, class_746Var.field_6014, class_746Var.method_23317()), class_3532.method_16436(fA, class_746Var.field_6036, class_746Var.method_23318()), class_3532.method_16436(fA, class_746Var.field_5969, class_746Var.method_23321()));
        if (this.w.isEmpty() || this.w.getLast().a.method_1025(class_243Var) > 1.0E-4d) {
            this.w.addLast(new TrailPoint(class_243Var));
            while (this.w.size() > this.i.a() * 10.0f) {
                this.w.pollFirst();
            }
        }
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        String strD = this.e.d();
        if ((strD.equals("Только частицы") || strD.equals("След + частицы")) && c.field_1724 != null) {
            if (!c.field_1690.method_31044().method_31034() || this.f.k().booleanValue()) {
                double dMethod_23317 = c.field_1724.method_23317();
                double dMethod_23318 = c.field_1724.method_23318();
                double dMethod_23321 = c.field_1724.method_23321();
                if (!this.A) {
                    this.x = dMethod_23317;
                    this.y = dMethod_23318;
                    this.z = dMethod_23321;
                    this.A = Bool.from(1);
                    return;
                }
                double d = dMethod_23317 - this.x;
                double d2 = dMethod_23318 - this.y;
                double d3 = dMethod_23321 - this.z;
                double dSqrt = Math.sqrt((d * d) + (d2 * d2) + (d3 * d3));
                this.x = dMethod_23317;
                this.y = dMethod_23318;
                this.z = dMethod_23321;
                if (dSqrt > 0.01d) {
                    String strD2 = this.n.d();
                    if (strD2.equals("Под ногами")) {
                        a(c.field_1724.method_19538(), 0.1d, o().getRGB());
                        return;
                    }
                    if (strD2.equals("По телу")) {
                        double dMethod_17682 = c.field_1724.method_17682();
                        for (int i = 0; i < 5; i++) {
                            a(c.field_1724.method_19538().method_1031(0.0d, (dMethod_17682 / 4.0d) * ((double) i), 0.0d), 0.08d, o().getRGB());
                        }
                    }
                }
            }
        }
    }

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        String strD = this.e.d();
        if (!(strD.equals("Только след") || strD.equals("След + частицы")) || c.field_1687 == null || c.field_1724 == null || this.w.size() < 2) {
            return;
        }
        if (!c.field_1690.method_31044().method_31034() || this.f.k().booleanValue()) {
            class_4587 class_4587VarA = worldRenderEvent.a();
            class_4587VarA.method_22903();
            class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.disableCull();
            RenderSystem.depthMask(Bool.from(0));
            RenderSystem.lineWidth(this.j.a() * 3.0f);
            RenderSystem.setShader(class_10142.field_53876);
            Matrix4f matrix4fMethod_23761 = class_4587VarA.method_23760().method_23761();
            ArrayList arrayList = new ArrayList(this.w);
            String strD2 = this.h.d();
            if ("Пунктир".equals(strD2)) {
                b(matrix4fMethod_23761, c.field_1724.method_17682(), arrayList, class_243VarMethod_19326);
            } else if ("Затухающий".equals(strD2)) {
                c(matrix4fMethod_23761, c.field_1724.method_17682(), arrayList, class_243VarMethod_19326);
            } else {
                a(matrix4fMethod_23761, c.field_1724.method_17682(), arrayList, class_243VarMethod_19326);
            }
            RenderSystem.disableBlend();
            RenderSystem.enableCull();
            RenderSystem.depthMask(Bool.from(1));
            RenderSystem.lineWidth(1.0f);
            class_4587VarA.method_22909();
        }
    }

    private void a(class_243 class_243Var, double d, int i) {
        int iA = ColorUtils.a(i);
        int iB = this.q.b();
        int iB2 = this.s.b();
        int i2 = (2 * (iB2 & (-11))) - (iB2 ^ 10);
        int i3 = (iB2 ^ 10) + (2 * (iB2 & 10));
        float fA = this.r.a();
        float f = fA - 0.05f;
        float f2 = fA + 0.05f;
        double dA = this.t.a();
        String strD = this.p.d();
        for (int i4 = 0; i4 < iB; i4++) {
            int iNextInt = ThreadLocalRandom.current().nextInt(i2, i3);
            float fNextFloat = f + (ThreadLocalRandom.current().nextFloat() * (f2 - f));
            class_243 class_243Var2 = new class_243(ThreadLocalRandom.current().nextDouble(-d, d), ThreadLocalRandom.current().nextDouble(0.0d, d), ThreadLocalRandom.current().nextDouble(-d, d));
            if (class_243Var2.method_1027() > 0.0d) {
                class_243Var2 = class_243Var2.method_1029().method_1021(ThreadLocalRandom.current().nextDouble(0.005d, dA));
            }
            HudServiceRegistry.PARTICLES.a(class_243Var, class_243Var2, iNextInt, fNextFloat, p(), iA, strD);
        }
        if (b) {
        }
    }

    private void a(Matrix4f matrix4f, float f, List<TrailPoint> list, class_243 class_243Var) {
        a(matrix4f, f, list, class_243Var, Bool.from(0));
        a(matrix4f, list, class_243Var, Bool.from(0));
        a(matrix4f, a(list, f), class_243Var, Bool.from(0));
    }

    private void b(Matrix4f matrix4f, float f, List<TrailPoint> list, class_243 class_243Var) {
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_1576);
        for (int i = 0; (i - (-2)) - 1 < list.size(); i += 2) {
            a(class_287VarMethod_60827, matrix4f, list.get(i), list.get((i - (-2)) - 1), class_243Var, f, i, list.size());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    private void c(Matrix4f matrix4f, float f, List<TrailPoint> list, class_243 class_243Var) {
        a(matrix4f, f, list, class_243Var, Bool.from(1));
        a(matrix4f, list, class_243Var, Bool.from(1));
        a(matrix4f, a(list, f), class_243Var, Bool.from(1));
    }

    private void a(Matrix4f matrix4f, float f, List<TrailPoint> list, class_243 class_243Var, boolean z) {
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        for (int i = 0; i < list.size(); i++) {
            a(class_287VarMethod_60827, matrix4f, f, list.get(i).a, class_243Var, b(i), a(i, list.size(), z) * 0.5f);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    private void a(Matrix4f matrix4f, List<TrailPoint> list, class_243 class_243Var, boolean z) {
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27378, class_290.field_1576);
        for (int i = 0; i < list.size(); i++) {
            a(class_287VarMethod_60827, matrix4f, list.get(i).a, class_243Var, b(i), a(i, list.size(), z));
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    private void a(class_287 class_287Var, Matrix4f matrix4f, TrailPoint trailPoint, TrailPoint trailPoint2, class_243 class_243Var, float f, int i, int i2) {
        float fA = a(i, i2, Bool.from(0));
        Color colorB = b(i);
        a(class_287Var, matrix4f, trailPoint.a, class_243Var, colorB, fA);
        a(class_287Var, matrix4f, trailPoint2.a, class_243Var, colorB, fA);
        a(class_287Var, matrix4f, trailPoint.a.method_1031(0.0d, f, 0.0d), class_243Var, colorB, fA);
        a(class_287Var, matrix4f, trailPoint2.a.method_1031(0.0d, f, 0.0d), class_243Var, colorB, fA);
    }

    private List<TrailPoint> a(List<TrailPoint> list, float f) {
        ArrayList arrayList = new ArrayList(list.size());
        list.forEach(trailPoint -> {
            arrayList.add(new TrailPoint(trailPoint.a.method_1031(0.0d, f, 0.0d), trailPoint.b));
        });
        return arrayList;
    }

    private float a(int i, int i2, boolean z) {
        float f = i / i2;
        return !z ? f : f * f;
    }

    private Color b(int i) {
        Color colorN = n();
        Color colorN2 = n();
        float fMin = Math.min(1.0f, i / 20.0f);
        return new Color((int) ((colorN.getRed() * (1.0f - fMin)) + (colorN2.getRed() * fMin)), (int) ((colorN.getGreen() * (1.0f - fMin)) + (colorN2.getGreen() * fMin)), (int) ((colorN.getBlue() * (1.0f - fMin)) + (colorN2.getBlue() * fMin)));
    }

    private Color n() {
        return !this.k.a() ? this.l.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    private Color o() {
        return !this.u.a() ? this.v.a() : ModuleRegistry.CLIENT_COLOR.n();
    }

    private class_2960 p() {
        String strD = this.o.d();
        byte b2 = -1;
        switch (strD.hashCode()) {
            case -2018961832:
                if (strD.equals("Снежинка")) {
                    b2 = 2;
                }
                break;
            case 860345114:
                if (strD.equals("Доллар")) {
                    b2 = 5;
                }
                break;
            case 934967833:
                if (strD.equals("Звезда")) {
                    b2 = 4;
                }
                break;
            case 1001367009:
                if (strD.equals("Искра")) {
                    b2 = 1;
                    if (b) {
                        throw new IllegalAccessError();
                    }
                }
                break;
            case 1224355287:
                if (strD.equals("Сердце")) {
                    b2 = 0;
                }
                break;
            case 1227580930:
                if (strD.equals("Сияние")) {
                    b2 = 3;
                }
                break;
        }
        switch (b2) {
            case EventPriority.MEDIUM /* 0 */:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/heart.png");
            case ConfigState.a /* 1 */:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/sparkle.png");
            case 2:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/snowflake.png");
            case 3:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/glow.png");
            case 4:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/star.png");
            case 5:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/dollar.png");
            default:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/heart.png");
        }
    }

    private void a(class_287 class_287Var, Matrix4f matrix4f, float f, class_243 class_243Var, class_243 class_243Var2, Color color, float f2) {
        a(class_287Var, matrix4f, class_243Var, class_243Var2, color, f2);
        a(class_287Var, matrix4f, class_243Var.method_1031(0.0d, f, 0.0d), class_243Var2, color, f2);
    }

    private void a(class_287 class_287Var, Matrix4f matrix4f, class_243 class_243Var, class_243 class_243Var2, Color color, float f) {
        class_287Var.method_22918(matrix4f, (float) (class_243Var.field_1352 - class_243Var2.field_1352), (float) (class_243Var.field_1351 - class_243Var2.field_1351), (float) (class_243Var.field_1350 - class_243Var2.field_1350)).method_1336(color.getRed(), color.getGreen(), color.getBlue(), (int) (f * 255.0f));
    }

    @Override
    public void f() {
        super.f();
        this.w.clear();
        this.A = Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
