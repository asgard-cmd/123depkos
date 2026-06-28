package ru.pulse.mixin;

import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.class_340;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.utilities.StreamerMode;
import pulse.module.ModuleRegistry;

@Mixin({class_340.class})
public class DebugHudMixin {
    @Inject(method = {"method_1835"}, at = {@At("RETURN")}, cancellable = true)
    private void hideLeftCoordinates(CallbackInfoReturnable<List<String>> callbackInfoReturnable) {
        StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
        if (streamerMode.k() && streamerMode.hideDebugInfo.a()) {
            callbackInfoReturnable.setReturnValue((List) ((List) callbackInfoReturnable.getReturnValue()).stream().filter(str -> {
                return (str.contains("XYZ:") || str.contains("Block:") || str.contains("Chunk:") || str.contains("Facing:")) ? false : true;
            }).collect(Collectors.toList()));
        }
    }

    @Inject(method = {"method_1839"}, at = {@At("RETURN")}, cancellable = true)
    private void hideRightCoordinates(CallbackInfoReturnable<List<String>> callbackInfoReturnable) {
        StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
        if (streamerMode.k() && streamerMode.hideDebugInfo.a()) {
            callbackInfoReturnable.setReturnValue((List) ((List) callbackInfoReturnable.getReturnValue()).stream().filter(str -> {
                return (str.contains("Targeted Block:") || str.contains("Targeted Fluid:") || str.contains("Targeted Entity")) ? false : true;
            }).collect(Collectors.toList()));
        }
    }
}
