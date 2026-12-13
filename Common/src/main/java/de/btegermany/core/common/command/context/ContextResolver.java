package de.btegermany.core.common.command.context;

import co.aikar.commands.CommandExecutionContext;
import co.aikar.commands.CommandIssuer;

public interface ContextResolver<T> {
    T resolve(CommandExecutionContext<?, ? extends CommandIssuer> context);

    Class<T> getTypeClass();

    ContextType getContextType();

    enum ContextType {
        DEFAULT,
        ISSUER_AWARE,
        ISSUER_ONLY,
        OPTIONAL
    }
}
