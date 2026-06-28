package pulse.cosmetic;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2960;

public final class CapeTextureCache {
    private static final CapeTextureCache INSTANCE = new CapeTextureCache();
    private final Map<Integer, class_2960> texturesByUserId = new ConcurrentHashMap();

    private CapeTextureCache() {
    }

    public static CapeTextureCache getInstance() {
        return INSTANCE;
    }

    public void putCapeTexture(int i, class_2960 class_2960Var) {
        if (class_2960Var == null) {
            this.texturesByUserId.remove(Integer.valueOf(i));
        } else {
            this.texturesByUserId.put(Integer.valueOf(i), class_2960Var);
        }
    }

    public class_2960 getCapeTexture(int i) {
        return this.texturesByUserId.get(Integer.valueOf(i));
    }

    public void clear() {
        this.texturesByUserId.clear();
    }
}
