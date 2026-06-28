package pulse.modules.utilities;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.SettingGroup;

@ModuleInfo(a = "HW Helper", b = "Shows helper timers for HolyWorld utility items.", c = ModuleCategory.UTILITIES)
public class HwHelper extends ClientModule {
    private static final long MESSAGE_DURATION_MS = 4000;
    private boolean stunTrapCooldownActive;
    private long stunTrapStartMs;
    private boolean explosiveTrapCooldownActive;
    private long explosiveTrapStartMs;
    private final BooleanSetting trackItems = new BooleanSetting("Track Items", true);
    private final BooleanSetting showStunTrap = new BooleanSetting("Stun Trap", true);
    private final BooleanSetting showExplosiveTrap = new BooleanSetting("Explosive Trap", true);
    private final SettingGroup renderGroup = new SettingGroup("Render");
    private final BooleanSetting renderNearbyTrapBox = new BooleanSetting("Render Nearby Trap Box", true);
    private int lastStunTrapCount = 0;
    private int lastExplosiveTrapCount = 0;

    @EventHandler
    public void a(WorldRenderEvent worldRenderEvent) {
    }

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c.field_1687 == null || c.field_1724 == null || !this.trackItems.k().booleanValue()) {
            return;
        }
        updateTrackedItem(class_1802.field_8662, this.showStunTrap.k().booleanValue(), true);
        updateTrackedItem(class_1802.field_8882, this.showExplosiveTrap.k().booleanValue(), false);
        showOverlayMessage();
    }

    private void updateTrackedItem(class_1792 class_1792Var, boolean z, boolean z2) {
        int iCountItem = countItem(class_1792Var);
        boolean zMethod_7904 = c.field_1724.method_7357().method_7904(class_1792Var.method_7854());
        int i = z2 ? this.lastStunTrapCount : this.lastExplosiveTrapCount;
        if (z && zMethod_7904 && iCountItem < i) {
            if (z2) {
                this.stunTrapCooldownActive = true;
                this.stunTrapStartMs = System.currentTimeMillis();
            } else {
                this.explosiveTrapCooldownActive = true;
                this.explosiveTrapStartMs = System.currentTimeMillis();
            }
        }
        if (z2) {
            this.lastStunTrapCount = iCountItem;
        } else {
            this.lastExplosiveTrapCount = iCountItem;
        }
    }

    private int countItem(class_1792 class_1792Var) {
        int iMethod_7947 = 0;
        for (int i = 0; i < c.field_1724.method_31548().method_5439(); i++) {
            class_1799 class_1799VarMethod_5438 = c.field_1724.method_31548().method_5438(i);
            if (class_1799VarMethod_5438.method_7909() == class_1792Var) {
                iMethod_7947 += class_1799VarMethod_5438.method_7947();
            }
        }
        return iMethod_7947;
    }

    private void showOverlayMessage() {
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String cooldownMessage = getCooldownMessage("Stun Trap", jCurrentTimeMillis, this.stunTrapStartMs, this.stunTrapCooldownActive);
        if (cooldownMessage == null) {
            this.stunTrapCooldownActive = false;
        }
        String cooldownMessage2 = getCooldownMessage("Explosive Trap", jCurrentTimeMillis, this.explosiveTrapStartMs, this.explosiveTrapCooldownActive);
        if (cooldownMessage2 == null) {
            this.explosiveTrapCooldownActive = false;
        }
        if (cooldownMessage == null || cooldownMessage2 == null) {
            str = cooldownMessage != null ? cooldownMessage : cooldownMessage2;
        } else {
            str = cooldownMessage + " | " + cooldownMessage2;
        }
        if (str != null) {
            c.field_1705.method_1758(class_2561.method_30163(str), false);
        }
    }

    private String getCooldownMessage(String str, long j, long j2, boolean z) {
        if (!z) {
            return null;
        }
        if (j - j2 >= MESSAGE_DURATION_MS) {
            return null;
        }
        return String.format("%ModuleCard cooldown: %.1fs", str, Double.valueOf((MESSAGE_DURATION_MS - r0) / 1000.0d));
    }
}
