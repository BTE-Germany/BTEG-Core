package de.btegermany.core.common.player;

import de.btegermany.core.common.translation.CommonTranslationProvider;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.identity.Identified;import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

@RequiredArgsConstructor
public class CommonPlayerWrapper<P extends Audience & Identified> {
    private final P player;
    private final CommonTranslationProvider<P, P> translationProvider;

    public void send(String messageKey, TagResolver... placeholders) {
        this.send(this.translationProvider.get(this.player, messageKey, placeholders));
    }

    public void send(Component message) {
        this.player.sendMessage(message);
    }

    public Component translate(String messageKey, TagResolver... placeholders) {
        return this.translationProvider.get(this.player, messageKey, placeholders);
    }

    public String translateText(String messageKey, TagResolver... placeholders) {
        return this.translationProvider.getText(this.player, messageKey, placeholders);
    }

    public String getLanguage() {
        return this.translationProvider.getLanguage(this.player);
    }

    public P player() {
        return this.player;
    }
}
