package ru.pulse.mixin;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_2583;
import net.minecraft.class_5348;
import net.minecraft.class_8828;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pulse.modules.utilities.StreamerMode;
import pulse.client.MinecraftContext;
import pulse.module.ModuleRegistry;
import ru.pulse.Pulse;

@Mixin({class_8828.class_2585.class})
public class TextMixin implements MinecraftContext {

    @Shadow
    @Final
    private String comp_737;

    @Unique
    private static final Pattern holyWorldPattern = Pattern.compile("(СолоЛайт|ДуоЛайт|ТриоЛайт|КланЛайт)\\s*#(\\d{1,2})");

    @Unique
    private static final Pattern funTimePattern = Pattern.compile("Анархия-(\\d+)");

    @Redirect(method = {"method_27659"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5348$class_5245;accept(Ljava/lang/String;)Ljava/util/Optional;"))
    private <ConfigTextDialog> Optional<ConfigTextDialog> redirectVisitor(class_5348.class_5245<ConfigTextDialog> class_5245Var, String str) {
        return class_5245Var.accept(getProcessedText(str));
    }

    @Redirect(method = {"method_27660"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/class_5348$class_5246;accept(Lnet/minecraft/class_2583;Ljava/lang/String;)Ljava/util/Optional;"))
    private <ConfigTextDialog> Optional<ConfigTextDialog> redirectStyledVisitor(class_5348.class_5246<ConfigTextDialog> class_5246Var, class_2583 class_2583Var, String str) {
        return class_5246Var.accept(class_2583Var, getProcessedText(str));
    }

    @Unique
    private String getProcessedText(String str) {
        String strHideServerNumber = str;
        if (shouldReplaceNick() && c.method_1548() != null) {
            strHideServerNumber = strHideServerNumber.replace(c.method_1548().method_1676(), Pulse.CLIENT_NAME);
        }
        if (shouldHideServerNumber()) {
            strHideServerNumber = hideServerNumber(strHideServerNumber);
        }
        return strHideServerNumber;
    }

    @Unique
    private boolean shouldReplaceNick() {
        try {
            StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
            if (streamerMode != null && streamerMode.k() && streamerMode.hidePlayerName.k().booleanValue() && c != null) {
                if (c.method_1548() != null) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    @Unique
    private boolean shouldHideServerNumber() {
        try {
            StreamerMode streamerMode = ModuleRegistry.STREAMER_MODE;
            if (streamerMode == null || !streamerMode.k() || !streamerMode.hideServerNumber.k().booleanValue() || c == null || c.method_1558() == null) {
                return false;
            }
            String lowerCase = c.method_1558().field_3761.toLowerCase();
            if (!lowerCase.contains("holyworld")) {
                if (!lowerCase.contains("funtime")) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Unique
    private String hideServerNumber(String str) {
        if (str == null) {
            return str;
        }
        Matcher matcher = holyWorldPattern.matcher(str);
        if (matcher.find()) {
            return matcher.replaceAll("pulsevisuals.pro");
        }
        Matcher matcher2 = funTimePattern.matcher(str);
        return matcher2.find() ? matcher2.replaceAll("pulsevisuals.pro") : str;
    }
}
