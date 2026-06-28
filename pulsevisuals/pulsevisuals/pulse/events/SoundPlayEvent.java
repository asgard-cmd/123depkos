package pulse.events;

import net.minecraft.class_1113;

public class SoundPlayEvent extends CancellablePulseEvent {
    private final class_1113 sound;
    private float volume;
    private float pitch;

    public SoundPlayEvent(class_1113 class_1113Var) {
        this.sound = class_1113Var;
        try {
            this.volume = class_1113Var.method_4781();
            this.pitch = class_1113Var.method_4782();
        } catch (NullPointerException e) {
            this.volume = 1.0f;
            this.pitch = 1.0f;
        }
    }

    public class_1113 sound() {
        return this.sound;
    }

    public float volume() {
        return this.volume;
    }

    public void setVolume(float f) {
        this.volume = f;
    }

    public float pitch() {
        return this.pitch;
    }

    public void setPitch(float f) {
        this.pitch = f;
    }

    public class_1113 d() {
        return this.sound;
    }

    public float e() {
        return this.volume;
    }

    public void a(float f) {
        this.volume = f;
    }

    public float f() {
        return this.pitch;
    }

    public void b(float f) {
        this.pitch = f;
    }
}
