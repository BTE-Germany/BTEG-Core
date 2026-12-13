package de.btegermany.core.paper.command.context;

import co.aikar.commands.*;
import de.btegermany.core.common.command.context.ContextResolver;
import de.btegermany.core.common.translation.RequiresTranslation;
import de.btegermany.core.paper.player.PlayerMapper;
import de.btegermany.core.paper.player.PlayerWrapper;
import de.btegermany.core.paper.translation.TranslationProvider;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Server;
import org.bukkit.entity.Player;


public abstract class PlayerWrapperContextResolver implements ContextResolver<PlayerWrapper>, RequiresTranslation<PlayerWrapperContextResolver.TranslationKeys> {
    private final PlayerMapper playerMapper;
    private final Server server;
    private final TranslationProvider translationProvider;
    private final TranslationKeys translationKeys;

    public PlayerWrapperContextResolver(PlayerMapper playerMapper, Server server, TranslationProvider translationProvider) {
        this.playerMapper = playerMapper;
        this.server = server;
        this.translationProvider = translationProvider;
        this.translationKeys = myTranslationKeys();
    }

    @Override
    public PlayerWrapper resolve(CommandExecutionContext<?, ? extends CommandIssuer> c) {
        BukkitCommandExecutionContext context = (BukkitCommandExecutionContext) c;

        // sender
        if (context.getPassedArgs().isEmpty()) {
            if (!context.getIssuer().isPlayer()) {
                // no regular player is expected to receive this
                throw new InvalidCommandArgument("Only players can execute this command.");
            }
            return playerMapper.get(context.getPlayer());
        }

        // args
        String playerName = context.popFirstArg();
        if (playerName == null) {
            throw new InvalidCommandArgument(true);
        }

        Player player = this.server.getPlayer(playerName);
        if (player == null) {
            context.getSender().sendMessage("§r" + this.translationProvider.getText(context.getSender(), this.translationKeys.playerNotFound(), Placeholder.parsed("player", playerName)));
            throw new InvalidCommandArgument(false);
        }

        return playerMapper.get(player);
    }

    @Override
    public Class<PlayerWrapper> getTypeClass() {
        return PlayerWrapper.class;
    }

    @Override
    public ContextType getContextType() {
        return ContextType.ISSUER_AWARE;
    }

    public record TranslationKeys(String playerNotFound) {}
}
