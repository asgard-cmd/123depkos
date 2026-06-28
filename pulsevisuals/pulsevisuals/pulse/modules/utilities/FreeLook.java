package pulse.modules.utilities;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_5498;
import org.lwjgl.glfw.GLFW;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.KeySetting;
import pulse.settings.ModeSetting;

@ModuleInfo(a = "Free Look", b = "Lets the camera rotate independently from the player.", c = ModuleCategory.UTILITIES)
public class FreeLook extends ClientModule {
    public static boolean active;
    public static float cameraYaw;
    public static float cameraPitch;
    public final ModeSetting mode = new ModeSetting("Mode", new String[]{"Hold", "Toggle"}, 0);
    public final KeySetting key = new KeySetting("Key", 342);
    private class_5498 previousPerspective = class_5498.field_26664;
    private boolean activatedByThisModule = false;
    private boolean previousKeyPressed = false;

    @EventHandler
    public void a(ClientTickEvent clientTickEvent) {
        if (c == null || c.field_1724 == null || c.field_1687 == null || c.method_22683() == null || c.field_1755 != null) {
            resetIfNeeded();
            return;
        }
        int iA = this.key.a();
        if (iA <= -1) {
            resetIfNeeded();
            return;
        }
        boolean z = GLFW.glfwGetKey(c.method_22683().method_4490(), iA) == 1;
        if (this.mode.k().intValue() != 0) {
            if (z && !this.previousKeyPressed) {
                if (active) {
                    disableFreeLook();
                    this.activatedByThisModule = false;
                } else {
                    enableFreeLook();
                    this.activatedByThisModule = true;
                }
            }
        } else if (z && !active) {
            enableFreeLook();
            this.activatedByThisModule = true;
        } else if (!z && active && this.activatedByThisModule) {
            disableFreeLook();
            this.activatedByThisModule = false;
        }
        this.previousKeyPressed = z;
    }

    private void enableFreeLook() {
        if (c == null || c.field_1724 == null || c.field_1690 == null) {
            return;
        }
        this.previousPerspective = c.field_1690.method_31044();
        cameraYaw = c.field_1724.method_5705(1.0f);
        cameraPitch = c.field_1724.method_5695(1.0f);
        c.field_1690.method_31043(class_5498.field_26665);
        active = true;
    }

    private void disableFreeLook() {
        if (c != null && c.field_1690 != null) {
            c.field_1690.method_31043(this.previousPerspective);
        }
        active = false;
    }

    private void resetIfNeeded() {
        if (active && this.activatedByThisModule) {
            disableFreeLook();
        }
        this.activatedByThisModule = false;
        this.previousKeyPressed = false;
    }

    @Override
    public void f() {
        if (active) {
            disableFreeLook();
        }
        this.activatedByThisModule = false;
        this.previousKeyPressed = false;
        super.f();
    }
}
