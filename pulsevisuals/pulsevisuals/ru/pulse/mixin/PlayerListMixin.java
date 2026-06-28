package ru.pulse.mixin;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2678;
import net.minecraft.class_2703;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.PlayerJoinEvent;
import pulse.events.PlayerLeaveEvent;

@Mixin({class_634.class})
public class PlayerListMixin {

    @Unique
    private static final ConcurrentHashMap<UUID, String> uuidToNameCache = new ConcurrentHashMap<>();

    @Inject(method = {"method_11113"}, at = {@At("HEAD")})
    private void onPlayerListUpdate(class_2703 class_2703Var, CallbackInfo callbackInfo) {
        for (class_2703.class_2705 class_2705Var : class_2703Var.method_46329()) {
            UUID uuidComp_1106 = class_2705Var.comp_1106();
            if (class_2703Var.method_46327().contains(class_2703.class_5893.field_29136) && class_2705Var.comp_1107() != null && class_2705Var.comp_1107().getName() != null) {
                String name = class_2705Var.comp_1107().getName();
                if (!uuidToNameCache.containsKey(uuidComp_1106)) {
                    uuidToNameCache.put(uuidComp_1106, name);
                    EventBusService.EVENT_BUS.post(new PlayerJoinEvent(name, uuidComp_1106));
                }
            }
            if (class_2703Var.method_46327().contains(class_2703.class_5893.field_40700) && !class_2705Var.comp_1108()) {
                String str = uuidToNameCache.get(uuidComp_1106);
                if (str != null) {
                    EventBusService.EVENT_BUS.post(new PlayerLeaveEvent(str, uuidComp_1106));
                    uuidToNameCache.remove(uuidComp_1106);
                } else {
                    EventBusService.EVENT_BUS.post(new PlayerLeaveEvent("", uuidComp_1106));
                }
            }
        }
    }

    @Inject(method = {"method_11120"}, at = {@At("HEAD")})
    private void onGameJoin(class_2678 class_2678Var, CallbackInfo callbackInfo) {
        uuidToNameCache.clear();
    }
}
