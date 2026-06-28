package ru.pulse.mixin;

import java.awt.Color;
import net.minecraft.class_10197;
import net.minecraft.class_2960;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pulse.render.ArmorRenderState;
import pulse.util.ColorUtils;
import pulse.modules.visuals.HitColor;
import pulse.module.ModuleRegistry;
import ru.pulse.Pulse;

@Mixin({class_10197.class})
public class EquipmentRendererMixin {

    @Unique
    private static final class_2960 HIT_COLOR_TEXTURE = class_2960.method_60655(Pulse.CLIENT_NAME, "textures/misc/white.png");

    @ModifyArg(method = {"method_64078"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_3879;method_62100(Lnet/minecraft/class_4587;Lnet/minecraft/class_4588;III)V"), index = 4)
    private int modifyArmorColor(int i) {
        HitColor hitColor = ModuleRegistry.HIT_COLOR;
        if (hitColor == null || !hitColor.o() || !hitColor.p() || !ArmorRenderState.a()) {
            return i;
        }
        Color colorN = hitColor.n();
        return ColorUtils.a(colorN.getRed(), colorN.getGreen(), colorN.getBlue(), 255);
    }
}
