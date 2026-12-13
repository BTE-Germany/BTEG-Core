package de.btegermany.core.paper.translation;

import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.common.translation.CommonTranslationProvider;
import de.btegermany.core.paper.setup.PaperPlugin;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.CommandSender;

public class GenericTranslationProvider<A extends CommandSender> extends CommonTranslationProvider<A> {
    public GenericTranslationProvider(PaperPlugin plugin, TranslationSetup setup) {
        super(setup);

        LangUtil.init(plugin);
    }

    @Override
    public String getRaw(CommandSender sender, String key) {
        return LangUtil.getInstance().get(sender, key);
    }
}
