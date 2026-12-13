package de.btegermany.core.paper.gui.base;

import de.btegermany.core.paper.player.PlayerWrapper;
import de.btegermany.core.paper.setup.PaperPlugin;
import dev.triumphteam.gui.guis.Gui;

public abstract class StaticCustomGui extends CustomGui<Gui, GuiStructure.Static> {

    public StaticCustomGui(PlayerWrapper player, PaperPlugin plugin) {
        super(plugin, player);
    }

    @Override
    protected Gui createGui() {
        return Gui.gui()
                .title(title.getComponent())
                .rows(structure.getRows())
                .disableAllInteractions()
                .create();
    }
}
