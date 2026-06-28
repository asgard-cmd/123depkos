package pulse.events;

import net.minecraft.class_1657;

public class PlayerDeathEvent extends PulseEvent {
    private final class_1657 player;
    private final double x;
    private final double y;
    private final double z;

    public PlayerDeathEvent(class_1657 class_1657Var, double d, double d2, double d3) {
        this.player = class_1657Var;
        this.x = d;
        this.y = d2;
        this.z = d3;
    }

    public class_1657 player() {
        return this.player;
    }

    public double x() {
        return this.x;
    }

    public double y() {
        return this.y;
    }

    public double z() {
        return this.z;
    }

    public class_1657 a() {
        return this.player;
    }

    public double b() {
        return this.x;
    }

    public double c() {
        return this.y;
    }

    public double d() {
        return this.z;
    }
}
