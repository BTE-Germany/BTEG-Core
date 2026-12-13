package de.btegermany.core.common.command.condition;

import co.aikar.commands.CommandManager;
import co.aikar.commands.ConditionFailedException;
import de.btegermany.core.common.command.registration.AnnotatedRegistration;
import lombok.RequiredArgsConstructor;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

@RequiredArgsConstructor
public class ConditionsRegistration implements AnnotatedRegistration<Condition, ConditionsRegistration.InvalidConditionException> {
    private final Object registrationObject;

    @Override
    public Class<Condition> getAnnotationClass() {
        return Condition.class;
    }

    @Override
    public Object getRegistrationObject() {
        return registrationObject;
    }

    @Override
    public String getId(Condition annotation) {
        return annotation.value();
    }

    @Override
    public void register(CommandManager<?, ?, ?, ?, ?, ?> commandManager, Method annotatedMethod, Condition annotation, String conditionId) {
        Class<?> clazz = annotation.clazz();

        if (clazz.equals(Void.class)) {
            this.registerCondition(commandManager, annotatedMethod, conditionId, annotation);
            return;
        }
        this.registerCondition(commandManager, annotatedMethod, conditionId, annotation, clazz);
    }

    private void registerCondition(CommandManager<?, ?, ?, ?, ?, ?> commandManager, Method method, String conditionId, Condition annotation) {
        commandManager.getCommandConditions().addCondition(
                conditionId,
                context -> invoke(method, annotation, ConditionFailedException.class, context)
        );
    }

    private void registerCondition(CommandManager<?, ?, ?, ?, ?, ?> commandManager, Method method, String conditionId, Condition annotation, Class<?> clazz) {
        commandManager.getCommandConditions().addCondition(
                clazz,
                conditionId,
                (context, execContext, value) -> invoke(method, annotation, ConditionFailedException.class, context, execContext, value)
        );
    }

    @Override
    public InvalidConditionException createInvalidException(String conditionId, Throwable cause) {
        return new InvalidConditionException(conditionId, cause);
    }

    public static class InvalidConditionException extends RuntimeException {
        public InvalidConditionException(String conditionId, Throwable cause) {
            super("Can't call method for conditionId '%s'".formatted(conditionId), cause);
        }
    }
}
