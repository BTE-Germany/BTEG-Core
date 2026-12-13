package de.btegermany.core.common.command.registration;

import co.aikar.commands.CommandManager;
import lombok.RequiredArgsConstructor;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedParameterizedType;
import java.lang.reflect.AnnotatedType;
import java.lang.reflect.Method;
import java.util.stream.Stream;

@RequiredArgsConstructor
public class AnnotatedRegistrator {
    private final CommandManager<?, ?, ?, ?, ?, ?> commandManager;

    public void register(Stream<? extends AnnotatedRegistration<?, ?>> registrations) {
        this.register(registrations.toArray(AnnotatedRegistration[]::new));
    }

    public void register(AnnotatedRegistration<?, ?>... registrations) {
        for (AnnotatedRegistration<?, ?> registration : registrations) {
            this.registerOnly(registration);
        }
    }

    private <A extends Annotation> void registerOnly(AnnotatedRegistration<A, ?> registration) {
        Object registrationObject = registration.getRegistrationObject();
        for (Method method : registrationObject.getClass().getMethods()) {
            if (!this.isAnnotationPresent(method, registration.getAnnotationClass())) {
                continue;
            }
            A annotation = method.getAnnotation(registration.getAnnotationClass());

            if (registration instanceof AnnotatedRegistrationWithReturnType<?,?>) {
                this.checkCorrectReturnType(method, registration, annotation);
            }

            registration.register(commandManager, method, annotation, registration.getId(annotation));
        }
    }

    private boolean isAnnotationPresent(Method method, Class<? extends Annotation> annotationClass) {
        return method.isAnnotationPresent(annotationClass);
    }

    private <A extends Annotation> void checkCorrectReturnType(Method method, AnnotatedRegistration<A, ?> registration, A annotation) {
        if (this.isCorrectReturnType(method, ((AnnotatedRegistrationWithReturnType<A, ?>) registration).getExpectedReturnType())) {
            return;
        }
        throw registration.createInvalidException(registration.getId(annotation), null);
    }

    private boolean isCorrectReturnType(Method method, String expectedReturnType) {
        AnnotatedType annotatedType = method.getAnnotatedReturnType();

        if (!(annotatedType instanceof AnnotatedParameterizedType apt)) {
            return false;
        }

        return apt.getType().toString().equals(expectedReturnType);
    }
}
