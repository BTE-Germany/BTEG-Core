package de.btegermany.core.common.command.completion;

import co.aikar.commands.CommandManager;
import de.btegermany.core.common.command.registration.AnnotatedRegistrationWithReturnType;
import lombok.RequiredArgsConstructor;

import java.lang.reflect.*;
import java.util.Collection;

@RequiredArgsConstructor
public class CompletionsRegistration implements AnnotatedRegistrationWithReturnType<AsyncCompletion, CompletionsRegistration.InvalidCompletionException> {
    private final Object registrationObject;

    @Override
    public String getExpectedReturnType() {
        return "java.util.Collection<java.lang.String>";
    }

    @Override
    public Class<AsyncCompletion> getAnnotationClass() {
        return AsyncCompletion.class;
    }

    @Override
    public Object getRegistrationObject() {
        return registrationObject;
    }

    @Override
    public String getId(AsyncCompletion annotation) {
        return annotation.value();
    }

    @Override
    public void register(CommandManager<?, ?, ?, ?, ?, ?> commandManager, Method method, AsyncCompletion annotation, String completionId) {
        commandManager.getCommandCompletions().registerAsyncCompletion(
                completionId,
                context -> invoke(method, annotation, context)
        );
    }

    @Override
    public InvalidCompletionException createInvalidException(String registrationId, Throwable cause) {
        return new InvalidCompletionException(registrationId, cause);
    }


    public static class InvalidCompletionException extends RuntimeException {
        public InvalidCompletionException(String completionId, Throwable cause) {
            super("Can't call method or return type doesn't match Collection<String> for completionId '%s'".formatted(completionId), cause);
        }
    }
}
