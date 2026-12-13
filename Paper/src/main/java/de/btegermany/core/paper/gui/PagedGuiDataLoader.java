package de.btegermany.core.paper.gui;

import de.btegermany.core.paper.gui.base.PagedCustomGui;
import de.btegermany.core.paper.gui.itemdata.ItemData;
import org.json.JSONArray;

import java.util.concurrent.CompletableFuture;

public interface PagedGuiDataLoader <I extends ItemData> {
    CompletableFuture<JSONArray> loadData(PagedCustomGui<I> gui, String[] args, int... pages);
}
