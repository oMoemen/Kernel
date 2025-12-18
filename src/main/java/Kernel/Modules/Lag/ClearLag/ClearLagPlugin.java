//package Kernel.Modules.Lag.ClearLag;
//
//import Kernel.Modules.Lag.ClearLag.manager.ItemManager;
//
//public final class ClearLagPlugin extends JavaPlugin {
//
//    private ItemManager itemManager;
//
//    @Override
//    public void onEnable() {
//        saveDefaultConfig();
//
//        itemManager = new ItemManager(this);
//        new ScanTask(this, itemManager).start();
//    }
//
//    @Override
//    public void onDisable() {
//        // clean shutdown if needed
//    }
//}
