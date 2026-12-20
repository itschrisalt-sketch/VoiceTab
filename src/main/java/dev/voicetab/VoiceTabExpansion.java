package dev.voicetab;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Placeholders (read by TAB through PlaceholderAPI):
 *   %voicetab_icon%       icon for current state
 *   %voicetab_status%     word for current state
 *   %voicetab_speaking%   true / false
 *   %voicetab_connected%  true / false (connected, muted or speaking)
 */
public class VoiceTabExpansion extends PlaceholderExpansion {

    private final VoiceTab plugin;

    public VoiceTabExpansion(VoiceTab plugin) {
        this.plugin = plugin;
    }

    @Override public @NotNull String getIdentifier() { return "voicetab"; }
    @Override public @NotNull String getAuthor() { return "you"; }
    @Override public @NotNull String getVersion() { return plugin.getDescription().getVersion(); }
    @Override public boolean persist() { return true; }
    @Override public boolean canRegister() { return true; }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if (player == null) return "";
        long timeout = plugin.getConfig().getLong("speaking-timeout-ms", 350);
        VoiceState.State s = plugin.getVoiceState().get(player.getUniqueId(), timeout);
        String key = switch (s) {
            case SPEAKING -> "speaking";
            case CONNECTED -> "connected";
            case MUTED -> "muted";
            default -> "no-voicechat";
        };

        switch (params.toLowerCase()) {
            case "icon":
                return color(plugin.getConfig().getString("icons." + key, ""));
            case "status":
                return color(plugin.getConfig().getString("status." + key, ""));
            case "speaking":
                return String.valueOf(s == VoiceState.State.SPEAKING);
            case "connected":
                return String.valueOf(s != VoiceState.State.NONE);
            default:
                return null;
        }
    }

    private String color(String in) {
        return ChatColor.translateAlternateColorCodes('&', in == null ? "" : in);
    }
}
