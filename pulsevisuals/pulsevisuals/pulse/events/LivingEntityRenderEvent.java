package pulse.events;

import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_583;

public class LivingEntityRenderEvent extends PulseEvent {
    private final class_1309 entity;
    private final class_10042 renderState;
    private final class_4587 matrices;
    private final class_583<?> model;
    private final class_4597 vertexConsumers;

    public LivingEntityRenderEvent(class_1309 class_1309Var, class_10042 class_10042Var, class_4587 class_4587Var, class_583<?> class_583Var, class_4597 class_4597Var) {
        this.entity = class_1309Var;
        this.renderState = class_10042Var;
        this.matrices = class_4587Var;
        this.model = class_583Var;
        this.vertexConsumers = class_4597Var;
    }

    public class_1309 entity() {
        return this.entity;
    }

    public class_10042 renderState() {
        return this.renderState;
    }

    public class_4587 matrices() {
        return this.matrices;
    }

    public class_583<?> model() {
        return this.model;
    }

    public class_4597 vertexConsumers() {
        return this.vertexConsumers;
    }

    public class_1309 a() {
        return this.entity;
    }

    public class_10042 b() {
        return this.renderState;
    }

    public class_4587 c() {
        return this.matrices;
    }

    public class_583<?> d() {
        return this.model;
    }

    public class_4597 e() {
        return this.vertexConsumers;
    }
}
