package de.btegermany.core.paper.item;

import de.btegermany.core.paper.gui.GuiItemClickAction;
import dev.triumphteam.gui.components.GuiAction;
import dev.triumphteam.gui.guis.GuiItem;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.components.CustomModelDataComponent;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class ItemBuilder {
    private final NamespacedKey itemKey;

    private final ItemStack itemStack;
    private final List<Component> lore = new ArrayList<>();
    private String customModelData;
    private Component name = null;

    public ItemBuilder(NamespacedKey itemKey, ItemStack itemStack, String customModelData) {
        this.itemKey = itemKey;
        this.itemStack = itemStack;
        this.customModelData = customModelData;
    }

    public ItemBuilder(NamespacedKey itemKey, ItemStack itemStack) {
        this(itemKey, itemStack, null);
    }

    public ItemBuilder(NamespacedKey itemKey, Material material, String customModelData) {
        this(itemKey, new ItemStack(material), customModelData);
    }

    public ItemBuilder(NamespacedKey itemKey, Material material) {
        this(itemKey, material, null);
    }

    public ItemBuilder name(Component name) {
        this.name = name;
        return this;
    }

    public ItemBuilder customModelData(String customModelData) {
        this.customModelData = customModelData;
        return this;
    }

    public ItemBuilder lore(List<Component> loreEntries) {
        this.lore.addAll(loreEntries);
        return this;
    }

    public ItemBuilder lore(Component loreEntry) {
        this.lore.add(loreEntry);
        return this;
    }

    public ItemStack asItemStack() {
        ItemStack item = this.itemStack.clone();

        item.editMeta(meta -> {
            if (this.name != null) {
                meta.customName(this.name);
            }

            meta.lore(this.lore);

            if (customModelData != null) {
                CustomModelDataComponent modelDataComponent = meta.getCustomModelDataComponent();
                modelDataComponent.setStrings(List.of(customModelData));
                meta.setCustomModelDataComponent(modelDataComponent);
            }

            if (itemKey != null) {
                // Add persistent marker to identify plugin items
                meta.getPersistentDataContainer().set(itemKey, PersistentDataType.BYTE, (byte) 1);
            }
        });

        return item;
    }

    public GuiItem asGuiItem(GuiItemClickAction... actions) {
        return new GuiItem(this.asItemStack(), event -> {
            for (GuiItemClickAction action : actions) {
                action.onClick(event);
            }
        });
    }

    public GuiItem asGuiItem(GuiAction<InventoryClickEvent> action) {
        return new GuiItem(this.asItemStack(), action);
    }
}