package de.btegermany.core.paper.gui.base;

import dev.triumphteam.gui.guis.BaseGui;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter(AccessLevel.PACKAGE)
public class GuiStructure<G extends BaseGui> {
    private final int rows;

    @Getter(AccessLevel.PACKAGE)
    public static class Static extends GuiStructure<Gui> {
        public Static(int rows) {
            super(rows);
        }
    }

    @Getter(AccessLevel.PACKAGE)
    public static class Paged extends GuiStructure<PaginatedGui> {
        private final int slotPreviousItem;
        private final int slotNextItem;

        public Paged(int rows, int slotPreviousItem, int slotNextItem) {
            super(rows);
            this.slotPreviousItem = slotPreviousItem;
            this.slotNextItem = slotNextItem;
        }
    }
}
