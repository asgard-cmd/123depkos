package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4587;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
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

@ModuleInfo(a = "Hit Bubble", b = "Показывает анимированные пузыри при атаке", c = ModuleCategory.VISUALS)
public class HitBubble extends ClientModule {
    private final SliderSetting a = new SliderSetting("Время жизни", 40.0f, 10.0f, 150.0f, 5.0f);
    private final ModeSetting b = new ModeSetting("Текстура", new String[]{"Пузырь 1", "Пузырь 2"}, "Пузырь 1");
    private final SettingGroup e = new SettingGroup("Цвет");
    private final BooleanSetting f = new BooleanSetting("Цвет клиента", Bool.from(1));
    private final ColorSetting g = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from(!this.f.a() ? 1 : 0));
    });
    private final CopyOnWriteArrayList<BubbleParticle> h = new CopyOnWriteArrayList<>();

    public static class BubbleParticle {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final long f;

        public BubbleParticle(float f, float f2, float f3, float f4, float f5, long j) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
            this.e = f5;
            this.f = j;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    @EventHandler
    public void a(AttackEntityEvent attackEntityEvent) {
    }

    private class_243 n() {
        if (c.field_1724 == null || c.field_1687 == null) {
            return null;
        }
        float fMethod_60637 = c.method_61966().method_60637(Bool.from(0));
        class_243 class_243VarMethod_5836 = c.field_1724.method_5836(fMethod_60637);
        class_243 class_243VarMethod_1019 = class_243VarMethod_5836.method_1019(c.field_1724.method_5828(fMethod_60637).method_1021(1.0d));
        class_3965 class_3965VarMethod_17742 = c.field_1687.method_17742(new class_3959(class_243VarMethod_5836, class_243VarMethod_1019, class_3959.class_3960.field_17559, class_3959.class_242.field_1348, c.field_1724));
        return (class_3965VarMethod_17742 == null || class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1333) ? class_243VarMethod_1019 : class_3965VarMethod_17742.method_17784();
    }

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
    }

    private void a(class_4587 class_4587Var, float f, float f2) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc(770, 1);
        RenderSystem.disableCull();
        RenderSystem.depthMask(Bool.from(0));
        RenderSystem.setShaderTexture(0, class_2960.method_60655(Pulse.CLIENT_NAME, this.b.b("Пузырь 1") ? "textures/bubble_1.png" : "textures/bubble_2.png"));
        RenderSystem.setShader(class_10142.field_53879);
        class_4587Var.method_22903();
        class_4587Var.method_22907(new Quaternionf().rotationZ((float) Math.toRadians(f)));
        Color colorO = o();
        RenderSystem.setShaderColor(colorO.getRed() / 255.0f, colorO.getGreen() / 255.0f, colorO.getBlue() / 255.0f, (1.0f - f2) * 0.8f);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1585);
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        float f3 = (f2 * 2.0f) / 2.0f;
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, -f3, -f3, 0.0f).method_22913(0.0f, 0.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, -f3, 0.0f).method_22913(1.0f, 0.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f3, f3, 0.0f).method_22913(1.0f, 1.0f);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, -f3, f3, 0.0f).method_22913(0.0f, 1.0f);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        class_4587Var.method_22909();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        RenderSystem.depthMask(Bool.from(1));
        RenderSystem.enableCull();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableBlend();
    }

    private Color o() {
        return this.f.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.g.a();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
