package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10142;
import net.minecraft.class_1309;
import net.minecraft.class_239;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_4587;
import net.minecraft.class_5498;
import org.joml.Matrix4f;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Crosshair", b = "Настраивает отображение прицела", c = ModuleCategory.VISUALS)
public class Crosshair extends ClientModule {
    private final SliderSetting e = new SliderSetting("Длина", 3.0f, 1.0f, 15.0f, 1.0f);
    private final SliderSetting f = new SliderSetting("Толщина", 1.0f, 1.0f, 10.0f, 1.0f);
    private final SliderSetting g = new SliderSetting("Отступ", 0.0f, 0.0f, 10.0f, 1.0f);
    private final SettingGroup h = new SettingGroup("Поведение");
    private final BooleanSetting i = new BooleanSetting("Обводка", Bool.from(1));
    private final BooleanSetting j = new BooleanSetting("Точка", Bool.from(0));
    private final BooleanSetting k = new BooleanSetting("Менять цвет при наводке", Bool.from(1));
    private final BooleanSetting l = new BooleanSetting("Динамический", Bool.from(0));
    private final SettingGroup m = new SettingGroup("Цвет");
    private final BooleanSetting n = new BooleanSetting("Цвет клиента", Bool.from(0));
    private final ColorSetting o = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
        return Boolean.valueOf(Bool.from(this.n.a() ? 0 : 1));
    });
    public static int a;
    public static boolean b;

    @EventHandler(priority = EventPriority.LOWEST)
    private void a(HudRenderPostEvent hudRenderPostEvent) {
        if (c.field_1690.method_31044() != class_5498.field_26664 || c.field_1724 == null) {
            return;
        }
        ScreenScale.a(2.0d);
        float fMethod_4480 = c.method_22683().method_4480() / 4.0f;
        float fMethod_4507 = c.method_22683().method_4507() / 4.0f;
        float fMethod_7261 = 1.0f - c.field_1724.method_7261(hudRenderPostEvent.d());
        Color colorO = o();
        if (this.k.a() && n()) {
            colorO = new Color(255, 64, 64);
        }
        a(hudRenderPostEvent.a(), fMethod_4480, fMethod_4507, fMethod_7261, colorO);
        ScreenScale.a();
    }

    private void a(class_4587 class_4587Var, float f, float f2, float f3, Color color) {
        float fA = !this.l.a() ? this.g.a() : this.g.a() + (8.0f * f3);
        float fA2 = this.f.a();
        float fA3 = this.e.a();
        if (this.i.a()) {
            Color color2 = Color.BLACK;
            a(class_4587Var, (f + fA) - 0.5f, (f2 - (fA2 / 2.0f)) - 0.5f, fA3 + (0.5f * 2.0f), fA2 + (0.5f * 2.0f), color2);
            a(class_4587Var, ((f - fA) - fA3) - 0.5f, (f2 - (fA2 / 2.0f)) - 0.5f, fA3 + (0.5f * 2.0f), fA2 + (0.5f * 2.0f), color2);
            a(class_4587Var, (f - (fA2 / 2.0f)) - 0.5f, ((f2 - fA) - fA3) - 0.5f, fA2 + (0.5f * 2.0f), fA3 + (0.5f * 2.0f), color2);
            a(class_4587Var, (f - (fA2 / 2.0f)) - 0.5f, (f2 + fA) - 0.5f, fA2 + (0.5f * 2.0f), fA3 + (0.5f * 2.0f), color2);
            if (this.j.a()) {
                a(class_4587Var, (f - (2.0f / 2.0f)) - 0.5f, (f2 - (2.0f / 2.0f)) - 0.5f, 2.0f + (0.5f * 2.0f), 2.0f + (0.5f * 2.0f), color2);
            }
        }
        a(class_4587Var, f + fA, f2 - (fA2 / 2.0f), fA3, fA2, color);
        a(class_4587Var, (f - fA) - fA3, f2 - (fA2 / 2.0f), fA3, fA2, color);
        a(class_4587Var, f - (fA2 / 2.0f), (f2 - fA) - fA3, fA2, fA3, color);
        a(class_4587Var, f - (fA2 / 2.0f), f2 + fA, fA2, fA3, color);
        if (this.j.a()) {
            a(class_4587Var, f - (2.0f / 2.0f), f2 - (2.0f / 2.0f), 2.0f, 2.0f, color);
        }
    }

    private void a(class_4587 class_4587Var, float f, float f2, float f3, float f4, Color color) {
        float f5 = f + f3;
        float f6 = f2 + f4;
        float red = color.getRed() / 255.0f;
        float green = color.getGreen() / 255.0f;
        float blue = color.getBlue() / 255.0f;
        float alpha = color.getAlpha() / 255.0f;
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f6, 0.0f).method_22915(red, green, blue, alpha);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f5, f6, 0.0f).method_22915(red, green, blue, alpha);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f5, f2, 0.0f).method_22915(red, green, blue, alpha);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, 0.0f).method_22915(red, green, blue, alpha);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.disableBlend();
    }

    private boolean n() {
        return (c.field_1765 == null || c.field_1765.method_17783() != class_239.class_240.field_1331) ? Bool.from(0) : c.field_1765.method_17782() instanceof class_1309;
    }

    private Color o() {
        if (this.n.a()) {
            return ModuleRegistry.CLIENT_COLOR.n();
        }
        return this.o.a();
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
