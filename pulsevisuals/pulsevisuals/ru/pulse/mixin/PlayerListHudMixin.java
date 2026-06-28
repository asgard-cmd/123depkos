package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_1921;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_355;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pulse.render.icons.IconTextureRegistry;
import pulse.player.PlayerListCache;
import pulse.modules.utilities.StreamerMode;
import pulse.module.ModuleRegistry;

@Mixin({class_355.class})
public class PlayerListHudMixin {

    @Shadow
    @Final
    private class_310 field_2155;

    @Shadow
    private class_2561 field_2153;

    @Unique
    private static final int ICON_SIZE = 8;

    @Unique
    private static final int ICON_PADDING = 2;

    @Redirect(method = {"method_1919"}, at = @At(value = "FIELD", target = "Lnet/minecraft/class_355;field_2153:Lnet/minecraft/class_2561;", opcode = 180))
    private class_2561 getModifiedHeader(class_355 class_355Var) {
        StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
        if (streamerMode.k() && streamerMode.hideServerNumber.k().booleanValue() && this.field_2153 != null) {
            String string = this.field_2153.getString();
            if (string.contains("Анархия-")) {
                try {
                    class_310 class_310VarMethod_1551 = class_310.method_1551();
                    return class_2561.class_2562.method_10877(class_2561.class_2562.method_10867(this.field_2153, class_310VarMethod_1551.method_1562().method_29091()).replaceAll("Анархия-\\d+", "Анархия-***"), class_310VarMethod_1551.method_1562().method_29091());
                } catch (Exception e) {
                    return class_2561.method_43470(string.replaceAll("Анархия-\\d+", "Анархия-***"));
                }
            }
        }
        return this.field_2153;
    }

    @Redirect(method = {"method_1919"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_332;method_27535(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;III)I"))
    private int redirectDrawTextWithShadow(class_332 class_332Var, class_327 class_327Var, class_2561 class_2561Var, int i, int i2, int i3) {
        String strExtractPlayerNameFromText = extractPlayerNameFromText(class_2561Var.getString());
        if (strExtractPlayerNameFromText == null || !PlayerListCache.c().a(strExtractPlayerNameFromText)) {
            return class_332Var.method_27535(class_327Var, class_2561Var, i, i2, i3);
        }
        renderIcon(class_332Var, i, i2);
        return class_332Var.method_27535(class_327Var, class_2561Var, i + ICON_SIZE + ICON_PADDING, i2, i3);
    }

    @Unique
    private String extractPlayerNameFromText(String str) {
        if (str == null || str.isEmpty() || this.field_2155.field_1724 == null || this.field_2155.field_1724.field_3944 == null) {
            return null;
        }
        for (class_640 class_640Var : this.field_2155.field_1724.field_3944.method_45732().stream().toList()) {
            if (class_640Var.method_2966() != null && class_640Var.method_2966().getName() != null) {
                String name = class_640Var.method_2966().getName();
                if (str.contains(name)) {
                    return name;
                }
            }
        }
        return null;
    }

    @Unique
    private void renderIcon(class_332 class_332Var, int i, int i2) {
        class_2960 class_2960Var = IconTextureRegistry.get(IconTextureRegistry.LOGO);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53879);
        RenderSystem.setShaderTexture(0, class_2960Var);
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
        class_332Var.method_25290(class_1921::method_62277, class_2960Var, i, i2, 0.0f, 0.0f, ICON_SIZE, ICON_SIZE, ICON_SIZE, ICON_SIZE);
        RenderSystem.disableBlend();
    }
}
