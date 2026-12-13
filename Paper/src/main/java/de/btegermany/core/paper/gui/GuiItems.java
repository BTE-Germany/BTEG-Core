package de.btegermany.core.paper.gui;

import de.btegermany.core.paper.item.ItemBuilder;
import de.btegermany.core.paper.item.ItemGenerator;
import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.GuiItem;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;

public class GuiItems {
    private final ItemGenerator itemGenerator = myItemGenerator();

    public GuiItem blankItem() {
        return this.itemGenerator.customModel("blank")
                .name(Component.empty())
                .asGuiItem();
    }

    public GuiItem emptyItem(Component component, GuiItemClickAction... actions) {
        return this.emptyItemBuilder(component)
                .asGuiItem(actions);
    }

    public GuiItem emptyItem(Component component, GuiAction<InventoryClickEvent> action) {
        return this.emptyItemBuilder(component)
                .asGuiItem(action);
    }

    private ItemBuilder emptyItemBuilder(Component component) {
        return this.itemGenerator.customModel("empty")
                .name(component);
    }

    public GuiItem fillerItem() {
        return this.itemGenerator.material(Material.GRAY_STAINED_GLASS_PANE)
                .name(Component.text(""))
                .asGuiItem();
    }

    public ItemGenerator myItemGenerator() {
        return new ItemGenerator();
    }
}
