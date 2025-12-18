package Kernel.Main.Modules;

import Kernel.Core.Utilities.Module;
import java.util.HashMap;
import java.util.Map;

public class ModuleManager {

    private final Map<String, Module> modules = new HashMap<>();

    public void register(Module module) {
        modules.put(module.getName().toLowerCase(), module);
    }

    public void enableAll() {
        for (Module module : modules.values()) {
            module.enable();
        }
    }

    public void disableAll() {
        for (Module module : modules.values()) {
            module.disable();
        }
    }

    public Module getModule(String name) {
        return modules.get(name.toLowerCase());
    }

    public boolean isEnabled(String name) {
        Module module = getModule(name);
        return module != null && module.isEnabled();
    }
}
