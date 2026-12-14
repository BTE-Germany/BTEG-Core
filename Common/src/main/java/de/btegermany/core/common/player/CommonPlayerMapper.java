package de.btegermany.core.common.player;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
public class CommonPlayerMapper<P extends Audience & Identified, W extends CommonPlayerWrapper<P>> {
    private final PlayerWrapperFactory<P, W> factory;
    private final Cache<UUID, W> wrappers = Caffeine.newBuilder()
            .expireAfterWrite(10, TimeUnit.MINUTES)
            .build();

    public synchronized W get(P player) {
        UUID uuid = player.identity().uuid();

        return this.wrappers.get(uuid, _ -> this.factory.create(player));
    }
}
