package pulse.config;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import net.minecraft.class_310;
import org.json.JSONArray;
import org.json.JSONObject;

public class CloudConfigRepository {
    private static int a = 22;
    private static int b = 23;
    private static int c = 24;
    private static int d = 25;
    private static int e = 26;
    private static int f = 27;
    private static int g = 28;
    private final AccountServiceClient h;
    private final Map<String, RemoteConfigRecord> i = new ConcurrentHashMap();
    private final List<SharedConfigRecord> j = new ArrayList();
    private volatile ConfigState k;
    private volatile String l;
    private volatile int m;
    private volatile boolean n;
    private volatile boolean o;
    private volatile Runnable p;

    public static class RemoteConfigRecord {
        public int a;
        public String b;
        public String c;
        public boolean d;
        public int e;
        public long f;
        public long g;

        public static RemoteConfigRecord a(JSONObject jSONObject) {
            RemoteConfigRecord remoteConfigRecord = new RemoteConfigRecord();
            remoteConfigRecord.a = jSONObject.optInt("鵼\uefd3류d", 0);
            remoteConfigRecord.b = jSONObject.optString("鵼➘륙⟸鵏⍡鵼➘륐⟸鵏⟍", "");
            remoteConfigRecord.c = jSONObject.optString("鵼뼄륾뽭駨뽞鵼뼄鵏뽭駨뼃鵼뼄륦뽭駨믲", "鵼\ue90a鵃n鵼\ue90a륜n鵼\ue90a륦w鵼\ue90a륙");
            remoteConfigRecord.d = jSONObject.optBoolean("鵼⏅류⎥鴛✳鵼⏅駿⎥鴛⌆鵼⏅鵏⎥鴛⏂鵼⏅鵎⎥鴛⎑", Bool.from(0));
            remoteConfigRecord.e = jSONObject.optInt("鵼৹鵎e鵼৹맨ছ駳ള鵼৹류ছ駳ⶵ鵼৹륙", 1);
            remoteConfigRecord.f = jSONObject.optLong("鵼\ue266鵋p鵼\ue266鴟a鵼\ue266鵏e鵼\ue266鴟A鵼\ue266鵏", System.currentTimeMillis());
            remoteConfigRecord.g = jSONObject.optLong("鵼쏨롦쎆鴛\ue716鵼쏨鴛쎆鴛\ue780鵼쏨鵏쎆鴛쏥鵼쏨鴟쎆鴛윁鵼쏨鵏", System.currentTimeMillis());
            return remoteConfigRecord;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public static class SharedConfigRecord {
        public int a;
        public String b;
        public String c;
        public String d;
        public String e;
        public int f;
        public long g;

        public static SharedConfigRecord a(JSONObject jSONObject) {
            SharedConfigRecord sharedConfigRecord = new SharedConfigRecord();
            sharedConfigRecord.a = jSONObject.optInt("幎呁穝呺广僤", 0);
            sharedConfigRecord.b = jSONObject.optString("幎졋幷졹嫍쳲幎졋年졹嫍쳡幎졋穇졹嫍졁幎졋帡졹嫍\uec7c幎졋并졹嫍졄幎졋年", "幎㭢帩㭟帥ὶ幎㭢穣㭟帥ὶ幎㭢广㭟帥ὖ幎㭢幾");
            sharedConfigRecord.c = jSONObject.optString("幎儱幾儊穟兤幎儱穧儊穟兦", "");
            sharedConfigRecord.d = jSONObject.optString("幎䌗穄䌭帡䍁幎䌗帧䌭帡䍍幎䌗帡䌭帡䞩幎䌗帢䌭帡䞴幎䌗穝䌭帡䞯幎䌗幾", "");
            sharedConfigRecord.e = jSONObject.optString("幎胾帢胈穤ꓪ幎胾年胈穤ꓐ幎胾穝胈穤ꓒ幎胾嫥胈穤ꗦ幎胾穧胈穤ꓨ幎胾竑胈穤ꓒ幎胾帩胈穤ꓪ幎胾帮", null);
            sharedConfigRecord.f = jSONObject.optInt("幎숛穄숩筟쉁幎숛嫥숩筟욮幎숛帮숩筟쉁幎숛并숩筟욤幎숛帧숩筟\ue606幎숛广숩筟욵幎숛幾숩筟숛", 0);
            sharedConfigRecord.g = jSONObject.optLong("幎Ω帢Έ穤Δ平ϻ幒➹幎Ω穜Έ穝Δ平Ͻ幒➽幎Ω穄Έ嫛Δ平➝", System.currentTimeMillis());
            return sharedConfigRecord;
        }

        public static String a(String str, String str2, int i, int i2, int i3, int i4) {
            return null;
        }
    }

    public CloudConfigRepository(AccountServiceClient accountServiceClient) {
        this.h = accountServiceClient;
    }

    public void a(JSONObject jSONObject) {
    }

    public void a(ConfigState configState, Runnable runnable, Consumer<String> consumer) {
    }

    public void a(String str, Runnable runnable, Consumer<String> consumer) {
    }

    public void a(ConfigState configState, String str, Runnable runnable, Consumer<String> consumer) {
    }

    public void b(String str, Runnable runnable, Consumer<String> consumer) {
    }

    public void a(String str, String str2, Runnable runnable, Consumer<String> consumer) {
    }

    public void c(String str, Runnable runnable, Consumer<String> consumer) {
    }

    public void a(String str, int i, Integer num, Integer num2, Consumer<String> consumer, Consumer<String> consumer2) {
    }

    public void d(String str, Runnable runnable, Consumer<String> consumer) {
    }

    public List<SharedConfigRecord> a() {
        return Collections.emptyList();
    }

    public void a(int i, Consumer<ConfigState> consumer, Consumer<String> consumer2) {
    }

    public void a(Runnable runnable) {
    }

    public void a(JSONArray jSONArray) {
    }

    public ConfigState b() {
        return null;
    }

    public String c() {
        return "";
    }

    public int d() {
        return 0;
    }

    public List<String> e() {
        return Collections.emptyList();
    }

    public RemoteConfigRecord a(String str) {
        return null;
    }

    public Collection<RemoteConfigRecord> f() {
        try {
            Field declaredField = CloudConfigRepository.class.getDeclaredField("i");
            declaredField.setAccessible(true);
            return new ArrayList(((Map) declaredField.get(this)).values());
        } catch (Throwable th) {
            return Collections.emptyList();
        }
    }

    public boolean g() {
        return false;
    }

    public void h() {
    }

    public boolean i() {
        return false;
    }

    public void a(ConfigState configState) {
    }

    public boolean b(ConfigState configState) {
        return false;
    }

    public void a(int i) {
    }

    private boolean j() {
        return Bool.from((!this.h.a() || this.h.s() == null || this.h.q() == null) ? 0 : 1);
    }

    private void b(Runnable runnable) {
        class_310.method_1551().execute(runnable);
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
