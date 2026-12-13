package de.btegermany.core.paper.gui;

import de.btegermany.core.paper.gui.base.CustomGui;
import de.btegermany.core.paper.player.PlayerWrapper;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.event.inventory.InventoryClickEvent;

public interface GuiItemClickAction {
    void onClick(InventoryClickEvent event);


    static GuiItemClickAction close(CustomGui<?, ?> gui) {
        return _ -> gui.close();
    }

    static GuiItemClickAction sendMessage(PlayerWrapper player, String messageKey, TagResolver... placeholders) {
        return _ -> player.send(messageKey, placeholders);
    }

    static GuiItemClickAction performCommand(PlayerWrapper player, String command) {
        return _ -> player.player().performCommand(command);
    }
}
