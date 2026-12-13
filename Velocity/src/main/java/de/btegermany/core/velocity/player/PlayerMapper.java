package de.btegermany.core.velocity.player;

import com.velocitypowered.api.proxy.Player;
import de.btegermany.core.common.player.CommonPlayerMapper;

public class PlayerMapper extends CommonPlayerMapper<Player, PlayerWrapper> {
    public PlayerMapper(PlayerWrapperFactory factory) {
        super(factory);
    }
}
