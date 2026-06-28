package pulse.events;

import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;

public class BlockOutlineEvent extends CancellablePulseEvent {
    private final class_4587 matrices;
    private final class_4588 vertexConsumer;
    private final class_1297 entity;
    private final double cameraX;
    private final double cameraY;
    private final double cameraZ;
    private final class_2338 blockPos;
    private final class_2680 blockState;

    public BlockOutlineEvent(class_4587 class_4587Var, class_4588 class_4588Var, class_1297 class_1297Var, double d, double d2, double d3, class_2338 class_2338Var, class_2680 class_2680Var) {
        this.matrices = class_4587Var;
        this.vertexConsumer = class_4588Var;
        this.entity = class_1297Var;
        this.cameraX = d;
        this.cameraY = d2;
        this.cameraZ = d3;
        this.blockPos = class_2338Var;
        this.blockState = class_2680Var;
    }

    public class_4587 matrices() {
        return this.matrices;
    }

    public class_4588 vertexConsumer() {
        return this.vertexConsumer;
    }

    public class_1297 entity() {
        return this.entity;
    }

    public double cameraX() {
        return this.cameraX;
    }

    public double cameraY() {
        return this.cameraY;
    }

    public double cameraZ() {
        return this.cameraZ;
    }

    public class_2338 blockPos() {
        return this.blockPos;
    }

    public class_2680 blockState() {
        return this.blockState;
    }

    public class_4587 d() {
        return this.matrices;
    }

    public class_4588 e() {
        return this.vertexConsumer;
    }

    public class_1297 f() {
        return this.entity;
    }

    public double g() {
        return this.cameraX;
    }

    public double h() {
        return this.cameraY;
    }

    public double i() {
        return this.cameraZ;
    }

    public class_2338 j() {
        return this.blockPos;
    }

    public class_2680 k() {
        return this.blockState;
    }
}
