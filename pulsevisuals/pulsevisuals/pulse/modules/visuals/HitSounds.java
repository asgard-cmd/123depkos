package pulse.modules.visuals;

import meteordevelopment.orbit.EventHandler;
import net.minecraft.class_1309;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.ModeSetting;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Hit Sounds", b = "Plays a sound when you hit a target.", c = ModuleCategory.VISUALS)
public class HitSounds extends ClientModule {
    private final ModeSetting sound = new ModeSetting("Sound", new String[]{"Default", "Bell", "Bonk", "Bubble", "Pop", "Uwu", "Moan"}, "Default");
    private final SliderSetting volume = new SliderSetting("Volume", 1.0f, 0.1f, 2.0f, 0.1f);
    private final BooleanSetting onlyPlayers = new BooleanSetting("Only Players", false);
    private class_1309 lastTarget = null;
    private boolean waitingForDamage = false;

    @EventHandler
    public void a(AttackEntityEvent attackEntityEvent) {
    }

    @EventHandler
    public void a(CriticalHitEvent criticalHitEvent) {
    }

    private void n() {
        String strD = this.sound.d();
        float fFloatValue = this.volume.k().floatValue();
        if ("Default".equals(strD)) {
            SoundPlayer.playRandomHit(fFloatValue);
        } else {
            SoundPlayer.play(strD.equals("Moan") ? "moan1" : strD, fFloatValue);
        }
    }
}
