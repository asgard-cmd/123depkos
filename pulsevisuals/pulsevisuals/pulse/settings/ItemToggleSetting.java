package pulse.settings;

import java.awt.Color;
import net.minecraft.class_1792;

public class ItemToggleSetting extends Setting<Boolean> {
    private final class_1792 item;
    private Color color;

    public ItemToggleSetting(String str, String str2, class_1792 class_1792Var, boolean z, Color color) {
        super(str, str2, Boolean.valueOf(z));
        this.item = class_1792Var;
        this.color = color;
    }

    public ItemToggleSetting(String str, class_1792 class_1792Var, boolean z, Color color) {
        this(str, "", class_1792Var, z, color);
    }

    public ItemToggleSetting(String str, class_1792 class_1792Var, Color color) {
        this(str, "", class_1792Var, false, color);
    }

    public boolean get() {
        return k().booleanValue();
    }

    public void set(boolean z) {
        super.a(Boolean.valueOf(z));
    }

    public void toggle() {
        set(!get());
    }

    public class_1792 item() {
        return this.item;
    }

    public Color color() {
        return this.color;
    }

    public int rgb() {
        return this.color.getRGB();
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public boolean a() {
        return get();
    }

    public void a(boolean z) {
        set(z);
    }

    public void b() {
        toggle();
    }

    public class_1792 c() {
        return item();
    }

    public Color d() {
        return color();
    }

    public int e() {
        return rgb();
    }

    public void a(Color color) {
        setColor(color);
    }
}
