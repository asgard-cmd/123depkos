package pulse.render;

import java.awt.Color;
import net.minecraft.class_1041;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import net.minecraft.class_4587;

public interface Renderer2D {
    default void a(float f, float f2, float f3, float f4, Color color, class_4587 class_4587Var) {
        a(f, f2, f3, f4, 0.0f, color, class_4587Var);
    }

    void a(float f, float f2, float f3, float f4, float f5, Color color, class_4587 class_4587Var);

    default void a(float f, float f2, float f3, float f4, float f5, Color color, Color color2, Color color3, Color color4, class_4587 class_4587Var) {
        a(f, f2, f3, f4, f5, f5, f5, f5, color, color2, color3, color4, class_4587Var);
    }

    void a(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, Color color, Color color2, Color color3, Color color4, class_4587 class_4587Var);

    void a(float f, float f2, float f3, Color color, class_4587 class_4587Var);

    void a(float f, float f2, float f3, float f4, float f5, float f6, Color color, class_4587 class_4587Var);

    default void b(float f, float f2, float f3, float f4, float f5, Color color, class_4587 class_4587Var) {
        b(f, f2, f3, f4, 0.0f, f5, color, class_4587Var);
    }

    void a(float f, float f2, float f3, float f4, class_4587 class_4587Var);

    class_1041 a();

    void b(float f, float f2, float f3, float f4, float f5, float f6, Color color, class_4587 class_4587Var);

    void a(int i, float f, float f2, float f3, float f4, Color color, class_4587 class_4587Var);

    void a(class_2960 class_2960Var, float f, float f2, float f3, float f4, Color color, class_4587 class_4587Var);

    default void a(class_2960 class_2960Var, float f, float f2, float f3, float f4, float f5, Color color, class_4587 class_4587Var) {
        a(class_2960Var, f, f2, f3, f4, f5, 0.0f, 0.0f, 1.0f, 1.0f, color, class_4587Var);
    }

    void a(class_2960 class_2960Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, Color color, class_4587 class_4587Var);

    default Color a(Color color, float f) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340((int) (f * 255.0f), 0, 255));
    }

    default Color a(Color color, int i) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), class_3532.method_15340(i, 0, 255));
    }

    void b(float f, float f2, float f3, float f4, class_4587 class_4587Var);

    default void a(float f, float f2, float f3, float f4, float f5, class_4587 class_4587Var) {
        b(f, f2, f3, f4, class_4587Var);
    }

    void a(class_4587 class_4587Var);

    ScissorStack b();

    void a(float f, float f2, float f3, float f4, float f5, float f6, class_4587 class_4587Var);

    void c(float f, float f2, float f3, float f4, class_4587 class_4587Var);

    void a(float f, class_4587 class_4587Var);
}
