package de.btegermany.core.paper.gui.base;

import de.btegermany.core.paper.gui.GuiItems;
import de.btegermany.core.paper.gui.GuiTitle;
import de.btegermany.core.paper.gui.GuiEditor;
import de.btegermany.core.paper.player.PlayerWrapper;
import de.btegermany.core.paper.setup.PaperPlugin;
import dev.triumphteam.gui.guis.BaseGui;
import lombok.Getter;
import org.bukkit.Bukkit;

public abstract class CustomGui<G extends BaseGui, S extends GuiStructure<G>> {
    public static final int NAVBAR_ROWS = 1;

    protected final PaperPlugin plugin;
    @Getter
    protected final PlayerWrapper player;
    protected GuiTitle title;
    protected S structure;
    protected G gui;

    protected final GuiItems guiItems = myGuiItems();
    protected GuiEditor guiEditor;

    public CustomGui(PaperPlugin plugin, PlayerWrapper player) {
        this.plugin = plugin;
        this.player = player;
    }

    public void open() {
        this.init();
        Bukkit.getScheduler().runTask(this.plugin, () -> this.gui.open(this.player.player()));
    }

    public void close() {
        Bukkit.getScheduler().runTask(this.plugin, () -> this.gui.close(this.player.player()));
    }

    private void init() {
        this.title = createTitle();
        this.structure = createStructure();
        this.gui = createGui();

        this.guiEditor = new GuiEditor(this.gui, this.guiItems);

        setInitialItems();
    }

    protected void setInitialItems() {
        guiEditor.setItemRectangle(1, 1, 9, 1, guiItems.blankItem());
    }

    protected abstract G createGui();

    protected abstract GuiTitle createTitle();

    protected abstract S createStructure();

    public GuiItems myGuiItems() {
        return new GuiItems();
    }
}
