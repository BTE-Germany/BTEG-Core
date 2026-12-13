package de.btegermany.core.velocity.player;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import de.btegermany.core.common.player.CommonPlayerWrapper;
import de.btegermany.core.velocity.translation.PlayerTranslationProvider;
import de.btegermany.core.velocity.utils.PlayerConnector;

public class PlayerWrapper extends CommonPlayerWrapper<Player> {
    public PlayerWrapper(Player player, PlayerTranslationProvider translationProvider) {
        super(player, translationProvider);
    }

    public void connect(PlayerConnector connector, RegisteredServer server) {
        connector.connect(this, server);
    }

    public void connect(PlayerConnector connector, RegisteredServer server, Runnable onError) {
        connector.connect(this, server, onError);
    }
}
