package pulse.render;

import net.minecraft.class_4587;
import net.minecraft.class_7833;

public class MatrixTransformStack {
    private class_4587 matrices;

    public void a(class_4587 class_4587Var) {
        this.matrices = class_4587Var;
    }

    public void a() {
        this.matrices.method_22903();
    }

    public void b() {
        this.matrices.method_22909();
    }

    public class_4587 c() {
        return this.matrices;
    }

    public void a(float f, float f2, float f3) {
        this.matrices.method_46416(f, f2, f3);
    }

    public void b(float f, float f2, float f3) {
        this.matrices.method_22905(f, f2, f3);
    }

    public void a(float f) {
        this.matrices.method_22907(class_7833.field_40714.rotationDegrees(f));
    }

    public void b(float f) {
        this.matrices.method_22907(class_7833.field_40716.rotationDegrees(f));
    }

    public void c(float f) {
        this.matrices.method_22907(class_7833.field_40718.rotationDegrees(f));
    }

    public void c(float f, float f2, float f3) {
        if (f3 != 0.0f) {
            c(f3);
        }
        if (f2 != 0.0f) {
            b(f2);
        }
        if (f != 0.0f) {
            a(f);
        }
    }

    public void d(float f, float f2, float f3) {
        c(f, f2, f3);
    }

    public void d(float f) {
        a(f);
    }

    public void e(float f) {
        b(f);
    }

    public void f(float f) {
        c(f);
    }
}
