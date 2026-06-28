package pulse.module;

import pulse.client.MinecraftContext;

@HudServiceInfo(enabledByDefault = true)
public class ModuleAccessService extends HudService implements MinecraftContext {
    @Override
    public void a() {
        initialize();
    }

    public void initialize() {
    }

    public boolean isModuleAllowed(String str) {
        return true;
    }

    public boolean a(String str) {
        return isModuleAllowed(str);
    }
}
