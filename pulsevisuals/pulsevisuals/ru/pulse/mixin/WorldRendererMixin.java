package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_243;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_761;
import net.minecraft.class_9779;
import net.minecraft.class_9909;
import net.minecraft.class_9922;
import net.minecraft.class_9958;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.WorldRenderEvent;
import pulse.events.WorldRenderStartEvent;
import pulse.module.ModuleRegistry;

@Mixin({class_761.class})
public abstract class WorldRendererMixin {
    @Inject(method = {"method_62203"}, at = {@At("HEAD")}, cancellable = true)
    private void onRenderWeather(class_9909 class_9909Var, class_243 class_243Var, float f, class_9958 class_9958Var, CallbackInfo callbackInfo) {
        if (ModuleRegistry.RENDER_TWEAKS.n()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_22710"}, at = {@At("HEAD")})
    private void preRender(class_9922 class_9922Var, class_9779 class_9779Var, boolean z, class_4184 class_4184Var, class_757 class_757Var, Matrix4f matrix4f, Matrix4f matrix4f2, CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new WorldRenderStartEvent(class_9779Var.method_60637(true)));
    }

    @Inject(method = {"method_22710"}, at = {@At("RETURN")})
    private void postRenderEvent(class_9922 class_9922Var, class_9779 class_9779Var, boolean z, class_4184 class_4184Var, class_757 class_757Var, Matrix4f matrix4f, Matrix4f matrix4f2, CallbackInfo callbackInfo) {
        restoreRenderState();
        class_4587 class_4587Var = new class_4587();
        class_4587Var.method_23760().method_23761().set(matrix4f);
        EventBusService.EVENT_BUS.post(new WorldRenderEvent(class_4587Var, class_9779Var.method_60637(true)));
        restoreRenderState();
    }

    private void restoreRenderState() {
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc(515);
        RenderSystem.depthMask(true);
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
