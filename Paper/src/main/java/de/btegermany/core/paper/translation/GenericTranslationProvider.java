package de.btegermany.core.paper.translation;

import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.common.translation.CommonTranslationProvider;
import de.btegermany.core.paper.setup.PaperPlugin;
import li.cinnazeyy.langlibs.core.LangLibAPI;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GenericTranslationProvider<A extends CommandSender> extends CommonTranslationProvider<A, Player> {
    public GenericTranslationProvider(PaperPlugin plugin, TranslationSetup setup) {
        super(setup);

        LangUtil.init(plugin);
    }

    @Override
    public String getRaw(CommandSender sender, String key) {
        return LangUtil.getInstance().get(sender, key);
    }

    @Override
    public String getLanguage(Player player) {
        return LangLibAPI.getPlayerLang(player.getUniqueId());
    }
}
