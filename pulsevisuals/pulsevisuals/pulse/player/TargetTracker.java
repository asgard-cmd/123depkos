package pulse.player;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import pulse.client.MinecraftContext;

@HudServiceInfo
public class TargetTracker extends HudService implements MinecraftContext {
    private static final long TARGET_MEMORY_MS = 1000;
    private class_1309 currentTarget;
    private final Map<class_1309, ElapsedTimer> recentlySeenTargets = new HashMap();
    private final ElapsedTimer clearTimer = new ElapsedTimer();
    private boolean waitingToClearTarget;

    @EventHandler
    public void onClientTick(ClientTickEvent clientTickEvent) {
        if (c.field_1724 == null || c.field_1687 == null) {
            return;
        }
        class_3966 class_3966Var = c.field_1765;
        if (class_3966Var != null && class_3966Var.method_17783() == class_239.class_240.field_1331) {
            class_746 class_746VarMethod_17782 = class_3966Var.method_17782();
            if (class_746VarMethod_17782 instanceof class_1309) {
                class_1309 class_1309Var = (class_1309) class_746VarMethod_17782;
                if (class_746VarMethod_17782 != c.field_1724 && !class_1309Var.method_5767() && !EntityUtils.a(class_1309Var)) {
                    this.currentTarget = class_1309Var;
                    this.recentlySeenTargets.put(class_1309Var, new ElapsedTimer());
                    this.clearTimer.reset();
                    this.waitingToClearTarget = true;
                }
            }
        } else if (this.waitingToClearTarget && this.clearTimer.hasElapsed(TARGET_MEMORY_MS)) {
            this.currentTarget = null;
            this.waitingToClearTarget = false;
        }
        this.recentlySeenTargets.entrySet().removeIf(entry -> {
            class_1309 class_1309Var2 = (class_1309) entry.getKey();
            if (!((ElapsedTimer) entry.getValue()).hasElapsed(TARGET_MEMORY_MS)) {
                return false;
            }
            if (!(class_1309Var2 instanceof class_1657) || !class_1309Var2.method_5767() || this.currentTarget != class_1309Var2) {
                return true;
            }
            this.currentTarget = null;
            this.waitingToClearTarget = false;
            return true;
        });
    }

    public boolean hasTarget() {
        return this.currentTarget != null;
    }

    public List<class_1309> recentTargets() {
        return new ArrayList(this.recentlySeenTargets.keySet());
    }

    public void clearTarget() {
        this.currentTarget = null;
        this.waitingToClearTarget = false;
        this.clearTimer.reset();
    }

    public void clearAll() {
        clearTarget();
        this.recentlySeenTargets.clear();
    }

    public class_1309 currentTarget() {
        return this.currentTarget;
    }

    public void a(ClientTickEvent clientTickEvent) {
        onClientTick(clientTickEvent);
    }

    public boolean d() {
        return hasTarget();
    }

    public List<class_1309> e() {
        return recentTargets();
    }

    public void f() {
        clearTarget();
    }

    public void g() {
        clearAll();
    }

    public class_1309 h() {
        return currentTarget();
    }
}
