package com.rcs.onboarding.exception;

import com.networknt.schema.ValidationMessage;
import java.util.*;

public class SchemaValidationException extends RuntimeException {
    private final List<String> errors;

    public SchemaValidationException(Set<ValidationMessage> messages) {
        super("Schema validation failed");
        this.errors = messages.stream().map(ValidationMessage::getMessage).toList();
    }

    public List<String> getErrors() {
        return errors;
    }
}
