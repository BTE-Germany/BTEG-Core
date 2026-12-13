package de.btegermany.core.common.setup;

import java.util.function.BiConsumer;

public abstract class CommonPluginSetup<I extends CommonPluginSetup<I>> implements Disableable, SelfReturning<I> {
    private final DisableablesManager disableablesManager = new DisableablesManager();

    protected <U> void executeStep(BiConsumer<I, U> consumer, U step) {
        this.disableablesManager.storeIfDisableable(step);

        if (consumer == null) {
            return;
        }
        consumer.accept(self(), step);
    }

    @Override
    public void onDisable() {
        this.disableablesManager.executeAll();
    }

}
