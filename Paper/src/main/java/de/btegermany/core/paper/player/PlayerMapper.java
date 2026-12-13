package de.btegermany.core.paper.player;

import de.btegermany.core.common.player.CommonPlayerMapper;
import org.bukkit.entity.Player;

public class PlayerMapper extends CommonPlayerMapper<Player, PlayerWrapper> {
    public PlayerMapper(PlayerWrapperFactory factory) {
        super(factory);
    }
}
