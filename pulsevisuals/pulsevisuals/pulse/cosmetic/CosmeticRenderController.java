package pulse.cosmetic;

import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_591;
import net.minecraft.class_630;
import net.minecraft.class_742;

public class CosmeticRenderController {
    private static CosmeticRenderController c;
    private final CosmeticModelRenderer d = CosmeticModelRenderer.a();
    private final MatrixTransformStack e = new MatrixTransformStack();
    private static final float f = 57.295776f;
    public static int a;
    public static boolean b;

    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$pulse$AttachmentPoint = new int[AttachmentPoint.values().length];

        static {
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.HEAD.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.ABOVE_HEAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.BODY.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.RIGHT_ARM.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.LEFT_ARM.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.RIGHT_LEG.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.LEFT_LEG.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$pulse$AttachmentPoint[AttachmentPoint.FREE.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    public static CosmeticRenderController a() {
        if (c == null) {
            c = new CosmeticRenderController();
        }
        return c;
    }

    public void a(CosmeticModel cosmeticModel, class_742 class_742Var, class_4587 class_4587Var, class_4597 class_4597Var, int i, class_591 class_591Var, float f2) {
        if (cosmeticModel == null || cosmeticModel.e() == null) {
            return;
        }
        this.e.a(class_4587Var);
        this.e.a();
        float fA = a(cosmeticModel, class_591Var);
        this.e.f(180.0f);
        this.e.a(cosmeticModel.h(), cosmeticModel.i() + fA, cosmeticModel.j());
        this.e.e(cosmeticModel.k());
        this.e.d(cosmeticModel.l());
        this.e.f(cosmeticModel.m());
        this.e.b(cosmeticModel.g(), cosmeticModel.g(), cosmeticModel.g());
        this.d.a(cosmeticModel, class_4587Var, class_4597Var, i);
        this.e.b();
    }

    private float a(CosmeticModel cosmeticModel, class_591 class_591Var) {
        float f2 = 0.0f;
        AttachmentPoint attachmentPointF = cosmeticModel.f();
        if (class_591Var == null) {
            return 0.0f;
        }
        switch (AnonymousClass1.$SwitchMap$pulse$AttachmentPoint[attachmentPointF.ordinal()]) {
            case ConfigState.a /* 1 */:
                a(class_591Var.field_3398);
                f2 = 0.5f;
                break;
            case 2:
                f2 = 0.75f;
                break;
            case 3:
                a(class_591Var.field_3391);
                f2 = -0.3f;
                break;
            case 4:
                a(class_591Var.field_3401);
                f2 = -0.25f;
                break;
            case 5:
                a(class_591Var.field_27433);
                f2 = -0.25f;
                break;
            case 6:
                a(class_591Var.field_3392);
                f2 = -0.35f;
                break;
            case 7:
                a(class_591Var.field_3397);
                f2 = -0.35f;
                break;
        }
        return f2;
    }

    private void a(class_630 class_630Var) {
        this.e.a(class_630Var.field_3657 * 0.0625f, class_630Var.field_3656 * 0.0625f, class_630Var.field_3655 * 0.0625f);
        this.e.d(class_630Var.field_3654 * f, class_630Var.field_3675 * f, class_630Var.field_3674 * f);
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
