package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_10017;
import net.minecraft.class_10055;
import net.minecraft.class_10142;
import net.minecraft.class_1297;
import net.minecraft.class_2561;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_897;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.config.ConfigState;
import pulse.render.icons.IconTextureRegistry;
import pulse.player.PlayerListCache;

@Mixin({class_897.class})
public abstract class EntityRendererMixin<ConfigTextDialog extends class_1297, ConfigBoundsDialog extends class_10017> {

    @Unique
    private static final int ICON_SIZE = 8;

    @Unique
    private static final int ICON_PADDING = 2;

    @Unique
    private static final int BACKGROUND_HEIGHT = 9;

    @Unique
    private static final float BG_Z = 0.0f;

    @Unique
    private static final float ICON_Z = 0.0f;

    @Unique
    private static final float SEE_THROUGH_ALPHA = 0.1254902f;

    @Unique
    private static final float SNEAK_DARKEN = 0.5f;

    @Unique
    private boolean shouldRenderIcon = false;

    @Unique
    private boolean isRenderingName = false;

    @Unique
    private int yOffset = 0;

    @Unique
    private float textWidth = 0.0f;

    @Unique
    private boolean isEntitySneaking = false;

    @Unique
    private boolean isSeeThroughMode = false;

    @Shadow
    public abstract class_327 method_3932();

    @Inject(method = {"method_3926"}, at = {@At("HEAD")})
    private void onLabelStart(ConfigBoundsDialog configboundsdialog, class_2561 class_2561Var, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        this.shouldRenderIcon = false;
        this.isRenderingName = false;
        this.isEntitySneaking = ((class_10017) configboundsdialog).field_53334;
        this.isSeeThroughMode = !this.isEntitySneaking;
        this.yOffset = "deadmau5".equals(class_2561Var.getString()) ? -10 : 0;
        this.isRenderingName = true;
        if (configboundsdialog instanceof class_10055) {
            class_10055 class_10055Var = (class_10055) configboundsdialog;
            if (class_10055Var.field_53529 != null && PlayerListCache.c().a(class_10055Var.field_53529) && class_2561Var.getString().contains(class_10055Var.field_53529)) {
                this.shouldRenderIcon = true;
            }
        }
        this.textWidth = method_3932().method_27525(class_2561Var);
    }

    @Unique
    private float shiftedX(float f) {
        return (this.shouldRenderIcon && this.isRenderingName) ? f + 5.0f : f;
    }

    @ModifyArg(method = {"method_3926"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)I", ordinal = EventPriority.MEDIUM), index = ConfigState.a)
    private float shiftTextFirst(float f) {
        return shiftedX(f);
    }

    @ModifyArg(method = {"method_3926"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)I", ordinal = ConfigState.a), index = ConfigState.a)
    private float shiftTextSecond(float f) {
        return shiftedX(f);
    }

    @Unique
    private int maybeKillBackground(int i) {
        if (this.shouldRenderIcon && this.isRenderingName) {
            return 0;
        }
        return i;
    }

    @ModifyArg(method = {"method_3926"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)I", ordinal = EventPriority.MEDIUM), index = ICON_SIZE)
    private int killBgFirst(int i) {
        return maybeKillBackground(i);
    }

    @ModifyArg(method = {"method_3926"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)I", ordinal = ConfigState.a), index = ICON_SIZE)
    private int killBgSecond(int i) {
        return maybeKillBackground(i);
    }

    @Inject(method = {"method_3926"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_327;method_27522(Lnet/minecraft/class_2561;FFIZLorg/joml/Matrix4f;Lnet/minecraft/class_4597;Lnet/minecraft/class_327$class_6415;II)I", ordinal = EventPriority.MEDIUM)})
    private void renderCustomBackgroundAndIcon(ConfigBoundsDialog configboundsdialog, class_2561 class_2561Var, class_4587 class_4587Var, class_4597 class_4597Var, int i, CallbackInfo callbackInfo) {
        if (this.shouldRenderIcon && this.isRenderingName) {
            float f = 10.0f + this.textWidth;
            float f2 = (-f) / 2.0f;
            int iMethod_19343 = (((int) (class_310.method_1551().field_1690.method_19343(0.25f) * 255.0f)) & 255) << 24;
            Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
            RenderSystem.depthMask(false);
            try {
                renderCustomBackground(matrix4fMethod_23761, f2, f, iMethod_19343, this.isSeeThroughMode);
                float f3 = this.yOffset + SNEAK_DARKEN;
                if (this.isSeeThroughMode) {
                    renderIconTwoPass(matrix4fMethod_23761, f2, f3);
                } else {
                    renderIconSingleNormal(matrix4fMethod_23761, f2, f3);
                }
            } finally {
                RenderSystem.depthMask(true);
                RenderSystem.depthFunc(515);
                RenderSystem.enableDepthTest();
                RenderSystem.disableBlend();
                RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
    }

    @Unique
    private void renderCustomBackground(Matrix4f matrix4f, float f, float f2, int i, boolean z) {
        int i2 = (i >>> 24) & 255;
        int i3 = (i >>> 16) & 255;
        int i4 = (i >>> ICON_SIZE) & 255;
        int i5 = i & 255;
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(z ? 519 : 515);
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        float f3 = f - 1.0f;
        float f4 = f + f2 + 1.0f;
        float f5 = this.yOffset - 1;
        float f6 = this.yOffset + BACKGROUND_HEIGHT + 1;
        class_287VarMethod_60827.method_22918(matrix4f, f3, f5, 0.0f).method_1336(i3, i4, i5, i2);
        class_287VarMethod_60827.method_22918(matrix4f, f3, f6, 0.0f).method_1336(i3, i4, i5, i2);
        class_287VarMethod_60827.method_22918(matrix4f, f4, f6, 0.0f).method_1336(i3, i4, i5, i2);
        class_287VarMethod_60827.method_22918(matrix4f, f4, f5, 0.0f).method_1336(i3, i4, i5, i2);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }

    @Unique
    private void renderIconTwoPass(Matrix4f matrix4f, float f, float f2) {
        class_2960 class_2960Var = IconTextureRegistry.get(IconTextureRegistry.LOGO);
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, class_2960Var);
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(519);
        RenderSystem.defaultBlendFunc();
        drawIconQuad(matrix4f, f, f2, 1.0f, 1.0f, 1.0f, SEE_THROUGH_ALPHA);
        RenderSystem.depthFunc(515);
        drawIconQuad(matrix4f, f, f2, 1.0f, 1.0f, 1.0f, 1.0f);
    }

    @Unique
    private void renderIconSingleNormal(Matrix4f matrix4f, float f, float f2) {
        class_2960 class_2960Var = IconTextureRegistry.get(IconTextureRegistry.LOGO);
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53880);
        RenderSystem.setShaderTexture(0, class_2960Var);
        drawIconQuad(matrix4f, f, f2, SNEAK_DARKEN, SNEAK_DARKEN, SNEAK_DARKEN, 1.0f);
    }

    @Unique
    private void drawIconQuad(Matrix4f matrix4f, float f, float f2, float f3, float f4, float f5, float f6) {
        int i = (int) (f3 * 255.0f);
        int i2 = (int) (f4 * 255.0f);
        int i3 = (int) (f5 * 255.0f);
        int i4 = (int) (f6 * 255.0f);
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        class_287VarMethod_60827.method_22918(matrix4f, f, f2, 0.0f).method_22913(0.0f, 0.0f).method_1336(i, i2, i3, i4);
        class_287VarMethod_60827.method_22918(matrix4f, f, f2 + 8.0f, 0.0f).method_22913(0.0f, 1.0f).method_1336(i, i2, i3, i4);
        class_287VarMethod_60827.method_22918(matrix4f, f + 8.0f, f2 + 8.0f, 0.0f).method_22913(1.0f, 1.0f).method_1336(i, i2, i3, i4);
        class_287VarMethod_60827.method_22918(matrix4f, f + 8.0f, f2, 0.0f).method_22913(1.0f, 0.0f).method_1336(i, i2, i3, i4);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
    }
}
