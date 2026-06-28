package pulse.events;

import net.minecraft.class_1799;

public class ItemOverlayRenderEvent extends PulseEvent {
    private final class_1799 stack;
    private final int x;
    private final int y;

    public ItemOverlayRenderEvent(class_1799 class_1799Var, int i, int i2) {
        this.stack = class_1799Var;
        this.x = i;
        this.y = i2;
    }

    public class_1799 stack() {
        return this.stack;
    }

    public int x() {
        return this.x;
    }

    public int y() {
        return this.y;
    }

    public class_1799 a() {
        return this.stack;
    }

    public int b() {
        return this.x;
    }

    public int c() {
        return this.y;
    }
}
