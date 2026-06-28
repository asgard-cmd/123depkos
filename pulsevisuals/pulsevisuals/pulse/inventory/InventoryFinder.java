package pulse.inventory;

import java.util.Optional;
import java.util.function.Predicate;
import lombok.Generated;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import pulse.client.MinecraftContext;

public final class InventoryFinder implements MinecraftContext {
    public static int a;
    public static boolean b;

    public static Optional<Integer> a(Predicate<class_1799> predicate, boolean z, boolean z2) {
        int i;
        class_1661 class_1661VarMethod_31548 = c.field_1724.method_31548();
        int i2 = !z ? 9 : 36;
        for (int i3 = 0; i3 < i2; i3++) {
            if (predicate.test(class_1661VarMethod_31548.method_5438(i3))) {
                if (!z || z2) {
                    return Optional.of(Integer.valueOf(i3));
                }
                if (i3 >= 9) {
                    i = i3;
                } else {
                    int i4 = i3;
                    i = (i4 ^ 36) + (2 * (i4 & 36));
                }
                return Optional.of(Integer.valueOf(i));
            }
        }
        return Optional.empty();
    }

    @Generated
    private InventoryFinder() {
        throw new UnsupportedOperationException(b("ʦ䐎ʛ䐕˒䐏ʁ䑆ʓ䑆ʇ䐒ʛ䐊ʛ䐒ʋ䑆ʑ䐊ʓ䐕ʁ䑆ʓ䐈ʖ䑆ʑ䐇ʜ䐈ʝ䐒˒䐄ʗ䑆ʛ䐈ʁ䐒ʓ䐈ʆ䐏ʓ䐒ʗ䐂", "`ꟳꓺꁡꤐ絺蹙⑿譸㑢f\ua7ef꒹ꁢꥊ絟蹄⑬謂㑣{\ua7ea꒦", 917176448, -1559279354, 237378993, 411156));
    }

    public static String b(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
