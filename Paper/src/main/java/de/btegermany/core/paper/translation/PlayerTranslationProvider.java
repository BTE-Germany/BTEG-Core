package de.btegermany.core.paper.translation;

import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.paper.setup.PaperPlugin;
import org.bukkit.entity.Player;

public class PlayerTranslationProvider extends GenericTranslationProvider<Player> {
    public PlayerTranslationProvider(PaperPlugin plugin, TranslationSetup setup) {
        super(plugin, setup);
    }
}
