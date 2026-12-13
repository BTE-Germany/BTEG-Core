package de.btegermany.core.common.player;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RequiredArgsConstructor
public class CommonPlayerMapper<P extends Audience & Identified, W extends CommonPlayerWrapper<P>> {
    private final PlayerWrapperFactory<P, W> factory;
    private final Map<UUID, W> wrappers = new HashMap<>();

    public synchronized W get(P player) {
        UUID uuid = player.identity().uuid();

        if (!this.wrappers.containsKey(uuid)) {
            this.wrappers.put(uuid, this.factory.create(player));
        }
        return this.wrappers.get(uuid);
    }
}
