package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_10142;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_898;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.modules.visuals.HitboxCustomizer;
import pulse.module.ModuleRegistry;

@Mixin({class_898.class})
public class EntityHitboxMixin {
    @Inject(method = {"method_3956"}, at = {@At("HEAD")}, cancellable = true)
    private static void renderCustomHitbox(class_4587 class_4587Var, class_4588 class_4588Var, class_1297 class_1297Var, float f, float f2, float f3, float f4, CallbackInfo callbackInfo) {
        HitboxCustomizer hitboxCustomizer = ModuleRegistry.HITBOX_CUSTOMIZER;
        if (hitboxCustomizer.k()) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551.field_1724 == null || !class_310VarMethod_1551.field_1724.method_6059(class_1294.field_5919)) {
                class_238 class_238VarMethod_989 = class_1297Var.method_5829().method_989(-class_1297Var.method_23317(), -class_1297Var.method_23318(), -class_1297Var.method_23321());
                if (hitboxCustomizer.o()) {
                    renderFilledBox(class_4587Var, class_238VarMethod_989, hitboxCustomizer);
                }
                renderHitboxOutline(class_4587Var, class_4588Var, class_238VarMethod_989, hitboxCustomizer);
                if (hitboxCustomizer.n() && (class_1297Var instanceof class_1309)) {
                    renderEyeLine(class_4587Var, class_4588Var, class_1297Var, f, hitboxCustomizer);
                }
                callbackInfo.cancel();
            }
        }
    }

    private static void renderFilledBox(class_4587 class_4587Var, class_238 class_238Var, HitboxCustomizer hitboxCustomizer) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShader(class_10142.field_53876);
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.disableCull();
        class_287 class_287VarMethod_60827 = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
        Color colorP = hitboxCustomizer.p();
        int red = colorP.getRed();
        int green = colorP.getGreen();
        int blue = colorP.getBlue();
        Matrix4f matrix4fMethod_23761 = class_4587Var.method_23760().method_23761();
        float f = (float) class_238Var.field_1323;
        float f2 = (float) class_238Var.field_1322;
        float f3 = (float) class_238Var.field_1321;
        float f4 = (float) class_238Var.field_1320;
        float f5 = (float) class_238Var.field_1325;
        float f6 = (float) class_238Var.field_1324;
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f2, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f6).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f4, f5, f3).method_1336(red, green, blue, 64);
        class_287VarMethod_60827.method_22918(matrix4fMethod_23761, f, f5, f3).method_1336(red, green, blue, 64);
        class_286.method_43433(class_287VarMethod_60827.method_60800());
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    private static void renderHitboxOutline(class_4587 class_4587Var, class_4588 class_4588Var, class_238 class_238Var, HitboxCustomizer hitboxCustomizer) {
        if (hitboxCustomizer.q()) {
            renderCornerOutline(class_4587Var, class_4588Var, class_238Var, hitboxCustomizer);
        } else {
            renderFullOutline(class_4587Var, class_4588Var, class_238Var, hitboxCustomizer);
        }
    }

    private static void renderFullOutline(class_4587 class_4587Var, class_4588 class_4588Var, class_238 class_238Var, HitboxCustomizer hitboxCustomizer) {
        class_4587.class_4665 class_4665VarMethod_23760 = class_4587Var.method_23760();
        Color colorP = hitboxCustomizer.p();
        float red = colorP.getRed() / 255.0f;
        float green = colorP.getGreen() / 255.0f;
        float blue = colorP.getBlue() / 255.0f;
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1322, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1320, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1321).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_238Var.field_1323, (float) class_238Var.field_1325, (float) class_238Var.field_1324).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
    }

    private static void renderCornerOutline(class_4587 class_4587Var, class_4588 class_4588Var, class_238 class_238Var, HitboxCustomizer hitboxCustomizer) {
        class_4587.class_4665 class_4665VarMethod_23760 = class_4587Var.method_23760();
        Color colorP = hitboxCustomizer.p();
        float red = colorP.getRed() / 255.0f;
        float green = colorP.getGreen() / 255.0f;
        float blue = colorP.getBlue() / 255.0f;
        float fR = hitboxCustomizer.r();
        float f = (float) class_238Var.field_1323;
        float f2 = (float) class_238Var.field_1322;
        float f3 = (float) class_238Var.field_1321;
        float f4 = (float) class_238Var.field_1320;
        float f5 = (float) class_238Var.field_1325;
        float f6 = (float) class_238Var.field_1324;
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f + fR, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2 + fR, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f3 + fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4 - fR, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2 + fR, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f3 + fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f + fR, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5 - fR, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f3 + fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4 - fR, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5 - fR, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f3).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f3 + fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, 1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f + fR, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2 + fR, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f2, f6 - fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4 - fR, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2 + fR, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f2, f6 - fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f + fR, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5 - fR, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f, f5, f6 - fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4 - fR, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, -1.0f, 0.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5 - fR, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, -1.0f, 0.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f6).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
        class_4588Var.method_56824(class_4665VarMethod_23760, f4, f5, f6 - fR).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, 0.0f, 0.0f, -1.0f);
    }

    private static void renderEyeLine(class_4587 class_4587Var, class_4588 class_4588Var, class_1297 class_1297Var, float f, HitboxCustomizer hitboxCustomizer) {
        class_4587.class_4665 class_4665VarMethod_23760 = class_4587Var.method_23760();
        class_243 class_243Var = new class_243(0.0d, class_1297Var.method_18381(class_1297Var.method_18376()), 0.0d);
        class_243 class_243VarMethod_5828 = class_1297Var.method_5828(f);
        class_243 class_243VarMethod_1019 = class_243Var.method_1019(class_243VarMethod_5828.method_1021(2.0d));
        Color colorP = hitboxCustomizer.p();
        float red = colorP.getRed() / 255.0f;
        float green = colorP.getGreen() / 255.0f;
        float blue = colorP.getBlue() / 255.0f;
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_243Var.field_1352, (float) class_243Var.field_1351, (float) class_243Var.field_1350).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, (float) class_243VarMethod_5828.field_1352, (float) class_243VarMethod_5828.field_1351, (float) class_243VarMethod_5828.field_1350);
        class_4588Var.method_56824(class_4665VarMethod_23760, (float) class_243VarMethod_1019.field_1352, (float) class_243VarMethod_1019.field_1351, (float) class_243VarMethod_1019.field_1350).method_22915(red, green, blue, 1.0f).method_60831(class_4665VarMethod_23760, (float) class_243VarMethod_5828.field_1352, (float) class_243VarMethod_5828.field_1351, (float) class_243VarMethod_5828.field_1350);
    }
}
