package de.btegermany.core.paper.setup;

import co.aikar.commands.PaperCommandManager;
import de.btegermany.core.common.setup.CommandsSetup;
import de.btegermany.core.common.setup.CommonPluginSetup;
import de.btegermany.core.paper.command.completion.CoreCompletions;
import lombok.AccessLevel;
import lombok.Getter;

import java.util.function.BiConsumer;

@Getter(AccessLevel.PACKAGE)
public class PluginSetup extends CommonPluginSetup<PluginSetup> {
    private final PaperPlugin plugin;
    private final PaperCommandManager commandManager;

    public PluginSetup(PaperPlugin plugin, PaperCommandManager commandManager) {
        this.plugin = plugin;
        this.commandManager = commandManager;
    }

    public PluginSetup pluginChannels(BiConsumer<PluginSetup, PluginChannelsSetup> consumer) {
        executeStep(consumer, new PluginChannelsSetup(this));
        return this;
    }

    public PluginSetup events(BiConsumer<PluginSetup, EventsSetup> consumer) {
        executeStep(consumer, new EventsSetup(this));
        return this;
    }

    public PluginSetup commands(BiConsumer<PluginSetup, CommandsSetup<PaperCommandManager>> consumer) {
        executeStep(consumer, new CommandsSetup<>(this.commandManager, this.getDefaultCompletions()));
        return this;
    }

    private Object[] getDefaultCompletions() {
        return new Object[]{
                new CoreCompletions(this.plugin)
        };
    }

    @Override
    public PluginSetup self() {
        return this;
    }
}
