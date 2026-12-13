package de.btegermany.core.paper.gui;

import de.btegermany.core.paper.gui.base.CustomGui;
import dev.triumphteam.gui.guis.BaseGui;
import dev.triumphteam.gui.guis.GuiItem;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.tuple.Pair;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
public class GuiEditor {
    private final BaseGui gui;
    private final GuiItems guiItems;

    /**
     * row, column starting at 1
     * **/
    public void setItem(int row, int column, GuiItem guiItem) {
        this.gui.setItem(row, column, guiItem);
    }

    /**
     * slot starting at 0
     */
    public void setItem(int slot, GuiItem guiItem) {
        this.gui.setItem(slot, guiItem);
    }

    public void setItem(List<Integer> slots, GuiItem guiItem) {
        this.gui.setItem(slots, guiItem);
    }

    public void setItemsSlots(Map<Integer, GuiItem> slotsItems) {
        slotsItems.forEach(this::setItem);
    }

    public void setItemsRow(int row, Map<Integer, GuiItem> columnsItems) {
        columnsItems.forEach((column, item) -> this.setItem(row, column, item));
    }

    public void setItemsRowsColumns(Map<Pair<Integer, Integer>, GuiItem> columnsItems) {
        columnsItems.forEach((rowColumn, item) -> this.setItem(rowColumn.getLeft(), rowColumn.getRight(), item));
    }

    public void setItemRectangle(int rowStart, int columnStart, int width, int height, GuiItem guiItem) {
        for (int row = rowStart; row < rowStart + height; row++) {
            for (int column = columnStart; column < columnStart + width; column++) {
                this.setItem(row, column, guiItem);
            }
        }
    }

    public void fill() {
        this.gui.getFiller().fillBetweenPoints(1 + CustomGui.NAVBAR_ROWS, 1, this.gui.getRows(), 9, this.guiItems.fillerItem());
    }
}
