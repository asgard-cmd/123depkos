package pulse.events;

import net.minecraft.class_4587;

public class HudRenderPostEvent extends PulseEvent {
    private final class_4587 matrices;
    private final int width;
    private final int height;
    private final float tickDelta;

    public HudRenderPostEvent(class_4587 class_4587Var, int i, int i2, float f) {
        this.matrices = class_4587Var;
        this.width = i;
        this.height = i2;
        this.tickDelta = f;
    }

    public class_4587 matrices() {
        return this.matrices;
    }

    public int width() {
        return this.width;
    }

    public int height() {
        return this.height;
    }

    public float tickDelta() {
        return this.tickDelta;
    }

    public class_4587 a() {
        return this.matrices;
    }

    public int b() {
        return this.width;
    }

    public int c() {
        return this.height;
    }

    public float d() {
        return this.tickDelta;
    }
}
