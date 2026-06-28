package pulse.render;

import net.minecraft.class_4588;

public class AlphaVertexConsumer implements class_4588 {
    private final class_4588 delegate;
    private final float alphaMultiplier;

    public AlphaVertexConsumer(class_4588 class_4588Var, float f) {
        this.delegate = class_4588Var;
        this.alphaMultiplier = f;
    }

    public class_4588 method_22912(float f, float f2, float f3) {
        this.delegate.method_22912(f, f2, f3);
        return this;
    }

    public class_4588 method_1336(int i, int i2, int i3, int i4) {
        this.delegate.method_1336(i, i2, i3, (int) (i4 * this.alphaMultiplier));
        return this;
    }

    public class_4588 method_22913(float f, float f2) {
        this.delegate.method_22913(f, f2);
        return this;
    }

    public class_4588 method_60796(int i, int i2) {
        this.delegate.method_60796(i, i2);
        return this;
    }

    public class_4588 method_22921(int i, int i2) {
        this.delegate.method_22921(i, i2);
        return this;
    }

    public class_4588 method_22914(float f, float f2, float f3) {
        this.delegate.method_22914(f, f2, f3);
        return this;
    }
}
