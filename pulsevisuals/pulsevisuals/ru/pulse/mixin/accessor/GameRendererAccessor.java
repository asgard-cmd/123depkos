package ru.pulse.mixin.accessor;

import net.minecraft.class_4184;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_757.class})
public interface GameRendererAccessor {
    @Invoker("method_3196")
    float pulse$getFov(class_4184 class_4184Var, float f, boolean z);
}
