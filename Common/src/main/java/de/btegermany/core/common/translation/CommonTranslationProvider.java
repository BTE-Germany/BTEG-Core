package de.btegermany.core.common.translation;

import de.btegermany.core.common.setup.TranslationSetup;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;


/**
 * Provides translations by a player's language
 * @param <A> Player type
 */
public abstract class CommonTranslationProvider<A extends Audience, P extends Audience & Identified> {
    private final MiniMessage miniMessage;

    public CommonTranslationProvider(TranslationSetup setup) {
        this.miniMessage = setup.buildMiniMessage();
    }

    public Component get(A audience, String messageKey, TagResolver... placeholders) {
        return this.miniMessage.deserialize(
                this.getRaw(audience, messageKey),
                placeholders
        );
    }

    public String getText(A audience, String messageKey, TagResolver... placeholders) {
        return LegacyComponentSerializer.legacySection().serialize(this.get(audience, messageKey, placeholders));
    }

    public abstract String getRaw(A audience, String key);

    public abstract String getLanguage(P player);
}
