package pulse.gui.core;

import net.minecraft.class_4587;

class DockPanelController implements ClickGuiOverlay {
    private final PulseClickGuiScreen screen;
    private Dock dock = Dock.BOTTOM;
    private boolean open;
    private boolean dragging;

    enum Dock {
        BOTTOM,
        LEFT,
        RIGHT
    }

    DockPanelController(PulseClickGuiScreen pulseClickGuiScreen) {
        this.screen = pulseClickGuiScreen;
    }

    public Dock a() {
        return this.dock;
    }

    public void a(Dock dock) {
        if (dock != null) {
            this.dock = dock;
        }
    }

    public boolean b() {
        return this.open;
    }

    public boolean c() {
        return this.dragging;
    }

    public boolean d() {
        return this.open || this.dragging;
    }

    public void e() {
        this.open = false;
        this.dragging = false;
    }

    public void b(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2) {
        a(class_4587Var, renderer2D, f, f2, i, i2);
    }

    @Override
    public void a(class_4587 class_4587Var, Renderer2D renderer2D, float f, float f2, int i, int i2) {
    }

    @Override
    public void a(float f, float f2, int i, int i2) {
        this.open = true;
        this.dragging = true;
    }

    @Override
    public void b(float f, float f2, int i, int i2) {
        this.dragging = false;
    }

    public void c(float f, float f2, int i, int i2) {
        this.dragging = false;
    }

    public void a(float f, float f2, int i, int i2, double d, double d2) {
    }
}
