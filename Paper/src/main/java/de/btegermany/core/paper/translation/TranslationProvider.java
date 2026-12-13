package de.btegermany.core.paper.translation;

import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.paper.setup.PaperPlugin;
import org.bukkit.command.CommandSender;

public class TranslationProvider extends GenericTranslationProvider<CommandSender> {
    private final PaperPlugin plugin;
    private final TranslationSetup setup;

    public TranslationProvider(PaperPlugin plugin, TranslationSetup setup) {
        super(plugin, setup);
        this.plugin = plugin;
        this.setup = setup;
    }

    public PlayerTranslationProvider forPlayer() {
        return new PlayerTranslationProvider(plugin, setup);
    }
}
