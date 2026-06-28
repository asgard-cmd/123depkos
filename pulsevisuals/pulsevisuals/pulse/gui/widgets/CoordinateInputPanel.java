package pulse.gui.widgets;

import java.util.function.Consumer;
import net.minecraft.class_4587;
import pulse.gui.widgets.TextInput;

public class CoordinateInputPanel {
    private static final float c = 22.0f;
    private static final float d = 5.0f;
    private static final float e = 7.5f;
    private final TextInput f = new TextInput(TextInput.InputType.COORDINATE, "0", "X");
    private final TextInput g = new TextInput(TextInput.InputType.COORDINATE, "0", "Y");
    private final TextInput h = new TextInput(TextInput.InputType.COORDINATE, "0", "Z");
    private Consumer<int[]> i;
    public static int a;
    public static boolean b;

    public CoordinateInputPanel() {
        this.f.b(Bool.from(1));
        this.g.b(Bool.from(1));
        this.h.b(Bool.from(1));
        this.f.a(e);
        this.g.a(e);
        this.h.a(e);
        this.f.a(10);
        this.g.a(10);
        this.h.a(10);
        this.f.a(str -> {
            f();
        });
        this.g.a(str2 -> {
            f();
        });
        this.h.a(str3 -> {
            f();
        });
    }

    public void a(int i, int i2, int i3) {
        this.f.b(String.valueOf(i));
        this.g.b(String.valueOf(i2));
        this.h.b(String.valueOf(i3));
    }

    public int a() {
        return this.f.c();
    }

    public int b() {
        return this.g.c();
    }

    public int c() {
        return this.h.c();
    }

    public void a(Consumer<int[]> consumer) {
        this.i = consumer;
    }

    private void f() {
        if (this.i != null) {
            this.i.accept(new int[]{a(), b(), c()});
        }
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, int i, int i2, float f4) {
        float f5 = (f3 - 10.0f) / 3.0f;
        float f6 = f + f5 + d;
        float f7 = f + ((f5 + d) * 2.0f);
        this.f.a(class_4587Var, renderer2D, f, f2, f5, c, i, i2, f4);
        this.g.a(class_4587Var, renderer2D, f6, f2, f5, c, i, i2, f4);
        this.h.a(class_4587Var, renderer2D, f7, f2, f5, c, i, i2, f4);
    }

    public boolean a(int i, int i2) {
        int i3 = 0;
        if (this.f.a(i, i2)) {
            i3 = 1;
        } else if (b) {
            throw new RuntimeException();
        }
        if (this.g.a(i, i2)) {
            i3 = 1;
        }
        if (this.h.a(i, i2)) {
            i3 = 1;
        }
        return Bool.from(i3);
    }

    public boolean b(int i, int i2, int i3) {
        return !this.f.d() ? !this.g.d() ? !this.h.d() ? Bool.from(0) : this.h.a(i, i2, i3) : this.g.a(i, i2, i3) : this.f.a(i, i2, i3);
    }

    public boolean a(char c2, int i) {
        return !this.f.d() ? !this.g.d() ? !this.h.d() ? Bool.from(0) : this.h.a(c2, i) : this.g.a(c2, i) : this.f.a(c2, i);
    }

    public boolean d() {
        int i;
        if (this.f.d() || this.g.d() || this.h.d()) {
            i = 1;
        } else {
            i = 0;
        }
        return Bool.from(i);
    }

    public static float e() {
        return c;
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
