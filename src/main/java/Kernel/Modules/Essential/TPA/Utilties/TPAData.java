package Kernel.Modules.Essential.TPA.Utilties;

import org.bukkit.scheduler.BukkitTask;

import java.util.HashMap;
import java.util.UUID;

public class TPAData {

    public static final HashMap<UUID, UUID> tpaRequests = new HashMap<>();

    public static final HashMap<UUID, BukkitTask> warmups = new HashMap<>();
}
