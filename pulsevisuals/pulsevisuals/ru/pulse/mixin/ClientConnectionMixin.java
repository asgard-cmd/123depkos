package ru.pulse.mixin;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import net.minecraft.class_7648;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.PacketEvent;

@Mixin({class_2535.class})
public class ClientConnectionMixin {
    @Inject(method = {"method_10770"}, at = {@At(value = "INVOKE", target = "Lnet/minecraft/class_2535;method_10759(Lnet/minecraft/class_2596;Lnet/minecraft/class_2547;)V")}, cancellable = true)
    private void onChannelRead(ChannelHandlerContext channelHandlerContext, class_2596<?> class_2596Var, CallbackInfo callbackInfo) {
        PacketEvent packetEvent = new PacketEvent(class_2596Var, PacketEvent.MessageDirection.RECIEVE);
        EventBusService.EVENT_BUS.post(packetEvent);
        if (packetEvent.c()) {
            callbackInfo.cancel();
        }
    }

    @Inject(method = {"method_10752"}, at = {@At("HEAD")}, cancellable = true)
    private void onSendPacket(class_2596<?> class_2596Var, class_7648 class_7648Var, CallbackInfo callbackInfo) {
        PacketEvent packetEvent = new PacketEvent(class_2596Var, PacketEvent.MessageDirection.SEND);
        EventBusService.EVENT_BUS.post(packetEvent);
        if (packetEvent.c()) {
            callbackInfo.cancel();
        }
    }
}
