package ru.pulse.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.AspectRatio;
import pulse.render.CustomHandShaderCapture;
import pulse.events.EventBusService;
import pulse.events.WorldRenderEndEvent;
import pulse.render.world.WorldToScreen;
import pulse.modules.utilities.Zoom;
import pulse.module.ModuleRegistry;

@Mixin({class_757.class})
public abstract class GameRendererMixin {

    @Shadow
    private float field_4005;

    @Shadow
    private float field_3988;

    @Shadow
    private float field_4004;

    @Shadow
    public abstract float method_32796();

    @Inject(method = {"method_3188"}, at = {@At("HEAD")})
    private void onRenderWorldStart(class_9779 class_9779Var, CallbackInfo callbackInfo) {
    }

    @Inject(method = {"method_3172"}, at = {@At("RETURN")})
    private void onRenderHandEnd(class_4184 class_4184Var, float f, Matrix4f matrix4f, CallbackInfo callbackInfo) {
        CustomHandShaderCapture.endCapture();
    }

    @Inject(method = {"method_3188"}, at = {@At("RETURN")})
    private void onRenderWorldEnd(class_9779 class_9779Var, CallbackInfo callbackInfo) {
        CustomHandShaderCapture.endCapture();
        EventBusService.EVENT_BUS.post(new WorldRenderEndEvent(new class_4587(), class_9779Var.method_60637(true), ((class_757) this).method_19418()));
    }

    @Inject(method = {"method_3198"}, at = {@At("HEAD")}, cancellable = true)
    private void onBobViewWhenHurt(class_4587 class_4587Var, float f, CallbackInfo callbackInfo) {
        if (ModuleRegistry.RENDER_TWEAKS.o()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_3189"}, at = {@At("HEAD")}, cancellable = true)
    private void onShowFloatingItem(CallbackInfo callbackInfo) {
        if (ModuleRegistry.RENDER_TWEAKS.q()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_3188"}, at = {@At(value = "FIELD", target = "Lnet/minecraft/class_757;field_3992:Z", opcode = 180, ordinal = EventPriority.MEDIUM)})
    public void renderWorld(class_9779 class_9779Var, CallbackInfo callbackInfo) {
        if (CustomHandShaderCapture.guiOpen()) {
            CustomHandShaderCapture.resetForGui();
            return;
        }
        class_4184 class_4184VarMethod_19418 = class_310.method_1551().field_1773.method_19418();
        class_4587 class_4587Var = new class_4587();
        Matrix4fStack modelViewStack = RenderSystem.getModelViewStack();
        modelViewStack.pushMatrix();
        modelViewStack.mul(class_4587Var.method_23760().method_23761());
        class_4587Var.method_22907(class_7833.field_40714.rotationDegrees(class_4184VarMethod_19418.method_19329()));
        class_4587Var.method_22907(class_7833.field_40716.rotationDegrees(class_4184VarMethod_19418.method_19330() + 180.0f));
        WorldToScreen.a.set(RenderSystem.getProjectionMatrix());
        WorldToScreen.b.set(new Matrix4f(RenderSystem.getModelViewMatrix()));
        WorldToScreen.e.set(class_4587Var.method_23760().method_23761());
        modelViewStack.popMatrix();
        CustomHandShaderCapture.beginCapture();
    }

    @Inject(method = {"method_22973"}, at = {@At("HEAD")}, cancellable = true)
    public void getBasicProjectionMatrix(float f, CallbackInfoReturnable<Matrix4f> callbackInfoReturnable) {
        if (Zoom.a) {
            f = (float) Zoom.b;
        }
        class_4587 class_4587Var = new class_4587();
        class_4587Var.method_23760().method_23761().identity();
        if (this.field_4005 != 1.0f) {
            class_4587Var.method_22904(this.field_3988, -this.field_4004, 0.0d);
            class_4587Var.method_22905(this.field_4005, this.field_4005, 1.0f);
        }
        float fMethod_4489 = class_310.method_1551().method_22683().method_4489() / class_310.method_1551().method_22683().method_4506();
        AspectRatio aspectRatio = ModuleRegistry.ASPECT_RATIO;
        if (aspectRatio.k()) {
            fMethod_4489 = aspectRatio.n();
        }
        callbackInfoReturnable.setReturnValue(class_4587Var.method_23760().method_23761().perspective(f * 0.017453292f, fMethod_4489, 0.05f, method_32796()));
    }
}
