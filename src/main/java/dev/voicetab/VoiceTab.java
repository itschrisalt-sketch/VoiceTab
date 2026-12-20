package dev.voicetab;

import de.maxhenkel.voicechat.api.BukkitVoicechatService;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class VoiceTab extends JavaPlugin {

    private final VoiceState voiceState = new VoiceState();

    public VoiceState getVoiceState() {
        return voiceState;
    }

    @Override
    public void onEnable() {
        saveDefaultConfig();

        if (Bukkit.getPluginManager().getPlugin("voicechat") != null) {
            BukkitVoicechatService service = getServer().getServicesManager().load(BukkitVoicechatService.class);
            if (service != null) {
                service.registerPlugin(new VoiceChatHook(voiceState));
                getLogger().info("Hooked into Simple Voice Chat.");
            } else {
                getLogger().warning("Simple Voice Chat service not found.");
            }
        } else {
            getLogger().warning("Simple Voice Chat (voicechat) is not installed - nobody will show as connected.");
        }

        if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new VoiceTabExpansion(this).register();
            getLogger().info("Registered %voicetab_*% placeholders.");
        } else {
            getLogger().warning("PlaceholderAPI is not installed - TAB cannot read the placeholders.");
        }
    }

    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (!sender.hasPermission("voicetab.admin")) return true;
        reloadConfig();
        sender.sendMessage("§aVoiceTab config reloaded.");
        return true;
    }
}
