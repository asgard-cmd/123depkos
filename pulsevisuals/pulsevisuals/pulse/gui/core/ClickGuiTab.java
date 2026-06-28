package pulse.gui.core;

import net.minecraft.class_4587;

public interface ClickGuiTab {
    void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2);

    void a(float f, float f2, int i, int i2);

    void b(float f, float f2, int i, int i2);

    void c(float f, float f2, int i, int i2);

    void a(float f, float f2, int i, int i2, double d, double d2);

    void a(float f);

    ClickGuiTabType a();

    default boolean a(int i, int i2, int i3) {
        return false;
    }

    default boolean b() {
        return false;
    }
}
