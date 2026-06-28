package ru.pulse.mixin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2663;
import net.minecraft.class_2678;
import net.minecraft.class_2703;
import net.minecraft.class_310;
import net.minecraft.class_634;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.events.EventBusService;
import pulse.events.GameJoinEvent;
import pulse.player.PlayerListCache;
import pulse.events.TotemPopEvent;
import pulse.events.WorldClearEvent;

@Mixin({class_634.class})
public class MixinClientPlayNetworkHandler {
    private static final Map<UUID, class_1799> cachedTotems = new HashMap();

    @Inject(method = {"method_11148"}, at = {@At("HEAD")})
    private void onEntityStatus(class_2663 class_2663Var, CallbackInfo callbackInfo) {
        if (class_2663Var.method_11470() == 35) {
            class_1297 class_1297VarMethod_11469 = class_2663Var.method_11469(class_310.method_1551().field_1687);
            if (class_1297VarMethod_11469 instanceof class_1309) {
                class_1309 class_1309Var = (class_1309) class_1297VarMethod_11469;
                EventBusService.EVENT_BUS.post(new TotemPopEvent(class_1309Var, getCachedTotem(class_1309Var)));
            }
        }
    }

    private class_1799 getCachedTotem(class_1309 class_1309Var) {
        UUID uuidMethod_5667 = class_1309Var.method_5667();
        class_1799 class_1799VarMethod_6047 = class_1309Var.method_6047();
        class_1799 class_1799VarMethod_6079 = class_1309Var.method_6079();
        class_1799 class_1799VarMethod_7972 = null;
        if (class_1799VarMethod_6047.method_7909() == class_1802.field_8288) {
            class_1799VarMethod_7972 = class_1799VarMethod_6047.method_7972();
        } else if (class_1799VarMethod_6079.method_7909() == class_1802.field_8288) {
            class_1799VarMethod_7972 = class_1799VarMethod_6079.method_7972();
        }
        if (class_1799VarMethod_7972 != null) {
            cachedTotems.put(uuidMethod_5667, class_1799VarMethod_7972);
            return class_1799VarMethod_7972;
        }
        class_1799 class_1799VarRemove = cachedTotems.remove(uuidMethod_5667);
        return class_1799VarRemove != null ? class_1799VarRemove : new class_1799(class_1802.field_8288);
    }

    @Inject(method = {"method_11113"}, at = {@At("RETURN")})
    private void onPlayerList(class_2703 class_2703Var, CallbackInfo callbackInfo) {
        PlayerListCache.c().a(class_2703Var);
    }

    @Inject(method = {"method_11120"}, at = {@At("TAIL")})
    public void onGameJoin(class_2678 class_2678Var, CallbackInfo callbackInfo) {
        EventBusService.EVENT_BUS.post(new GameJoinEvent());
        PlayerListCache.c().a();
    }

    @Inject(method = {"method_54134"}, at = {@At("HEAD")})
    public void onClearWorld(CallbackInfo callbackInfo) {
        cachedTotems.clear();
        PlayerListCache.c().b();
        EventBusService.EVENT_BUS.post(new WorldClearEvent());
    }
}
