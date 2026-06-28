package pulse.modules.visuals;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_10142;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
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

@ModuleInfo(a = "Block Overlay", b = "Красиво выделяет блок, на который наведен игрок", c = ModuleCategory.VISUALS)
public class BlockOverlay extends ClientModule {
    private static final String FILL_NORMAL = "Обычная";
    private static final String FILL_SHADER = "Шейдер";
    private static final String ANIMATION_NONE = "Нет";
    private static final String ANIMATION_PULSE = "Пульсация";
    private static final String ANIMATION_WAVE = "Волна";
    private static final String SHADER_NEBULA = "Небула";
    private static final String SHADER_STARS = "Звёзды";
    private static final String SHADER_WEB = "Паутина";
    private static final String SHADER_PLASMA = "Плазма";
    private final SettingGroup outlineGroup = new SettingGroup("Обводка");
    private final BooleanSetting outlineEnabled = new BooleanSetting("Обводка", true);
    private final SliderSetting lineWidth;
    private final SettingGroup fillGroup;
    private final BooleanSetting fillEnabled;
    private final ModeSetting fillType;
    private final SliderSetting fillAlpha;
    private final ModeSetting shaderType;
    private final SliderSetting shaderSpeed;
    private final SliderSetting shaderAlpha;
    private final SettingGroup animationGroup;
    private final ModeSetting animationMode;
    private final SettingGroup colorGroup;
    private final BooleanSetting useClientColor;
    private final ColorSetting customColor;

    public BlockOverlay() {
        SliderSetting sliderSetting = new SliderSetting("Толщина линий", 2.0f, 1.0f, 5.0f, 0.5f);
        BooleanSetting booleanSetting = this.outlineEnabled;
        Objects.requireNonNull(booleanSetting);
        this.lineWidth = sliderSetting.a(booleanSetting::a);
        this.fillGroup = new SettingGroup("Заливка");
        this.fillEnabled = new BooleanSetting("Заливка", true);
        ModeSetting modeSetting = new ModeSetting("Тип заливки", new String[]{FILL_NORMAL, FILL_SHADER}, FILL_NORMAL);
        BooleanSetting booleanSetting2 = this.fillEnabled;
        Objects.requireNonNull(booleanSetting2);
        this.fillType = modeSetting.a(booleanSetting2::a);
        this.fillAlpha = new SliderSetting("Прозрачность заливки", 0.3f, 0.1f, 1.0f, 0.05f).a(() -> {
            return Boolean.valueOf(this.fillEnabled.a() && this.fillType.b(FILL_NORMAL));
        });
        this.shaderType = new ModeSetting(FILL_SHADER, new String[]{SHADER_NEBULA, SHADER_STARS, SHADER_WEB, SHADER_PLASMA}, SHADER_NEBULA).a(() -> {
            return Boolean.valueOf(this.fillEnabled.a() && this.fillType.b(FILL_SHADER));
        });
        this.shaderSpeed = new SliderSetting("Скорость анимации", 1.0f, 0.1f, 3.0f, 0.1f).a(() -> {
            return Boolean.valueOf(this.fillEnabled.a() && this.fillType.b(FILL_SHADER));
        });
        this.shaderAlpha = new SliderSetting("Прозрачность", 1.0f, 0.1f, 1.0f, 0.05f).a(() -> {
            return Boolean.valueOf(this.fillEnabled.a() && this.fillType.b(FILL_SHADER));
        });
        this.animationGroup = new SettingGroup("Анимация");
        this.animationMode = new ModeSetting("Режим анимации", new String[]{ANIMATION_NONE, ANIMATION_PULSE, ANIMATION_WAVE}, ANIMATION_NONE);
        this.colorGroup = new SettingGroup("Цвет");
        this.useClientColor = new BooleanSetting("Цвет клиента", true);
        this.customColor = new ColorSetting("Кастомный цвет", Color.WHITE).a(() -> {
            return Boolean.valueOf(!this.useClientColor.a());
        });
    }

    @EventHandler
    public void onBlockOutline(BlockOutlineEvent blockOutlineEvent) {
        blockOutlineEvent.b();
        class_2680 class_2680VarBlockState = blockOutlineEvent.blockState();
        if (class_2680VarBlockState.method_26215()) {
            return;
        }
        class_238 class_238VarMethod_989 = class_2680VarBlockState.method_26218(c.field_1687, blockOutlineEvent.blockPos()).method_1107().method_989(((double) blockOutlineEvent.blockPos().method_10263()) - blockOutlineEvent.cameraX(), ((double) blockOutlineEvent.blockPos().method_10264()) - blockOutlineEvent.cameraY(), ((double) blockOutlineEvent.blockPos().method_10260()) - blockOutlineEvent.cameraZ());
        renderOverlay(blockOutlineEvent.matrices(), applyPrimaryAnimation(class_238VarMethod_989), overlayColor());
        if (this.animationMode.b(ANIMATION_WAVE)) {
            renderWave(blockOutlineEvent.matrices(), class_238VarMethod_989, overlayColor());
        }
    }

    private class_238 applyPrimaryAnimation(class_238 class_238Var) {
        return !this.animationMode.b(ANIMATION_PULSE) ? class_238Var : scaleBox(class_238Var, 1.0f + (((float) ((Math.sin(System.currentTimeMillis() / 260.0d) + 1.0d) * 0.5d)) * 0.04f));
    }

    private void renderOverlay(class_4587 class_4587Var, class_238 class_238Var, Color color) {
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
        RenderSystem.depthMask(false);
        RenderSystem.depthFunc(519);
        if (this.fillEnabled.a()) {
            drawFill(class_4587Var, class_238Var, color);
        }
        if (this.outlineEnabled.a()) {
            drawOutline(class_4587Var, class_238Var, color, 1.0f, this.lineWidth.a());
        }
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    private void renderWave(class_4587 class_4587Var, class_238 class_238Var, Color color) {
        float fCurrentTimeMillis = (System.currentTimeMillis() % 1000) / 1000.0f;
        class_238 class_238VarScaleBox = scaleBox(class_238Var, 1.0f + (fCurrentTimeMillis * 0.18f));
        class_4587Var.method_22903();
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.depthFunc(519);
        drawOutline(class_4587Var, class_238VarScaleBox, color, 1.0f - fCurrentTimeMillis, Math.max(1.0f, this.lineWidth.a() - 0.5f));
        RenderSystem.depthFunc(515);
        RenderSystem.disableBlend();
        class_4587Var.method_22909();
    }

    private void drawOutline(class_4587 class_4587Var, class_238 class_238Var, Color color, float f, float f2) {
        GL11.glEnable(2848);
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.lineWidth(f2);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_29344, class_290.field_1576);
        addBoxLines(class_287VarMethod_60827, class_4587Var.method_23760().method_23761(), class_238Var, color, f);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.lineWidth(1.0f);
        GL11.glDisable(2848);
    }

    private void drawFill(class_4587 class_4587Var, class_238 class_238Var, Color color) {
        RenderSystem.setShader(class_10142.field_53876);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        if (this.fillType.b(FILL_SHADER)) {
            addShaderBoxQuads(class_287VarMethod_60827, matrix4fMethod_23761, class_238Var, this.shaderAlpha.a());
        } else {
            addBoxQuads(class_287VarMethod_60827, matrix4fMethod_23761, class_238Var, color, this.fillAlpha.a());
        }
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    private Color overlayColor() {
        return this.useClientColor.a() ? ModuleRegistry.CLIENT_COLOR.n() : this.customColor.a();
    }

    private Color shaderColor(float f, float f2, float f3, float f4) {
        float fCurrentTimeMillis = ((System.currentTimeMillis() % 100000) / 1000.0f) * this.shaderSpeed.a();
        String strD = this.shaderType.d();
        if (SHADER_STARS.equals(strD)) {
            int iRound = 90 + Math.round(((float) ((Math.sin((f * 7.0f) + (f2 * 11.0f) + (f3 * 13.0f) + (fCurrentTimeMillis * 4.0f)) + 1.0d) * 0.5d)) * 165.0f);
            return new Color(iRound, iRound, 255, Math.round(f4 * 255.0f));
        }
        if (!SHADER_WEB.equals(strD)) {
            return SHADER_PLASMA.equals(strD) ? withAlpha(Color.getHSBColor(wrap((((float) (Math.sin((f * 2.4f) + fCurrentTimeMillis) + Math.cos((f3 * 2.8f) - fCurrentTimeMillis))) * 0.12f) + (fCurrentTimeMillis * 0.08f)), 0.9f, 1.0f), f4) : withAlpha(Color.getHSBColor(wrap(0.64f + (((float) Math.sin(((f + f2 + f3) * 1.7f) + fCurrentTimeMillis)) * 0.08f) + (fCurrentTimeMillis * 0.03f)), 0.75f, 1.0f), f4);
        }
        int iRound2 = 170 + Math.round(Math.abs((float) Math.sin(((f + f3) * 8.0f) + (fCurrentTimeMillis * 2.0f))) * 85.0f);
        return new Color(iRound2, iRound2, iRound2, Math.round(f4 * 255.0f));
    }

    private static class_238 scaleBox(class_238 class_238Var, float f) {
        class_243 class_243VarMethod_1005 = class_238Var.method_1005();
        double d = (class_238Var.field_1320 - class_238Var.field_1323) * 0.5d * ((double) f);
        double d2 = (class_238Var.field_1325 - class_238Var.field_1322) * 0.5d * ((double) f);
        double d3 = (class_238Var.field_1324 - class_238Var.field_1321) * 0.5d * ((double) f);
        return new class_238(class_243VarMethod_1005.field_1352 - d, class_243VarMethod_1005.field_1351 - d2, class_243VarMethod_1005.field_1350 - d3, class_243VarMethod_1005.field_1352 + d, class_243VarMethod_1005.field_1351 + d2, class_243VarMethod_1005.field_1350 + d3);
    }

    private static void addBoxLines(class_287 class_287Var, Matrix4f matrix4f, class_238 class_238Var, Color color, float f) {
        float f2 = (float) class_238Var.field_1323;
        float f3 = (float) class_238Var.field_1322;
        float f4 = (float) class_238Var.field_1321;
        float f5 = (float) class_238Var.field_1320;
        float f6 = (float) class_238Var.field_1325;
        float f7 = (float) class_238Var.field_1324;
        line(class_287Var, matrix4f, f2, f3, f4, f5, f3, f4, color, f);
        line(class_287Var, matrix4f, f2, f3, f4, f2, f6, f4, color, f);
        line(class_287Var, matrix4f, f2, f3, f4, f2, f3, f7, color, f);
        line(class_287Var, matrix4f, f5, f6, f7, f2, f6, f7, color, f);
        line(class_287Var, matrix4f, f5, f6, f7, f5, f3, f7, color, f);
        line(class_287Var, matrix4f, f5, f6, f7, f5, f6, f4, color, f);
        line(class_287Var, matrix4f, f2, f6, f4, f5, f6, f4, color, f);
        line(class_287Var, matrix4f, f5, f3, f4, f5, f3, f7, color, f);
        line(class_287Var, matrix4f, f2, f3, f7, f5, f3, f7, color, f);
        line(class_287Var, matrix4f, f2, f6, f7, f2, f6, f4, color, f);
        line(class_287Var, matrix4f, f2, f6, f7, f2, f3, f7, color, f);
        line(class_287Var, matrix4f, f5, f6, f4, f5, f3, f4, color, f);
    }

    private static void addBoxQuads(class_287 class_287Var, Matrix4f matrix4f, class_238 class_238Var, Color color, float f) {
        float f2 = (float) class_238Var.field_1323;
        float f3 = (float) class_238Var.field_1322;
        float f4 = (float) class_238Var.field_1321;
        float f5 = (float) class_238Var.field_1320;
        float f6 = (float) class_238Var.field_1325;
        float f7 = (float) class_238Var.field_1324;
        quad(class_287Var, matrix4f, color, f, f2, f3, f7, f5, f3, f7, f5, f6, f7, f2, f6, f7);
        quad(class_287Var, matrix4f, color, f, f2, f6, f4, f5, f6, f4, f5, f3, f4, f2, f3, f4);
        quad(class_287Var, matrix4f, color, f, f2, f3, f4, f2, f3, f7, f2, f6, f7, f2, f6, f4);
        quad(class_287Var, matrix4f, color, f, f5, f6, f4, f5, f6, f7, f5, f3, f7, f5, f3, f4);
        quad(class_287Var, matrix4f, color, f, f2, f6, f4, f2, f6, f7, f5, f6, f7, f5, f6, f4);
        quad(class_287Var, matrix4f, color, f, f5, f3, f4, f5, f3, f7, f2, f3, f7, f2, f3, f4);
    }

    private void addShaderBoxQuads(class_287 class_287Var, Matrix4f matrix4f, class_238 class_238Var, float f) {
        float f2 = (float) class_238Var.field_1323;
        float f3 = (float) class_238Var.field_1322;
        float f4 = (float) class_238Var.field_1321;
        float f5 = (float) class_238Var.field_1320;
        float f6 = (float) class_238Var.field_1325;
        float f7 = (float) class_238Var.field_1324;
        shaderQuad(class_287Var, matrix4f, f, f2, f3, f7, f5, f3, f7, f5, f6, f7, f2, f6, f7);
        shaderQuad(class_287Var, matrix4f, f, f2, f6, f4, f5, f6, f4, f5, f3, f4, f2, f3, f4);
        shaderQuad(class_287Var, matrix4f, f, f2, f3, f4, f2, f3, f7, f2, f6, f7, f2, f6, f4);
        shaderQuad(class_287Var, matrix4f, f, f5, f6, f4, f5, f6, f7, f5, f3, f7, f5, f3, f4);
        shaderQuad(class_287Var, matrix4f, f, f2, f6, f4, f2, f6, f7, f5, f6, f7, f5, f6, f4);
        shaderQuad(class_287Var, matrix4f, f, f5, f3, f4, f5, f3, f7, f2, f3, f7, f2, f3, f4);
    }

    private static void line(class_287 class_287Var, Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, float f6, Color color, float f7) {
        vertex(class_287Var, matrix4f, f, f2, f3, color, f7);
        vertex(class_287Var, matrix4f, f4, f5, f6, color, f7);
    }

    private static void quad(class_287 class_287Var, Matrix4f matrix4f, Color color, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        vertex(class_287Var, matrix4f, f2, f3, f4, color, f);
        vertex(class_287Var, matrix4f, f5, f6, f7, color, f);
        vertex(class_287Var, matrix4f, f8, f9, f10, color, f);
        vertex(class_287Var, matrix4f, f11, f12, f13, color, f);
    }

    private void shaderQuad(class_287 class_287Var, Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13) {
        vertex(class_287Var, matrix4f, f2, f3, f4, shaderColor(f2, f3, f4, f), f);
        vertex(class_287Var, matrix4f, f5, f6, f7, shaderColor(f5, f6, f7, f), f);
        vertex(class_287Var, matrix4f, f8, f9, f10, shaderColor(f8, f9, f10, f), f);
        vertex(class_287Var, matrix4f, f11, f12, f13, shaderColor(f11, f12, f13, f), f);
    }

    private static void vertex(class_287 class_287Var, Matrix4f matrix4f, float f, float f2, float f3, Color color, float f4) {
        class_287Var.method_22918(matrix4f, f, f2, f3).method_22915(color.getRed() / 255.0f, color.getGreen() / 255.0f, color.getBlue() / 255.0f, (color.getAlpha() / 255.0f) * f4);
    }

    private static Color withAlpha(Color color, float f) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.round(f * 255.0f));
    }

    private static float wrap(float f) {
        float f2 = f % 1.0f;
        return f2 < 0.0f ? f2 + 1.0f : f2;
    }
}
