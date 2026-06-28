package ru.pulse.mixin;

import net.minecraft.class_2561;
import net.minecraft.class_266;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pulse.modules.utilities.StreamerMode;
import pulse.client.MinecraftContext;
import pulse.module.ModuleRegistry;

@Mixin({class_329.class})
public class ScoreboardMixin implements MinecraftContext {
    @Redirect(method = {"method_1757"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_266;method_1114()Lnet/minecraft/class_2561;"))
    private class_2561 hideScoreboardTitle(class_266 class_266Var) {
        StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
        if (streamerMode.k() && streamerMode.hideServerNumber.k().booleanValue()) {
            if (c == null || c.method_1558() == null) {
                return class_2561.method_43470("pulsevisuals.pro");
            }
            if (!c.method_1558().field_3761.toLowerCase().contains("holyworld")) {
                return class_2561.method_43470("pulsevisuals.pro");
            }
        }
        return class_266Var.method_1114();
    }
}
