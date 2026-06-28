package ru.pulse.mixin;

import net.minecraft.class_442;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.pulse.Pulse;

@Mixin({class_442.class})
public class TitleScreenMixin {
    @Inject(method = {"method_25426"}, at = {@At("TAIL")})
    private void onInit(CallbackInfo callbackInfo) {
        Pulse.checkAndShowUpdate((class_442) this);
    }
}
