package pulse.modules.visuals;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_7172;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;

@ModuleInfo(a = "Full Bright", b = "Increases world brightness", c = ModuleCategory.VISUALS)
public class FullBright extends ClientModule {
    private static final double FULL_BRIGHT_GAMMA = 9999.0d;
    private double previousGamma = 1.0d;

    @Override
    public void e() {
        if (c.field_1690 == null) {
            return;
        }
        this.previousGamma = ((Double) c.field_1690.method_42473().method_41753()).doubleValue();
        c.field_1690.method_42473().method_41748(Double.valueOf(FULL_BRIGHT_GAMMA));
    }

    @Override
    public void f() {
        if (c.field_1690 != null) {
            c.field_1690.method_42473().method_41748(Double.valueOf(this.previousGamma));
        }
        super.f();
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1690 == null) {
            return;
        }
        class_7172 class_7172VarMethod_42473 = c.field_1690.method_42473();
        if (((Double) class_7172VarMethod_42473.method_41753()).doubleValue() != FULL_BRIGHT_GAMMA) {
            class_7172VarMethod_42473.method_41748(Double.valueOf(FULL_BRIGHT_GAMMA));
        }
    }
}
