package ru.pulse.mixin;

import net.minecraft.class_1291;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.RenderTweaks;
import pulse.module.ModuleRegistry;

@Mixin({class_1309.class})
public class StatusEffectsMixin {
    @Inject(method = {"method_6059"}, at = {@At("HEAD")}, cancellable = true)
    private void onHasStatusEffect(class_6880<class_1291> class_6880Var, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        RenderTweaks renderTweaks;
        if ((this instanceof class_746) && (renderTweaks = ModuleRegistry.RENDER_TWEAKS) != null && class_6880Var == class_1294.field_5920 && renderTweaks.t()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }
}
