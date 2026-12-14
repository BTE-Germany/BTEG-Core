package de.btegermany.core.velocity.setup;

import co.aikar.commands.VelocityCommandManager;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;

import java.nio.file.Path;

public class VelocityPlugin {
    protected final ProxyServer proxyServer;
    protected Logger logger;
    protected Path dataDirectoryPath;
    protected VelocityCommandManager commandManager;
    protected PluginSetup setup;

    public VelocityPlugin(ProxyServer proxyServer, Logger logger, Path dataDirectoryPath) {
        this.proxyServer = proxyServer;
        this.logger = logger;
        this.dataDirectoryPath = dataDirectoryPath;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        this.commandManager = new VelocityCommandManager(this.proxyServer, this);
        this.setup = new PluginSetup(this, this.commandManager);
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        this.setup.onDisable();
    }
}
