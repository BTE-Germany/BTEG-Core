package de.btegermany.core.paper.gui.base;

import de.btegermany.core.common.gui.PagedGuiType;
import de.btegermany.core.common.translation.RequiresTranslation;
import de.btegermany.core.paper.gui.itemdata.ItemData;
import de.btegermany.core.paper.gui.itemdata.JsonItemDataParser;
import de.btegermany.core.paper.item.head.CustomHead;
import de.btegermany.core.paper.gui.PagedGuiDataLoader;
import de.btegermany.core.paper.player.PlayerWrapper;
import de.btegermany.core.paper.setup.PaperPlugin;
import dev.triumphteam.gui.guis.Gui;
import dev.triumphteam.gui.guis.GuiItem;
import dev.triumphteam.gui.guis.PaginatedGui;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class PagedCustomGui<I extends ItemData> extends CustomGui<PaginatedGui, GuiStructure.Paged> implements RequiresTranslation<PagedCustomGui.TranslationKeys> {
    private static final int PAGES_TO_LOAD_DATA_BEFORE_LAST = 1;

    @Getter
    protected final PagedGuiType type;
    private final CustomHead defaultHead;
    protected final PagedGuiDataLoader<I> dataLoader;
    protected final JsonItemDataParser<I> itemDataParser;
    private final boolean openIfEmpty;
    private final String[] requestArgs;
    private final TranslationKeys translationKeys;

    public PagedCustomGui(PagedGuiType type, CustomHead defaultHead, PlayerWrapper player, PagedGuiDataLoader<I> dataLoader, JsonItemDataParser<I> itemDataParser, PaperPlugin plugin, boolean openIfEmpty, String... requestArgs) {
        super(plugin, player);

        this.type = type;
        this.defaultHead = defaultHead;
        this.dataLoader = dataLoader;
        this.itemDataParser = itemDataParser;
        this.requestArgs = requestArgs;
        this.openIfEmpty = openIfEmpty;
        this.translationKeys = myTranslationKeys();
    }

    public PagedCustomGui(PagedGuiType type, CustomHead defaultHead, PlayerWrapper player, PagedGuiDataLoader<I> dataLoader, JsonItemDataParser<I> itemDataParser, PaperPlugin plugin, String... requestArgs) {
        this(type, defaultHead, player, dataLoader, itemDataParser, plugin, true, requestArgs);
    }

    @Override
    protected PaginatedGui createGui() {
        return Gui.paginated()
                .title(title.getComponent())
                .rows(structure.getRows())
                .disableAllInteractions()
                .create();
    }

    private GuiItem previousPageItem() {
        return guiItems.emptyItem(player.translate(translationKeys.previousPage()), _ -> this.previousPage());
    }

    private GuiItem nextPageItem() {
        return guiItems.emptyItem(player.translate(translationKeys.nextPage()), _ -> {
            int pagesNum = this.gui.getPagesNum();
            if (this.gui.getCurrentPageNum() == pagesNum - PAGES_TO_LOAD_DATA_BEFORE_LAST) {
                this.dataLoader.loadData(this, this.requestArgs, pagesNum + 1).thenAccept(pagesData -> this.addPagesAndUpdate(pagesData, false));
                return;
            }

            this.nextPage();
        });
    }

    private void addPagesAndUpdate(JSONArray pagesData, boolean initialData) {
        this.addPages(pagesData);

        if (initialData) {
            this.updateWindow();
            return;
        }
        this.nextPage();
    }

    private void addPages(JSONArray pagesData) {
        for (int i = 0; i < pagesData.length(); i++) {
            JSONObject pageData = pagesData.getJSONObject(i);
            int page = pageData.getInt("page");
            JSONArray pageContent = pageData.getJSONArray("content");
            if (page > 1 && page <= this.gui.getPagesNum()) {
                continue;
            }

            Bukkit.getScheduler().runTask(plugin, () -> {
                for (int j = 0; j < ((this.gui.getRows() - NAVBAR_ROWS) * 9); j++) {
                    if (pageContent.length() > j) {
                        I itemData = this.itemDataParser.parseData(pageContent.getJSONObject(j));
                        this.gui.addItem(itemData.getItem(this.defaultHead).getBuilder(player).asGuiItem(_ -> this.onClick(itemData)));
                        continue;
                    }
                    this.gui.addItem(guiItems.fillerItem());
                }

                this.gui.update();
            });
        }
    }

    public void previousPage() {
        Bukkit.getScheduler().runTask(this.plugin, () -> {
            this.gui.previous();
            this.updateWindow();
        });
    }

    public void nextPage() {
        Bukkit.getScheduler().runTask(this.plugin, () -> {
            this.gui.next();
            this.updateWindow();
        });
    }

    public void updateNavbar() {
        Bukkit.getScheduler().runTask(this.plugin, () -> {
            int currentPageNum = this.gui.getCurrentPageNum();
            int pagesNum = this.gui.getPagesNum();

            if (pagesNum <= 1) {
                return;
            }

            if (currentPageNum == 1) {
                this.gui.updateItem(this.structure.getSlotPreviousItem(), guiItems.blankItem());
                this.gui.updateItem(this.structure.getSlotNextItem(), this.nextPageItem());
            } else if (currentPageNum == pagesNum) {
                this.gui.updateItem(this.structure.getSlotPreviousItem(), this.previousPageItem());
                this.gui.updateItem(this.structure.getSlotNextItem(), guiItems.blankItem());
            }

            if (pagesNum == 2) {
                return;
            }

            if (currentPageNum > 1 && currentPageNum < pagesNum) {
                this.gui.updateItem(this.structure.getSlotPreviousItem(), this.previousPageItem());
                this.gui.updateItem(this.structure.getSlotNextItem(), this.nextPageItem());
            }
        });
    }

    public void updateTitle() {
        Bukkit.getScheduler().runTask(this.plugin, () -> {
            if (this.gui.getPagesNum() <= 1) {
                return;
            }
            this.gui.updateTitle(this.title.getComponentWithCurrentPage(this.gui));
        });
    }

    private void updateWindow() {
        this.updateNavbar();
        this.updateTitle();
    }

    @Override
    public void open() {
        this.dataLoader.loadData(this, this.requestArgs, 1, 2).thenAccept(pagesData -> {
            if (!this.openIfEmpty && pagesData.isEmpty()) {
                onNoData();
                return;
            }

            super.open();
            this.addPagesAndUpdate(pagesData, true);
        });
    }

    protected abstract void onClick(I itemData);

    protected void onNoData() {}


    public record TranslationKeys(String previousPage, String nextPage) {}
}
