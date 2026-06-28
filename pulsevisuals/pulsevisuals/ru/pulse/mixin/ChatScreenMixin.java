package ru.pulse.mixin;

import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_408;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pulse.modules.visuals.Animations;
import pulse.animation.ChatInputSlideAnimation;
import pulse.events.ChatSendEvent;
import pulse.events.EventBusService;
import pulse.gui.core.GuiInput;
import pulse.hud.core.HudElementManager;
import pulse.module.ModuleRegistry;

@Mixin({class_408.class})
public abstract class ChatScreenMixin extends class_437 {

    @Shadow
    protected class_342 field_2382;

    @Unique
    private boolean matrixPushed;

    @Unique
    private int originalChatFieldY;

    protected ChatScreenMixin(class_2561 class_2561Var) {
        super(class_2561Var);
        this.matrixPushed = false;
        this.originalChatFieldY = 0;
    }

    @Unique
    private boolean isChatAnimationEnabled() {
        return ModuleRegistry.ANIMATIONS != null && ModuleRegistry.ANIMATIONS.k() && ModuleRegistry.ANIMATIONS.e.a();
    }

    @Inject(method = {"method_44056"}, at = {@At("HEAD")}, cancellable = true)
    private void onSendMessage(String str, boolean z, CallbackInfo callbackInfo) {
        ChatSendEvent chatSendEvent = new ChatSendEvent(str);
        EventBusService.EVENT_BUS.post(chatSendEvent);
        if (chatSendEvent.c()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_25426"}, at = {@At("TAIL")})
    private void onInit(CallbackInfo callbackInfo) {
        HudElementManager.a().a(true);
        if (isChatAnimationEnabled()) {
            ChatInputSlideAnimation chatInputSlideAnimationO = Animations.o();
            chatInputSlideAnimationO.d();
            chatInputSlideAnimationO.a((long) ModuleRegistry.ANIMATIONS.f.k().floatValue());
            this.originalChatFieldY = this.field_2382.method_46427();
        }
    }

    @Inject(method = {"method_25432"}, at = {@At("HEAD")})
    private void onRemoved(CallbackInfo callbackInfo) {
        HudElementManager.a().a(false);
        if (HudElementManager.a().h() != null) {
            HudElementManager.a().h().i().c();
            HudElementManager.a().h().g();
        }
        GuiInput.j();
        Animations.o().d();
    }

    @Inject(method = {"method_25402"}, at = {@At("HEAD")}, cancellable = true)
    private void onMouseClicked(double d, double d2, int i, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (HudElementManager.a().a(d, d2, i)) {
            callbackInfoReturnable.setReturnValue(true);
        }
    }

    public boolean method_25406(double d, double d2, int i) {
        if (HudElementManager.a().b(d, d2, i)) {
            return true;
        }
        return super.method_25406(d, d2, i);
    }

    public boolean method_25403(double d, double d2, int i, double d3, double d4) {
        HudElementManager.a().a(d, d2, d3, d4);
        if (HudElementManager.a().b(d, d2)) {
            return true;
        }
        return super.method_25403(d, d2, i, d3, d4);
    }

    @Inject(method = {"method_25401"}, at = {@At("HEAD")}, cancellable = true)
    private void onMouseScrolled(double d, double d2, double d3, double d4, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (HudElementManager.a().a(d, d2, d4)) {
            callbackInfoReturnable.setReturnValue(true);
        } else if (isChatAnimationEnabled() && Animations.o().c()) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    @Inject(method = {"method_25404"}, at = {@At("HEAD")}, cancellable = true)
    private void onKeyPressed(int i, int i2, int i3, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (HudElementManager.a().a(i, i3)) {
            callbackInfoReturnable.setReturnValue(true);
        } else if (isChatAnimationEnabled() && Animations.o().c() && i != 256) {
            callbackInfoReturnable.setReturnValue(false);
        }
    }

    @Inject(method = {"method_25394"}, at = {@At("HEAD")})
    private void onRenderHead(class_332 class_332Var, int i, int i2, float f, CallbackInfo callbackInfo) {
        GuiInput.h();
        if (!isChatAnimationEnabled()) {
            this.matrixPushed = false;
            return;
        }
        ChatInputSlideAnimation chatInputSlideAnimationO = Animations.o();
        chatInputSlideAnimationO.a();
        float fB = chatInputSlideAnimationO.b();
        if (fB <= 0.0f) {
            this.matrixPushed = false;
            return;
        }
        this.field_2382.method_46419(this.originalChatFieldY + ((int) fB));
        class_332Var.method_51448().method_22903();
        class_332Var.method_51448().method_46416(0.0f, fB, 0.0f);
        this.matrixPushed = true;
    }

    @Inject(method = {"method_25394"}, at = {@At("TAIL")})
    private void onRender(class_332 class_332Var, int i, int i2, float f, CallbackInfo callbackInfo) {
        if (this.matrixPushed) {
            class_332Var.method_51448().method_22909();
            this.matrixPushed = false;
        }
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551.method_1569()) {
            HudElementManager.a().a(i, i2);
            if (HudElementManager.a().h() != null) {
                HudElementManager.a().h().a((((double) i) * class_310VarMethod_1551.method_22683().method_4495()) / 2.0d, (((double) i2) * class_310VarMethod_1551.method_22683().method_4495()) / 2.0d);
            }
        } else {
            HudElementManager.a().a(i, i2);
            if (HudElementManager.a().h() != null) {
                HudElementManager.a().h().g();
            }
        }
        GuiInput.i();
    }
}
