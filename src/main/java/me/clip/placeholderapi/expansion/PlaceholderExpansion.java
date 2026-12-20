package me.clip.placeholderapi.expansion;

import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

/** Compile-time stand-in. Excluded from the jar; the real PlaceholderAPI provides this at runtime. */
public abstract class PlaceholderExpansion {
    public abstract @NotNull String getIdentifier();
    public abstract @NotNull String getAuthor();
    public abstract @NotNull String getVersion();
    public boolean persist() { return false; }
    public boolean canRegister() { return true; }
    public String onRequest(OfflinePlayer player, @NotNull String params) { return null; }
    public boolean register() { return false; }
}
