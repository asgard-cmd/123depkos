package pulse.events;

import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_1937;

public class ItemUseFinishEvent extends CancellablePulseEvent {
    private final class_1799 stack;
    private final class_1937 world;
    private final class_1309 user;

    public ItemUseFinishEvent(class_1799 class_1799Var, class_1937 class_1937Var, class_1309 class_1309Var) {
        this.stack = class_1799Var;
        this.world = class_1937Var;
        this.user = class_1309Var;
    }

    public class_1799 stack() {
        return this.stack;
    }

    public class_1937 world() {
        return this.world;
    }

    public class_1309 user() {
        return this.user;
    }

    public class_1799 d() {
        return this.stack;
    }

    public class_1937 e() {
        return this.world;
    }

    public class_1309 f() {
        return this.user;
    }
}
