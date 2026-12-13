package de.btegermany.core.paper.player;

import de.btegermany.core.common.player.CommonPlayerWrapper;
import de.btegermany.core.paper.translation.PlayerTranslationProvider;
import org.bukkit.entity.Player;

public class PlayerWrapper extends CommonPlayerWrapper<Player> {
    public PlayerWrapper(Player player, PlayerTranslationProvider translationProvider) {
        super(player, translationProvider);
    }

    //TODO: isOnline method?
}
