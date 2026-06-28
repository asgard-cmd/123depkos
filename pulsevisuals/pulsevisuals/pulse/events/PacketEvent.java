package pulse.events;

import net.minecraft.class_2596;

public class PacketEvent extends CancellablePulseEvent {
    private final class_2596<?> packet;
    private final MessageDirection direction;

    public enum MessageDirection {
        RECEIVE,
        SEND;

        public static final MessageDirection RECIEVE = RECEIVE;
    }

    public PacketEvent(class_2596<?> class_2596Var, MessageDirection messageDirection) {
        this.packet = class_2596Var;
        this.direction = messageDirection;
    }

    public class_2596<?> packet() {
        return this.packet;
    }

    public MessageDirection direction() {
        return this.direction;
    }

    public class_2596<?> d() {
        return this.packet;
    }

    public MessageDirection e() {
        return this.direction;
    }
}
