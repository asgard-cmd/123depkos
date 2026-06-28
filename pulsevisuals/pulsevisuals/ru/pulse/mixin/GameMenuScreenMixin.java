package ru.pulse.mixin;

import net.minecraft.class_2561;
import net.minecraft.class_410;
import net.minecraft.class_4185;
import net.minecraft.class_424;
import net.minecraft.class_4325;
import net.minecraft.class_433;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_642;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pulse.player.CombatState;
import pulse.modules.utilities.PvpSafe;
import pulse.module.ModuleRegistry;

@Mixin({class_433.class})
public abstract class GameMenuScreenMixin extends class_437 {

    @Shadow
    @Nullable
    private class_4185 field_40792;

    protected GameMenuScreenMixin(class_2561 class_2561Var) {
        super(class_2561Var);
    }

    @Inject(method = {"method_20543"}, at = {@At("TAIL")})
    private void onInitWidgets(CallbackInfo callbackInfo) {
        if (this.field_40792 != null) {
            class_2561 class_2561VarMethod_25369 = this.field_40792.method_25369();
            int iMethod_46426 = this.field_40792.method_46426();
            int iMethod_46427 = this.field_40792.method_46427();
            int iMethod_25368 = this.field_40792.method_25368();
            int iMethod_25364 = this.field_40792.method_25364();
            method_37066(this.field_40792);
            this.field_40792 = class_4185.method_46430(class_2561VarMethod_25369, class_4185Var -> {
                class_4185Var.field_22763 = false;
                PvpSafe pvpSafe = ModuleRegistry.PVP_SAFE;
                if (pvpSafe != null && pvpSafe.k() && CombatState.a().a()) {
                    this.field_22787.method_1507(new class_410(z -> {
                        if (z) {
                            performDisconnect();
                        } else {
                            this.field_22787.method_1507(this);
                        }
                    }, class_2561.method_43470("Leave the server while PVP Safe is active?"), class_2561.method_43473()));
                } else {
                    performDisconnect();
                }
            }).method_46434(iMethod_46426, iMethod_46427, iMethod_25368, iMethod_25364).method_46431();
            method_37063(this.field_40792);
        }
    }

    private void performDisconnect() {
        boolean zMethod_1542 = this.field_22787.method_1542();
        class_642 class_642VarMethod_1558 = this.field_22787.method_1558();
        if (this.field_22787.field_1687 != null) {
            this.field_22787.field_1687.method_8525();
        }
        if (zMethod_1542) {
            this.field_22787.method_56134(new class_424(class_2561.method_43471("menu.savingLevel")));
        } else {
            this.field_22787.method_18099();
        }
        class_442 class_442Var = new class_442();
        if (zMethod_1542) {
            this.field_22787.method_1507(class_442Var);
        } else if (class_642VarMethod_1558 == null || !class_642VarMethod_1558.method_52811()) {
            this.field_22787.method_1507(new class_500(class_442Var));
        } else {
            this.field_22787.method_1507(new class_4325(class_442Var));
        }
    }
}
