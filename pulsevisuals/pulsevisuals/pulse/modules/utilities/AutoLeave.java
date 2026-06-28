package pulse.modules.utilities;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import meteordevelopment.orbit.EventHandler;
import meteordevelopment.orbit.EventPriority;
import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_7439;
import pulse.module.ClientModule;
import pulse.module.ModuleCategory;
import pulse.module.ModuleInfo;
import pulse.settings.ModeSetting;

@ModuleInfo(a = "Auto Leave", b = "Автоматический выход при обнаружении игроков", c = ModuleCategory.UTILITIES)
public class AutoLeave extends ClientModule {
    private final ModeSetting e = new ModeSetting("Режим отключения", new String[]{"Выход с сервера", "/hub"}, "Выход с сервера");
    private final Map<Integer, Long> f = new HashMap();
    private boolean g = Bool.from(0);
    private boolean h = Bool.from(0);
    private boolean i = Bool.from(0);
    private int j = -1;
    private long k = 0;
    private long l = 0;
    private final Pattern m = Pattern.compile("\\((.*?)\\)\\s+.*?\\s+(\\S+)\\s+[—–-]\\s+(\\d+\\.\\d+)\\s+блоков");
    private final Pattern n = Pattern.compile(".*Команда будет доступна через\\s+(\\d+)\\s+мин\\.?\\s*(\\d+)?\\s*сек\\.?");
    private final Pattern o = Pattern.compile("Вокруг вас никого нет");
    private final Pattern p = Pattern.compile("Повторите текст еще раз\\.");
    public static int a;
    public static boolean b;

    @Override
    public void e() {
        super.e();
        this.f.clear();
        this.g = Bool.from(0);
        this.h = Bool.from(0);
        this.i = Bool.from(0);
        this.j = -1;
        this.k = 0L;
        this.l = 0L;
        if (o()) {
            this.h = Bool.from(1);
            this.k = System.currentTimeMillis();
        }
    }

    @Override
    public void f() {
        super.f();
        this.f.clear();
        this.g = Bool.from(0);
        this.h = Bool.from(0);
        this.i = Bool.from(0);
        this.l = 0L;
    }

    @EventHandler
    private void a(WorldChangeEvent worldChangeEvent) {
        if (o()) {
            this.g = Bool.from(0);
            this.h = Bool.from(1);
            this.i = Bool.from(0);
            this.k = System.currentTimeMillis();
        }
    }

    @EventHandler
    private void a(ClientTickEvent clientTickEvent) {
        if (o()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iN = n();
            if (iN != -1 && iN != this.j) {
                this.j = iN;
                this.g = Bool.from(0);
                this.i = Bool.from(0);
            }
            if (jCurrentTimeMillis - this.l > 1000) {
                this.l = jCurrentTimeMillis;
                p();
            }
            if (this.h) {
                if (this.j != -1) {
                    this.h = Bool.from(0);
                    Long l = this.f.get(Integer.valueOf(this.j));
                    if (l == null || jCurrentTimeMillis >= l.longValue()) {
                        q();
                        this.i = Bool.from(1);
                    }
                } else if (jCurrentTimeMillis - this.k > 5000) {
                    this.h = Bool.from(0);
                }
            }
            if (this.h || this.i || this.j == -1) {
                return;
            }
            Long l2 = this.f.get(Integer.valueOf(this.j));
            if (l2 == null || jCurrentTimeMillis >= l2.longValue()) {
                q();
                this.i = Bool.from(1);
            }
        }
    }

    private void p() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<Integer, Long>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Long> next = it.next();
            int iIntValue = next.getKey().intValue();
            if (jCurrentTimeMillis < next.getValue().longValue()) {
            } else {
                it.remove();
                if (iIntValue == this.j && !this.i) {
                    if (!this.g) {
                        q();
                        this.i = Bool.from(1);
                    } else if (b) {
                        throw new IllegalAccessError();
                    }
                }
            }
        }
    }

    @EventHandler
    public void a(PacketEvent packetEvent) {
        if (o()) {
            class_7439 class_7439VarD = packetEvent.d();
            if (class_7439VarD instanceof class_7439) {
                String strMethod_539 = class_124.method_539(class_7439VarD.comp_763().getString());
                if (strMethod_539.contains("[✇] Радар ›")) {
                    this.g = Bool.from(1);
                }
                Matcher matcher = this.n.matcher(strMethod_539);
                if (matcher.find()) {
                    a(matcher);
                    packetEvent.b();
                    return;
                }
                if (this.g) {
                    if (this.o.matcher(strMethod_539).find()) {
                        this.g = Bool.from(0);
                        this.i = Bool.from(0);
                    } else if (this.m.matcher(strMethod_539).find()) {
                        a(strMethod_539);
                    } else if (this.p.matcher(strMethod_539).find()) {
                        packetEvent.b();
                        q();
                    }
                }
            }
        }
    }

    private void q() {
        if (c.field_1724 != null) {
            ChatMessages.a("near max");
            this.g = Bool.from(1);
        }
    }

    private void a(Matcher matcher) {
        this.g = Bool.from(0);
        this.i = Bool.from(0);
        this.f.put(Integer.valueOf(this.j), Long.valueOf(System.currentTimeMillis() + (((((long) Integer.parseInt(matcher.group(1))) * 60) + ((long) (matcher.group(2) != null ? Integer.parseInt(matcher.group(2)) : 0))) * 1000) + 2000));
    }

    private void a(String str) {
        Matcher matcher = this.m.matcher(str);
        if (matcher.find()) {
            String strGroup = matcher.group(2);
            if (FriendLookup.a(strGroup)) {
                this.g = Bool.from(0);
                this.i = Bool.from(0);
                return;
            }
            this.g = Bool.from(0);
            this.i = Bool.from(0);
            String str2 = "Обнаружен игрок " + strGroup + " на расстоянии " + matcher.group(3) + " блоков";
            if (c.field_1724 != null) {
                if (this.e.b("Выход с сервера")) {
                    if (c.method_1562() != null) {
                        c.method_1562().method_48296().method_10747(class_2561.method_30163(str2));
                    }
                } else {
                    if (this.e.b("/hub")) {
                        ChatMessages.a("hub");
                        ChatMessages.a((Object) str2);
                    }
                }
            }
        }
    }

    public int n() {
        try {
            if (c.field_1705 == null || c.field_1705.method_1750() == null) {
                return -1;
            }
            class_2561 header = c.field_1705.method_1750().getHeader();
            if (header == null) {
                return -1;
            }
            String strMethod_539 = class_124.method_539(header.getString());
            if (strMethod_539 != null) {

                if (strMethod_539.contains("Анархия-")) {

                    String[] strArrSplit = strMethod_539.split("Анархия-");
                    if (strArrSplit.length < 2) {
                        return -1;
                    }
                    try {
                        return Integer.parseInt(strArrSplit[1].trim());
                    } catch (NumberFormatException e) {
                        return -1;
                    }
                }
            }
            return -1;
        } catch (Exception e2) {
            return -1;
        }
    }

    public boolean o() {
        if (c.field_1687 != null) {
            if (c.field_1687.method_27983().method_29177().toString().equals("minecraft:overworld")) {
                if (!c.method_1542()) {
                    return Bool.from(1);
                }
            } else if (b) {
            }
        }
        return Bool.from(0);
    }

    public static String c(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
