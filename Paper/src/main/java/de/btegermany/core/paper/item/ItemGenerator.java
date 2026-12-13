package de.btegermany.core.paper.item;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;

//TODO: /\ ggf. auch Standard für lore (mehrere zeilen mit x.lore.1, x.lore.2 usw) sodass nicht im code schon die anzahl der zeilen feststehen muss?
public class ItemGenerator {
    private final NamespacedKey itemKey = myItemKey();

    public ItemBuilder material(Material material) {
        return new ItemBuilder(this.itemKey, material);
    }

    public ItemBuilder itemStack(ItemStack itemStack) {
        return new ItemBuilder(this.itemKey, itemStack);
    }

    public ItemBuilder customModel(String customModelData) {
        return this.customModel(customModelData, Material.PAPER);
    }

    public ItemBuilder customModel(String customModelData, Material material) {
        return new ItemBuilder(this.itemKey, material, customModelData);
    }

    //TODO: stattdessen zweiter constructor? Oder sonst inkonsistent o.ä.? Ggf. auch bei translations so ändern?
    public NamespacedKey myItemKey() {
        return null;
    }
}