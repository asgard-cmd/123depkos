package ru.pulse.mixin.accessor;

import net.minecraft.class_310;
import net.minecraft.class_320;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({class_310.class})
public interface MinecraftClientAccessor {
    @Accessor("field_1726")
    class_320 getSession();

    @Invoker("method_1583")
    void invokeDoItemUse();

    @Invoker("method_1536")
    boolean invokeDoAttack();
}
