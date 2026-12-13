package de.btegermany.core.common.command.registration;

import co.aikar.commands.CommandManager;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public interface AnnotatedRegistration<A extends Annotation, E extends RuntimeException> {
    Class<A> getAnnotationClass();
    Object getRegistrationObject();
    String getId(A annotation);
    void register(CommandManager<?, ?, ?, ?, ?, ?> commandManager, Method annotatedMethod, A annotation, String registrationId);
    E createInvalidException(String registrationId, Throwable cause);

    default <R> R invoke(Method method, A annotation, Object... args) {
        try {
            return this.invoke(method, annotation, InvocationTargetException.class, args);
        } catch (InvocationTargetException e) {
            throw this.createInvalidException(this.getId(annotation), e);
        }
    }

    default <R, EE extends Throwable> R invoke(Method method, A annotation, Class<EE> expectedExceptionClass, Object... args) throws EE {
        Object result;
        try {
            result = method.invoke(this.getRegistrationObject(), args);
        } catch (IllegalAccessException | InvocationTargetException e) {
            // throw cause if thrown during invoke and instance of expectedExceptionClass
            if (this.isCausedByExpected(e, expectedExceptionClass)) {
                throw this.castUnchecked(e.getCause(), expectedExceptionClass);
            }

            throw this.createInvalidException(this.getId(annotation), e);
        }

        if (result == null) {
            return null;
        }
        return castInvokedResult(result);
    }

    private boolean isCausedByExpected(Throwable throwable, Class<? extends Throwable> expected) {
        return (throwable instanceof InvocationTargetException) && expected.isAssignableFrom(throwable.getCause().getClass());
    }

    @SuppressWarnings("unchecked")
    private <R> R castInvokedResult(Object result) {
        return (R) result;
    }

    @SuppressWarnings("unchecked")
    private <T> T castUnchecked(Object object, Class<T> ignored) {
        return (T) object;
    }
}
