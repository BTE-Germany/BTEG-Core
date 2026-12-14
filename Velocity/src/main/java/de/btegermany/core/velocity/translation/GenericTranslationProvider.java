package de.btegermany.core.velocity.translation;

import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.common.translation.CommonTranslationProvider;

public class GenericTranslationProvider<A extends CommandSource> extends CommonTranslationProvider<A, Player> {
    public GenericTranslationProvider(TranslationSetup setup) {
        super(setup);
    }

    @Override
    public String getRaw(CommandSource source, String key) {
        //TODO: translation: velocity message translation
        throw new RuntimeException("translation not implemented");
    }

    @Override
    public String getLanguage(Player player) {
        throw new RuntimeException("translation not implemented");
    }
}
