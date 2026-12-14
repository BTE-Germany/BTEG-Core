package de.btegermany.core.paper.item;

import de.btegermany.core.paper.player.PlayerWrapper;

import static de.btegermany.core.common.translation.Language.DE;

public interface TranslatableItem {
    default ItemBuilder getBuilder(PlayerWrapper player) {
        if (player.getLanguage().equals(DE)) {
            return getTranslatedDE(player);
        }
        return getTranslatedEN(player);
    }

    ItemBuilder getTranslatedDE(PlayerWrapper player);

    default ItemBuilder getTranslatedEN(PlayerWrapper player) {
        return getTranslatedDE(player);
    }
}
