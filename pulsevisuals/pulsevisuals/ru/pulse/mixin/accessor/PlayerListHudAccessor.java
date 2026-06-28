package ru.pulse.mixin.accessor;

import net.minecraft.class_2561;
import net.minecraft.class_355;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_355.class})
public interface PlayerListHudAccessor {
    @Accessor("field_2153")
    class_2561 getHeader();

    @Accessor("field_2154")
    class_2561 getFooter();

    @Accessor("field_2158")
    boolean isVisible();

    @Accessor("field_2158")
    void setVisible(boolean z);
}
