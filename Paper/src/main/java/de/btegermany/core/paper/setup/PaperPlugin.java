package de.btegermany.core.paper.setup;

import co.aikar.commands.PaperCommandManager;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.java.JavaPlugin;

@RequiredArgsConstructor
public class PaperPlugin extends JavaPlugin {
    protected PaperCommandManager commandManager;
    protected PluginSetup setup;

    @Override
    public void onEnable() {
        this.commandManager = new PaperCommandManager(this);
        this.setup = new PluginSetup(this, this.commandManager);
    }

    @Override
    public void onDisable() {
        this.setup.onDisable();
    }
}
