package de.btegermany.core.common.setup;

import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.minimessage.tag.standard.StandardTags;

public class TranslationSetup {
    private final TagResolver.Builder tagResolverBuilder;

    public TranslationSetup() {
        this.tagResolverBuilder = TagResolver.builder()
                .resolver(StandardTags.defaults());
    }

    public TranslationSetup resolvers(TagResolver... resolvers) {
        this.tagResolverBuilder.resolvers(resolvers);
        return this;
    }

    public TranslationSetup prefix(String prefix) {
        this.resolvers(Placeholder.parsed("prefix", prefix));
        return this;
    }

    public MiniMessage buildMiniMessage() {
        return MiniMessage.builder()
                .tags(this.tagResolverBuilder.build())
                .build();
    }
}
