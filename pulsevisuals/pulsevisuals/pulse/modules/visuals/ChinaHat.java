package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_10142;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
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
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "China Hat", b = "Draws a cone hat above players.", c = ModuleCategory.VISUALS)
public class ChinaHat extends ClientModule {
    private static final int SEGMENTS = 90;
    private final SliderSetting height = new SliderSetting("Height", 0.3f, 0.1f, 0.6f, 0.05f);
    private final SliderSetting radius = new SliderSetting("Radius", 0.5f, 0.1f, 1.0f, 0.05f);
    private final BooleanSetting followSneaking = new BooleanSetting("Follow Sneaking", true);
    private final SettingGroup colorGroup = new SettingGroup("Color");
    private final BooleanSetting useClientColor = new BooleanSetting("Use Client Color", true);
    private final ColorSetting color = new ColorSetting("Custom Color", new Color(120, 80, 255)).a(() -> {
        return Boolean.valueOf(!this.useClientColor.a());
    });

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
        if (c.field_1724 == null || c.field_1687 == null || c.field_1773 == null) {
            return;
        }
        class_4587 class_4587VarA = worldRenderEvent.a();
        class_243 class_243VarMethod_19326 = c.field_1773.method_19418().method_19326();
        class_4587VarA.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(false);
        for (class_746 class_746Var : c.field_1687.method_18456()) {
            if (!class_746Var.method_5767() && (class_746Var != c.field_1724 || !c.field_1690.method_31044().method_31034())) {
                renderHat(class_4587VarA, class_243VarMethod_19326, class_746Var, worldRenderEvent.b());
            }
        }
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        class_4587VarA.method_22909();
    }

    private void renderHat(class_4587 class_4587Var, class_243 class_243Var, class_1657 class_1657Var, float f) {
        double dMethod_16436 = class_3532.method_16436(f, class_1657Var.field_6014, class_1657Var.method_23317()) - class_243Var.field_1352;
        double dMethod_164362 = (class_3532.method_16436(f, class_1657Var.field_6036, class_1657Var.method_23318()) - class_243Var.field_1351) + ((double) class_1657Var.method_17682()) + 0.05d;
        double dMethod_164363 = class_3532.method_16436(f, class_1657Var.field_5969, class_1657Var.method_23321()) - class_243Var.field_1350;
        if (this.followSneaking.a() && class_1657Var.method_5715()) {
            dMethod_164362 -= 0.18d;
        }
        float fA = this.radius.a();
        float fA2 = this.height.a();
        Color colorN = n();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27379, class_290.field_1576);
        for (int i = 0; i < SEGMENTS; i++) {
            float f2 = i / 90.0f;
            float f3 = (i + 1) / 90.0f;
            double d = ((double) f2) * 3.141592653589793d * 2.0d;
            double d2 = ((double) f3) * 3.141592653589793d * 2.0d;
            Color colorA = a(colorN, f2);
            vertex(class_287VarMethod_60827, matrix4fMethod_23761, dMethod_16436, dMethod_164362 + ((double) fA2), dMethod_164363, colorA, 0.55f);
            vertex(class_287VarMethod_60827, matrix4fMethod_23761, dMethod_16436 + (Math.cos(d) * ((double) fA)), dMethod_164362, dMethod_164363 + (Math.sin(d) * ((double) fA)), colorA, 0.28f);
            vertex(class_287VarMethod_60827, matrix4fMethod_23761, dMethod_16436 + (Math.cos(d2) * ((double) fA)), dMethod_164362, dMethod_164363 + (Math.sin(d2) * ((double) fA)), a(colorN, f3), 0.28f);
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.lineWidth(2.0f);
        class_287 class_287VarMethod_608272 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        for (int i2 = 0; i2 < SEGMENTS; i2++) {
            float f4 = i2 / 90.0f;
            float f5 = (i2 + 1) / 90.0f;
            double d3 = ((double) f4) * 3.141592653589793d * 2.0d;
            double d4 = ((double) f5) * 3.141592653589793d * 2.0d;
            vertex(class_287VarMethod_608272, matrix4fMethod_23761, dMethod_16436 + (Math.cos(d3) * ((double) fA)), dMethod_164362, dMethod_164363 + (Math.sin(d3) * ((double) fA)), a(colorN, f4), 0.95f);
            vertex(class_287VarMethod_608272, matrix4fMethod_23761, dMethod_16436 + (Math.cos(d4) * ((double) fA)), dMethod_164362, dMethod_164363 + (Math.sin(d4) * ((double) fA)), a(colorN, f5), 0.95f);
        }
        class_286.method_43433(class_287VarMethod_608272.method_60800());
        RenderSystem.lineWidth(1.0f);
    }

    private Color n() {
        return this.useClientColor.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.color.a();
    }

    private Color a(Color color, float f) {
        float[] fArrRGBtoHSB = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), (float[]) null);
        fArrRGBtoHSB[0] = (fArrRGBtoHSB[0] + (((float) Math.sin(((double) f) * 3.141592653589793d)) * 0.08f)) % 1.0f;
        if (fArrRGBtoHSB[0] < 0.0f) {
            fArrRGBtoHSB[0] = fArrRGBtoHSB[0] + 1.0f;
        }
        return Color.getHSBColor(fArrRGBtoHSB[0], fArrRGBtoHSB[1], fArrRGBtoHSB[2]);
    }

    private static void vertex(class_287 class_287Var, Matrix4f matrix4f, double d, double d2, double d3, Color color, float f) {
        class_287Var.method_22918(matrix4f, (float) d, (float) d2, (float) d3).method_22915(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, f);
    }
}
