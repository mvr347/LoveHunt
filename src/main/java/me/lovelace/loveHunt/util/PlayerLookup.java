package me.lovelace.loveHunt.util;

import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/**
 * Name lookup that is safe on the main thread.
 * <p>
 * {@code Bukkit.getOfflinePlayer(String)} may block the calling thread on a Mojang request when the name is not in the
 * server's profile cache, and it never returns null (it invents an offline UUID), so callers had to guess from
 * {@code hasPlayedBefore()}. Only profiles the server already knows are accepted here.
 */
public final class PlayerLookup {

    private PlayerLookup() {}

    /** A player who is online now or whose profile is cached and who has played here; otherwise null. */
    public static OfflinePlayer knownPlayer(String name) {
        if (name == null || name.isBlank()) return null;
        Player online = Bukkit.getPlayerExact(name);
        if (online != null) return online;
        OfflinePlayer cached = Bukkit.getOfflinePlayerIfCached(name);
        return cached != null && cached.hasPlayedBefore() ? cached : null;
    }
}
