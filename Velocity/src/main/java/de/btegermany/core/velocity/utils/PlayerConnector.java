package de.btegermany.core.velocity.utils;

import com.velocitypowered.api.proxy.ConnectionRequestBuilder;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import de.btegermany.core.common.translation.RequiresTranslation;
import de.btegermany.core.velocity.player.PlayerWrapper;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;

import java.util.concurrent.TimeUnit;

public abstract class PlayerConnector implements RequiresTranslation<PlayerConnector.TranslationKeys> {
    private final TranslationKeys translationKeys;

    public PlayerConnector() {
        this.translationKeys = myTranslationKeys();
    }

    public void connect(PlayerWrapper player, RegisteredServer server) {
        this.connect(
                player,
                server,
                () -> player.send(translationKeys.serverOffline(), Placeholder.parsed("server", server.getServerInfo().getName()))
        );
    }

    public void connect(PlayerWrapper player, RegisteredServer server, Runnable onError) {
        Runnable sendErrorMessage = () -> {
          if (onError == null) {
              return;
          }
          onError.run();
        };

        server.ping().orTimeout(3, TimeUnit.SECONDS)
                .exceptionally(_ -> {
                    sendErrorMessage.run();
                    return null;
                })
                .thenAccept(pingResult -> {
                    if (pingResult == null) {
                        sendErrorMessage.run();
                        return;
                    }

                    player.player().createConnectionRequest(server).connect()
                            .exceptionally(_ -> {
                                sendErrorMessage.run();
                                return null;
                            })
                            .thenAccept(result -> {
                                if (result.isSuccessful() || result.getStatus() == ConnectionRequestBuilder.Status.CONNECTION_CANCELLED) {
                                    return;
                                }
                                sendErrorMessage.run();
                            });
                });
    }



    public record TranslationKeys(String serverOffline) {}
}
