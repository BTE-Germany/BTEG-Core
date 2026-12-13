package de.btegermany.core.velocity.translation;

import com.velocitypowered.api.proxy.Player;
import de.btegermany.core.common.setup.TranslationSetup;

public class PlayerTranslationProvider extends GenericTranslationProvider<Player> {
    public PlayerTranslationProvider(TranslationSetup setup) {
        super(setup);
    }
}
