package de.btegermany.core.common.translation;

import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

import java.util.Map;

public class Placeholders {

    public static TagResolver[] parsed(Map<String, Object> placeholders) {
        return placeholders.entrySet().stream()
                .map(placeholder -> Placeholder.parsed(placeholder.getKey(), placeholder.getValue().toString()))
                .toArray(TagResolver[]::new);
    }

}
