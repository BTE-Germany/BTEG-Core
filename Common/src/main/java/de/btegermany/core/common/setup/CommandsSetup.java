package de.btegermany.core.common.setup;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.CommandManager;
import de.btegermany.core.common.command.completion.CompletionsRegistration;
import de.btegermany.core.common.command.condition.ConditionsRegistration;
import de.btegermany.core.common.command.context.ContextResolver;
import de.btegermany.core.common.command.registration.AnnotatedRegistrator;

import java.util.Arrays;

public class CommandsSetup<M extends CommandManager<?, ?, ?, ?, ?, ?>> {

    private final M commandManager;
    private final AnnotatedRegistrator annotatedRegistrator;

    public CommandsSetup(M commandManager, Object... defaultCompletionObjects) {
        this.commandManager = commandManager;
        this.annotatedRegistrator = new AnnotatedRegistrator(this.commandManager);

        this.completions(defaultCompletionObjects);
    }

    public CommandsSetup<M> contexts(ContextResolver<?>... resolvers) {
        for (ContextResolver<?> resolver : resolvers) {
            this.context(resolver);
        }
        return this;
    }

    private <T> void context(ContextResolver<T> resolver) {
        switch (resolver.getContextType()) {
            case ISSUER_AWARE -> this.commandManager.getCommandContexts().registerIssuerAwareContext(resolver.getTypeClass(), resolver::resolve);
            case ISSUER_ONLY -> this.commandManager.getCommandContexts().registerIssuerOnlyContext(resolver.getTypeClass(), resolver::resolve);
            case OPTIONAL -> this.commandManager.getCommandContexts().registerOptionalContext(resolver.getTypeClass(), resolver::resolve);
            default -> this.commandManager.getCommandContexts().registerContext(resolver.getTypeClass(), resolver::resolve);
        }
    }

    public CommandsSetup<M> commands(BaseCommand... commands) {
        for (BaseCommand command : commands) {
            this.commandManager.registerCommand(command);
        }
        return this;
    }

    public CommandsSetup<M> completions(Object... completionObjects) {
        this.annotatedRegistrator.register(Arrays.stream(completionObjects).map(CompletionsRegistration::new));
        return this;
    }

    public CommandsSetup<M> conditions(Object... conditionObjects) {
        this.annotatedRegistrator.register(Arrays.stream(conditionObjects).map(ConditionsRegistration::new));
        return this;
    }

}
