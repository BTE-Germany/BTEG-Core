package de.btegermany.core.velocity.player;

import com.velocitypowered.api.proxy.Player;
import de.btegermany.core.velocity.translation.PlayerTranslationProvider;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PlayerWrapperFactory implements de.btegermany.core.common.player.PlayerWrapperFactory<Player, PlayerWrapper> {
    private final PlayerTranslationProvider translationProvider;

    @Override
    public PlayerWrapper create(Player player) {
        return new PlayerWrapper(player, this.translationProvider);
    }
}
