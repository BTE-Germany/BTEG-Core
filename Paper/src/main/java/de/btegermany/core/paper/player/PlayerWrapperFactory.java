package de.btegermany.core.paper.player;

import de.btegermany.core.paper.translation.PlayerTranslationProvider;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;

@RequiredArgsConstructor
public class PlayerWrapperFactory implements de.btegermany.core.common.player.PlayerWrapperFactory<Player, PlayerWrapper> {
    private final PlayerTranslationProvider translationProvider;

    @Override
    public PlayerWrapper create(Player player) {
        return new PlayerWrapper(player, this.translationProvider);
    }
}
