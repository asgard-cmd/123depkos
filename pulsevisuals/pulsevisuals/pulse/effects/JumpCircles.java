package pulse.effects;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadLocalRandom;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_10142;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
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

@ModuleInfo(a = "Jump Circles", b = "Отображает круги при прыжке игрока", c = ModuleCategory.VISUALS)
public class JumpCircles extends ClientModule {
    private static final class_2960 JUMP_TEXTURE = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/jump.png");
    private final ModeSetting a = new ModeSetting(c("ﴥ삚ﴳ삗ﴹ쒏ﴺ샯﵎삙﴿삟", "`ꟳꓺꁡꤐ絺蹙⑿譸㑺}\ua7e2꒠ꁽ꤀紹蹃⑷謧㑻=\ua7f0꒼ꁢꤐ絷蹆⑩譸㑝g\ua7eb꒥ꁒꤌ絤蹉⑶謲㑤_\ua7e9꒱ꁤ꤉絳", 1679293303, -794311482, 401522933, 3262173), new String[]{"Только круг", "Только частицы", "Круг + частицы", "Блоковая волна"}, "Только круг");
    private final BooleanSetting b = new BooleanSetting("Показывать от первого лица", Bool.from(1));
    private final SettingGroup e = new SettingGroup("Круги").a(() -> {
        return Boolean.valueOf(this.a.b("Круг + частицы"));
    });
    private final SliderSetting f = new SliderSetting("Радиус", 1.0f, 0.5f, 2.0f, 0.1f).a(() -> {
        return (this.a.b("Только круг") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting g = new SliderSetting("Скорость", 2.0f, 0.5f, 5.0f, 0.1f).a(() -> {
        return (this.a.b("Только круг") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting h = new BooleanSetting("Цвет клиента", Bool.from(1)).a(() -> {
        return (this.a.b("Только круг") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ColorSetting i = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return ((this.a.b("Только круг") || this.a.b("Круг + частицы")) && !this.h.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SettingGroup j = new SettingGroup("Частицы").a(() -> {
        return Boolean.valueOf(this.a.b("Круг + частицы"));
    });
    private final ModeSetting k = new ModeSetting("Тип частиц", new String[]{"Сердце", "Искра", "Снежинка", "Сияние", "Звезда", "Доллар"}, "Сердце").a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting l = new ModeSetting("Режим физики", new String[]{"Реалистичная", "Без коллизий", "Без физики", "Притяжение"}, "Реалистичная").a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting m = new SliderSetting("Количество частиц", 4.0f, 1.0f, 10.0f, 1.0f).a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting n = new SliderSetting("Размер частиц", 0.3f, 0.1f, 0.75f, 0.05f).a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting o = new SliderSetting("Время жизни", 20.0f, 10.0f, 50.0f, 5.0f).a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting p = new SliderSetting("Сила разлёта", 0.3f, 0.15f, 0.35f, 0.01f).a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting q = new BooleanSetting("Цвет клиента", Bool.from(1)).a(() -> {
        return (this.a.b("Только частицы") || this.a.b("Круг + частицы")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ColorSetting r = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return ((this.a.b("Только частицы") || this.a.b("Круг + частицы")) && !this.q.a()) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SettingGroup s = new SettingGroup("Блоковая волна").a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final SliderSetting t = new SliderSetting("Радиус волны", 10.0f, 6.0f, 35.0f, 1.0f).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final SliderSetting u = new SliderSetting("Скорость волны", 8.0f, 1.0f, 25.0f, 0.5f).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final SliderSetting v = new SliderSetting("Толщина кольца", 1.5f, 0.5f, 3.0f, 0.1f).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final BooleanSetting w = new BooleanSetting("Обводка", Bool.from(1)).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final SliderSetting x = new SliderSetting("Толщина линий", 2.0f, 1.0f, 5.0f, 0.5f).a(() -> {
        return Boolean.valueOf(Bool.from((this.a.b("Блоковая волна") && this.w.a()) ? 1 : 0));
    });
    private final BooleanSetting y = new BooleanSetting("Заливка", Bool.from(1)).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final ModeSetting z = new ModeSetting("Тип заливки", new String[]{"Обычная", "Шейдер"}, "Обычная").a(() -> {
        return Boolean.valueOf(Bool.from((this.a.b("Блоковая волна") && this.y.a()) ? 1 : 0));
    });
    private final SliderSetting A = new SliderSetting("Прозрачность заливки", 0.3f, 0.05f, 0.8f, 0.05f).a(() -> {
        return (this.a.b("Блоковая волна") && this.y.a() && this.z.b("Обычная")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final ModeSetting B = new ModeSetting("Шейдер", new String[]{"Небула", "Звёзды", "Паутина", "Плазма"}, "Небула").a(() -> {
        return (this.a.b("Блоковая волна") && this.y.a() && this.z.b("Шейдер")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting C = new SliderSetting("Скорость шейдера", 1.0f, 0.1f, 3.0f, 0.1f).a(() -> {
        return (this.a.b("Блоковая волна") && this.y.a() && this.z.b("Шейдер")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final SliderSetting D = new SliderSetting("Прозрачность шейдера", 1.0f, 0.1f, 1.0f, 0.05f).a(() -> {
        return (this.a.b("Блоковая волна") && this.y.a() && this.z.b("Шейдер")) ? Boolean.valueOf(Bool.from(1)) : Boolean.valueOf(Bool.from(0));
    });
    private final BooleanSetting E = new BooleanSetting("Цвет клиента", Bool.from(1)).a(() -> {
        return Boolean.valueOf(this.a.b("Блоковая волна"));
    });
    private final ColorSetting F = new ColorSetting("Кастомный цвет", Color.CYAN).a(() -> {
        return Boolean.valueOf(Bool.from((!this.a.b("Блоковая волна") || this.E.a()) ? 0 : 1));
    });
    private final class_2960 G = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/jump.png");
    private final Queue<PendingCircle> H = new LinkedBlockingQueue();
    private final Queue<CircleInstance> I = new LinkedBlockingQueue();
    private final Queue<CircleInstance> J = new LinkedBlockingQueue();

    private class CircleInstance {
        final class_243 a;
        final AnimationState b = new AnimationState();
        final AnimationState c = new AnimationState();

        CircleInstance(JumpCircles jumpCircles, class_243 class_243Var, float f, float f2) {
            this.a = class_243Var;
            this.b.d(0.0d);
            this.b.a(f, f2, Easing.f);
            this.c.d(1.0d);
            this.c.a(0.0d, f2, Easing.s);
        }

        boolean a() {
            this.b.a();
            this.c.a();
            return Bool.from((this.b.b() || this.c.b()) ? 1 : 0);
        }

        boolean b() {
            return Bool.from((this.b.d() && this.c.d()) ? 1 : 0);
        }

        float c() {
            return (float) this.b.j();
        }

        float d() {
            return (float) this.c.j();
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    private static class PendingCircle {
        final class_243 a;
        final long b;

        PendingCircle(class_243 class_243Var, long j) {
            this.a = class_243Var;
            this.b = j;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    @EventHandler
    public void a(EntityJumpEvent entityJumpEvent) {
        if (!handleJumpEvent(entityJumpEvent) && entityJumpEvent.a() == c.field_1724) {
            if (!c.field_1690.method_31044().method_31034() || this.b.k().booleanValue()) {
                String strD = this.a.d();
                if (strD.equals("Только круг") || strD.equals("Круг + частицы")) {
                    addCircle(c.field_1724.method_19538().method_1031(0.0d, 0.009999999776482582d, 0.0d));
                }
                if (strD.equals("Только частицы") || strD.equals("Круг + частицы")) {
                    class_243 class_243Var = new class_243(c.field_1724.method_23317(), c.field_1724.method_23318() + 0.1d, c.field_1724.method_23321());
                    int iB = this.m.b() * 2;
                    for (int i = 0; i < iB; i++) {
                        a(class_243Var, 0.15d, o().getRGB());
                    }
                }
                if (strD.equals("Блоковая волна")) {
                    float fA = this.t.a();
                    this.I.add(new CircleInstance(this, c.field_1724.method_19538(), fA, fA / this.u.a()));
                }
            }
        }
    }

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        b(worldRenderEvent);
        renderJumpTexture(worldRenderEvent);
    }

    private boolean handleJumpEvent(EntityJumpEvent entityJumpEvent) {
        if (c == null || c.field_1724 == null || c.field_1690 == null || entityJumpEvent == null || entityJumpEvent.a() != c.field_1724) {
            return true;
        }
        if (c.field_1690.method_31044().method_31034() && !this.b.a()) {
            return true;
        }
        class_243 class_243VarMethod_19538 = c.field_1724.method_19538();
        if (this.a.a(0) || this.a.a(2)) {
            addCircle(class_243VarMethod_19538.method_1031(0.0d, 0.009999999776482582d, 0.0d));
        }
        if (this.a.a(1) || this.a.a(2)) {
            spawnJumpParticles(class_243VarMethod_19538.method_1031(0.0d, 0.1d, 0.0d));
        }
        if (!this.a.a(3)) {
            return true;
        }
        addBlockWave(class_243VarMethod_19538);
        return true;
    }

    private void addCircle(class_243 class_243Var) {
        float fA = this.f.a();
        this.J.add(new CircleInstance(this, class_243Var, fA, fA / Math.max(0.05f, this.g.a())));
    }

    private void spawnJumpParticles(class_243 class_243Var) {
        int iA = ColorUtils.a(o().getRGB());
        int iMax = Math.max(1, this.m.b());
        int iMax2 = Math.max(1, this.o.b());
        int iMax3 = Math.max(1, iMax2 / 5);
        float fMax = Math.max(0.01f, this.n.a());
        double dMax = Math.max(0.005d, this.p.a());
        class_2960 class_2960VarParticleTexture = particleTexture();
        String strD = this.l.d();
        for (int i = 0; i < iMax; i++) {
            class_243 class_243Var2 = new class_243(ThreadLocalRandom.current().nextDouble(-1.0d, 1.0d), ThreadLocalRandom.current().nextDouble(0.15d, 1.0d), ThreadLocalRandom.current().nextDouble(-1.0d, 1.0d));
            if (class_243Var2.method_1027() > 0.0d) {
                class_243Var2 = class_243Var2.method_1029().method_1021(ThreadLocalRandom.current().nextDouble(0.005d, dMax));
            }
            HudServiceRegistry.PARTICLES.a(class_243Var, class_243Var2, Math.max(1, iMax2 + ThreadLocalRandom.current().nextInt(-iMax3, iMax3 + 1)), Math.max(0.01f, fMax + ((ThreadLocalRandom.current().nextFloat() - 0.5f) * 0.08f)), class_2960VarParticleTexture, iA, strD);
        }
    }

    private class_2960 particleTexture() {
        switch (this.k.k().intValue()) {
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

    private void addBlockWave(class_243 class_243Var) {
        float fA = this.t.a();
        this.I.add(new CircleInstance(this, class_243Var, fA, fA / Math.max(0.05f, this.u.a())));
    }

    private void renderJumpTexture(WorldRenderEvent worldRenderEvent) {
        if (c.field_1687 == null || this.J.isEmpty()) {
            return;
        }
        Matrix4f matrix4fMethod_23761 = worldRenderEvent.a().method_23760().method_23761();
        class_243 class_243VarMethod_19326 = c.method_1561().field_4686.method_19326();
        Color colorN = n();
        float red = colorN.getRed() / 255.0f;
        float green = colorN.getGreen() / 255.0f;
        float blue = colorN.getBlue() / 255.0f;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, JUMP_TEXTURE);
        class_289 class_289VarMethod_1348 = class_289.method_1348();
        class_287 class_287VarMethod_60827 = null;
        for (CircleInstance circleInstance : this.J) {
            circleInstance.a();
            if (circleInstance.b()) {
                arrayList.add(circleInstance);
            } else {
                float fC = circleInstance.c();
                float fD = circleInstance.d();
                if (fC > 0.01f && fD > 0.01f) {
                    if (class_287VarMethod_60827 == null) {
                        class_287VarMethod_60827 = class_289VarMethod_1348.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                    }
                    class_243 class_243Var = circleInstance.a;
                    float f = (float) ((class_243Var.field_1352 - ((double) fC)) - class_243VarMethod_19326.field_1352);
                    float f2 = (float) ((class_243Var.field_1352 + ((double) fC)) - class_243VarMethod_19326.field_1352);
                    float f3 = (float) ((class_243Var.field_1351 + 0.025d) - class_243VarMethod_19326.field_1351);
                    float f4 = (float) ((class_243Var.field_1350 - ((double) fC)) - class_243VarMethod_19326.field_1350);
                    float f5 = (float) ((class_243Var.field_1350 + ((double) fC)) - class_243VarMethod_19326.field_1350);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f3, f4).method_22913(0.0f, 0.0f).method_22915(red, green, blue, fD);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f3, f5).method_22913(0.0f, 1.0f).method_22915(red, green, blue, fD);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f2, f3, f5).method_22913(1.0f, 1.0f).method_22915(red, green, blue, fD);
                    class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f2, f3, f4).method_22913(1.0f, 0.0f).method_22915(red, green, blue, fD);
                    z = true;
                }
            }
        }
        if (z && class_287VarMethod_60827 != null) {
            class_286.method_43433(class_287VarMethod_60827.method_60800());
        }
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        this.J.removeAll(arrayList);
    }

    private void a(class_243 class_243Var, double d, int i) {
        int iA = ColorUtils.a(i);
        int iB = this.m.b();
        int iB2 = this.o.b();
        int i2 = (iB2 & (-11)) - ((iB2 ^ (-1)) & 10);
        int i3 = (iB2 ^ 10) + (2 * (iB2 & 10));
        float fA = this.n.a();
        float f = fA - 0.05f;
        float f2 = fA + 0.05f;
        double dA = this.p.a();
        String strD = this.l.d();
        for (int i4 = 0; i4 < iB; i4++) {
            int iNextInt = ThreadLocalRandom.current().nextInt(i2, i3);
            float fNextFloat = f + (ThreadLocalRandom.current().nextFloat() * (f2 - f));
            class_243 class_243Var2 = new class_243(ThreadLocalRandom.current().nextDouble(-d, d), ThreadLocalRandom.current().nextDouble(0.0d, d), ThreadLocalRandom.current().nextDouble(-d, d));
            if (class_243Var2.method_1027() > 0.0d) {
                class_243Var2 = class_243Var2.method_1029().method_1021(ThreadLocalRandom.current().nextDouble(0.005d, dA));
            }
            HudServiceRegistry.PARTICLES.a(class_243Var, class_243Var2, iNextInt, fNextFloat, p(), iA, strD);
        }
    }

    private Color n() {
        return this.h.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.i.a();
    }

    private Color o() {
        return this.q.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.r.a();
    }

    private class_2960 p() {
        switch (this.k.d()) {
            case "Сердце":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/heart.png");
            case "Искра":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/sparkle.png");
            case "Снежинка":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/snowflake.png");
            case "Сияние":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/glow.png");
            case "Звезда":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/star.png");
            case "Доллар":
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/dollar.png");
            default:
                return class_2960.method_60655(Pulse.CLIENT_NAME, "textures/particle/heart.png");
        }
    }

    private float a(float f) {
        if (f == 1.0f) {
            return 1.0f;
        }
        return 1.0f - ((float) Math.pow(2.0d, (-10.0f) * f));
    }

    private void b(WorldRenderEvent worldRenderEvent) {
        if (c.field_1687 != null) {
            class_243 class_243VarMethod_19326 = c.method_1561().field_4686.method_19326();
            worldRenderEvent.a().method_22903();
            RenderSystem.enableBlend();
            RenderSystem.blendFuncSeparate(770, 771, 1, 0);
            RenderSystem.enableDepthTest();
            RenderSystem.depthFunc(515);
            RenderSystem.setShader(class_10142.field_53876);
            Matrix4f matrix4fMethod_23761 = worldRenderEvent.a().method_23760().method_23761();
            Color colorR = r();
            float red = colorR.getRed() / 255.0f;
            float green = colorR.getGreen() / 255.0f;
            float blue = colorR.getBlue() / 255.0f;
            float fA = this.v.a();
            float fA2 = this.A.a();
            int i = (!this.y.a() || this.z.b("Шейдер")) ? 0 : 1;
            boolean zA = this.w.a();
            int i2 = (this.y.a() && this.z.b("Шейдер")) ? 1 : 0;
            double d = 0.005d;
            this.I.removeIf(circleInstance -> {
                circleInstance.a();
                if (circleInstance.b()) {
                    return Bool.from(1);
                }
                float fC = circleInstance.c();
                if (fC < 0.1f) {
                    return Bool.from(0);
                }
                float fMax = Math.max(0.0f, fC - fA);
                float f = fMax * fMax;
                float f2 = fC * fC;
                float fD = circleInstance.d();
                class_2338 class_2338VarMethod_49638 = class_2338.method_49638(circleInstance.a);
                int iCeil = (int) Math.ceil(fC);
                int i3 = (iCeil & (-2)) + (1 & (iCeil ^ (-1))) + (2 * (iCeil & 1));
                ArrayList<float[]> arrayList = Bool.from(i) ? new ArrayList() : null;
                ArrayList<float[]> arrayList2 = zA ? new ArrayList() : null;
                ArrayList<Object[]> arrayList3 = Bool.from(i2) ? new ArrayList() : null;
                for (int i4 = (i3 - 1) ^ (-1); i4 <= i3; i4++) {
                    for (int i5 = -i3; i5 <= i3; i5++) {
                        int iMethod_10263 = class_2338VarMethod_49638.method_10263();
                        int i6 = i4;
                        double d2 = (((double) ((iMethod_10263 ^ i6) + (2 * (iMethod_10263 & i6)))) + 0.5d) - circleInstance.a.field_1352;
                        double dMethod_10260 = (((double) ((class_2338VarMethod_49638.method_10260() - (i5 ^ (-1))) - 1)) + 0.5d) - circleInstance.a.field_1350;
                        double d3 = (d2 * d2) + (dMethod_10260 * dMethod_10260);
                        if (d3 <= f2) {
                            double dSqrt = Math.sqrt(Math.max(0.0d, ((double) f2) - d3));
                            int iFloor = (int) Math.floor(-dSqrt);
                            int iCeil2 = (int) Math.ceil(dSqrt);
                            for (int i7 = iFloor; i7 <= iCeil2; i7++) {
                                int iMethod_10264 = class_2338VarMethod_49638.method_10264();
                                int i8 = i7;
                                double d4 = (((double) (((iMethod_10264 & (i8 ^ (-1))) + (i8 & (iMethod_10264 ^ (-1)))) + (2 * (iMethod_10264 & i8)))) + 0.5d) - circleInstance.a.field_1351;
                                double d5 = d3 + (d4 * d4);
                                if (d5 >= f && d5 <= f2) {
                                    class_2338 class_2338VarMethod_10069 = class_2338VarMethod_49638.method_10069(i4, i7, i5);
                                    class_2680 class_2680VarMethod_8320 = c.field_1687.method_8320(class_2338VarMethod_10069);
                                    if (!class_2680VarMethod_8320.method_26215() && class_2680VarMethod_8320.method_26216() && a(class_2338VarMethod_10069)) {
                                        try {
                                            class_265 class_265VarMethod_26218 = class_2680VarMethod_8320.method_26218(c.field_1687, class_2338VarMethod_10069);
                                            if (!class_265VarMethod_26218.method_1110()) {
                                                class_238 class_238VarMethod_989 = class_265VarMethod_26218.method_1107().method_1014(d).method_989(((double) class_2338VarMethod_10069.method_10263()) - class_243VarMethod_19326.field_1352, ((double) class_2338VarMethod_10069.method_10264()) - class_243VarMethod_19326.field_1351, ((double) class_2338VarMethod_10069.method_10260()) - class_243VarMethod_19326.field_1350);
                                                float fMax2 = Math.max(0.1f, fD * (1.0f - (Math.abs((fA > 0.0f ? (float) ((Math.sqrt(d5) - ((double) fMax)) / ((double) fA)) : 0.5f) - 0.5f) * 2.0f)));
                                                if (Bool.from(i)) {
                                                    float[] fArr = new float[7];
                                                    fArr[0] = (float) class_238VarMethod_989.field_1323;
                                                    fArr[1] = (float) class_238VarMethod_989.field_1322;
                                                    fArr[2] = (float) class_238VarMethod_989.field_1321;
                                                    fArr[3] = (float) class_238VarMethod_989.field_1320;
                                                    fArr[4] = (float) class_238VarMethod_989.field_1325;
                                                    fArr[0 | 5] = (float) class_238VarMethod_989.field_1324;
                                                    fArr[6] = fA2 * fMax2;
                                                    arrayList.add(fArr);
                                                }
                                                if (zA) {
                                                    float[] fArr2 = new float[7];
                                                    fArr2[0] = (float) class_238VarMethod_989.field_1323;
                                                    fArr2[1] = (float) class_238VarMethod_989.field_1322;
                                                    fArr2[2] = (float) class_238VarMethod_989.field_1321;
                                                    fArr2[2 | 1] = (float) class_238VarMethod_989.field_1320;
                                                    fArr2[4] = (float) class_238VarMethod_989.field_1325;
                                                    fArr2[5] = (float) class_238VarMethod_989.field_1324;
                                                    fArr2[6] = fMax2;
                                                    arrayList2.add(fArr2);
                                                }
                                                if (Bool.from(i2)) {
                                                    arrayList3.add(new Object[]{class_238VarMethod_989, Float.valueOf(fMax2)});
                                                }
                                            }
                                        } catch (Exception e) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                if (Bool.from(i) && !arrayList.isEmpty()) {
                    RenderSystem.disableCull();
                    RenderSystem.depthMask(Bool.from(0));
                    RenderSystem.setShader(class_10142.field_53876);
                    class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
                    for (float[] fArr3 : arrayList) {
                        a(class_287VarMethod_60827, matrix4fMethod_23761, fArr3[0], fArr3[1], fArr3[2], fArr3[3], fArr3[4], fArr3[5], red, green, blue, fArr3[6]);
                    }
                    class_286.method_43433(class_287VarMethod_60827.method_60800());
                    RenderSystem.depthMask(Bool.from(1));
                    RenderSystem.enableCull();
                }
                if (Bool.from(i2) && !arrayList3.isEmpty()) {
                    for (Object[] objArr : arrayList3) {
                        a(worldRenderEvent.a(), (class_238) objArr[0], colorR, ((Float) objArr[1]).floatValue());
                    }
                }
                if (zA && !arrayList2.isEmpty()) {
                    RenderSystem.lineWidth(this.x.a());
                    RenderSystem.setShader(class_10142.field_53876);
                    GL11.glEnable(2848);
                    GL11.glHint(3154, 4354);
                    class_287 class_287VarMethod_608272 = class_289.method_1348().method_60827(class_293.class_5596.field_27377, class_290.field_1576);
                    for (float[] fArr4 : arrayList2) {
                        b(class_287VarMethod_608272, matrix4fMethod_23761, fArr4[0], fArr4[1], fArr4[2], fArr4[3], fArr4[4], fArr4[5], red, green, blue, fArr4[6]);
                    }
                    class_286.method_43433(class_287VarMethod_608272.method_60800());
                    GL11.glDisable(2848);
                }
                return Bool.from(0);
            });
            RenderSystem.disableBlend();
            worldRenderEvent.a().method_22909();
        }
    }

    private void a(class_287 class_287Var, Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        class_287Var.method_22918(matrix4f, f, f5, f3).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f3).method_22915(f7, f8, f9, f10);
    }

    private void b(class_287 class_287Var, Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        class_287Var.method_22918(matrix4f, f, f5, f3).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f3).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f3).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f4, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f, f5, f6).method_22915(f7, f8, f9, f10);
        class_287Var.method_22918(matrix4f, f, f5, f3).method_22915(f7, f8, f9, f10);
    }

    private void a(class_4587 class_4587Var, class_238 class_238Var, Color color, float f) {
        Optional<PulseShaderProgram> optionalFind = ShaderLibrary.getRegistry().find(q());
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        if (!optionalFind.isPresent()) {
            RenderSystem.disableCull();
            RenderSystem.depthMask(Bool.from(0));
            RenderSystem.setShader(class_10142.field_53876);
            class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
            b(class_287VarMethod_60827, matrix4fMethod_23761, class_238Var, color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, this.A.a() * f);
            class_286.method_43433(class_287VarMethod_60827.method_60800());
            RenderSystem.depthMask(Bool.from(1));
            RenderSystem.enableCull();
            return;
        }
        PulseShaderProgram pulseShaderProgram = optionalFind.get();
        float fCurrentTimeMillis = ((System.currentTimeMillis() % 100000) / 1000.0f) * this.C.a();
        RenderSystem.disableCull();
        RenderSystem.depthMask(Bool.from(0));
        pulseShaderProgram.d();
        pulseShaderProgram.a("time", fCurrentTimeMillis);
        pulseShaderProgram.a("screenSize", c.method_22683().method_4489(), c.method_22683().method_4506());
        pulseShaderProgram.a("baseColor", color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, 1.0f);
        pulseShaderProgram.a("alpha", this.D.a() * f);
        float f2 = (float) class_238Var.field_1323;
        float f3 = (float) class_238Var.field_1321;
        float f4 = (float) class_238Var.field_1320;
        float f5 = (float) class_238Var.field_1325;
        float f6 = (float) class_238Var.field_1324;
        class_287 class_287VarMethod_608272 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f2, f5, f3).method_22913(0.0f, 0.0f);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f2, f5, f6).method_22913(0.0f, 1.0f);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f4, f5, f6).method_22913(1.0f, 1.0f);
        class_287VarMethod_608272.method_22918(matrix4fMethod_23761, f4, f5, f3).method_22913(1.0f, 0.0f);
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        pulseShaderProgram.e();
        RenderSystem.depthMask(Bool.from(1));
        RenderSystem.enableCull();
    }

    private String q() {
        switch (this.B.d()) {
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

    private void a(class_287 class_287Var, Matrix4f matrix4f, class_238 class_238Var, float f, float f2, float f3, float f4) {
        float f5 = (float) class_238Var.field_1323;
        float f6 = (float) class_238Var.field_1321;
        float f7 = (float) class_238Var.field_1320;
        float f8 = (float) class_238Var.field_1325;
        float f9 = (float) class_238Var.field_1324;
        class_287Var.method_22918(matrix4f, f5, f8, f6).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f6).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f6).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f5, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f5, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f5, f8, f6).method_22915(f, f2, f3, f4);
    }

    private void b(class_287 class_287Var, Matrix4f matrix4f, class_238 class_238Var, float f, float f2, float f3, float f4) {
        float f5 = (float) class_238Var.field_1323;
        float f6 = (float) class_238Var.field_1321;
        float f7 = (float) class_238Var.field_1320;
        float f8 = (float) class_238Var.field_1325;
        float f9 = (float) class_238Var.field_1324;
        class_287Var.method_22918(matrix4f, f5, f8, f6).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f5, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f9).method_22915(f, f2, f3, f4);
        class_287Var.method_22918(matrix4f, f7, f8, f6).method_22915(f, f2, f3, f4);
    }

    private Color r() {
        return this.E.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.F.a();
    }

    private boolean a(class_2338 class_2338Var) {
        class_2680 class_2680VarMethod_8320 = c.field_1687.method_8320(class_2338Var.method_10084());
        return Bool.from((class_2680VarMethod_8320.method_26215() || !class_2680VarMethod_8320.method_26216()) ? 1 : 0);
    }

    @Override
    public void f() {
        super.f();
        this.H.clear();
        this.I.clear();
        this.J.clear();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
