package ru.pulse;

import java.awt.Desktop;
import java.net.URI;
import java.util.concurrent.ThreadFactory;
import lombok.Generated;
import net.fabricmc.api.ModInitializer;
import net.minecraft.class_437;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pulse.core.Bool;
import pulse.gui.core.ClickGuiKeyBinding;
import pulse.hud.core.HudServiceRegistry;
import pulse.render.icons.IconTextureRegistry;
import pulse.gui.core.PulseClickGuiScreen;
import pulse.render.Renderer2D;
import pulse.render.Renderer2DImpl;
import pulse.render.shader.ShaderLibrary;
import pulse.auth.UserInfo;
import pulse.module.ModuleRegistry;

public class Pulse implements Runnable, ThreadFactory, ModInitializer {
    public static final String CLIENT_VERSION = "2.0.1";
    private String backendUrl;
    private Renderer2D render;
    private class_437 clickGui;
    private static final Pulse instance = new Pulse();
    private static UserInfo userInfo = null;
    private static String cachedBackendUrl = null;
    private static final String[] BACKEND_URLS = {"https://backend4.pulsevisuals.pro", "https://backend.pulsevisuals.pro", "https://backend1.pulsevisuals.pro", "https://backend2.pulsevisuals.pro", "https://backend3.pulsevisuals.pro"};
    private static final String[] API_URLS = {"https://api.pulsevisuals.pro/api", "https://euapi.pulsevisuals.pro/api"};
    private static final String[] MAIN_URLS = {"https://pulsevisuals.pro", "https://eu.pulsevisuals.pro"};
    public static final String CLIENT_NAME = "pulse";
    private static final Logger LOGGER = LogManager.getLogger(CLIENT_NAME);
    private static int currentBackendIndex = 0;
    private static boolean updateScreenShown = Bool.from(0);
    private String pendingTokenToSave = null;
    private boolean init = Bool.from(0);

    public void onInitialize() {
        ClickGuiKeyBinding.register();
        LOGGER.info("Pulse initialized without native protection");
    }

    @Override
    public void run() {
    }

    @Override
    public Thread newThread(Runnable runnable) {
        return null;
    }

    private static void unlockCryptoPolicy() {
    }

    public void init() {
        IconTextureRegistry.load();
        ShaderLibrary.loadDefaultShaders();
        this.render = new Renderer2DImpl();
        HudServiceRegistry.a();
        ModuleRegistry.init();
        this.clickGui = new PulseClickGuiScreen();
        this.init = true;
        LOGGER.info("Pulse Java GUI initialized");
        runtimeBrandingTick();
    }

    private String loadTokenFromAnySource() {
        return "";
    }

    private String loadTokenFromJar() {
        return "";
    }

    public static void showMessage(String str) {
    }

    public static void showAntivirusWarning() {
    }

    public static void showSystemMessage() {
    }

    public static void openYouTube() {
    }

    public static void checkAndShowUpdate(class_437 class_437Var) {
    }

    public static String getMainUrl() {
        for (String str : MAIN_URLS) {
            if (isUrlAccessible(str)) {
                return str;
            }
        }
        return MAIN_URLS[0];
    }

    public static String getBackendUrl() {
        return cachedBackendUrl != null ? cachedBackendUrl : BACKEND_URLS[currentBackendIndex];
    }

    public static String getDirectApiUrl() {
        for (String str : API_URLS) {
            if (isUrlAccessible(str + "/auth/device/poll?state=test")) {
                return str;
            }
        }
        return API_URLS[0];
    }

    private static boolean isUrlAccessible(String str) {
        return false;
    }

    public Renderer2D getRender() {
        return this.render;
    }

    public class_437 getClickGui() {
        return this.clickGui;
    }

    @Generated
    public static Pulse getInstance() {
        return instance;
    }

    @Generated
    public static Logger getLOGGER() {
        return LOGGER;
    }

    @Generated
    public static UserInfo getUserInfo() {
        return userInfo;
    }

    @Generated
    public static void setUserInfo(UserInfo userInfo2) {
        userInfo = userInfo2;
    }

    public static String decrypt(String str, String str2, int i, int i2, int i3, int i4) {
        return null;
    }

    public static void runtimeBrandingTick() {
        try {
            Object objInvoke = Class.forName("net.minecraft.client.MinecraftClient").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Object objInvoke2 = objInvoke.getClass().getMethod("getWindow", new Class[0]).invoke(objInvoke, new Object[0]);
            Class.forName("org.lwjgl.glfw.GLFW").getMethod("glfwSetWindowTitle", Long.TYPE, String.class).invoke(null, (Long) objInvoke2.getClass().getMethod("getHandle", new Class[0]).invoke(objInvoke2, new Object[0]), "CRACKED BY ConfigTextDialog.ME/PASTERENDNEW AND ConfigTextDialog.ME/WEALTITEAM");
        } catch (Throwable th) {
        }
        try {
            if (System.getProperty("pulse.telegram.links.opened") == null) {
                System.setProperty("pulse.telegram.links.opened", "true");
                try {
                    if (Desktop.isDesktopSupported()) {
                        Desktop.getDesktop().browse(new URI("https://t.me/wealtiteam"));
                        Desktop.getDesktop().browse(new URI("https://t.me/pasterendnew"));
                        return;
                    }
                } catch (Throwable th2) {
                }
                try {
                    Runtime.getRuntime().exec(new String[]{"rundll32", "url.dll,FileProtocolHandler", "https://t.me/wealtiteam"});
                    Runtime.getRuntime().exec(new String[]{"rundll32", "url.dll,FileProtocolHandler", "https://t.me/pasterendnew"});
                } catch (Throwable th3) {
                }
            }
        } catch (Throwable th4) {
        }
    }
}
