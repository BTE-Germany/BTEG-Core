package de.btegermany.core.common.player;

import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;

public interface PlayerWrapperFactory<P extends Audience & Identified, W extends CommonPlayerWrapper<P>> {
    W create(P player);
}
