package pulse.gui.widgets;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Consumer;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_4587;

class TextInput {
    private static final Set<TextInput> ACTIVE_INPUTS = new HashSet();
    private final InputType inputType;
    private String value;
    private String placeholder;
    private int maxLength;
    private float x;
    private float y;
    private float width;
    private float height;
    private boolean focused;
    private boolean visible;
    private boolean editable;
    private Consumer<String> changeListener;
    private Color background;
    private Color foreground;

    enum InputType {
        TEXT,
        INT,
        COORDINATE,
        PLAYER,
        KEY,
        FILENAME
    }

    TextInput(InputType inputType) {
        this(inputType, "", "");
    }

    TextInput(InputType inputType, String str) {
        this(inputType, "", str);
    }

    TextInput(InputType inputType, String str, String str2) {
        this.maxLength = 256;
        this.width = 100.0f;
        this.height = 16.0f;
        this.visible = true;
        this.editable = true;
        this.background = Theme.e;
        this.foreground = Theme.a;
        this.inputType = inputType == null ? InputType.TEXT : inputType;
        this.value = clean(str);
        this.placeholder = str2 == null ? "" : str2;
    }

    public void a(float f, float f2) {
        this.x = f;
        this.y = f2;
    }

    public void b(float f, float f2) {
        this.width = Math.max(1.0f, f);
        this.height = Math.max(1.0f, f2);
    }

    public void a(float f) {
        this.width = Math.max(1.0f, f);
    }

    public void a(float f, float f2, float f3, float f4) {
        this.x = f;
        this.y = f2;
        this.width = Math.max(1.0f, f3);
        this.height = Math.max(1.0f, f4);
    }

    public void b(float f) {
        this.height = Math.max(1.0f, f);
    }

    public void a(Color color, Color color2) {
        if (color != null) {
            this.background = color;
        }
        if (color2 != null) {
            this.foreground = color2;
        }
    }

    public void a(boolean z) {
        this.focused = z;
        if (z) {
            ACTIVE_INPUTS.add(this);
        } else {
            ACTIVE_INPUTS.remove(this);
        }
    }

    public void a(int i) {
        this.maxLength = Math.max(0, i);
        if (this.value.length() > this.maxLength) {
            this.value = this.value.substring(0, this.maxLength);
        }
    }

    public void a(String str) throws MatchException {
        setValue(str);
    }

    public void b(boolean z) {
        this.visible = z;
    }

    public void a(Consumer<String> consumer) {
        this.changeListener = consumer;
    }

    public String a() {
        return this.value;
    }

    public String b() {
        return this.placeholder;
    }

    public void b(String str) {
        this.placeholder = str == null ? "" : str;
    }

    public int c() {
        return this.maxLength;
    }

    public void b(int i) {
        a(i);
    }

    public boolean d() {
        return this.focused;
    }

    public void c(boolean z) {
        this.editable = z;
    }

    public void d(boolean z) {
        a(z);
    }

    public boolean e() {
        return this.editable;
    }

    public static boolean f() {
        return !ACTIVE_INPUTS.isEmpty();
    }

    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, float f3, float f4, int i, int i2, float f5) {
        a(f, f2, f3, f4);
    }

    public boolean a(int i, int i2) {
        return this.visible && contains(i, i2);
    }

    public boolean a(int i, int i2, int i3) {
        boolean zA = a(i, i2);
        if (i3 == 0) {
            a(zA);
        }
        return zA;
    }

    public boolean a(char c, int i) throws MatchException {
        if (!this.focused || !this.editable || Character.isISOControl(c)) {
            return false;
        }
        setValue(this.value + c);
        return true;
    }

    public float g() {
        return this.x;
    }

    public float h() {
        return this.y;
    }

    public float i() {
        return this.width;
    }

    public float j() {
        return this.height;
    }

    static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return str;
    }

    private void setValue(String str) throws MatchException {
        String strClean = clean(str);
        if (strClean.length() > this.maxLength) {
            strClean = strClean.substring(0, this.maxLength);
        }
        this.value = strClean;
        if (this.changeListener != null) {
            this.changeListener.accept(this.value);
        }
    }

    private String clean(String str) throws MatchException {
        if (str == null) {
            return "";
        }
        switch (this.inputType.ordinal()) {
            case EventPriority.MEDIUM /* 0 */:
            case 3:
            case 4:
            case 5:
                return str;
            case ConfigState.a /* 1 */:
                return str.replaceAll("[^0-9-]", "");
            case 2:
                return str.replaceAll("[^0-9+\\-., ]", "");
            default:
                throw new MatchException((String) null, (Throwable) null);
        }
    }

    private boolean contains(int i, int i2) {
        return ((float) i) >= this.x && ((float) i2) >= this.y && ((float) i) <= this.x + this.width && ((float) i2) <= this.y + this.height;
    }
}
