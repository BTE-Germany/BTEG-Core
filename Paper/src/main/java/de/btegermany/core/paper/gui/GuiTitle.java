package de.btegermany.core.paper.gui;

import de.btegermany.core.paper.player.PlayerWrapper;
import dev.triumphteam.gui.guis.PaginatedGui;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;

public class GuiTitle {
    private static final String CHAR_REPO_NEG8 = "\uF808";
    private static final String CHAR_REPO_NEG170 = "\uF802\uF808\uF80A\uF80C";

    private final Component title;
    private final String customData;

    private GuiTitle(Component title, String customData) {
        this.title = title;
        this.customData = customData;
    }

    public static GuiTitle of(Component title, String customData) {
        return new GuiTitle(title, customData);
    }

    public static GuiTitle of(String title, String customData) {
        return of(Component.text(title), customData);
    }

    public static GuiTitle of(Component title) {
        return of(title, null);
    }

    public static GuiTitle of(String title) {
        return of(Component.text(title));
    }

    public static GuiTitle translated(PlayerWrapper player, String messageKey, String customData, TagResolver... placeholders) {
        return of(player.translate(messageKey, placeholders), customData);
    }

    public static GuiTitle translated(PlayerWrapper player, String messageKey, TagResolver... placeholders) {
        return translated(player, messageKey, null, placeholders);
    }

    public Component getComponent() {
        if (this.customData == null) {
            return this.title;
        }

        return Component.text(CHAR_REPO_NEG8)
                .append(Component.text(this.customData, NamedTextColor.WHITE))
                .append(Component.text(CHAR_REPO_NEG170))
                .append(this.title);
    }

    public Component getComponentWithCurrentPage(PaginatedGui gui) {
        int currentPage = gui.getCurrentPageNum();
        Component pageComponent = Component.text(" - %d".formatted(currentPage));

        return this.getComponent()
                .append(pageComponent);
    }

}
