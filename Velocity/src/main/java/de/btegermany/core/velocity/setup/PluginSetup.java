package de.btegermany.core.velocity.setup;

import co.aikar.commands.VelocityCommandManager;
import de.btegermany.core.common.setup.CommandsSetup;
import de.btegermany.core.common.setup.TranslationSetup;
import de.btegermany.core.common.setup.CommonPluginSetup;
import de.btegermany.core.velocity.translation.TranslationProvider;
import lombok.AccessLevel;
import lombok.Getter;

import java.util.function.BiConsumer;

@Getter(AccessLevel.PACKAGE)
public class PluginSetup extends CommonPluginSetup<PluginSetup> {
    private final VelocityPlugin plugin;
    private final VelocityCommandManager commandManager;

    PluginSetup(VelocityPlugin plugin, VelocityCommandManager commandManager) {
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

    public PluginSetup commands(BiConsumer<PluginSetup, CommandsSetup<VelocityCommandManager>> consumer) {
        executeStep(consumer, new CommandsSetup<>(this.commandManager));
        return this;
    }

    @Override
    public PluginSetup self() {
        return this;
    }
}