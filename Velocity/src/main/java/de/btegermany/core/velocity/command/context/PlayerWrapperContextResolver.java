package de.btegermany.core.velocity.command.context;

import co.aikar.commands.CommandExecutionContext;
import co.aikar.commands.CommandIssuer;
import co.aikar.commands.InvalidCommandArgument;
import co.aikar.commands.VelocityCommandExecutionContext;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import de.btegermany.core.common.command.context.ContextResolver;
import de.btegermany.core.common.translation.RequiresTranslation;
import de.btegermany.core.velocity.player.PlayerMapper;
import de.btegermany.core.velocity.player.PlayerWrapper;
import de.btegermany.core.velocity.translation.TranslationProvider;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

import java.util.Optional;

public abstract class PlayerWrapperContextResolver implements ContextResolver<PlayerWrapper>, RequiresTranslation<PlayerWrapperContextResolver.TranslationKeys> {
    private final PlayerMapper playerMapper;
    private final ProxyServer server;
    private final TranslationProvider translationProvider;
    private final TranslationKeys translationKeys;

    public PlayerWrapperContextResolver(PlayerMapper playerMapper, ProxyServer server, TranslationProvider translationProvider) {
        this.playerMapper = playerMapper;
        this.server = server;
        this.translationProvider = translationProvider;
        this.translationKeys = myTranslationKeys();
    }

    @Override
    public PlayerWrapper resolve(CommandExecutionContext<?, ? extends CommandIssuer> c) {
        VelocityCommandExecutionContext context = (VelocityCommandExecutionContext) c;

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

        Optional<Player> playerOptional = this.server.getPlayer(playerName);
        if (playerOptional.isEmpty()) {
            //TODO: §r, getText() ?
            context.getSender().sendMessage(this.translationProvider.get(context.getSender(), this.translationKeys.playerNotFound(), Placeholder.parsed("player", playerName)));
            throw new InvalidCommandArgument(false);
        }

        return playerMapper.get(playerOptional.get());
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
