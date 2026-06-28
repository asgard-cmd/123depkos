package pulse.player;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_2703;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;

public final class PlayerListCache {
    private static final PlayerListCache INSTANCE = new PlayerListCache();
    private final Map<String, Integer> capeIdsByName = new ConcurrentHashMap();
    private final AccountServiceClient accountService = AccountServiceClient.A();
    private volatile String currentServer = "";

    private PlayerListCache() {
    }

    public static PlayerListCache c() {
        return INSTANCE;
    }

    public void a() {
        refreshServer();
        this.capeIdsByName.clear();
    }

    public void b() {
        this.currentServer = "";
        this.capeIdsByName.clear();
    }

    public void a(class_2703 class_2703Var) {
        refreshServer();
    }

    public boolean a(String str) {
        return b(str) != null;
    }

    public Integer b(String str) {
        if (str == null || str.isBlank()) {
            return null;
        }
        String strNormalize = normalize(str);
        Integer num = this.capeIdsByName.get(strNormalize);
        if (num != null) {
            return num;
        }
        Integer numA = a(str, e());
        if (numA != null) {
            this.capeIdsByName.put(strNormalize, numA);
        }
        return numA;
    }

    public Integer a(String str, String str2) {
        if (str == null || str.isBlank()) {
            return null;
        }
        try {
            return this.accountService.c(str, str2 == null ? "" : str2);
        } catch (RuntimeException e) {
            return null;
        }
    }

    private Collection<class_640> d() {
        class_634 class_634VarMethod_1562 = class_310.method_1551().method_1562();
        return class_634VarMethod_1562 == null ? Collections.emptyList() : class_634VarMethod_1562.method_45732();
    }

    private String e() {
        refreshServer();
        return this.currentServer;
    }

    private void refreshServer() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        this.currentServer = class_310VarMethod_1551.method_1558() == null ? "" : class_310VarMethod_1551.method_1558().field_3761;
    }

    private static String normalize(String str) {
        return str.toLowerCase(Locale.ROOT);
    }
}
