package de.btegermany.core.paper.command.completion;

import co.aikar.commands.BukkitCommandCompletionContext;
import de.btegermany.core.common.command.completion.AsyncCompletion;
import de.btegermany.core.paper.setup.PaperPlugin;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Collection;

@RequiredArgsConstructor
public final class CoreCompletions {
    private final JavaPlugin plugin;

    public CoreCompletions(PaperPlugin plugin) {
        this.plugin = plugin;
    }

    /**
     * Provides all players' names (not only visible like default completion). Useful for e.g. moderation commands
     */
    @AsyncCompletion("allplayers")
    public Collection<String> allPlayers(BukkitCommandCompletionContext context) {
        return this.plugin.getServer().getOnlinePlayers().stream()
                .map(Player::getName)
                .filter(name -> StringUtils.startsWithIgnoreCase(name, context.getInput()))
                .toList();
    }
}