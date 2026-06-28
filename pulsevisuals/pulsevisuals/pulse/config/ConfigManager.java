package pulse.config;

import java.awt.Color;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import net.minecraft.class_310;
import pulse.config.CloudConfigRepository;
import pulse.config.ConfigState;
import pulse.gui.core.DockPanelController;
import pulse.hud.notifications.Notification;
import pulse.module.ClientModule;
import pulse.module.ModuleRegistry;
import pulse.settings.BooleanSetting;
import pulse.settings.ColorSetting;
import pulse.settings.ItemToggleSetting;
import pulse.settings.KeySetting;
import pulse.settings.ModeSetting;
import pulse.settings.Setting;
import pulse.settings.SettingGroup;
import pulse.settings.SliderSetting;
import pulse.settings.TokenSetting;
import ru.pulse.Pulse;

public class ConfigManager {
    private static final int b = 30;
    private CloudConfigRepository d;
    private ScheduledExecutorService e;
    private volatile boolean f = Bool.from(0);
    private static final ConfigManager a = new ConfigManager();
    private static final DateTimeFormatter c = DateTimeFormatter.ISO_LOCAL_DATE;

    private ConfigManager() {
    }

    public static ConfigManager a() {
        return a;
    }

    public void b() {
    }

    public void c() {
    }

    public void d() {
    }

    private void m() {
        if (this.e != null) {
            this.e.shutdown();
        }
        this.e = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "\ue5e4㙦쇱㘆쇧\u1317\ue5e4㙦\ue17e㘆쇧㘷\ue5e4㙦\ue589㘆쇧㊃\ue5e4㙦\ue17e㘆쇧ሏ\ue5e4㙦\ue177㘆쇧㙯\ue5e4㙦\ue5d9㘆쇧㚤\ue5e4㙦\ue581㘆쇧㘶\ue5e4㙦\ue17e㘆쇧㊓\ue5e4㙦\ue170㘆쇧㙦\ue5e4㙦\ue5df");
            thread.setDaemon(Bool.from(1));
            return thread;
        });
        this.e.scheduleAtFixedRate(() -> {
            if (this.d == null || !this.d.i()) {
                return;
            }
            try {
                this.d.a(l(), (Runnable) null, (Consumer<String>) null);
            } catch (Exception e) {
            }
        }, 30L, 30L, TimeUnit.SECONDS);
    }

    public void e() {
    }

    public void f() {
    }

    public void a(String str, Runnable runnable, Consumer<String> consumer) {
        if (runnable != null) {
            runnable.run();
        }
    }

    public void b(String str, Runnable runnable, Consumer<String> consumer) {
        if (str != null) {
            CloudConfigRepository cloudConfigRepositoryJ = j();
            if (cloudConfigRepositoryJ != null) {
                try {
                    Field declaredField = CloudConfigRepository.class.getDeclaredField("i");
                    declaredField.setAccessible(true);
                    ((Map) declaredField.get(cloudConfigRepositoryJ)).remove(str);
                } catch (Throwable th) {
                }
            }
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public void a(String str, String str2, Runnable runnable, Consumer<String> consumer) {
    }

    public boolean a(String str) {
        return false;
    }

    public String g() {
        return "default";
    }

    public void h() {
    }

    public boolean i() {
        return true;
    }

    public CloudConfigRepository j() {
        if (this.d == null) {
            this.d = new CloudConfigRepository(AccountServiceClient.A());
            try {
                CloudConfigRepository.RemoteConfigRecord remoteConfigRecord = new CloudConfigRepository.RemoteConfigRecord();
                remoteConfigRecord.b = "default";
                remoteConfigRecord.c = "";
                remoteConfigRecord.g = System.currentTimeMillis();
                Field declaredField = CloudConfigRepository.class.getDeclaredField("i");
                declaredField.setAccessible(true);
                ((Map) declaredField.get(this.d)).put("default", remoteConfigRecord);
            } catch (Throwable th) {
            }
        }
        return this.d;
    }

    public void a(String str, int i, Integer num, Integer num2, Consumer<String> consumer, Consumer<String> consumer2) {
    }

    public void c(String str, Runnable runnable, Consumer<String> consumer) {
        CloudConfigRepository cloudConfigRepositoryJ;
        if (str == null || str.trim().isEmpty() || (cloudConfigRepositoryJ = j()) == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            CloudConfigRepository.RemoteConfigRecord remoteConfigRecord = new CloudConfigRepository.RemoteConfigRecord();
            remoteConfigRecord.b = strTrim;
            remoteConfigRecord.c = "";
            remoteConfigRecord.g = System.currentTimeMillis();
            Field declaredField = CloudConfigRepository.class.getDeclaredField("i");
            declaredField.setAccessible(true);
            ((Map) declaredField.get(cloudConfigRepositoryJ)).put(strTrim, remoteConfigRecord);
        } catch (Throwable th) {
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    public List<CloudConfigRepository.SharedConfigRecord> k() {
        return Collections.emptyList();
    }

    public void a(int i, Consumer<ConfigState> consumer, Consumer<String> consumer2) {
    }

    public ConfigState l() {
        return null;
    }

    public void a(ConfigState configState) {
    }

    private Map<String, ConfigState.ModuleState> n() {
        HashMap map = new HashMap();
        for (ClientModule clientModule : ModuleRegistry.all()) {
            ConfigState.ModuleState moduleState = new ConfigState.ModuleState();
            moduleState.a(clientModule.k());
            moduleState.a(clientModule.j());
            moduleState.a(a(clientModule.m()));
            map.put(clientModule.g(), moduleState);
        }
        return map;
    }

    private Map<String, ConfigState.SettingState> a(List<Setting<?>> list) {
        HashMap map = new HashMap();
        for (Setting<?> setting : list) {
            if (!(setting instanceof SettingGroup)) {
                ConfigState.SettingState settingState = new ConfigState.SettingState();
                if (setting instanceof BooleanSetting) {
                    settingState.a("ꠔⰴꡱⲗ꠫Ⲭꠔⰴ\ua87fⲗ꠫\u0895ꠔⰴ谷ⲗ꠫ࢻꠔⰴ\ua879");
                    settingState.a(Boolean.valueOf(((BooleanSetting) setting).a()));
                } else if (setting instanceof SliderSetting) {
                    settingState.a("ꠔ⦛\ua879⤸겖⥝ꠔ⦛\ua87cbꠔ⦛谷r");
                    settingState.a(Float.valueOf(((SliderSetting) setting).a()));
                } else if (setting instanceof ColorSetting) {
                    ColorSetting colorSetting = (ColorSetting) setting;
                    settingState.a("ꠔ芍谻舤贁艊ꠔ芍\ua878舤贁艊ꠔ芍ꠡ");
                    settingState.a(Float.valueOf(colorSetting.c()));
                    settingState.b(Float.valueOf(colorSetting.d()));
                    settingState.c(Float.valueOf(colorSetting.e()));
                } else if (setting instanceof KeySetting) {
                    settingState.a("ꠔ瑠贁瓆谹僬ꠔ瑠谚");
                    settingState.a(Integer.valueOf(((KeySetting) setting).a()));
                } else if (setting instanceof ModeSetting) {
                    ModeSetting modeSetting = (ModeSetting) setting;
                    settingState.a("ꠔ駈\ua87c饠ꢲ鷯ꠔ駈谰饠ꢲ餁");
                    settingState.a(modeSetting.k());
                    if (modeSetting.c()) {
                        settingState.a(modeSetting.e().stream().mapToInt((v0) -> {
                            return v0.intValue();
                        }).toArray());
                    }
                } else if (setting instanceof TokenSetting) {
                    settingState.a("ꠔᯪ谙ᭊ\ua87b㽙ꠔᯪ谹ᭊ\ua87b᭰ꠔᯪ调");
                    settingState.a((Object) ((TokenSetting) setting).a());
                } else if (setting instanceof ItemToggleSetting) {
                    ItemToggleSetting itemToggleSetting = (ItemToggleSetting) setting;
                    settingState.a("ꠔ놓谙넹谁떴ꠔ놓谷넹谁넅ꠔ놓겒넹谁떯ꠔ놓\ua878넹谁떯ꠔ놓ꠡ");
                    settingState.a(Boolean.valueOf(itemToggleSetting.a()));
                    settingState.a(Integer.valueOf(itemToggleSetting.e()));
                } else {
                    Pulse.getLOGGER().warn("ꠔ慻겊懜谰敃ꠔ慻\ua878懜谰䗌ꠔ慻谂懜谰懡ꠔ慻겒懜谰䗌ꠔ慻\ua879懜谰懠ꠔ慻谙懜谰懦ꠔ慻꡴懜谰䗓ꠔ慻\ua879懜谰䗓ꠔ慻谁懜谰懥ꠔ慻ꠡ懜谰敝ꠔ敟谺懜谰憽ꠔ慻\ua879懜谰懩ꠔ慻\ua879懜谰䗌ꠔ慻谅懜谰䗴ꠔ敟谺懜谰䓈ꠔ慻谷懜谰憱ꠔ慻调懜谰憹ꠔ慻\ua879懜谰懦ꠔ敟谺懜谰憱ꠔ慻谚懜谰憳ꠔ慻谷懜谷憸ꠔ敟谺懜谰䗲ꠔ慻꠬懜谷懣ꠔ慻谾懜谰䗌ꠔ慻ꠡ懜谷懣ꠔ慻ꠠ懜谰懥ꠔ慻调懜谰憱ꠔ慻谙懜谰䗴ꠔ慻谁懜谷憸ꠔ敟谺懜谰䗲ꠔ慻꠬", setting.getClass().getSimpleName(), setting.f());
                }
                map.put(setting.f(), settingState);
            }
        }
        return map;
    }

    private List<ConfigState.FriendHistoryState> o() {
        ArrayList arrayList = new ArrayList();
        FriendsPanel friendsPanelV = v();
        if (friendsPanelV != null) {
            for (HistoryEntry historyEntry : friendsPanelV.a()) {
                ConfigState.FriendHistoryState friendHistoryState = new ConfigState.FriendHistoryState();
                friendHistoryState.a(historyEntry.a());
                friendHistoryState.b(historyEntry.b().format(c));
                arrayList.add(friendHistoryState);
            }
        }
        return arrayList;
    }

    private List<ConfigState.NotificationState> p() {
        ArrayList arrayList = new ArrayList();
        for (Notification notification : NotificationStore.a()) {
            if (!notification.j()) {
                ConfigState.NotificationState notificationState = new ConfigState.NotificationState();
                notificationState.a(notification.a());
                notificationState.a(notification.b());
                notificationState.b(notification.c());
                notificationState.c(notification.d());
                notificationState.d(notification.e().getRGB());
                notificationState.b(notification.f().name());
                notificationState.a(notification.j());
                notificationState.a(notification.k());
                notificationState.e(notification.l());
                notificationState.b(notification.n());
                arrayList.add(notificationState);
            }
        }
        return arrayList;
    }

    private ConfigState.MarkerOptionsState q() {
        ConfigState.MarkerOptionsState markerOptionsState = new ConfigState.MarkerOptionsState();
        markerOptionsState.a(MarkerOptions.a());
        markerOptionsState.a(MarkerOptions.b());
        markerOptionsState.b(MarkerOptions.c());
        markerOptionsState.c(MarkerOptions.d());
        markerOptionsState.d(MarkerOptions.e());
        return markerOptionsState;
    }

    private Map<String, ConfigState.HudElementState> r() {
        HashMap map = new HashMap();
        HudElementManager hudElementManagerA = HudElementManager.a();
        if (hudElementManagerA.i() != null) {
            map.put("\uf601蝔툪蝦\uf639華\uf601蝔툠蝦\uf639菩\uf601蝔\uf63f蝦\uf639菮\uf601蝔툫", a(hudElementManagerA.i()));
        }
        if (hudElementManagerA.j() != null) {
            map.put("\uf601㷍\uf63a㷴\uf295㷆\uf601㷍툠㷴\uf295㥫\uf601㷍툒㷴\uf295㶒\uf601㷍툫", a(hudElementManagerA.j()));
        }
        if (hudElementManagerA.k() != null) {
            map.put("\uf601∬\uf630∔팑ؖ\uf601∬\uf63f∔팑∯\uf601∬툓∔팑ؖ\uf601∬툑∔팑ڊ\uf601∬툫", a(hudElementManagerA.k()));
        }
        if (hudElementManagerA.l() != null) {
            map.put("\uf601퉝툠퉪\uf2ab훡\uf601퉝\uf661퉪\uf2ab훧\uf601퉝툒퉪\uf2ab퉟\uf601퉝\uf637퉪\uf2ab툉\uf601퉝툓", a(hudElementManagerA.l()));
        }
        return map;
    }

    private ConfigState.HudElementState a(HudElement hudElement) {
        return new ConfigState.HudElementState(hudElement.t().a(), hudElement.t().b(), hudElement.g());
    }

    private String s() {
        DockPanelController dockPanelControllerJ;
        try {
            if ((Pulse.getInstance().getClickGui() instanceof PulseClickGuiScreen) && (dockPanelControllerJ = ((PulseClickGuiScreen) Pulse.getInstance().getClickGui()).j()) != null) {
                return dockPanelControllerJ.a().name();
            }
        } catch (Exception e) {

            Pulse.getLOGGER().error("턗싌ಸ\ue6e8털싌ಸ슪턴싌ಸ\ue6ed텱싌ಸ\ue6ee턾싌⣛슢턲싌ಸ\ue6e8턡싌ಸ\ue6ee턤싌ಸ\ue6ea턴싌⣛슢턲싌ಸ\ue6e8턥싌ಸ\ue6d2턶싌ಸ슯턣싌ಸ\ue7d2턴싌ಸ슣텱싌ಸ싲턾싌ಸ슣털싌ಸ\ue6ee털싌ಸ슯턿", e);
        }
        return "턓㒕ಲ』턅㒕ಲ㒠턞㒕ಲ」";
    }

    private ConfigState.NotificationSettingsState t() {
        ConfigState.NotificationSettingsState notificationSettingsState = new ConfigState.NotificationSettingsState();
        HudNotificationCenter hudNotificationCenterA = HudNotificationCenter.a();
        if (hudNotificationCenterA != null) {
            HudNotificationSettingsPanel hudNotificationSettingsPanelI = hudNotificationCenterA.i();
            notificationSettingsState.a(hudNotificationSettingsPanelI.h());
            notificationSettingsState.b(hudNotificationSettingsPanelI.i());
            notificationSettingsState.c(hudNotificationSettingsPanelI.j());
            notificationSettingsState.d(hudNotificationSettingsPanelI.k());
            notificationSettingsState.e(hudNotificationSettingsPanelI.l());
        }
        return notificationSettingsState;
    }

    private void a(Map<String, ConfigState.ModuleState> map) {
        if (map != null) {
            for (ClientModule clientModule : ModuleRegistry.all()) {
                ConfigState.ModuleState moduleState = map.get(clientModule.g());
                if (moduleState != null) {
                    clientModule.a(moduleState.b());
                    clientModule.b(moduleState.a());
                    a(clientModule.m(), moduleState.c());
                }
            }
        }
    }

    private void a(List<Setting<?>> list, Map<String, ConfigState.SettingState> map) {
        if (map != null) {
            for (Setting<?> setting : list) {
                ConfigState.SettingState settingState = map.get(setting.f());
                if (settingState != null) {
                    try {
                        if (setting instanceof BooleanSetting) {

                            if ("밭된밚낃頇钬밭된벋낃頇钥밭된발낃頇閚밭된뢿".equals(settingState.a())) {
                                ((BooleanSetting) setting).a((Boolean) settingState.b());
                            }
                        }
                        if (setting instanceof SliderSetting) {

                            if ("밭ด뢿u밭ด뢼\u0a80뢠⺩밭ด발\u0a80뢠⺪".equals(settingState.a())) {
                                Object objB = settingState.b();
                                if (objB instanceof Number) {
                                    ((SliderSetting) setting).a(((Number) objB).floatValue());
                                }
                            }
                        }
                        if (setting instanceof ColorSetting) {

                            if ("밭\uf3fa뢲o밭\uf3fa뢽o밭\uf3fa뱊".equals(settingState.a())) {
                                ((ColorSetting) setting).a(settingState.c().floatValue(), settingState.d().floatValue(), settingState.e().floatValue());
                            }
                        }
                        if (setting instanceof KeySetting) {

                            if ("밭︐박懲뢠\udeac밭︐뱍".equals(settingState.a())) {
                                Object objB2 = settingState.b();
                                if (objB2 instanceof Number) {
                                    ((KeySetting) setting).a(((Number) objB2).intValue());
                                }
                            }
                        }
                        if (setting instanceof ModeSetting) {

                            if ("밭ᵭ뢼᧸뢭ᵯ밭ᵭ뢵᧸뢭ᵥ".equals(settingState.a())) {
                                ModeSetting modeSetting = (ModeSetting) setting;
                                Object objB3 = settingState.b();
                                if (objB3 instanceof Number) {
                                    modeSetting.a(Integer.valueOf(((Number) objB3).intValue()));
                                }
                                if (modeSetting.c() && settingState.f() != null) {
                                    HashSet hashSet = new HashSet();
                                    for (int i6 : settingState.f()) {
                                        hashSet.add(Integer.valueOf(i6));
                                    }
                                    modeSetting.a((Set<Integer>) hashSet);
                                }
                            }
                        }
                        if (setting instanceof TokenSetting) {

                            if ("밭횋밓툒餹투밭횋뱏툒餹퉶밭횋뱎".equals(settingState.a())) {
                                ((TokenSetting) setting).a((String) settingState.b());
                            }
                        }
                        if (setting instanceof ItemToggleSetting) {

                            if ("밭\ue93e밓t밭\ue93e발m밭\ue93e頫o밭\ue93e뢽o밭\ue93e뱊".equals(settingState.a())) {
                                ItemToggleSetting itemToggleSetting = (ItemToggleSetting) setting;
                                if (settingState.g() != null) {
                                    itemToggleSetting.a(settingState.g());
                                }
                                if (settingState.h() != null) {
                                    itemToggleSetting.a(new Color(settingState.h().intValue()));
                                }
                            }
                        }
                    } catch (Exception e) {

                        Pulse.getLOGGER().error("밭怯밑撽뱈撏밭怯밓撽뱈怬밭怯발撽뱈撌밭搛밟撽뱈擜밭怯벋撽頁怠밭怯뢰撽뱈怰밭怯뱏撽뱈怬밭怯뱍撽頁怠밭怯餍撽뱈急밭怯뱎撽뱈擜밭怯밓撽뱈搛밭怯뢶撽頁怺밭搛밟" + setting.f(), e);
                    }
                }
            }
        }
    }

    private void b(List<ConfigState.FriendHistoryState> list) {
        FriendsPanel friendsPanelV;
        if (list == null || (friendsPanelV = v()) == null) {
            return;
        }
        friendsPanelV.b();
        for (ConfigState.FriendHistoryState friendHistoryState : list) {
            try {
                friendsPanelV.a(new HistoryEntry(friendHistoryState.a(), LocalDate.parse(friendHistoryState.b(), c)));
            } catch (Exception e) {
                friendsPanelV.a(new HistoryEntry(friendHistoryState.a()));
            }
        }
    }

    private void c(List<ConfigState.NotificationState> list) {
        if (list != null) {
            NotificationStore.g().forEach(NotificationStore::b);
            for (ConfigState.NotificationState notificationState : list) {
                try {
                    NotificationStore.a(new Notification(notificationState.a(), notificationState.b(), notificationState.c(), notificationState.d(), new Color(notificationState.e()), Notification.Icon.valueOf(notificationState.f())));
                } catch (Exception e) {

                    Pulse.getLOGGER().error("ᦽŮ㶒Ō㶱Ŕᦇ⑾ᦥ╶ᦽŮᴴŌᦋŔ᧗טᦥĲᦽŮ᧖ō㴭ŔᦇיᦥװᦽŮᴡŌ㶟Ŕᦇׁᦤ◄ᦽŮᦄŌ㶱ŔᦇĶᦥĻᦽŮᴴŌ᧘Ŕ᧗Ŭᦤ◄" + notificationState.a(), e);
                }
            }
        }
    }

    private void a(ConfigState.MarkerOptionsState markerOptionsState) {
        if (markerOptionsState != null) {
            MarkerOptions.a(markerOptionsState.a());
            MarkerOptions.a(markerOptionsState.b());
            MarkerOptions.b(markerOptionsState.c());
            MarkerOptions.c(markerOptionsState.d());
        }
    }

    private void b(Map<String, ConfigState.HudElementState> map) {
        if (map != null) {
            HudElementManager hudElementManagerA = HudElementManager.a();
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            float fMethod_4489 = (float) (((double) class_310VarMethod_1551.method_22683().method_4489()) / 2.0d);
            float fMethod_4506 = (float) (((double) class_310VarMethod_1551.method_22683().method_4506()) / 2.0d);
            a(hudElementManagerA.i(), map.get("턡挭㘷掊턥挭㘷挝턾挭㘷枮턢"), fMethod_4489, fMethod_4506);
            a(hudElementManagerA.j(), map.get("턹侸㙬侄턥侸㙬䬫턴侸㙬䬹턢"), fMethod_4489, fMethod_4506);
            a(hudElementManagerA.k(), map.get("턲漎㋆䬬턾漎㋆䬥턵漎㋆䬬턦漎㋆䬫턢"), fMethod_4489, fMethod_4506);
            a(hudElementManagerA.l(), map.get("턥a턣g턴t턙u턵"), fMethod_4489, fMethod_4506);
            hudElementManagerA.d();
        }
    }

    private void a(HudElement hudElement, ConfigState.HudElementState hudElementState, float f, float f2) {
        if (hudElement == null || hudElementState == null) {
            return;
        }
        hudElement.t().a(hudElementState.a());
        hudElement.t().b(hudElementState.b());
        hudElement.b();
        float fA = hudElement.t().a(hudElement.n(), f);
        float fB = hudElement.t().b(hudElement.o(), f2);
        hudElement.a(fA);
        hudElement.b(fB);
    }

    private void b(String str) {
        DockPanelController dockPanelControllerJ;
        if (str != null) {
            try {
                DockPanelController.Dock dockValueOf = DockPanelController.Dock.valueOf(str);
                if ((Pulse.getInstance().getClickGui() instanceof PulseClickGuiScreen) && (dockPanelControllerJ = ((PulseClickGuiScreen) Pulse.getInstance().getClickGui()).j()) != null) {
                    dockPanelControllerJ.a(dockValueOf);
                }
            } catch (IllegalArgumentException e) {

                Pulse.getLOGGER().warn("턄㈑⯻㈨턺㈑⯻㈨턾㈑⯻ᘀ턿㈑ੁᘸ턲㈑⯻㉱턥㈑⯻ᘃ턶㈑⯻㈮턣㈑⯻ᘛ턴㈑⯻ᘺ텱㈑⯻ᘻ턾㈑⯻ᘺ털㈑⯻ᘱ털㈑⯻㈮턿㈑ੁ㚺텱" + str);
            } catch (Exception e2) {

                Pulse.getLOGGER().error("턗펧ຆ휡털펧ຆ휬턴d텱펧ຆ휴턾펧ຂ폎터펧ຆ펞턡펧ຆ휬턨펧ຂ폎턲펧ຆ휡턥e턶펧ຆ휯턣펧ຆ폌턴펧ຆ휳텱펧ຆ펞턾펧ຆ휳털펧ຆ휴털펧ຆ휯턿", e2);
            }
        }
    }

    private void a(ConfigState.NotificationSettingsState notificationSettingsState) {
        HudNotificationCenter hudNotificationCenterA;
        if (notificationSettingsState == null || (hudNotificationCenterA = HudNotificationCenter.a()) == null) {
            return;
        }
        HudNotificationSettingsPanel hudNotificationSettingsPanelI = hudNotificationCenterA.i();
        hudNotificationSettingsPanelI.a(notificationSettingsState.a());
        hudNotificationSettingsPanelI.b(notificationSettingsState.b());
        hudNotificationSettingsPanelI.c(notificationSettingsState.c());
        hudNotificationSettingsPanelI.d(notificationSettingsState.d());
        hudNotificationSettingsPanelI.e(notificationSettingsState.e());
    }

    private ConfigState.ClientColorState u() {
        ConfigState.ClientColorState clientColorState = new ConfigState.ClientColorState();
        ClientColor clientColor = ModuleRegistry.CLIENT_COLOR;
        clientColorState.a(clientColor.a.d());
        clientColorState.a(clientColor.b.c());
        clientColorState.b(clientColor.b.d());
        clientColorState.c(clientColor.b.e());
        clientColorState.d(clientColor.e.c());
        clientColorState.e(clientColor.e.d());
        clientColorState.f(clientColor.e.e());
        clientColorState.g(clientColor.f.c());
        clientColorState.h(clientColor.f.d());
        clientColorState.i(clientColor.f.e());
        return clientColorState;
    }

    private void a(ConfigState.ClientColorState clientColorState) {
        if (clientColorState != null) {
            ClientColor clientColor = ModuleRegistry.CLIENT_COLOR;
            String[] strArrA = clientColor.a.a();
            int i = 0;
            while (true) {
                if (i >= strArrA.length) {
                    break;
                }
                if (strArrA[i].equals(clientColorState.a())) {
                    clientColor.a.a(Integer.valueOf(i));
                    break;
                }
                i++;
            }
            clientColor.b.a(clientColorState.b(), clientColorState.c(), clientColorState.d());
            clientColor.e.a(clientColorState.e(), clientColorState.f(), clientColorState.g());
            clientColor.f.a(clientColorState.h(), clientColorState.i(), clientColorState.j());
        }
    }

    private FriendsPanel v() {
        FriendsTab friendsTabH;
        try {
            if (!(Pulse.getInstance().getClickGui() instanceof PulseClickGuiScreen) || (friendsTabH = ((PulseClickGuiScreen) Pulse.getInstance().getClickGui()).h()) == null) {
                return null;
            }
            return friendsTabH.e();
        } catch (Exception e) {

            Pulse.getLOGGER().error("룻\ude2b뢔a룻\ude2b뱸l룻\ude2b鷛d룻\ude2a뢕t룻\ude2b뢛 룻\ude2b뱶e룻\ude2b료 룻\ude2b뢔r룻\ude2b뱸e룻\ude2b룋d룻\ude2b룊L룻\ude2b뱸s룻\ude2b료P룻\ude2b룈n룻\ude2b鷛l", e);
            return null;
        }
    }

    public static String a(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }
}
