package pulse.gui.core;

import net.minecraft.class_4587;

public interface ClickGuiOverlay {
    void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2);

    void a(float f, float f2, int i, int i2);

    default void b(float f, float f2, int i, int i2) {
    }
}
