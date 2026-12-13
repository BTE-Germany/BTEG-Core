package de.btegermany.core.common.command.registration;

import java.lang.annotation.Annotation;

public interface AnnotatedRegistrationWithReturnType<A extends Annotation, E extends RuntimeException> extends AnnotatedRegistration<A, E> {
    String getExpectedReturnType();
}
