package ru.pulse.mixin;

import net.minecraft.class_1113;
import net.minecraft.class_1140;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import pulse.events.EventBusService;
import pulse.events.SoundPlayEvent;
import pulse.util.sound.VolumeScaledSoundInstance;

@Mixin({class_1140.class})
public class SoundSystemMixin {
    @ModifyVariable(method = {"method_4854"}, at = @At("HEAD"), argsOnly = true)
    private class_1113 modifySound(class_1113 class_1113Var) {
        if (class_1113Var == null || (class_1113Var instanceof VolumeScaledSoundInstance)) {
            return class_1113Var;
        }
        SoundPlayEvent soundPlayEvent = new SoundPlayEvent(class_1113Var);
        EventBusService.EVENT_BUS.post(soundPlayEvent);
        if (soundPlayEvent.c()) {
            return null;
        }
        return soundPlayEvent.e() != 1.0f ? new VolumeScaledSoundInstance(class_1113Var, soundPlayEvent.e()) : class_1113Var;
    }
}
