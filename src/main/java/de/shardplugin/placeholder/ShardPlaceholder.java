package de.shardplugin.placeholder;

import de.shardplugin.ShardPlugin;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class ShardPlaceholder extends PlaceholderExpansion {

    private final ShardPlugin plugin;

    public ShardPlaceholder(ShardPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "shards"; // %shards_<placeholder>%
    }

    @Override
    public @NotNull String getAuthor() {
        return "javakuba";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true; // stays registered after reload
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (player == null) return "0";

        // %shards_amount% — the raw number
        if (params.equalsIgnoreCase("amount")) {
            return String.valueOf(plugin.getShardManager().getShards(player.getUniqueId()));
        }

        // %shards_formatted% — number with thousand separators (e.g. 1,000)
        if (params.equalsIgnoreCase("formatted")) {
            return String.format("%,d", plugin.getShardManager().getShards(player.getUniqueId()));
        }

        return null; // unknown placeholder
    }
}
