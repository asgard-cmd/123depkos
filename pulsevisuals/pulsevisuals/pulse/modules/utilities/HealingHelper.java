package pulse.modules.utilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.BooleanSetting;
import pulse.settings.SliderSetting;

@ModuleInfo(a = "Healing Helper", b = "Highlights useful healing items.", c = ModuleCategory.UTILITIES)
public class HealingHelper extends ClientModule {
    private final BooleanSetting onlyWhenNeeded = new BooleanSetting("Only When Needed", true);
    private final SliderSetting healthThreshold = new SliderSetting("Health Threshold", 14.0f, 1.0f, 20.0f, 1.0f);
    private final SliderSetting hungerThreshold = new SliderSetting("Hunger Threshold", 15.0f, 1.0f, 20.0f, 1.0f);
    private final SliderSetting minimumPriority = new SliderSetting("Minimum Priority", 1.0f, 1.0f, 4.0f, 1.0f);
    private final Map<class_1792, Integer> itemPriority;

    public HealingHelper() {
        HashMap map = new HashMap();
        map.put(class_1802.field_8574, 1);
        map.put(class_1802.field_8071, 2);
        map.put(class_1802.field_8463, 3);
        map.put(class_1802.field_8367, 4);
        this.itemPriority = Collections.unmodifiableMap(map);
    }

    public boolean a(class_1799 class_1799Var) {
        if (class_1799Var == null || class_1799Var.method_7960() || a(class_1799Var.method_7909()) < this.minimumPriority.b()) {
            return false;
        }
        return !this.onlyWhenNeeded.a() || shouldUseNow(class_1799Var.method_7909());
    }

    public List<class_1792> n() {
        return new ArrayList(this.itemPriority.keySet());
    }

    public int a(class_1792 class_1792Var) {
        return this.itemPriority.getOrDefault(class_1792Var, 0).intValue();
    }

    public BooleanSetting o() {
        return this.onlyWhenNeeded;
    }

    public SliderSetting p() {
        return this.healthThreshold;
    }

    public SliderSetting q() {
        return this.hungerThreshold;
    }

    public SliderSetting r() {
        return this.minimumPriority;
    }

    public Map<class_1792, Integer> s() {
        return this.itemPriority;
    }

    private boolean shouldUseNow(class_1792 class_1792Var) {
        if (c.field_1724 == null) {
            return true;
        }
        return class_1792Var == class_1802.field_8071 ? c.field_1724.method_7344().method_7586() <= this.hungerThreshold.b() : c.field_1724.method_6032() + c.field_1724.method_6067() <= this.healthThreshold.a();
    }
}
