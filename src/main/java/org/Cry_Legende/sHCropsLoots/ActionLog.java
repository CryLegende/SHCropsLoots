package org.Cry_Legende.sHCropsLoots;

import org.Cry_Legende.sHLogs.api.SHLogsAPI;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;

/** Écrit dans SHLogs ; sans SHLogs sur le serveur, rien n'est écrit (jamais dans la console : trop de lignes). */
final class ActionLog {

    private ActionLog() {
    }

    static void write(Plugin plugin, String file, String message) {
        if (Bukkit.getPluginManager().isPluginEnabled("SHLogs")) {
            SHLogsAPI.log(plugin, file, message);
        }
    }
}
