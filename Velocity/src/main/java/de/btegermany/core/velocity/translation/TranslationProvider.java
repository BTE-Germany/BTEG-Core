package de.btegermany.core.velocity.translation;

import com.velocitypowered.api.command.CommandSource;
import de.btegermany.core.common.setup.TranslationSetup;

public class TranslationProvider extends GenericTranslationProvider<CommandSource> {
    private final TranslationSetup setup;

    public TranslationProvider(TranslationSetup setup) {
        super(setup);
        this.setup = setup;
    }

    public PlayerTranslationProvider forPlayer() {
        return new PlayerTranslationProvider(setup);
    }
}
