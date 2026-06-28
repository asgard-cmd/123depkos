package pulse.modules.utilities;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_746;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;

@ModuleInfo(a = "Totem Tracker", b = "Tracks totem pops from recently attacked entities.", c = ModuleCategory.UTILITIES)
public class TotemTracker extends ClientModule {
    private static final long TARGET_MEMORY_MS = 5000;
    private final Map<UUID, ElapsedTimer> attackedTargets = new HashMap();
    private int lastNotificationAge = -1;

    @EventHandler
    public void a(AttackEntityEvent attackEntityEvent) {
        class_746 class_746Var;
        if (c.field_1724 != null) {
            class_746 class_746VarA = attackEntityEvent.a();
            if (!(class_746VarA instanceof class_1309) || (class_746Var = (class_1309) class_746VarA) == c.field_1724) {
                return;
            }
            this.attackedTargets.put(class_746Var.method_5667(), new ElapsedTimer());
        }
    }

    @EventHandler
    public void a(TotemPopEvent totemPopEvent) {
        class_746 class_746VarA;
        if (c.field_1724 == null || (class_746VarA = totemPopEvent.a()) == c.field_1724) {
            return;
        }
        ElapsedTimer elapsedTimer = this.attackedTargets.get(class_746VarA.method_5667());
        if (elapsedTimer != null && !elapsedTimer.hasElapsed(TARGET_MEMORY_MS)) {
            notifyTotemPop(class_746VarA, totemPopEvent.b());
        }
        removeExpiredTargets();
    }

    private void notifyTotemPop(class_1309 class_1309Var, class_1799 class_1799Var) {
        int i = c.field_1724.field_6012;
        if (i == this.lastNotificationAge) {
            return;
        }
        this.lastNotificationAge = i;
        ChatMessages.a((Object) ("Totem Tracker: " + class_1309Var.method_5477().getString() + " popped a " + (class_1890.method_57532(class_1799Var).method_57543() ? "regular" : "enchanted") + " totem."));
    }

    private void removeExpiredTargets() {
        this.attackedTargets.entrySet().removeIf(entry -> {
            return ((ElapsedTimer) entry.getValue()).hasElapsed(TARGET_MEMORY_MS);
        });
    }

    @Override
    public void f() {
        super.f();
        this.attackedTargets.clear();
        this.lastNotificationAge = -1;
    }
}
