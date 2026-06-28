package ru.pulse.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_309;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.gui.core.ClickGuiKeyBinding;
import pulse.events.EventBusService;
import pulse.gui.core.GuiInput;
import pulse.gui.core.GuiInteractionState;
import pulse.events.KeyInputEvent;
import pulse.markers.MapMarker;
import pulse.markers.MarkerManager;
import pulse.markers.MarkerSettings;
import pulse.gui.core.PulseClickGuiScreen;
import pulse.theme.Theme;
import pulse.client.MinecraftContext;
import pulse.module.ClientModule;
import pulse.module.ModuleRegistry;
import ru.pulse.Pulse;

@Mixin({class_309.class})
public class KeyboardMixin {

    @Shadow
    @Final
    private class_310 field_1678;

    @Unique
    private static final double MAX_RAYCAST_DISTANCE = 500.0d;

    @Inject(method = {"method_1466"}, at = {@At("HEAD")})
    private void onKey(long j, int i, int i2, int i3, int i4, CallbackInfo callbackInfo) {
        if (j == this.field_1678.method_22683().method_4490()) {
            EventBusService.EVENT_BUS.post(new KeyInputEvent(i, i2, i3, i4));
            if (MinecraftContext.c.field_1724 == null || MinecraftContext.c.field_1687 == null || i3 != 1) {
                return;
            }
            if (MinecraftContext.c.field_1755 != null) {
                if (ClickGuiKeyBinding.OPEN_KEY.method_1417(i, i2)) {
                    class_437 class_437Var = MinecraftContext.c.field_1755;
                    if (class_437Var instanceof PulseClickGuiScreen) {
                        PulseClickGuiScreen pulseClickGuiScreen = (PulseClickGuiScreen) class_437Var;
                        if (GuiInteractionState.a().b()) {
                            pulseClickGuiScreen.c();
                            return;
                        } else {
                            GuiInput.j();
                            MinecraftContext.c.method_1507((class_437) null);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (ClickGuiKeyBinding.OPEN_KEY.method_1417(i, i2)) {
                MinecraftContext.c.method_1507(Pulse.getInstance().getClickGui());
                return;
            }
            int iB = MarkerSettings.b();
            if (MarkerSettings.a() && iB != 0 && iB == i) {
                createQuickMarker();
                return;
            }
            for (ClientModule clientModule : ModuleRegistry.all()) {
                if (clientModule.j() == i) {
                    clientModule.d();
                }
            }
        }
    }

    @Unique
    private void createQuickMarker() {
        if (MinecraftContext.c.field_1724 == null || MinecraftContext.c.field_1687 == null) {
            return;
        }
        class_243 class_243VarMethod_5836 = MinecraftContext.c.field_1724.method_5836(1.0f);
        class_3965 class_3965VarMethod_17742 = MinecraftContext.c.field_1687.method_17742(new class_3959(class_243VarMethod_5836, class_243VarMethod_5836.method_1019(MinecraftContext.c.field_1724.method_5828(1.0f).method_1021(MAX_RAYCAST_DISTANCE)), class_3959.class_3960.field_17559, class_3959.class_242.field_1348, MinecraftContext.c.field_1724));
        if (class_3965VarMethod_17742.method_17783() == class_239.class_240.field_1332) {
            class_2338 class_2338VarMethod_17777 = class_3965VarMethod_17742.method_17777();
            MarkerManager.a(new MapMarker("Р‘С‹СЃС‚СЂР°СЏ РјРµС‚РєР°", class_2338VarMethod_17777.method_10263(), class_2338VarMethod_17777.method_10264(), class_2338VarMethod_17777.method_10260(), Theme.X, MapMarker.Icon.FAST));
        }
    }
}
