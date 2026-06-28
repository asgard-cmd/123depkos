package pulse.modules.utilities;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1799;
import net.minecraft.class_9334;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.ModeSetting;
import pulse.settings.SliderSetting;
import pulse.settings.TokenSetting;

@ModuleInfo(a = "Auto Eat", b = "Automatically eats food at the selected hunger level.", c = ModuleCategory.UTILITIES)
public class AutoEat extends ClientModule {
    private final ModeSetting mode = new ModeSetting("Mode", new String[]{"Hand", "Command"}, "Hand");
    private final TokenSetting command = new TokenSetting("Command", TokenSetting.TokenType.COMMAND, "/feed", "").a(() -> {
        return Boolean.valueOf(this.mode.b("Command"));
    });
    private final SliderSetting hungerLevel = new SliderSetting("Hunger Level", 15.0f, 1.0f, 20.0f, 1.0f);

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
    }

    private boolean a(class_1799 class_1799Var) {
        return class_1799Var != null && class_1799Var.method_57353().method_57832(class_9334.field_50075);
    }

    @Override
    public void f() {
        super.f();
    }
}
